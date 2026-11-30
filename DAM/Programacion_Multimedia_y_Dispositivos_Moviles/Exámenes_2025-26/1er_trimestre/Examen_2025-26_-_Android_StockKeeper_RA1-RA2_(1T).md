---
asignatura: Optativa
tema: 
convocatoria: 2025-26 · 1.er trimestre
tipo: examen
fecha: 2025-12-12
tags:
  - DAM/examen
  - DAM/optativa/android-room
---

# Examen 2025-26 · Android (vistas) · RA1 y RA2 · StockKeeper

> [!info] Origen
> [[DAM/Programacion_Multimedia_y_Dispositivos_Moviles/Indice|PMDM]] · Examen real del curso **2025-26** · **1.er trimestre** · RA1 y RA2
> **Módulo del año pasado:** PMDMO (el año pasado Android con vistas se daba ahí; este curso está en la Optativa)
> **Fecha:** 12/12/2025 (fecha de las fotos)
> **Archivos:** `Exámenes_2025-26/1er_trimestre/Examen_RA1_y_RA2_-_StockKeeper/`

> [!warning] Solución de un compañero, sin corregir
> El código es lo que entregó un compañero del curso pasado, **no** la corrección del profesor: puede tener fallos o estar incompleto. Se guarda tal cual, sin retocar.

## Enunciado

Está la **página 2 de 3** (los 18 requisitos) y el boceto de la pantalla. El boceto venía dos veces: se ha guardado la copia de más resolución, que estaba descolocada en la carpeta de PSPRO. App de vistas con `RecyclerView`, Room, diálogo de confirmación y `Snackbar` con deshacer.

![[examen-2025-26-android-stockkeeper-enunciado-1.jpeg]]

![[examen-2025-26-android-stockkeeper-enunciado-2.jpg]]

## Código entregado

### `app/src/main/java/com/example/stockkeeper/Adaptador.kt`

```kotlin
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
```

### `app/src/main/java/com/example/stockkeeper/BaseDatos.kt`

```kotlin
package com.example.stockkeeper

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters

@Database(entities = [Product::class], version = 1, exportSchema = false)
@TypeConverters(Converters::class)
abstract class AppDatabase : RoomDatabase() {

    abstract fun productDao(): ProductDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "stock_database"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}
```

### `app/src/main/java/com/example/stockkeeper/Convertidor.kt`

```kotlin
package com.example.stockkeeper

import androidx.room.TypeConverter

class Converters {
    @TypeConverter
    fun fromPrioridad(priority: Prioridad): String {
        return priority.name
    }

    @TypeConverter
    fun toPrioridad(name: String): Prioridad {
        return Prioridad.valueOf(name)
    }

    @TypeConverter
    fun fromEstado(estado: EstadoProducto): String {
        return estado.name
    }

    @TypeConverter
    fun toEstado(name: String): EstadoProducto {
        return EstadoProducto.valueOf(name)
    }
}
```

### `app/src/main/java/com/example/stockkeeper/MainActivity.kt`

```kotlin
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
```

### `app/src/main/java/com/example/stockkeeper/Producto.kt`

```kotlin
package com.example.stockkeeper

import androidx.room.Entity
import androidx.room.PrimaryKey

enum class Prioridad(val colorRes: Int, val label: String) {
    LOW(android.graphics.Color.GREEN, "Baja"),
    MEDIUM(android.graphics.Color.YELLOW, "Media"),
    HIGH(android.graphics.Color.RED, "Alta");

    fun next(): Prioridad {
        val values = Prioridad.entries.toTypedArray()
        return values[(ordinal + 1) % values.size]
    }
}

enum class EstadoProducto {
    IN_STOCK,
    DISCONTINUED
}

@Entity(tableName = "products")
data class Product(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val nombre: String,
    val prioridad: Prioridad,
    val estado: EstadoProducto = EstadoProducto.IN_STOCK,
    val fecha: Long = System.currentTimeMillis()
)
```

### `app/src/main/java/com/example/stockkeeper/ProductoDao.kt`

