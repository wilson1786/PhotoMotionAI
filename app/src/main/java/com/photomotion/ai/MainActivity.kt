
package com.photomotion.ai

import android.app.Activity
import android.os.Bundle
import android.content.Intent
import android.widget.Button
import android.widget.ImageView

class MainActivity : Activity() {

    private val PICK_IMAGE = 1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val choosePhotoButton =
            findViewById<Button>(R.id.choosePhotoButton)

        choosePhotoButton.setOnClickListener {
            val intent = Intent(Intent.ACTION_GET_CONTENT)
            intent.type = "image/*"
            startActivityForResult(intent, PICK_IMAGE)
        }
    }

    override fun onActivityResult(
        requestCode: Int,
        resultCode: Int,
        data: Intent?
    ) {
        super.onActivityResult(requestCode, resultCode, data)

        if (requestCode == PICK_IMAGE && resultCode == RESULT_OK) {
            val imageView = findViewById<ImageView>(R.id.selectedImageView)
            imageView.setImageURI(data?.data)
        }
    }
}
