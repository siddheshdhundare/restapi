package com.example.restapi

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import com.example.restapi.model.Post
import com.google.android.material.textfield.TextInputEditText
import java.text.SimpleDateFormat
import java.util.*

class AddPostActivity : AppCompatActivity() {

    private lateinit var ivPostImagePreview: ImageView
    private lateinit var etCaption: TextInputEditText
    private var selectedImageUri: Uri? = null

    private val selectImageLauncher = registerForActivityResult(ActivityResultContracts.GetContent()) { uri ->
        uri?.let {
            selectedImageUri = it
            ivPostImagePreview.setImageURI(it)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_post)

        ivPostImagePreview = findViewById(R.id.ivPostImagePreview)
        etCaption = findViewById(R.id.etCaption)
        val btnSelectImage: Button = findViewById(R.id.btnSelectImage)
        val btnSavePost: Button = findViewById(R.id.btnSavePost)

        btnSelectImage.setOnClickListener {
            selectImageLauncher.launch("image/*")
        }

        btnSavePost.setOnClickListener {
            savePost()
        }
    }

    private fun savePost() {
        val caption = etCaption.text.toString()
        if (caption.isEmpty()) {
            Toast.makeText(this, "Please enter a caption", Toast.LENGTH_SHORT).show()
            return
        }

        val sdf = SimpleDateFormat("dd MMM yyyy, HH:mm", Locale.getDefault())
        val currentDate = sdf.format(Date())

        val newPost = Post(
            id = (100..1000).random(), // Mocking postId
            userId = 1, // Linking to User 1
            userName = "Leanne Graham",
            userImageUrl = "https://via.placeholder.com/150",
            postImageUrl = selectedImageUri?.toString() ?: "https://via.placeholder.com/600/92c952",
            title = caption,
            timestamp = currentDate
        )

        val intent = Intent()
        intent.putExtra("NEW_POST", newPost)
        setResult(Activity.RESULT_OK, intent)
        finish()
    }
}
