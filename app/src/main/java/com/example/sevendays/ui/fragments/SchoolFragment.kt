package com.example.sevendays.ui.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.sevendays.databinding.FragmentSchoolBinding

class SchoolFragment : Fragment() {
    private var _b: FragmentSchoolBinding? = null
    private val b get() = _b!!
    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _b = FragmentSchoolBinding.inflate(inflater, container, false)
        return b.root
    }
    override fun onDestroyView() { _b = null; super.onDestroyView() }
}
