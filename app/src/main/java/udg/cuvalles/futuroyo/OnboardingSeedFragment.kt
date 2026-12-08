package udg.cuvalles.futuroyo

import android.os.Bundle
import android.view.View
import android.widget.CheckBox
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import com.google.android.material.button.MaterialButton
import kotlinx.coroutines.launch

class OnboardingSeedFragment : Fragment(R.layout.fragment_onboarding_seed) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val prefsManager = PreferencesManager(requireContext())
        val seedEntries = listOf(
            view.findViewById<CheckBox>(R.id.cb_seed_walk) to "Vitalidad",
            view.findViewById<CheckBox>(R.id.cb_seed_sleep) to "Vitalidad",
            view.findViewById<CheckBox>(R.id.cb_seed_reading) to "Enfoque",
            view.findViewById<CheckBox>(R.id.cb_seed_planning) to "Enfoque",
            view.findViewById<CheckBox>(R.id.cb_seed_gratitude) to "Mentalidad"
        )
        val btnEnter = view.findViewById<MaterialButton>(R.id.btn_enter_futuro_yo)

        btnEnter.setOnClickListener {
            val selectedHabits = seedEntries
                .filter { (checkBox, _) -> checkBox.isChecked }
                .map { (checkBox, pillar) ->
                    HabitEntity(
                        title = checkBox.text.toString().trim(),
                        pillar = pillar,
                        isCompleted = false
                    )
                }

            if (selectedHabits.isEmpty()) {
                Toast.makeText(
                    requireContext(),
                    "Selecciona al menos 1 micro-habito inicial",
                    Toast.LENGTH_SHORT
                ).show()
                return@setOnClickListener
            }

            val habitDao = FuturoYoDatabase.getDatabase(requireContext()).habitDao()
            viewLifecycleOwner.lifecycleScope.launch {
                habitDao.insertAll(selectedHabits)
                prefsManager.setOnboardingCompleted(true)

                requireActivity().findViewById<View?>(R.id.bottom_navigation)?.visibility = View.VISIBLE

                Toast.makeText(
                    requireContext(),
                    "Bienvenido a Futuro Yo · ${selectedHabits.size} semillas activas",
                    Toast.LENGTH_SHORT
                ).show()
                (activity as? MainActivity)?.enterMainApp()
            }
        }
    }
}