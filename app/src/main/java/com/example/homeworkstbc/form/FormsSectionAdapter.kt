package com.example.homeworkstbc.form

import android.annotation.SuppressLint
import android.content.Context
import android.text.InputType
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.homeworkstbc.databinding.ItemFormFieldVisualBinding
import com.example.homeworkstbc.databinding.ItemFormSectionBinding
import com.google.android.material.textfield.TextInputEditText

class FormsSectionAdapter : ListAdapter<List<FormField>, FormsSectionAdapter.SectionViewHolder>(
    object : DiffUtil.ItemCallback<List<FormField>>() {
        override fun areItemsTheSame(oldItem: List<FormField>, newItem: List<FormField>): Boolean {
            return oldItem.firstOrNull()?.fieldId == newItem.firstOrNull()?.fieldId
        }
        @SuppressLint("DiffUtilEquals")
        override fun areContentsTheSame(oldItem: List<FormField>, newItem: List<FormField>): Boolean {
            return oldItem == newItem
        }
    }
) {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): SectionViewHolder {
        return SectionViewHolder(
            ItemFormSectionBinding.inflate(
                LayoutInflater.from(parent.context),
                parent,
                false
            )
        )
    }

    override fun onBindViewHolder(
        holder: SectionViewHolder,
        position: Int
    ) {
        holder.bind()
    }

    inner class SectionViewHolder(
        private val binding: ItemFormSectionBinding
    ) : RecyclerView.ViewHolder(binding.root) {
        private val context: Context = binding.root.context
        fun bind() = with(binding) {
            val section:List<FormField> = currentList[bindingAdapterPosition]

            sectionContainer.removeAllViews()
            val inflater = LayoutInflater.from(context)

            section.forEach { field ->
                val fieldBinding = ItemFormFieldVisualBinding.inflate(
                    inflater,
                    sectionContainer,
                    false
                )

                val textInputLayout = fieldBinding.textInputLayout
                val editText = fieldBinding.editText

                textInputLayout.hint = field.hint
                textInputLayout.isEnabled = field.isActive

                if (field.fieldType == "input") {
                    setupInputField(editText, field)
                } else if (field.fieldType == "chooser") {
                    setupChooserField(editText, field)
                }

                sectionContainer.addView(fieldBinding.root)
            }
        }

        private fun setupInputField(editText: TextInputEditText, field: FormField) {
            when (field.keyboard) {
                "text" -> editText.inputType = InputType.TYPE_CLASS_TEXT
                "number" -> editText.inputType = InputType.TYPE_CLASS_NUMBER
                "email" -> editText.inputType = InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_EMAIL_ADDRESS
                "password" -> editText.inputType = InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_PASSWORD
                else -> editText.inputType = InputType.TYPE_CLASS_TEXT
            }
        }

        private fun setupChooserField(editText: TextInputEditText, field: FormField) {
            editText.isFocusable = false
            editText.isClickable = false
        }
    }
}