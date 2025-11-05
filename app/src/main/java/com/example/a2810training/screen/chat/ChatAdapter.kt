package com.example.a2810training.screen.chat

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.a2810training.R

class ChatAdapter(private var messages: List<Message>) :
    RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    companion object {
        private const val TYPE_LEFT = 0
        private const val TYPE_RIGHT = 1
    }

    override fun getItemViewType(position: Int): Int =
        if (messages[position].isLeft) TYPE_LEFT else TYPE_RIGHT

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        return if (viewType == TYPE_LEFT) {
            val view = inflater.inflate(R.layout.message_left, parent, false)
            LeftViewHolder(view)
        } else {
            val view = inflater.inflate(R.layout.message_right, parent, false)
            RightViewHolder(view)
        }
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        val message = messages[position]
        if (holder is LeftViewHolder) holder.bind(message)
        else if (holder is RightViewHolder) holder.bind(message)
    }

    override fun getItemCount() = messages.size

    @SuppressLint("NotifyDataSetChanged")
    fun updateData(newList: List<Message>) {
        messages = newList
        notifyDataSetChanged()
    }

    class LeftViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        private val tvMessage = view.findViewById<TextView>(R.id.tvMessage)
        private val tvMessageTime = view.findViewById<TextView>(R.id.tvMessageTime)
        fun bind(message: Message) {
            tvMessage.text = message.text
            tvMessageTime.text = message.time
        }
    }

    class RightViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        private val tvMessage = view.findViewById<TextView>(R.id.tvMessage)
        private val tvMessageTime = view.findViewById<TextView>(R.id.tvMessageTime)
        fun bind(message: Message) {
            tvMessage.text = message.text
            tvMessageTime.text = message.time
        }
    }
}