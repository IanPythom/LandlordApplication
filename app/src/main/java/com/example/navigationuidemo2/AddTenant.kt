package com.example.navigationuidemo2

import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.databinding.DataBindingUtil
import androidx.lifecycle.ViewModelProvider
import com.example.navigationuidemo2.databinding.AddtenantActivityBinding

class AddTenant : AppCompatActivity() {
    private lateinit var binding: AddtenantActivityBinding
    private lateinit var viewModel: SharedViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        // Data binding setup
        binding = DataBindingUtil.setContentView(this, R.layout.addtenant_activity)
        binding.lifecycleOwner = this

        // FIXED: Get the same ViewModel instance as MainActivity
        viewModel = ViewModelProvider(this)[SharedViewModel::class.java]

        Log.d("LIFECYCLE", "AddTenantActivity - onCreate")

        binding.btnBack.setOnClickListener {
            finish() // Just finish the activity, ViewModel will persist
        }

        binding.button.setOnClickListener {
            val fullName = binding.fullName.text.toString()
            val unitNumber = binding.unitNumber.text.toString()
            val rentText = binding.fullRent.text.toString()

            if (fullName.isNotEmpty() && unitNumber.isNotEmpty() && rentText.isNotEmpty()) {
                val rent = rentText.toIntOrNull() ?: 0

                // Update totals in shared ViewModel
                val currentTenants = viewModel.totalTenants.value ?: 0
                val currentRent = viewModel.totalRent.value ?: 0

                viewModel.updateTotals(currentTenants + 1, currentRent + rent)

                // Display tenant info
                val tenantInfo = "Name: $fullName\nUnit: $unitNumber\nRent: $rent\n\n"
                binding.tvAddTenantInfo.append(tenantInfo)

                // Clear input fields
                binding.fullName.text?.clear()
                binding.unitNumber.text?.clear()
                binding.fullRent.text?.clear()
            }
        }
    }

    override fun onStart() {
        super.onStart()
        Log.d("LIFECYCLE", "SecondActivity - onStart")
    }

    override fun onResume() {
        super.onResume()
        Log.d("LIFECYCLE", "SecondActivity - onResume")
    }

    override fun onPause() {
        super.onPause()
        Log.d("LIFECYCLE", "SecondActivity - onPause")
    }

    override fun onStop() {
        super.onStop()
        Log.d("LIFECYCLE", "SecondActivity - onStop")
    }

    override fun onRestart() {
        super.onRestart()
        Log.d("LIFECYCLE", "SecondActivity - onRestart")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d("LIFECYCLE", "SecondActivity - onDestroy")
    }
}