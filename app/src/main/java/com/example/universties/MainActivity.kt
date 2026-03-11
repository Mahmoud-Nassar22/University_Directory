package com.example.universties

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.activity.addCallback
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AlertDialog
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val universities = arrayListOf<University>()
        universities.add(University(R.drawable.helwan_logo, getString(R.string.helwan_university), "28162061"))
        universities.add(University(R.drawable.ains_logo, getString(R.string.ainshams_university), "26831231"))
        universities.add(University(R.drawable.cairo, getString(R.string.cairo_university), "35674835"))
        universities.add(University(R.drawable.alex, getString(R.string.alexandria_university), "+20 3 5921678"))


        val adapter = Adapter(this, universities)
        val rv: RecyclerView = findViewById(R.id.rv)
        rv.adapter = adapter

        // Back button handling
        onBackPressedDispatcher.addCallback(this) {
            val builder = AlertDialog.Builder(this@MainActivity)
            builder.setTitle(getString(R.string.exit_app_title))
            builder.setMessage(getString(R.string.exit_app_message))
            builder.setCancelable(false)

            builder.setPositiveButton(getString(R.string.yes)) { _, _ ->
                finish()
            }

            builder.setNegativeButton(getString(R.string.no)) { dialog, _ ->
                dialog.dismiss()
            }


            builder.show()
        }
    }
}
