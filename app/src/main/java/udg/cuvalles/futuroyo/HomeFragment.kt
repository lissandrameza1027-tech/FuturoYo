package udg.cuvalles.futuroyo

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch

class HomeFragment : Fragment(R.layout.fragment_home) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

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

            Toast.makeText(
                requireContext(),
                "Habitos cargados en Room: ${habits.size}",
                Toast.LENGTH_SHORT
            ).show()
        }
    }
}