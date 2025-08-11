package com.example.callblocker

import android.app.role.RoleManager
import android.content.Context
import android.os.Build
import android.os.Bundle
import android.widget.*
import androidx.annotation.RequiresApi
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    @RequiresApi(Build.VERSION_CODES.Q)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        requestCallScreeningRole()

        val prefs = getSharedPreferences("blacklist", Context.MODE_PRIVATE)
        val patterns = prefs.getStringSet("numbers", mutableSetOf())!!.toMutableSet()

        val editNumber = findViewById<EditText>(R.id.editNumber)
        val btnAdd = findViewById<Button>(R.id.btnAdd)
        val listView = findViewById<ListView>(R.id.listView)

        fun refreshList() {
            listView.adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, patterns.toList())
        }

        btnAdd.setOnClickListener {
            val pattern = editNumber.text.toString().trim()
            if (pattern.isNotEmpty()) {
                patterns.add(pattern)
                prefs.edit().putStringSet("numbers", patterns).apply()
                refreshList()
                editNumber.text.clear()
                Toast.makeText(this, "Added: $pattern", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Enter a pattern", Toast.LENGTH_SHORT).show()
            }
        }

        listView.setOnItemLongClickListener { parent, _, position, _ ->
            val item = parent.getItemAtPosition(position) as String
            if (patterns.remove(item)) {
                prefs.edit().putStringSet("numbers", patterns).apply()
                refreshList()
                Toast.makeText(this, "Removed: $item", Toast.LENGTH_SHORT).show()
            }
            true
        }

        refreshList()
    }

    @RequiresApi(Build.VERSION_CODES.Q)
    private fun requestCallScreeningRole() {
        val roleManager = getSystemService(RoleManager::class.java)
        if (!roleManager.isRoleHeld(RoleManager.ROLE_CALL_SCREENING)) {
            startActivity(roleManager.createRequestRoleIntent(RoleManager.ROLE_CALL_SCREENING))
        }
    }
}
