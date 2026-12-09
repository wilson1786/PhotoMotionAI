
package com.photomotion.ai

import android.app.Activity
import android.os.Bundle
import android.content.Intent
import android.widget.Button
import android.widget.ImageView
import android.view.animation.ScaleAnimation
import android.view.animation.Animation
import android.view.animation.AnimationSet
import android.view.animation.TranslateAnimation
import android.view.animation.RotateAnimation
import android.view.animation.AccelerateDecelerateInterpolator
class MainActivity : Activity() {

    private val PICK_IMAGE = 1
    private var selectedImageView: ImageView? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        selectedImageView =
            findViewById(R.id.selectedImageView)

        val choosePhotoButton =
            findViewById<Button>(R.id.choosePhotoButton)

        val animateButton =
            findViewById<Button>(R.id.animatePhotoButton)

        choosePhotoButton.setOnClickListener {
            val intent = Intent(Intent.ACTION_GET_CONTENT)
            intent.type = "image/*"
            startActivityForResult(intent, PICK_IMAGE)
        }

        animateButton.setOnClickListener {
            val animation = ScaleAnimation(
                1.0f, 1.2f,
                1.0f, 1.2f,
                ScaleAnimation.RELATIVE_TO_SELF, 0.5f,
                ScaleAnimation.RELATIVE_TO_SELF, 0.5f
            )

            animation.duration = 1500
            animation.repeatCount = 3
            animation.repeatMode = ScaleAnimation.REVERSE

            selectedImageView?.startAnimation(animation)
        }
    }

    override fun onActivityResult(
        requestCode: Int,
        resultCode: Int,
        data: Intent?
    ) {
        super.onActivityResult(requestCode, resultCode, data)

        if (requestCode == PICK_IMAGE && resultCode == RESULT_OK) {
            selectedImageView?.setImageURI(data?.data)
        }
    }
}
