package com.ocp.app_ocp.viewmodel

import android.content.Context
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ocp.app_ocp.data.repository.InterventionRepository
import com.ocp.app_ocp.model.Intervention
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class InterventionViewModel : ViewModel() {

    val interventions = MutableLiveData<List<Intervention>>()

    fun loadInterventions(context: Context) {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                val repo = InterventionRepository(context)
                val result = repo.getAllInterventions()
                interventions.postValue(result)
            } catch (e: Exception) {
                e.printStackTrace()
                // Set empty list on error
                interventions.postValue(emptyList())
            }
        }
    }
}