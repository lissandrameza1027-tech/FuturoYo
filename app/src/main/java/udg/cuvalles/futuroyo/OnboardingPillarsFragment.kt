package udg.cuvalles.futuroyo

import android.os.Bundle
import android.view.View
import android.widget.SeekBar
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.google.android.material.button.MaterialButton

class OnboardingPillarsFragment : Fragment(R.layout.fragment_onboarding_pillars) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val prefsManager = PreferencesManager(requireContext())

        val sbVitalityCurrent = view.findViewById<SeekBar>(R.id.sb_vitality_current)
        val sbVitalityFuture = view.findViewById<SeekBar>(R.id.sb_vitality_future)
        val sbFocusCurrent = view.findViewById<SeekBar>(R.id.sb_focus_current)
        val sbFocusFuture = view.findViewById<SeekBar>(R.id.sb_focus_future)
        val sbMindsetCurrent = view.findViewById<SeekBar>(R.id.sb_mindset_current)
        val sbMindsetFuture = view.findViewById<SeekBar>(R.id.sb_mindset_future)
        val sbPassionsCurrent = view.findViewById<SeekBar>(R.id.sb_passions_current)
        val sbPassionsFuture = view.findViewById<SeekBar>(R.id.sb_passions_future)
        val sbBondsCurrent = view.findViewById<SeekBar>(R.id.sb_bonds_current)
        val sbBondsFuture = view.findViewById<SeekBar>(R.id.sb_bonds_future)
        val sbEnvironmentCurrent = view.findViewById<SeekBar>(R.id.sb_environment_current)
        val sbEnvironmentFuture = view.findViewById<SeekBar>(R.id.sb_environment_future)
        val btnContinue = view.findViewById<MaterialButton>(R.id.btn_continue_pillars)

        sbVitalityCurrent.progress = prefsManager.getPillarValue(PreferencesManager.KEY_VITALITY_CUR, 5)
        sbVitalityFuture.progress = prefsManager.getPillarValue(PreferencesManager.KEY_VITALITY_FUT, 8)
        sbFocusCurrent.progress = prefsManager.getPillarValue(PreferencesManager.KEY_FOCUS_CUR, 5)
        sbFocusFuture.progress = prefsManager.getPillarValue(PreferencesManager.KEY_FOCUS_FUT, 8)
        sbMindsetCurrent.progress = prefsManager.getPillarValue(PreferencesManager.KEY_MINDSET_CUR, 6)
        sbMindsetFuture.progress = prefsManager.getPillarValue(PreferencesManager.KEY_MINDSET_FUT, 9)
        sbPassionsCurrent.progress = prefsManager.getPillarValue(PreferencesManager.KEY_PASSIONS_CUR, 5)
        sbPassionsFuture.progress = prefsManager.getPillarValue(PreferencesManager.KEY_PASSIONS_FUT, 8)
        sbBondsCurrent.progress = prefsManager.getPillarValue(PreferencesManager.KEY_BONDS_CUR, 6)
        sbBondsFuture.progress = prefsManager.getPillarValue(PreferencesManager.KEY_BONDS_FUT, 8)
        sbEnvironmentCurrent.progress = prefsManager.getPillarValue(PreferencesManager.KEY_ENV_CUR, 5)
        sbEnvironmentFuture.progress = prefsManager.getPillarValue(PreferencesManager.KEY_ENV_FUT, 8)

        btnContinue.setOnClickListener {
            prefsManager.savePillarsCalibration(
                sbVitalityCurrent.progress, sbVitalityFuture.progress,
                sbFocusCurrent.progress, sbFocusFuture.progress,
                sbMindsetCurrent.progress, sbMindsetFuture.progress,
                sbPassionsCurrent.progress, sbPassionsFuture.progress,
                sbBondsCurrent.progress, sbBondsFuture.progress,
                sbEnvironmentCurrent.progress, sbEnvironmentFuture.progress
            )

            val avgCurrent = (
                    sbVitalityCurrent.progress +
                            sbFocusCurrent.progress +
                            sbMindsetCurrent.progress +
                            sbPassionsCurrent.progress +
                            sbBondsCurrent.progress +
                            sbEnvironmentCurrent.progress
                    ) / 6

            val avgFuture = (
                    sbVitalityFuture.progress +
                            sbFocusFuture.progress +
                            sbMindsetFuture.progress +
                            sbPassionsFuture.progress +
                            sbBondsFuture.progress +
                            sbEnvironmentFuture.progress
                    ) / 6

            Toast.makeText(
                requireContext(),
                "Pilares guardados · Actual: $avgCurrent/10 · Futuro: $avgFuture/10",
                Toast.LENGTH_SHORT
            ).show()
            (activity as? MainActivity)?.navigateToFragment(OnboardingSeedFragment())
        }
    }
}