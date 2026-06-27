package com.ocp.app_ocp.viewmodel

import android.content.Context
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ocp.app_ocp.data.repository.InterventionRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class DashboardViewModel : ViewModel() {

    val totalInterventions = MutableLiveData<Int>()
    val completedInterventions = MutableLiveData<Int>()
    val pendingInterventions = MutableLiveData<Int>()

    fun loadStatistics(context: Context) {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                val repo = InterventionRepository(context)
                val list = repo.getAllInterventions()

                // Update LiveData on main thread
                totalInterventions.postValue(list.size)
                completedInterventions.postValue(
                    list.count { it.status == "Completed" }
                )
                pendingInterventions.postValue(
                    list.count { it.status == "Pending" }
                )
            } catch (e: Exception) {
                e.printStackTrace()
                // Set default values on error
                totalInterventions.postValue(0)
                completedInterventions.postValue(0)
                pendingInterventions.postValue(0)
            }
        }
    }
}