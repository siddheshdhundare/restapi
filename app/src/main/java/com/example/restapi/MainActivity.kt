package com.example.restapi

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.ProgressBar
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.RecyclerView
import com.example.restapi.adapter.PostAdapter
import com.example.restapi.adapter.UserAdapter
import com.example.restapi.api.RetrofitInstance
import com.example.restapi.model.Post
import com.google.android.material.floatingactionbutton.FloatingActionButton
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class MainActivity : AppCompatActivity() {

    private lateinit var userAdapter: UserAdapter
    private lateinit var postAdapter: PostAdapter
    private lateinit var recyclerViewUsers: RecyclerView
    private lateinit var recyclerViewPosts: RecyclerView
    private lateinit var progressBar: ProgressBar
    private lateinit var fabAddPost: FloatingActionButton
    
    private var allPosts = mutableListOf<Post>()

    private val addPostLauncher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
        if (result.resultCode == RESULT_OK) {
            val newPost = result.data?.getSerializableExtra("NEW_POST") as? Post
            newPost?.let {
                allPosts.add(0, it)
                postAdapter.updateData(allPosts)
                recyclerViewPosts.scrollToPosition(0)
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        recyclerViewUsers = findViewById(R.id.recyclerView)
        recyclerViewPosts = findViewById(R.id.recyclerViewPosts)
        progressBar = findViewById(R.id.progressBar)
        fabAddPost = findViewById(R.id.fabAddPost)

        userAdapter = UserAdapter(emptyList())
        recyclerViewUsers.adapter = userAdapter

        postAdapter = PostAdapter(emptyList()) { post ->
            showComments(post)
        }
        recyclerViewPosts.adapter = postAdapter

        fabAddPost.setOnClickListener {
            val intent = Intent(this, AddPostActivity::class.java)
            addPostLauncher.launch(intent)
        }

        fetchData()
    }

    private fun showComments(post: Post) {
        val bottomSheet = CommentsBottomSheet.newInstance(post.id) {
            // Callback when a comment is added
            postAdapter.notifyDataSetChanged()
        }
        bottomSheet.show(supportFragmentManager, "CommentsBottomSheet")
    }

    private fun fetchData() {
        progressBar.visibility = View.VISIBLE
        
        lifecycleScope.launch(Dispatchers.IO) {
            try {
                coroutineScope {
                    val usersDeferred = async { RetrofitInstance.api.getUsers() }
                    val postsDeferred = async { RetrofitInstance.api.getPosts() }

                    val users = usersDeferred.await()
                    val postsFromApi = postsDeferred.await()

                    withContext(Dispatchers.Main) {
                        progressBar.visibility = View.GONE
                        userAdapter.updateData(users)
                        
                        allPosts.clear()
                        allPosts.addAll(postsFromApi)
                        postAdapter.updateData(allPosts)
                    }
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    progressBar.visibility = View.GONE
                    Toast.makeText(this@MainActivity, "No internet connection. Please try again.", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }
}
