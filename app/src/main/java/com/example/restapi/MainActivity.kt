package com.example.restapi

import android.os.Bundle
import android.view.View
import android.widget.ProgressBar
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.RecyclerView
import com.example.restapi.adapter.PostAdapter
import com.example.restapi.adapter.UserAdapter
import com.example.restapi.api.RetrofitInstance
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

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        recyclerViewUsers = findViewById(R.id.recyclerView)
        recyclerViewPosts = findViewById(R.id.recyclerViewPosts)
        progressBar = findViewById(R.id.progressBar)

        userAdapter = UserAdapter(emptyList())
        recyclerViewUsers.adapter = userAdapter

        postAdapter = PostAdapter(emptyList())
        recyclerViewPosts.adapter = postAdapter

        fetchData()
    }

    private fun fetchData() {
        progressBar.visibility = View.VISIBLE
        
        lifecycleScope.launch(Dispatchers.IO) {
            try {
                coroutineScope {
                    val usersDeferred = async { RetrofitInstance.api.getUsers() }
                    val postsDeferred = async { RetrofitInstance.api.getPosts() }

                    val users = usersDeferred.await()
                    val posts = postsDeferred.await()

                    withContext(Dispatchers.Main) {
                        progressBar.visibility = View.GONE
                        userAdapter.updateData(users)
                        postAdapter.updateData(posts)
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
