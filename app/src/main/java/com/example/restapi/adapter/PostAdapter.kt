package com.example.restapi.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import coil.load
import com.example.restapi.CommentsBottomSheet
import com.example.restapi.R
import com.example.restapi.model.Post

class PostAdapter(
    private var posts: List<Post>,
    private val onCommentClick: (Post) -> Unit
) : RecyclerView.Adapter<PostAdapter.PostViewHolder>() {

    class PostViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val ivProfile: ImageView = itemView.findViewById(R.id.ivProfile)
        val tvUserName: TextView = itemView.findViewById(R.id.tvPostUserName)
        val tvTimestamp: TextView = itemView.findViewById(R.id.tvTimestamp)
        val tvCaption: TextView = itemView.findViewById(R.id.tvCaption)
        val ivPostImage: ImageView = itemView.findViewById(R.id.ivPostImage)
        val btnComment: View = itemView.findViewById(R.id.btnComment)
        val tvCommentCount: TextView = itemView.findViewById(R.id.tvCommentCount)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PostViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_post, parent, false)
        return PostViewHolder(view)
    }

    override fun onBindViewHolder(holder: PostViewHolder, position: Int) {
        val post = posts[position]
        holder.tvUserName.text = post.userName
        holder.tvTimestamp.text = post.timestamp
        holder.tvCaption.text = post.title
        
        holder.ivProfile.load(post.userImageUrl)
        
        if (post.postImageUrl != null) {
            holder.ivPostImage.visibility = View.VISIBLE
            holder.ivPostImage.load(post.postImageUrl)
        } else {
            holder.ivPostImage.visibility = View.GONE
        }

        val commentCount = CommentsBottomSheet.getCommentCount(post.id)
        holder.tvCommentCount.text = "($commentCount)"

        holder.btnComment.setOnClickListener {
            onCommentClick(post)
        }
    }

    override fun getItemCount(): Int = posts.size

    fun updateData(newPosts: List<Post>) {
        posts = newPosts
        notifyDataSetChanged()
    }
}
