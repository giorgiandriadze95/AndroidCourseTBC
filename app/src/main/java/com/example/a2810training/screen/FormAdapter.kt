package com.example.a2810training.screen

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.a2810training.databinding.ItemFieldInputBinding
import com.example.a2810training.databinding.ItemFieldChooserBinding
import com.example.a2810training.extension.afterTextChanged

private const val TYPE_INPUT = 1
private const val TYPE_CHOOSER = 2

class FormAdapter(
    private val onValueChanged: (fieldId: Long, value: String) -> Unit
) : RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    private var items: List<FieldUiState> = emptyList()

    @SuppressLint("NotifyDataSetChanged")
    fun submitList(list: List<FieldUiState>) {
        items = list
        notifyDataSetChanged()
    }

    override fun getItemViewType(position: Int): Int {
        return when (items[position].field.type) {
            "chooser" -> TYPE_CHOOSER
            else -> TYPE_INPUT
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        return when (viewType) {
            TYPE_CHOOSER -> ChooserVH(ItemFieldChooserBinding.inflate(inflater, parent, false))
            else -> InputVH(ItemFieldInputBinding.inflate(inflater, parent, false))
        }
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        val state = items[position]
        when (holder) {
            is InputVH -> holder.bind(state)
            is ChooserVH -> holder.bind(state)
        }
    }

    override fun getItemCount() = items.size

    inner class InputVH(private val b: ItemFieldInputBinding) : RecyclerView.ViewHolder(b.root) {
        fun bind(s: FieldUiState) {
            b.etUserName.hint = s.field.hint
            b.etUserName.setText(s.value)
            b.etUserName.afterTextChanged { onValueChanged(s.field.id, it) }
        }
    }

    inner class ChooserVH(private val b: ItemFieldChooserBinding) : RecyclerView.ViewHolder(b.root) {
        fun bind(s: FieldUiState) {
            b.value.text = s.value.ifEmpty { s.field.hint }

            b.root.setOnClickListener {
                val context = itemView.context
                val options = s.field.options ?: listOf("Option 1", "Option 2", "Option 3")
                androidx.appcompat.app.AlertDialog.Builder(context)
                    .setTitle(s.field.hint)
                    .setItems(options.toTypedArray()) { _, which ->
                        val selected = options[which]
                        b.value.text = selected
                        onValueChanged(s.field.id, selected)
                    }
                    .show()
            }
        }
    }
}
