package udg.cuvalles.futuroyo

import android.os.Bundle
import android.view.View
import android.widget.CheckBox
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.google.android.material.button.MaterialButton

class OnboardingSeedFragment : Fragment(R.layout.fragment_onboarding_seed) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val prefsManager = PreferencesManager(requireContext())
        val checkBoxes = listOf(
            view.findViewById<CheckBox>(R.id.cb_seed_walk),
            view.findViewById<CheckBox>(R.id.cb_seed_sleep),
            view.findViewById<CheckBox>(R.id.cb_seed_reading),
            view.findViewById<CheckBox>(R.id.cb_seed_planning),
            view.findViewById<CheckBox>(R.id.cb_seed_gratitude)
        )
        val btnEnter = view.findViewById<MaterialButton>(R.id.btn_enter_futuro_yo)

        btnEnter.setOnClickListener {
            val selectedCount = checkBoxes.count { it.isChecked }
            if (selectedCount == 0) {
                Toast.makeText(
                    requireContext(),
                    "Selecciona al menos 1 micro-habito inicial",
                    Toast.LENGTH_SHORT
                ).show()
                return@setOnClickListener
            }

            prefsManager.setOnboardingCompleted(true)
            Toast.makeText(
                requireContext(),
                "Bienvenido a Futuro Yo · $selectedCount semillas activas",
                Toast.LENGTH_SHORT
            ).show()
            (activity as? MainActivity)?.enterMainApp()
        }
    }
}