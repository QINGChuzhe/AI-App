package com.example.sevendays.ui

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.commit
import com.example.sevendays.R
import com.example.sevendays.databinding.ActivityMainBinding
import com.example.sevendays.ui.fragments.*

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private val handler = Handler(Looper.getMainLooper())

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.splashOverlay.post {
            binding.splashOverlay.alpha = 1f
            handler.postDelayed({ binding.splashOverlay.animate().alpha(0f).setDuration(300).withEndAction {
                binding.splashOverlay.visibility = android.view.View.GONE
            } }, 1200)
        }

        supportFragmentManager.commit { replace(R.id.fragment_container, HomeFragment()) }

        binding.bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> { replaceFragment(HomeFragment()); true }
                R.id.nav_school -> { replaceFragment(SchoolFragment()); true }
                R.id.nav_helper -> { replaceFragment(HelperFragment()); true }
                R.id.nav_mine -> { replaceFragment(MineFragment()); true }
                else -> false
            }
        }
    }

    fun switchToSchoolTab() {
        binding.bottomNav.selectedItemId = R.id.nav_school
    }

    private fun replaceFragment(fragment: androidx.fragment.app.Fragment) {
        supportFragmentManager.commit { replace(R.id.fragment_container, fragment) }
    }

    fun showGradePicker(onSelect: (String) -> Unit) {
        val grades = arrayOf("高一", "高二", "高三")
        AlertDialog.Builder(this)
            .setTitle("选择年级")
            .setItems(grades) { _, which -> onSelect(grades[which]) }
            .show()
    }
}
