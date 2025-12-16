package com.example.homeworkstbc.presentation.screen.addRecipe.adapter



import android.text.Editable
import android.text.TextWatcher
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.homeworkstbc.databinding.ItemIngredientEditBinding

class AddRecipeIngredientsAdapter(
    private val onIngredientChanged: (position: Int, text: String) -> Unit,
    private val onRemoveClicked: (position: Int) -> Unit
) : ListAdapter<String, AddRecipeIngredientsAdapter.IngredientViewHolder>(DiffCallback) {

    inner class IngredientViewHolder(private val binding: ItemIngredientEditBinding) :
        RecyclerView.ViewHolder(binding.root) {
        private val textWatcher = object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) {
                if (bindingAdapterPosition != RecyclerView.NO_POSITION) {
                    onIngredientChanged(bindingAdapterPosition, s.toString())
                }
            }
        }

        init {
            binding.btnRemoveIngredient.setOnClickListener {
                if (bindingAdapterPosition != RecyclerView.NO_POSITION) {
                    onRemoveClicked(bindingAdapterPosition)
                }
            }
        }

        fun bind() {
            val ingredientText = getItem(bindingAdapterPosition)
            // 2. დროებით ვთიშავთ ლისენერს, რათა setText-ის გამოძახებამ არ გამოიწვიოს უსასრულო ციკლი
            binding.etIngredient.removeTextChangedListener(textWatcher)

            // 3. ვამოწმებთ, განსხვავდება თუ არა ამჟამინდელი ტექსტი ახალი ტექსტისგან
            if (binding.etIngredient.text.toString() != ingredientText) {
                binding.etIngredient.setText(ingredientText)
                // 4. კურსორი გადაგვყავს ტექსტის ბოლოში, რათა თავიდან ავიცილოთ უკან გადახტომა
                binding.etIngredient.setSelection(ingredientText.length)
            }

            // 5. ვაბრუნებთ ლისენერს, რათა ისევ მოუსმინოს მომხმარებლის მიერ ტექსტის შეყვანას
            binding.etIngredient.addTextChangedListener(textWatcher)
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): IngredientViewHolder {
        return IngredientViewHolder(
            ItemIngredientEditBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        )
    }

    override fun onBindViewHolder(holder: IngredientViewHolder, position: Int) {
        holder.bind()
    }

    companion object DiffCallback : DiffUtil.ItemCallback<String>() {
        override fun areItemsTheSame(oldItem: String, newItem: String): Boolean {
            return oldItem == newItem
        }

        override fun areContentsTheSame(oldItem: String, newItem: String): Boolean {
            return oldItem == newItem
        }
    }
}