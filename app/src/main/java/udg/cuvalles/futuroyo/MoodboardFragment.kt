package udg.cuvalles.futuroyo

import android.os.Bundle
import android.view.View
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.button.MaterialButton
import com.google.android.material.dialog.MaterialAlertDialogBuilder

class MoodboardFragment : Fragment(R.layout.fragment_moodboard) {

    private var nextId = 5

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val rvMoodboard = view.findViewById<RecyclerView>(R.id.rv_moodboard)
        val btnAddItem = view.findViewById<MaterialButton>(R.id.btn_add_moodboard_item)

        val initialItems = mutableListOf(
            MoodboardItem(1, "Enfoque", "Liderazgo Global", "Dirigir proyectos con claridad y propósito."),
            MoodboardItem(2, "Vitalidad", "Balance Vida", "Sostener energía física y descanso real."),
            MoodboardItem(3, "Pasiones", "Espacio Creativo", "Crear obras y proyectos propios cada semana."),
            MoodboardItem(4, "Vínculos", "Red de Mentores", "Rodearme de personas que inspiran crecimiento.")
        )

        val adapter = MoodboardAdapter(initialItems)
        rvMoodboard.layoutManager = GridLayoutManager(requireContext(), 2)
        rvMoodboard.adapter = adapter

        btnAddItem.setOnClickListener {
            val container = LinearLayout(requireContext()).apply {
                orientation = LinearLayout.VERTICAL
                setPadding(48, 24, 48, 8)
            }

            val etTitle = EditText(requireContext()).apply {
                hint = "Título de tu aspiración"
            }

            val etDescription = EditText(requireContext()).apply {
                hint = "Descripción breve"
            }

            container.addView(etTitle)
            container.addView(etDescription)

            MaterialAlertDialogBuilder(requireContext())
                .setTitle("Nuevo elemento del Moodboard")
                .setView(container)
                .setPositiveButton("Guardar") { _, _ ->
                    val titleText = etTitle.text.toString().trim()
                    val descText = etDescription.text.toString().trim()
                    if (titleText.isNotEmpty()) {
                        val finalDesc = if (descText.isEmpty()) {
                            "Meta alineada con mi Yo Futuro."
                        } else {
                            descText
                        }
                        adapter.addItem(
                            MoodboardItem(
                                id = nextId++,
                                pillar = "Mentalidad",
                                title = titleText,
                                description = finalDesc
                            )
                        )
                        Toast.makeText(
                            requireContext(),
                            "Elemento agregado al Moodboard",
                            Toast.LENGTH_SHORT
                        ).show()
                    } else {
                        Toast.makeText(
                            requireContext(),
                            "Escribe un título para guardar",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                }
                .setNegativeButton("Cancelar", null)
                .show()
        }
    }
}