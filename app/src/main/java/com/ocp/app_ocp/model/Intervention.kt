package com.ocp.app_ocp.model

data class Intervention(
    var id: Int = 0,
    var title: String,
    var description: String,
    var equipmentId: Int,
    var technicianId: Int,
    var date: String,
    var priority: String,
    var status: String
)