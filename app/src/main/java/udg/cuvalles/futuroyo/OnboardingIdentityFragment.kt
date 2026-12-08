package udg.cuvalles.futuroyo

import android.os.Bundle
import android.view.View
import android.widget.EditText
import android.widget.Toast
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import com.google.android.material.button.MaterialButton
import com.google.android.material.card.MaterialCardView

class OnboardingIdentityFragment : Fragment(R.layout.fragment_onboarding_identity) {

    private var selectedArchetype: String = "La version Enfocada"

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val prefsManager = PreferencesManager(requireContext())
        val etName = view.findViewById<EditText>(R.id.et_user_name)
        val cardFocused = view.findViewById<MaterialCardView>(R.id.card_archetype_focused)
        val cardCreative = view.findViewById<MaterialCardView>(R.id.card_archetype_creative)
        val cardSerene = view.findViewById<MaterialCardView>(R.id.card_archetype_serene)
        val btnContinue = view.findViewById<MaterialButton>(R.id.btn_continue_identity)

        val savedName = prefsManager.getUserName()
        if (savedName.isNotEmpty()) {
            etName.setText(savedName)
        }

        val cards = listOf(
            Pair(cardFocused, "La version Enfocada"),
            Pair(cardCreative, "La version Creativa"),
            Pair(cardSerene, "La version Serena")
        )

        fun highlightSelected(activeCard: MaterialCardView, archetypeName: String) {
            selectedArchetype = archetypeName
            cards.forEach { (card, _) ->
                if (card == activeCard) {
                    card.setCardBackgroundColor(ContextCompat.getColor(requireContext(), R.color.sage_soft))
                    card.strokeColor = ContextCompat.getColor(requireContext(), R.color.sage_dark)
                } else {
                    card.setCardBackgroundColor(ContextCompat.getColor(requireContext(), R.color.bg_card))
                    card.strokeColor = ContextCompat.getColor(requireContext(), R.color.border_subtle)
                }
            }
        }

        val initialPair = cards.find { it.second == prefsManager.getArchetype() } ?: cards.first()
        highlightSelected(initialPair.first, initialPair.second)

        cards.forEach { (card, name) ->
            card.setOnClickListener {
                highlightSelected(card, name)
            }
        }

        btnContinue.setOnClickListener {
            val name = etName.text.toString().trim()
            if (name.isEmpty()) {
                Toast.makeText(
                    requireContext(),
                    "Escribe como quieres que te llamemos",
                    Toast.LENGTH_SHORT
                ).show()
                return@setOnClickListener
            }

            prefsManager.saveIdentity(name, selectedArchetype)
            Toast.makeText(
                requireContext(),
                "Hola $name · $selectedArchetype",
                Toast.LENGTH_SHORT
            ).show()
            (activity as? MainActivity)?.navigateToFragment(OnboardingPillarsFragment())
        }
    }
}