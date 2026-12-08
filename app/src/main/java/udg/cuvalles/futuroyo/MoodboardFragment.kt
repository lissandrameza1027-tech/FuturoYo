package udg.cuvalles.futuroyo

import android.os.Bundle
import android.view.View
import android.widget.ArrayAdapter
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.Spinner
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.button.MaterialButton
import com.google.android.material.dialog.MaterialAlertDialogBuilder

class MoodboardFragment : Fragment(R.layout.fragment_moodboard) {

    private var nextId = 6

    private val moodboardItems = mutableListOf(
        MoodboardItem(1, "Enfoque", "Liderazgo Global", "Dirigir proyectos con claridad y propósito."),
        MoodboardItem(2, "Vitalidad", "Balance Vida", "Sostener energía física y descanso real."),
        MoodboardItem(3, "Pasiones", "Espacio Creativo", "Crear obras y proyectos propios cada semana."),
        MoodboardItem(4, "Vínculos", "Red de Mentores", "Rodearme de personas que inspiran crecimiento."),
        MoodboardItem(5, "Mentalidad", "Paz Interior", "Meditación todos los días.")
    )

    private lateinit var adapter: MoodboardAdapter

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val rvMoodboard = view.findViewById<RecyclerView>(R.id.rv_moodboard)
        val btnAdd = view.findViewById<MaterialButton>(R.id.btn_add_moodboard_item)

        rvMoodboard.layoutManager = GridLayoutManager(requireContext(), 2)
        adapter = MoodboardAdapter(moodboardItems) { itemToDelete ->
            confirmDeleteItem(itemToDelete)
        }
        rvMoodboard.adapter = adapter

        btnAdd.setOnClickListener {
            showAddElementDialog()
        }
    }

    fun removeMoodboardItem(itemId: Int) {
        val index = moodboardItems.indexOfFirst { it.id == itemId }
        if (index != -1) {
            val removed = moodboardItems.removeAt(index)
            adapter.notifyItemRemoved(index)
            Toast.makeText(
                requireContext(),
                "Eliminado: ${removed.title}",
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    fun confirmDeleteItem(item: MoodboardItem) {
        MaterialAlertDialogBuilder(requireContext())
            .setTitle("Eliminar elemento")
            .setMessage("¿Deseas eliminar \"${item.title}\" de tu Moodboard?")
            .setPositiveButton("Eliminar") { _, _ ->
                removeMoodboardItem(item.id)
            }
            .setNegativeButton("Cancelar", null)
            .show()
    }

    private fun showAddElementDialog() {
        val pillars = arrayOf("Vitalidad", "Enfoque", "Mentalidad", "Pasiones", "Vínculos", "Entorno")

        val container = LinearLayout(requireContext()).apply {
            orientation = LinearLayout.VERTICAL
            val padding = (20 * resources.displayMetrics.density).toInt()
            setPadding(padding, padding / 2, padding, 0)
        }

        val spinnerPillar = Spinner(requireContext()).apply {
            adapter = ArrayAdapter(
                requireContext(),
                android.R.layout.simple_spinner_dropdown_item,
                pillars
            )
        }

        val etTitle = EditText(requireContext()).apply {
            hint = "Título de la aspiración"
        }

        val etDescription = EditText(requireContext()).apply {
            hint = "Descripción breve"
        }

        container.addView(spinnerPillar)
        container.addView(etTitle)
        container.addView(etDescription)

        MaterialAlertDialogBuilder(requireContext())
            .setTitle("Nuevo elemento del Moodboard")
            .setView(container)
            .setPositiveButton("Agregar") { _, _ ->
                val selectedPillar = spinnerPillar.selectedItem.toString()
                val title = etTitle.text.toString().trim()
                val description = etDescription.text.toString().trim()

                if (title.isEmpty() || description.isEmpty()) {
                    Toast.makeText(
                        requireContext(),
                        "Completa título y descripción",
                        Toast.LENGTH_SHORT
                    ).show()
                    return@setPositiveButton
                }

                val newItem = MoodboardItem(
                    id = nextId++,
                    pillar = selectedPillar,
                    title = title,
                    description = description
                )
                moodboardItems.add(newItem)
                adapter.notifyItemInserted(moodboardItems.size - 1)
                Toast.makeText(
                    requireContext(),
                    "Elemento agregado en $selectedPillar",
                    Toast.LENGTH_SHORT
                ).show()
            }
            .setNegativeButton("Cancelar", null)
            .show()
    }
}