package com.example.navigationuidemo2

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class SharedViewModel : ViewModel() {
    private val _totalTenants = MutableLiveData(0)
    private val _totalRent = MutableLiveData(0)

    val totalTenants: LiveData<Int> get() = _totalTenants
    val totalRent: LiveData<Int> get() = _totalRent

    fun updateTotals(tenants: Int, rent: Int) {
        _totalTenants.value = tenants
        _totalRent.value = rent
    }
}