```kotlin
    package com.example.stockkeeper

    import androidx.lifecycle.LiveData
    import androidx.room.*

    @Dao
    interface ProductDao {
        @Query("SELECT * FROM products")
        fun getAll(): LiveData<List<Product>>

        @Insert(onConflict = OnConflictStrategy.REPLACE)
        suspend fun insert(product: Product)

        @Update
        suspend fun update(product: Product)

        @Delete
        suspend fun delete(product: Product)

        @Query("SELECT * FROM products WHERE estado = 'DISCONTINUED'")
        fun getDiscontinued(): LiveData<List<Product>>
    }
```

### `app/src/main/java/com/example/stockkeeper/Stock.kt`

```kotlin
package com.example.stockkeeper

import android.app.Application
import androidx.lifecycle.*
import kotlinx.coroutines.launch

class StockViewModel(application: Application) : AndroidViewModel(application) {

    private val dao = AppDatabase.getDatabase(application).productDao()

    private val _filterActive = MutableLiveData(false)

    val productList: LiveData<List<Product>> = _filterActive.switchMap { isActive ->
        if (isActive) dao.getDiscontinued() else dao.getAll()
    }

    val currentPriority = MutableLiveData(Prioridad.LOW)
    val clearInputEvent = MutableLiveData<Boolean>()
    private var currentName = ""

    fun onNameChanged(text: String) {
        currentName = text
    }

    fun togglePriority() {
        currentPriority.value = currentPriority.value?.next()
    }

    fun saveProduct() {
        if (currentName.isBlank()) return

        val newProduct = Product(
            nombre = currentName, prioridad = currentPriority.value ?: Prioridad.LOW
        )

        viewModelScope.launch {
            dao.insert(newProduct)
        }

        currentPriority.value = Prioridad.LOW
        clearInputEvent.value = true
    }

    fun requestDelete(product: Product, onConfirmRequired: (Product) -> Unit) {
        if (product.estado == EstadoProducto.IN_STOCK) {
            viewModelScope.launch {
                val updated = product.copy(
                    estado = EstadoProducto.DISCONTINUED, fecha = System.currentTimeMillis()
                )
                dao.update(updated)
            }
        } else {
            onConfirmRequired(product)
        }
    }

    private var lastDeleted: Product? = null

    fun confirmDelete(product: Product) {
        lastDeleted = product
        viewModelScope.launch {
            dao.delete(product)
        }
    }

    fun undoLastDelete() {
        lastDeleted?.let {
            viewModelScope.launch {
                dao.insert(it)
            }
        }
    }

    fun toggleFilter() {
        _filterActive.value = !(_filterActive.value ?: false)
    }

    fun isFilterActive() = _filterActive.value ?: false
}
```

### `app/src/main/res/layout/activity_main.xml`

