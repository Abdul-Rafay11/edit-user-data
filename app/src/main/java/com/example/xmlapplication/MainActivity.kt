package com.example.xmlapplication

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var etText: EditText
    private lateinit var tvResult: TextView
    private lateinit var btnSave: Button
    private lateinit var btnShow: Button
    private lateinit var btnUpdate: Button
    private lateinit var btnDelete: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        etText = findViewById(R.id.etText)
        tvResult = findViewById(R.id.tvResult)
        btnSave = findViewById(R.id.btnSave)
        btnShow = findViewById(R.id.btnShow)
        btnUpdate = findViewById(R.id.btnUpdate)
        btnDelete = findViewById(R.id.btnDelete)

        val prefs = getSharedPreferences("MyData", MODE_PRIVATE)

        // Save
        btnSave.setOnClickListener {
            prefs.edit()
                .putString("text", etText.text.toString())
                .apply()

            Toast.makeText(this, "Text Saved", Toast.LENGTH_SHORT).show()
        }

        // Show
        btnShow.setOnClickListener {
            val savedText = prefs.getString("text", "No data found")
            tvResult.text = savedText
        }

        // Update
        btnUpdate.setOnClickListener {
            if (prefs.contains("text")) {
                prefs.edit()
                    .putString("text", etText.text.toString())
                    .apply()

                Toast.makeText(this, "Text Updated", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "No data to update", Toast.LENGTH_SHORT).show()
            }
        }

        // Delete
        btnDelete.setOnClickListener {
            prefs.edit().remove("text").apply()

            tvResult.text = "No data found"
            etText.setText("")

            Toast.makeText(this, "Text Deleted", Toast.LENGTH_SHORT).show()
        }
    }
}

//class MainActivity : AppCompatActivity() {
//
//    override fun onCreate(savedInstanceState: Bundle?) {
//        super.onCreate(savedInstanceState)
//        enableEdgeToEdge()
//        setContentView(R.layout.activity_main)
//        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
//            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
//            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
//            insets
//




//        val filter = IntentFilter().apply {
//            addAction(Intent.ACTION_POWER_CONNECTED)
//            addAction(Intent.ACTION_POWER_DISCONNECTED)
//
//        }
//        registerReceiver(receiver, filter)


//
//        val txt12 = findViewById<TextView>(R.id.txt12)
//        txt12.text = "dynamic value"
//        txt12.setPadding(100)

