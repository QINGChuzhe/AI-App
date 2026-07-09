package com.example.sevendays.ui.fragments

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.sevendays.databinding.FragmentMineBinding
import com.example.sevendays.ui.LoginActivity

class MineFragment : Fragment() {
    private var _b: FragmentMineBinding? = null
    private val b get() = _b!!

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _b = FragmentMineBinding.inflate(inflater, container, false)
        return b.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        refreshUser()
        b.tvUsername.setOnClickListener { startActivityForResult(Intent(requireContext(), LoginActivity::class.java), 1001) }
    }

    private fun refreshUser() {
        val sp = requireContext().getSharedPreferences("sevendays_pref", 0)
        val name = sp.getString("username", "点击登录")
        b.tvUsername.text = name
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == 1001 && resultCode == Activity.RESULT_OK) { refreshUser() }
    }

    override fun onDestroyView() { _b = null; super.onDestroyView() }
}
