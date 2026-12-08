package udg.cuvalles.futuroyo

import android.os.Bundle
import android.view.View
import android.widget.EditText
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.button.MaterialButton
import com.google.android.material.chip.Chip
import com.google.android.material.chip.ChipGroup
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

class CapsuleFragment : Fragment(R.layout.fragment_capsule) {

    private lateinit var rvCapsules: RecyclerView

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val etLetter = view.findViewById<EditText>(R.id.et_capsule_letter)
        val chipGroupDuration = view.findViewById<ChipGroup>(R.id.chip_group_duration)
        val btnSave = view.findViewById<MaterialButton>(R.id.btn_save_capsule)
        rvCapsules = view.findViewById(R.id.rv_capsules)
        rvCapsules.layoutManager = LinearLayoutManager(requireContext())

        loadCapsulesFromRoom()

        btnSave.setOnClickListener {
            val letterText = etLetter.text.toString().trim()
            if (letterText.isEmpty()) {
                Toast.makeText(
                    requireContext(),
                    "Escribe tu carta antes de guardar la cápsula",
                    Toast.LENGTH_SHORT
                ).show()
                return@setOnClickListener
            }

            val checkedId = chipGroupDuration.checkedChipId
            val selectedChip = view.findViewById<Chip?>(checkedId)
            val durationLabel = selectedChip?.text?.toString()?.trim() ?: "30 días"
            val days = when {
                durationLabel.contains("180") -> 180
                durationLabel.contains("90") -> 90
                else -> 30
            }

            val locale = Locale.forLanguageTag("es-MX")
            val dateFormat = SimpleDateFormat("d 'de' MMMM yyyy", locale)
            val todayText = dateFormat.format(Date())

            val calendar = Calendar.getInstance()
            calendar.add(Calendar.DAY_OF_YEAR, days)
            val openDateText = dateFormat.format(calendar.time)

            saveNewCapsule(
                title = durationLabel,
                subtitle = "Creada el $todayText · Apertura: $openDateText",
                content = letterText,
                isOpened = false
            )
            etLetter.setText("")
        }
    }

    private fun loadCapsulesFromRoom() {
        val capsuleDao = FuturoYoDatabase.getDatabase(requireContext()).capsuleDao()
        viewLifecycleOwner.lifecycleScope.launch {
            var capsules = capsuleDao.getAllCapsules()
            if (capsules.isEmpty()) {
                capsuleDao.insertAll(
                    listOf(
                        CapsuleEntity(
                            title = "30 días",
                            subtitle = "Abierta · Lista para leer",
                            content = "Sigue avanzando un paso a la vez en tus seis pilares.",
                            isOpened = true
                        )
                    )
                )
                capsules = capsuleDao.getAllCapsules()
            }

            val items: MutableList<CapsuleItem> = capsules.reversed().map { entity ->
                CapsuleItem(
                    id = entity.id,
                    durationLabel = entity.title,
                    dateInfo = entity.subtitle,
                    isUnlocked = entity.isOpened,
                    message = entity.content
                )
            }.toMutableList()

            rvCapsules.adapter = CapsuleAdapter(items) { clickedCapsule ->
                if (clickedCapsule.isUnlocked) {
                    MaterialAlertDialogBuilder(requireContext())
                        .setTitle("${clickedCapsule.durationLabel} · ${clickedCapsule.dateInfo}")
                        .setMessage(clickedCapsule.message)
                        .setPositiveButton("Cerrar", null)
                        .show()
                } else {
                    Toast.makeText(
                        requireContext(),
                        "Cápsula bloqueada: ${clickedCapsule.dateInfo}",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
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
                "Cápsula guardada",
                Toast.LENGTH_SHORT
            ).show()
            loadCapsulesFromRoom()
        }
    }
}