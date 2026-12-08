package udg.cuvalles.futuroyo

import android.content.Context

class PreferencesManager(context: Context) {

    private val prefs = context.getSharedPreferences("futuro_yo_prefs", Context.MODE_PRIVATE)

    fun saveIdentity(name: String, archetype: String) {
        prefs.edit()
            .putString(KEY_USER_NAME, name)
            .putString(KEY_ARCHETYPE, archetype)
            .apply()
    }

    fun getUserName(): String = prefs.getString(KEY_USER_NAME, "").orEmpty()

    fun getArchetype(): String = prefs.getString(KEY_ARCHETYPE, "La version Enfocada").orEmpty()

    fun savePillarsCalibration(
        vitalityCurrent: Int, vitalityFuture: Int,
        focusCurrent: Int, focusFuture: Int,
        mindsetCurrent: Int, mindsetFuture: Int,
        passionsCurrent: Int, passionsFuture: Int,
        bondsCurrent: Int, bondsFuture: Int,
        environmentCurrent: Int, environmentFuture: Int
    ) {
        prefs.edit()
            .putInt(KEY_VITALITY_CUR, vitalityCurrent)
            .putInt(KEY_VITALITY_FUT, vitalityFuture)
            .putInt(KEY_FOCUS_CUR, focusCurrent)
            .putInt(KEY_FOCUS_FUT, focusFuture)
            .putInt(KEY_MINDSET_CUR, mindsetCurrent)
            .putInt(KEY_MINDSET_FUT, mindsetFuture)
            .putInt(KEY_PASSIONS_CUR, passionsCurrent)
            .putInt(KEY_PASSIONS_FUT, passionsFuture)
            .putInt(KEY_BONDS_CUR, bondsCurrent)
            .putInt(KEY_BONDS_FUT, bondsFuture)
            .putInt(KEY_ENV_CUR, environmentCurrent)
            .putInt(KEY_ENV_FUT, environmentFuture)
            .apply()
    }

    fun getPillarValue(key: String, defaultValue: Int): Int = prefs.getInt(key, defaultValue)

    fun setOnboardingCompleted(completed: Boolean) {
        prefs.edit().putBoolean(KEY_ONBOARDING_DONE, completed).apply()
    }

    fun isOnboardingCompleted(): Boolean = prefs.getBoolean(KEY_ONBOARDING_DONE, false)

    companion object {
        const val KEY_USER_NAME = "user_name"
        const val KEY_ARCHETYPE = "user_archetype"
        const val KEY_ONBOARDING_DONE = "onboarding_done"

        const val KEY_VITALITY_CUR = "vitality_cur"
        const val KEY_VITALITY_FUT = "vitality_fut"
        const val KEY_FOCUS_CUR = "focus_cur"
        const val KEY_FOCUS_FUT = "focus_fut"
        const val KEY_MINDSET_CUR = "mindset_cur"
        const val KEY_MINDSET_FUT = "mindset_fut"
        const val KEY_PASSIONS_CUR = "passions_cur"
        const val KEY_PASSIONS_FUT = "passions_fut"
        const val KEY_BONDS_CUR = "bonds_cur"
        const val KEY_BONDS_FUT = "bonds_fut"
        const val KEY_ENV_CUR = "env_cur"
        const val KEY_ENV_FUT = "env_fut"
    }
}