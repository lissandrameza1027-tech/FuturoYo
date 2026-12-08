package udg.cuvalles.futuroyo

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.button.MaterialButton
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import kotlinx.coroutines.launch

class HomeFragment : Fragment(R.layout.fragment_home) {

    private lateinit var rvHabits: RecyclerView

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        rvHabits = view.findViewById(R.id.rv_habits)
        rvHabits.layoutManager = LinearLayoutManager(requireContext())

        val btnEditProfilePillars = view.findViewById<MaterialButton?>(R.id.btn_edit_profile_pillars)
        btnEditProfilePillars?.setOnClickListener {
            (activity as? MainActivity)?.startOnboardingFlow()
        }

        val btnDecisionFilter = view.findViewById<MaterialButton?>(R.id.btn_decision_filter)
        btnDecisionFilter?.setOnClickListener {
            showDecisionFilterDialog()
        }

        loadHabitsFromRoom()
    }

    override fun onResume() {
        super.onResume()
        (activity as? MainActivity)?.setBottomNavVisible(true)
        if (::rvHabits.isInitialized) {
            loadHabitsFromRoom()
        }
    }

    private fun showDecisionFilterDialog() {
        MaterialAlertDialogBuilder(requireContext())
            .setTitle("Filtro de Decisiones")
            .setMessage("¿Esta decisión te acerca o te aleja de tu Yo Futuro?")
            .setPositiveButton("Me acerca") { _, _ ->
                Toast.makeText(
                    requireContext(),
                    "Decisión alineada con tu Yo Futuro",
                    Toast.LENGTH_SHORT
                ).show()
            }
            .setNegativeButton("Me aleja") { _, _ ->
                Toast.makeText(
                    requireContext(),
                    "Pausa y reconsidera antes de actuar",
                    Toast.LENGTH_SHORT
                ).show()
            }
            .setNeutralButton("Cancelar", null)
            .show()
    }

    private fun loadHabitsFromRoom() {
        val habitDao = FuturoYoDatabase.getDatabase(requireContext()).habitDao()
        viewLifecycleOwner.lifecycleScope.launch {
            var habits = habitDao.getAllHabits()
            if (habits.isEmpty()) {
                habitDao.insertAll(
                    listOf(
                        HabitEntity(title = "Caminata diaria de 15 min", pillar = "Vitalidad", isCompleted = false),
                        HabitEntity(title = "Lectura de 10 min sin distracciones", pillar = "Enfoque", isCompleted = false),
                        HabitEntity(title = "Diario de gratitud", pillar = "Mentalidad", isCompleted = false)
                    )
                )
                habits = habitDao.getAllHabits()
            }

            val sortedHabits = habits.sortedBy { it.isCompleted }

            val items: MutableList<HabitItem> = sortedHabits.map { entity ->
                HabitItem(
                    id = entity.id,
                    title = entity.title,
                    pillar = entity.pillar,
                    isCompleted = entity.isCompleted
                )
            }.toMutableList()

            rvHabits.adapter = HabitAdapter(
                items = items,
                onToggleClick = { clickedItem ->
                    val target = habits.find { it.id == clickedItem.id }
                    if (target != null) {
                        toggleHabitCompletion(target)
                    }
                },
                onDeleteClick = { clickedItem ->
                    val target = habits.find { it.id == clickedItem.id }
                    if (target != null) {
                        confirmDeleteHabit(target)
                    }
                }
            )
        }
    }

    fun toggleHabitCompletion(habit: HabitEntity) {
        val habitDao = FuturoYoDatabase.getDatabase(requireContext()).habitDao()
        val updated = habit.copy(isCompleted = !habit.isCompleted)
        viewLifecycleOwner.lifecycleScope.launch {
            habitDao.updateHabit(updated)
            val statusText = if (updated.isCompleted) "completado" else "pendiente"
            Toast.makeText(
                requireContext(),
                "${updated.title}: $statusText",
                Toast.LENGTH_SHORT
            ).show()
            loadHabitsFromRoom()
        }
    }

    private fun confirmDeleteHabit(habit: HabitEntity) {
        MaterialAlertDialogBuilder(requireContext())
            .setTitle("Eliminar hábito")
            .setMessage("¿Deseas eliminar \"${habit.title}\" de tu lista?")
            .setPositiveButton("Eliminar") { _, _ ->
                val habitDao = FuturoYoDatabase.getDatabase(requireContext()).habitDao()
                viewLifecycleOwner.lifecycleScope.launch {
                    habitDao.deleteHabit(habit)
                    Toast.makeText(
                        requireContext(),
                        "Hábito eliminado",
                        Toast.LENGTH_SHORT
                    ).show()
                    loadHabitsFromRoom()
                }
            }
            .setNegativeButton("Cancelar", null)
            .show()
    }
}