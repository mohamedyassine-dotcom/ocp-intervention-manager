package com.ocp.app_ocp.data.repository

import android.content.ContentValues
import android.content.Context
import android.database.Cursor
import com.ocp.app_ocp.data.database.DatabaseHelper
import com.ocp.app_ocp.model.User

class UserRepository(context: Context) {

    private val dbHelper = DatabaseHelper(context)

    fun addUser(user: User): Long {

        val db = dbHelper.writableDatabase
        val values = ContentValues()

        values.put("name", user.name)
        values.put("email", user.email)
        values.put("role", user.role)

        return db.insert(DatabaseHelper.TABLE_USER, null, values)
    }

    fun getAllUsers(): List<User> {

        val list = mutableListOf<User>()
        val db = dbHelper.readableDatabase

        val cursor: Cursor = db.rawQuery(
            "SELECT * FROM ${DatabaseHelper.TABLE_USER}",
            null
        )

        if (cursor.moveToFirst()) {

            do {

                val user = User(
                    id = cursor.getInt(cursor.getColumnIndexOrThrow("id")),
                    name = cursor.getString(cursor.getColumnIndexOrThrow("name")),
                    email = cursor.getString(cursor.getColumnIndexOrThrow("email")),
                    role = cursor.getString(cursor.getColumnIndexOrThrow("role"))
                )

                list.add(user)

            } while (cursor.moveToNext())
        }

        cursor.close()
        return list
    }
}