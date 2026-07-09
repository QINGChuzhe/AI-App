package com.example.sevendays.ui.fragments

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.sevendays.databinding.FragmentHomeBinding
import com.example.sevendays.model.ExamItem
import com.example.sevendays.network.ApiConfig
import com.example.sevendays.ui.BrowserActivity
import com.example.sevendays.ui.MainActivity
import com.example.sevendays.ui.adapters.ExamsAdapter
import com.example.sevendays.ui.adapters.SimpleIconAdapter
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import okhttp3.OkHttpClient
import okhttp3.Request

class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!
    private val examsAdapter = ExamsAdapter { exam ->
        val url = ApiConfig.resourceUrl(exam.resource)
        val i = Intent(requireContext(), BrowserActivity::class.java)
        i.putExtra(BrowserActivity.EXTRA_URL, url)
        startActivity(i)
    }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        binding.tvGrade.setOnClickListener {
            (requireActivity() as? MainActivity)?.showGradePicker { sel -> binding.tvGrade.text = sel }
        }

        binding.btnRed.setOnClickListener { startActivity(Intent(requireContext(), DummyActivity::class.java).apply { putExtra("title", "红色页面") }) }
        binding.btnYellow.setOnClickListener { startActivity(Intent(requireContext(), DummyActivity::class.java).apply { putExtra("title", "黄色页面") }) }
        binding.btnBlue.setOnClickListener { (requireActivity() as? MainActivity)?.switchToSchoolTab() }

        val smallIcons = listOf("错题本","专题课","名校试卷","同步课","学业测评","性格测试")
        binding.rvIcons.layoutManager = LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
        binding.rvIcons.adapter = SimpleIconAdapter(smallIcons)

        binding.rvExams.layoutManager = LinearLayoutManager(requireContext())
        binding.rvExams.adapter = examsAdapter

        binding.btnViewAll.setOnClickListener { }

        loadExams()
    }

    private fun loadExams() {
        val client = OkHttpClient()
        CoroutineScope(Dispatchers.IO).launch {
            try {
                val req = Request.Builder().url(ApiConfig.examsUrl()).build()
                val resp = client.newCall(req).execute()
                val body = resp.body?.string() ?: ""
                val items = parseExamsText(body)
                val showList = if (items.size > 5) items.subList(0,5) else items
                requireActivity().runOnUiThread { examsAdapter.submitList(showList) }
            } catch (e: Exception) { e.printStackTrace() }
        }
    }

    private fun parseExamsText(text: String): List<ExamItem> {
        val res = mutableListOf<ExamItem>()
        val tokens = text.split(Regex("\\s+")).map { it.trim() }.filter { it.isNotEmpty() }
        for (t in tokens) {
            try {
                val i1 = t.indexOf(';')
                val i2 = t.indexOf(";;", i1 + 1)
                val i3 = t.indexOf(";;;", i2 + 2)
                val i4 = t.indexOf(";;;;", i3 + 3)
                if (i1 < 0 || i2 < 0 || i3 < 0 || i4 < 0) continue
                val name = t.substring(0, i1)
                val time = t.substring(i1 + 1, i2)
                val score = t.substring(i2 + 2, i3)
                val total = t.substring(i3 + 3, i4)
                val resource = t.substring(i4 + 4)
                res.add(ExamItem(name, time, score, total, resource))
            } catch (e: Exception) { e.printStackTrace() }
        }
        return res
    }

    override fun onDestroyView() { _binding = null; super.onDestroyView() }
}
