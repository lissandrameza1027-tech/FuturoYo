package udg.cuvalles.futuroyo

import android.os.Bundle
import android.view.View
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import com.google.android.material.button.MaterialButton
import com.google.android.material.chip.Chip
import com.google.android.material.chip.ChipGroup
import kotlinx.coroutines.launch

class ChallengesFragment : Fragment(R.layout.fragment_challenges) {

    private var currentSuggestion: WeeklyChallengeSuggestion =
        AiChallengeProvider.getChallengeForPillar("Vitalidad")

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val chipGroup = view.findViewById<ChipGroup>(R.id.chip_group_pillars)
        val btnGenerate = view.findViewById<MaterialButton>(R.id.btn_generate_challenge)
        val btnAddToHabits = view.findViewById<MaterialButton>(R.id.btn_add_challenge_to_habits)
        val tvPillarHeader = view.findViewById<TextView>(R.id.tv_challenge_pillar_header)
        val tvTitle = view.findViewById<TextView>(R.id.tv_challenge_title)
        val tvSuggestion = view.findViewById<TextView>(R.id.tv_challenge_suggestion)

        fun getSelectedPillar(): String {
            val checkedId = chipGroup.checkedChipId
            val selectedChip = view.findViewById<Chip?>(checkedId)
            return selectedChip?.text?.toString()?.trim().takeUnless { it.isNullOrEmpty() } ?: "Vitalidad"
        }

        fun renderSuggestion(suggestion: WeeklyChallengeSuggestion) {
            tvPillarHeader.text = suggestion.pillar
            tvTitle.text = suggestion.title
            tvSuggestion.text = "${suggestion.detail} — ${suggestion.readingOrPractice}"
        }

        val initialPillar = getSelectedPillar()
        currentSuggestion = AiChallengeProvider.getChallengeForPillar(initialPillar)
        renderSuggestion(currentSuggestion)

        chipGroup.setOnCheckedStateChangeListener { _, _ ->
            val pillarName = getSelectedPillar()
            currentSuggestion = AiChallengeProvider.getChallengeForPillar(pillarName)
            renderSuggestion(currentSuggestion)
        }

        btnGenerate.setOnClickListener {
            val pillarName = getSelectedPillar()
            currentSuggestion = generateChallenge(pillarName)
            renderSuggestion(currentSuggestion)
        }

        btnAddToHabits.setOnClickListener {
            val pillarName = getSelectedPillar()
            saveChallengeAsHabit(
                title = currentSuggestion.title,
                pillar = pillarName
            )
        }
    }

    fun generateChallenge(pillar: String): WeeklyChallengeSuggestion {
        val suggestion = AiChallengeProvider.getChallengeForPillar(pillar)
        Toast.makeText(
            requireContext(),
            "Reto (${suggestion.pillar}): ${suggestion.title}",
            Toast.LENGTH_SHORT
        ).show()
        return suggestion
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