package com.ocp.app_ocp.data.repository

import android.content.ContentValues
import android.content.Context
import android.database.Cursor
import com.ocp.app_ocp.data.database.DatabaseHelper
import com.ocp.app_ocp.model.Intervention

class InterventionRepository(context: Context) {

    private val dbHelper = DatabaseHelper(context)

    fun addIntervention(intervention: Intervention): Long {

        val db = dbHelper.writableDatabase
        val values = ContentValues()

        values.put("title", intervention.title)
        values.put("description", intervention.description)
        values.put("equipment_id", intervention.equipmentId)
        values.put("technician_id", intervention.technicianId)
        values.put("date", intervention.date)
        values.put("priority", intervention.priority)
        values.put("status", intervention.status)

        return db.insert(DatabaseHelper.TABLE_INTERVENTION, null, values)
    }

    fun getAllInterventions(): List<Intervention> {

        val list = mutableListOf<Intervention>()
        val db = dbHelper.readableDatabase

        val cursor: Cursor = db.rawQuery(
            "SELECT * FROM ${DatabaseHelper.TABLE_INTERVENTION}",
            null
        )

        if (cursor.moveToFirst()) {

            do {

                val intervention = Intervention(
                    id = cursor.getInt(cursor.getColumnIndexOrThrow("id")),
                    title = cursor.getString(cursor.getColumnIndexOrThrow("title")),
                    description = cursor.getString(cursor.getColumnIndexOrThrow("description")),
                    equipmentId = cursor.getInt(cursor.getColumnIndexOrThrow("equipment_id")),
                    technicianId = cursor.getInt(cursor.getColumnIndexOrThrow("technician_id")),
                    date = cursor.getString(cursor.getColumnIndexOrThrow("date")),
                    priority = cursor.getString(cursor.getColumnIndexOrThrow("priority")),
                    status = cursor.getString(cursor.getColumnIndexOrThrow("status"))
                )

                list.add(intervention)

            } while (cursor.moveToNext())
        }

        cursor.close()
        return list
    }

    fun deleteIntervention(id: Int): Int {

        val db = dbHelper.writableDatabase

        return db.delete(
            DatabaseHelper.TABLE_INTERVENTION,
            "id=?",
            arrayOf(id.toString())
        )
    }

    fun updateIntervention(intervention: Intervention): Int {

        val db = dbHelper.writableDatabase
        val values = ContentValues()

        values.put("title", intervention.title)
        values.put("description", intervention.description)
        values.put("priority", intervention.priority)
        values.put("status", intervention.status)

        return db.update(
            DatabaseHelper.TABLE_INTERVENTION,
            values,
            "id=?",
            arrayOf(intervention.id.toString())
        )
    }
}