```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    xmlns:tools="http://schemas.android.com/tools"
    android:id="@+id/main"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    tools:context=".MainActivity">

    <com.google.android.material.appbar.MaterialToolbar
        android:id="@+id/topAppBar"
        android:layout_width="match_parent"
        android:layout_height="?attr/actionBarSize"
        app:title="@string/app_name"
        app:menu="@menu/top_app_bar"
        app:navigationIcon="@drawable/ic_box"
        app:navigationIconTint="@color/black"
        android:elevation="4dp"
        app:layout_constraintTop_toTopOf="parent"
        app:layout_constraintStart_toStartOf="parent"
        app:layout_constraintEnd_toEndOf="parent" />

    <ScrollView
        android:layout_width="match_parent"
        android:layout_height="0dp"
        android:fillViewport="true"
        app:layout_constraintTop_toBottomOf="@id/topAppBar"
        app:layout_constraintBottom_toBottomOf="parent"
        app:layout_constraintStart_toStartOf="parent"
        app:layout_constraintEnd_toEndOf="parent">

        <LinearLayout
            android:layout_width="match_parent"
            android:layout_height="wrap_content"
            android:orientation="vertical">

            <LinearLayout
                android:layout_width="match_parent"
                android:layout_height="wrap_content"
                android:orientation="vertical"
                android:padding="16dp">

                <EditText
                    android:id="@+id/etName"
                    android:layout_width="match_parent"
                    android:layout_height="60dp"
                    android:drawableStart="@drawable/ic_pencil"
                    android:drawablePadding="16dp"
                    android:hint="@string/nombre_del_producto"
                    android:imeOptions= "actionDone"
                    android:maxLines="1"
                    android:paddingHorizontal="16dp"
                    android:textSize="16sp" />

                <LinearLayout
                    android:layout_width="match_parent"
                    android:layout_height="wrap_content"
                    android:layout_marginTop="16dp"
                    android:orientation="horizontal">

                    <LinearLayout
                        android:id="@+id/btnPriority"
                        android:layout_width="0dp"
                        android:layout_height="60dp"
                        android:layout_weight="1"
                        android:gravity="center_vertical"
                        android:paddingHorizontal="12dp">

                        <View
                            android:id="@+id/viewPriorityColor"
                            android:layout_width="24dp"
                            android:layout_height="24dp"
                            android:layout_marginEnd="12dp"/>

                        <LinearLayout
                            android:layout_width="wrap_content"
                            android:layout_height="wrap_content"
                            android:orientation="vertical">

                            <TextView
                                android:layout_width="wrap_content"
                                android:layout_height="wrap_content"
                                android:text="@string/prioridad"
                                android:textSize="15sp"
                                android:textStyle="bold" />

                            <TextView
                                android:id="@+id/tvPriorityLabel"
                                android:layout_width="wrap_content"
                                android:layout_height="wrap_content"
                                android:text="Media"
                                android:textSize="14sp"
                                android:textStyle="bold" />
                        </LinearLayout>
                    </LinearLayout>

                    <Space
                        android:layout_width="16dp"
                        android:layout_height="wrap_content" />

                    <com.google.android.material.button.MaterialButton
                        android:id="@+id/btnSave"
                        android:layout_width="0dp"
                        android:layout_height="60dp"
                        android:layout_weight="1"
                        android:text="@string/guardar"
                        android:textAllCaps="false"
                        android:textSize="14sp"
                        app:cornerRadius="0dp"
                        app:icon="@drawable/ic_save"
                        app:iconPadding="8dp" />
                </LinearLayout>
            </LinearLayout>

            <LinearLayout
                android:layout_width="match_parent"
                android:layout_height="wrap_content"
                android:gravity="center_vertical"
                android:paddingHorizontal="16dp"
                android:paddingBottom="8dp">

                <TextView
                    android:layout_width="0dp"
                    android:layout_height="wrap_content"
                    android:layout_weight="1"
                    android:text="@string/inventario_reciente"
                    android:textStyle="bold" />

                <TextView
                    android:id="@+id/tvCount"
                    android:layout_width="wrap_content"
                    android:layout_height="wrap_content"
                    android:paddingHorizontal="12dp"
                    android:paddingVertical="4dp"
                    android:text="@string/items"
                    android:textSize="12sp" />
            </LinearLayout>

            <FrameLayout
                android:layout_width="match_parent"
                android:layout_height="match_parent"
                android:minHeight="400dp">

                <androidx.recyclerview.widget.RecyclerView
                    android:id="@+id/recyclerView"
                    android:layout_width="match_parent"
                    android:layout_height="match_parent"
                    android:paddingBottom="16dp"
                    tools:listitem="@layout/item_product" />

                <LinearLayout
                    android:id="@+id/layoutEmpty"
                    android:layout_width="match_parent"
                    android:layout_height="match_parent"
                    android:gravity="center"
                    android:orientation="vertical"
                    android:visibility="gone"
                    tools:visibility="gone">

                    <ImageView
                        android:layout_width="80dp"
                        android:layout_height="80dp"
                        android:src="@drawable/ic_almacen" />

                    <TextView
                        android:layout_width="wrap_content"
                        android:layout_height="wrap_content"
                        android:layout_marginTop="16dp"
                        android:text="@string/tu_almac_n_est_vac_o"
                        android:textSize="18sp"
                        android:textStyle="bold" />

                    <TextView
                        android:layout_width="wrap_content"
                        android:layout_height="wrap_content"
                        android:layout_marginTop="4dp"
                        android:text="@string/no_hay_productos_registrados" />
                </LinearLayout>
            </FrameLayout>

        </LinearLayout>
    </ScrollView>
</androidx.constraintlayout.widget.ConstraintLayout>
```

