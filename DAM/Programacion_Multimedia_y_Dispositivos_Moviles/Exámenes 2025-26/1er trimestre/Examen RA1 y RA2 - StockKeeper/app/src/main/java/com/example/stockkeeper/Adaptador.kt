package com.example.stockkeeper

import android.graphics.Color
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.stockkeeper.databinding.ItemProductBinding
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class ProductAdapter(val onDeleteClick: (Product) -> Unit) :
    ListAdapter<Product, ProductAdapter.ProductViewHolder>(DiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProductViewHolder {
        val binding = ItemProductBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ProductViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ProductViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class ProductViewHolder(val binding: ItemProductBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(product: Product) {
            binding.itemName.text = product.nombre
            binding.itemColor.setBackgroundColor(product.prioridad.colorRes)

            val formatter = SimpleDateFormat("dd/MM/yyyy HH:mm:ss", Locale.getDefault())
            val date = formatter.format(Date(product.fecha))

            if (product.estado == EstadoProducto.IN_STOCK) {
                binding.itemStatusPriority.setTextColor(product.prioridad.colorRes)
                binding.itemStatusPriority.text = "${product.prioridad.label} Prioridad - $date"
            } else {
                binding.itemStatusPriority.text = "Descatalogado - $date"
                binding.item.setBackgroundColor(Color.GRAY)
                binding.itemStatusPriority.setTextColor(Color.WHITE)
            }

            binding.btnDelete.setOnClickListener { onDeleteClick(product) }
        }
    }

    class DiffCallback : DiffUtil.ItemCallback<Product>() {
        override fun areItemsTheSame(oldItem: Product, newItem: Product) = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: Product, newItem: Product) = oldItem == newItem
    }
}