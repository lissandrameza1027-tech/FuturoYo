package udg.cuvalles.futuroyo

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch

class ChallengesFragment : Fragment(R.layout.fragment_challenges) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
    }

    fun saveChallengeAsHabit(title: String, pillar: String) {
        val habitDao = FuturoYoDatabase.getDatabase(requireContext()).habitDao()
        viewLifecycleOwner.lifecycleScope.launch {
            habitDao.insertHabit(
                HabitEntity(
                    title = title,
                    pillar = pillar,
                    isCompleted = false
                )
            )
            Toast.makeText(
                requireContext(),
                "Reto sumado a tus habitos: $title",
                Toast.LENGTH_SHORT
            ).show()
        }
    }
}