### `app/src/main/res/layout/item_product.xml`

```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout xmlns:android="http://schemas.android.com/apk/res/android"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:gravity="center_vertical"
    android:orientation="horizontal"
    android:paddingHorizontal="16dp"
    android:paddingVertical="12dp"
    android:id="@+id/item">

    <View
        android:id="@+id/itemColor"
        android:layout_width="24dp"
        android:layout_height="24dp" />

    <LinearLayout
        android:layout_width="0dp"
        android:layout_height="wrap_content"
        android:layout_marginHorizontal="16dp"
        android:layout_weight="1"
        android:orientation="vertical">

        <TextView
            android:id="@+id/itemName"
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:text="@string/nombre"
            android:textSize="20sp"
            android:textStyle="bold" />

        <TextView
            android:id="@+id/itemStatusPriority"
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:layout_marginTop="2dp"
            android:text="@string/prioridad_y_fecha"
            android:textSize="13sp" />
    </LinearLayout>

    <ImageButton
        android:id="@+id/btnDelete"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:padding="8dp"
        android:src="@drawable/ic_delete" />

</LinearLayout>
```

### `app/src/main/res/menu/top_app_bar.xml`

```xml
<?xml version="1.0" encoding="utf-8"?>
<menu xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto">

    <item
        android:id="@+id/action_filter"
        android:icon="@drawable/ic_filter"
        android:title="@string/filtro"
        app:showAsAction="always"/>

</menu>
```

### `app/src/main/res/values/strings.xml`

```xml
<resources>
    <string name="app_name">StockKeeper</string>
    <string name="stockkeeper">StockKeeper</string>
    <string name="nombre_del_producto">Nombre del producto</string>
    <string name="prioridad">PRIORIDAD</string>
    <string name="guardar">Guardar</string>
    <string name="media">Media</string>
    <string name="inventario_reciente">INVENTARIO RECIENTE</string>
    <string name="nombre">Nombre</string>
    <string name="fecha">Fecha</string>
    <string name="prioridad_y_fecha">Prioridad y fecha</string>
    <string name="items">items</string>
    <string name="no_hay_productos_registrados">No hay productos registrados.</string>
    <string name="tu_almac_n_est_vac_o">Tu almacén está vacío</string>
    <string name="filtro">Filtro</string>
</resources>
```

### `app/src/main/AndroidManifest.xml`

```xml
<?xml version="1.0" encoding="utf-8"?>
<manifest xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:tools="http://schemas.android.com/tools">

    <application
        android:allowBackup="true"
        android:dataExtractionRules="@xml/data_extraction_rules"
        android:fullBackupContent="@xml/backup_rules"
        android:icon="@mipmap/ic_launcher"
        android:label="@string/app_name"
        android:roundIcon="@mipmap/ic_launcher_round"
        android:supportsRtl="true"
        android:theme="@style/Theme.StockKeeper">
        <activity
            android:name=".MainActivity"
            android:exported="true">
            <intent-filter>
                <action android:name="android.intent.action.MAIN" />

                <category android:name="android.intent.category.LAUNCHER" />
            </intent-filter>
        </activity>
    </application>

</manifest>
```

## Relaciones

- Resuelto y explicado desde cero: [[Examen 2025-26 - StockKeeper resuelto paso a paso]]
- [[07 - Mensajes emergentes]] · [[08 - Gestión de la entrada de texto]]
- [[Práctica 2 - Login con Snackbar y diálogo]]
- Otros exámenes de 2025-26: [[Examen_2025-26_-_Kotlin_RA1_(1T)]] · [[Examen_2025-26_-_Compose_CallApp_RA3_(2T)]] · [[Examen_2025-26_-_Compose_API_REST_RA3-RA4_(2T)]]
