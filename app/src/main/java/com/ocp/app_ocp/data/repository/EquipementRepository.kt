package com.ocp.app_ocp.data.repository

import android.content.ContentValues
import android.content.Context
import android.database.Cursor
import com.ocp.app_ocp.data.database.DatabaseHelper
import com.ocp.app_ocp.model.Equipement

class EquipementRepository(context: Context) {

    private val dbHelper = DatabaseHelper(context)

    fun addEquipement(equipement: Equipement): Long {

        val db = dbHelper.writableDatabase
        val values = ContentValues()

        values.put("name", equipement.name)
        values.put("type", equipement.type)
        values.put("location", equipement.location)
        values.put("status", equipement.status)
        values.put("description", equipement.description)

        return db.insert(DatabaseHelper.TABLE_EQUIPMENT, null, values)
    }

    fun getAllEquipements(): List<Equipement> {

        val list = mutableListOf<Equipement>()
        val db = dbHelper.readableDatabase

        val cursor: Cursor = db.rawQuery(
            "SELECT * FROM ${DatabaseHelper.TABLE_EQUIPMENT}",
            null
        )

        if (cursor.moveToFirst()) {

            do {

                val equipement = Equipement(
                    id = cursor.getInt(cursor.getColumnIndexOrThrow("id")),
                    name = cursor.getString(cursor.getColumnIndexOrThrow("name")),
                    type = cursor.getString(cursor.getColumnIndexOrThrow("type")),
                    location = cursor.getString(cursor.getColumnIndexOrThrow("location")),
                    status = cursor.getString(cursor.getColumnIndexOrThrow("status")),
                    description = cursor.getString(cursor.getColumnIndexOrThrow("description"))
                )

                list.add(equipement)

            } while (cursor.moveToNext())
        }

        cursor.close()
        return list
    }

    fun deleteEquipement(id: Int): Int {

        val db = dbHelper.writableDatabase

        return db.delete(
            DatabaseHelper.TABLE_EQUIPMENT,
            "id=?",
            arrayOf(id.toString())
        )
    }
}