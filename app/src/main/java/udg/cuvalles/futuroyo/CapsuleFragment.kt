package udg.cuvalles.futuroyo

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch

class CapsuleFragment : Fragment(R.layout.fragment_capsule) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val capsuleDao = FuturoYoDatabase.getDatabase(requireContext()).capsuleDao()

        viewLifecycleOwner.lifecycleScope.launch {
            var capsules = capsuleDao.getAllCapsules()
            if (capsules.isEmpty()) {
                capsuleDao.insertAll(
                    listOf(
                        CapsuleEntity(
                            title = "Carta a 30 dias",
                            subtitle = "Bloqueada · Proxima apertura",
                            content = "Sigue avanzando un paso a la vez en tus pilares.",
                            isOpened = false
                        )
                    )
                )
                capsules = capsuleDao.getAllCapsules()
            }

            Toast.makeText(
                requireContext(),
                "Capsulas en Room: ${capsules.size}",
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    fun saveNewCapsule(title: String, subtitle: String, content: String, isOpened: Boolean) {
        val capsuleDao = FuturoYoDatabase.getDatabase(requireContext()).capsuleDao()
        viewLifecycleOwner.lifecycleScope.launch {
            capsuleDao.insertCapsule(
                CapsuleEntity(
                    title = title,
                    subtitle = subtitle,
                    content = content,
                    isOpened = isOpened
                )
            )
            Toast.makeText(
                requireContext(),
                "Capsula guardada en Room",
                Toast.LENGTH_SHORT
            ).show()
        }
    }
}