package com.ocp.app_ocp.viewmodel

import android.content.Context
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ocp.app_ocp.data.repository.EquipementRepository
import com.ocp.app_ocp.model.Equipement
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class EquipementViewModel : ViewModel() {

    val equipements = MutableLiveData<List<Equipement>>()

    fun loadEquipements(context: Context) {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                val repo = EquipementRepository(context)
                val result = repo.getAllEquipements()
                equipements.postValue(result)
            } catch (e: Exception) {
                e.printStackTrace()
                // Set empty list on error
                equipements.postValue(emptyList())
            }
        }
    }
}