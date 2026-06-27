package com.ocp.app_ocp.model

data class Equipement(
    var id: Int = 0,
    var name: String,
    var type: String,
    var location: String,
    var status: String,
    var description: String
)