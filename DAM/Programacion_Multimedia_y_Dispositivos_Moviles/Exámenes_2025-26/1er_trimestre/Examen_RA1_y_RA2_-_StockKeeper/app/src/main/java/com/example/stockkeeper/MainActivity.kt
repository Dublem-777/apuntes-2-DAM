package com.example.stockkeeper

import android.os.Bundle
import android.view.View
import androidx.activity.viewModels
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.widget.doOnTextChanged
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.stockkeeper.databinding.ActivityMainBinding
import com.google.android.material.snackbar.Snackbar

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val viewModel: StockViewModel by viewModels()
    private lateinit var adapter: ProductAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupRecyclerView()
        setupInputs()
        setupObservers()
    }

    private fun setupRecyclerView() {
        adapter = ProductAdapter { product ->
            viewModel.requestDelete(product) { productToDelete ->
                showDeleteConfirmationDialog(productToDelete)
            }
        }
        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.recyclerView.adapter = adapter
    }

    private fun setupInputs() {
        binding.topAppBar.setOnMenuItemClickListener { menuItem ->
            when (menuItem.itemId) {
                R.id.action_filter -> {
                    viewModel.toggleFilter()
                    true
                }

                else -> false
            }
        }

        binding.etName.doOnTextChanged { text, _, _, _ -> viewModel.onNameChanged(text.toString()) }
        binding.btnPriority.setOnClickListener { viewModel.togglePriority() }
        binding.btnSave.setOnClickListener { saveAndClear() }
    }

    private fun saveAndClear() {
        viewModel.saveProduct()
        binding.etName.clearFocus()
    }

    private fun setupObservers() {
        viewModel.productList.observe(this) { products ->
            adapter.submitList(products)
            binding.tvCount.text = "${products.size} items"

            if (products.isEmpty()) {
                binding.layoutEmpty.visibility = View.VISIBLE
                binding.recyclerView.visibility = View.GONE
            } else {
                binding.layoutEmpty.visibility = View.GONE
                binding.recyclerView.visibility = View.VISIBLE
            }
        }

        viewModel.currentPriority.observe(this) { priority ->
            binding.viewPriorityColor.setBackgroundColor(priority.colorRes)
            binding.tvPriorityLabel.text = priority.label
        }

        viewModel.clearInputEvent.observe(this) { shouldClear ->
            if (shouldClear) binding.etName.text.clear()
        }
    }

    private fun showDeleteConfirmationDialog(product: Product) {
        AlertDialog.Builder(this).setTitle("Eliminar producto")
            .setMessage("¿Eliminar definitivamente ${product.nombre}?")
            .setPositiveButton("Eliminar") { _, _ ->
                viewModel.confirmDelete(product)
                showUndoSnackbar()
            }.setNegativeButton("Cancelar", null).show()
    }

    private fun showUndoSnackbar() {
        Snackbar.make(binding.root, "Producto eliminado", Snackbar.LENGTH_LONG)
            .setAction("DESHACER") { viewModel.undoLastDelete() }.show()
    }
}