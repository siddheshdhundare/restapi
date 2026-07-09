package com.example.restapi

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import com.example.restapi.adapter.CommentAdapter
import com.example.restapi.model.Comment
import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import com.google.android.material.textfield.TextInputEditText
import java.text.SimpleDateFormat
import java.util.*

class CommentsBottomSheet : BottomSheetDialogFragment() {

    private lateinit var rvComments: RecyclerView
    private lateinit var etComment: TextInputEditText
    private lateinit var btnSubmitComment: ImageButton
    private lateinit var commentAdapter: CommentAdapter
    
    private var postId: Int = -1
    private var onCommentAdded: ((Int) -> Unit)? = null

    companion object {
        private const val ARG_POST_ID = "arg_post_id"
        private val allComments = mutableListOf<Comment>()

        fun newInstance(postId: Int, onCommentAdded: (Int) -> Unit): CommentsBottomSheet {
            val fragment = CommentsBottomSheet()
            val args = Bundle()
            args.putInt(ARG_POST_ID, postId)
            fragment.arguments = args
            fragment.onCommentAdded = onCommentAdded
            return fragment
        }
        
        fun getCommentCount(postId: Int): Int {
            return allComments.count { it.postId == postId }
        }
        
        fun addMockComment(comment: Comment) {
            allComments.add(comment)
        }
        
        fun getCommentsForPost(postId: Int): List<Comment> {
            return allComments.filter { it.postId == postId }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        postId = arguments?.getInt(ARG_POST_ID) ?: -1
    }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        return inflater.inflate(R.layout.layout_comments_bottom_sheet, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        rvComments = view.findViewById(R.id.rvComments)
        etComment = view.findViewById(R.id.etComment)
        btnSubmitComment = view.findViewById(R.id.btnSubmitComment)
        
        val postComments = getCommentsForPost(postId)
        commentAdapter = CommentAdapter(postComments)
        rvComments.adapter = commentAdapter
        
        btnSubmitComment.setOnClickListener {
            submitComment()
        }
    }

    private fun submitComment() {
        val text = etComment.text.toString()
        if (text.isEmpty()) {
            Toast.makeText(requireContext(), "Enter a comment", Toast.LENGTH_SHORT).show()
            return
        }
        
        val sdf = SimpleDateFormat("dd MMM, HH:mm", Locale.getDefault())
        val date = sdf.format(Date())
        
        val newComment = Comment(
            commentId = (1000..9999).random(),
            postId = postId,
            userId = 1,
            userName = "Leanne Graham",
            userProfileImage = "https://via.placeholder.com/150",
            commentText = text,
            createdAt = date
        )
        
        addMockComment(newComment)
        commentAdapter.updateData(getCommentsForPost(postId))
        etComment.setText("")
        
        onCommentAdded?.invoke(postId)
    }
}
