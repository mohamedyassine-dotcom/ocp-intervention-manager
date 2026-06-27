package com.ocp.app_ocp.data.database

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class DatabaseHelper(context: Context) :
    SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {

    companion object {

        const val DATABASE_NAME = "ocp_intervention.db"
        const val DATABASE_VERSION = 1

        const val TABLE_INTERVENTION = "interventions"
        const val TABLE_EQUIPMENT = "equipements"
        const val TABLE_USER = "users"

        const val COL_ID = "id"
    }

    override fun onCreate(db: SQLiteDatabase) {

        val createEquipmentTable = """
            CREATE TABLE $TABLE_EQUIPMENT (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                name TEXT,
                type TEXT,
                location TEXT,
                status TEXT,
                description TEXT
            )
        """.trimIndent()

        val createUserTable = """
            CREATE TABLE $TABLE_USER (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                name TEXT,
                email TEXT,
                role TEXT
            )
        """.trimIndent()

        val createInterventionTable = """
            CREATE TABLE $TABLE_INTERVENTION (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                title TEXT,
                description TEXT,
                equipment_id INTEGER,
                technician_id INTEGER,
                date TEXT,
                priority TEXT,
                status TEXT
            )
        """.trimIndent()

        db.execSQL(createEquipmentTable)
        db.execSQL(createUserTable)
        db.execSQL(createInterventionTable)
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {

        db.execSQL("DROP TABLE IF EXISTS $TABLE_INTERVENTION")
        db.execSQL("DROP TABLE IF EXISTS $TABLE_EQUIPMENT")
        db.execSQL("DROP TABLE IF EXISTS $TABLE_USER")

        onCreate(db)
    }
}