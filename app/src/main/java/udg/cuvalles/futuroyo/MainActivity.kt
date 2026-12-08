package udg.cuvalles.futuroyo

import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.google.android.material.bottomnavigation.BottomNavigationView

class MainActivity : AppCompatActivity() {

    private lateinit var bottomNav: BottomNavigationView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        bottomNav = findViewById(R.id.bottom_navigation)
        val prefsManager = PreferencesManager(this)

        bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> {
                    switchFragment(HomeFragment(), addToBackStack = false)
                    true
                }
                R.id.nav_moodboard -> {
                    switchFragment(MoodboardFragment(), addToBackStack = false)
                    true
                }
                R.id.nav_challenges -> {
                    switchFragment(ChallengesFragment(), addToBackStack = false)
                    true
                }
                R.id.nav_capsule -> {
                    switchFragment(CapsuleFragment(), addToBackStack = false)
                    true
                }
                else -> false
            }
        }

        if (savedInstanceState == null) {
            if (prefsManager.isOnboardingCompleted()) {
                enterMainApp()
            } else {
                setBottomNavVisible(false)
                switchFragment(OnboardingIdentityFragment(), addToBackStack = false)
            }
        }
    }

    fun setBottomNavVisible(visible: Boolean) {
        bottomNav.visibility = if (visible) View.VISIBLE else View.GONE
    }

    fun navigateToFragment(fragment: Fragment, addToBackStack: Boolean = true) {
        switchFragment(fragment, addToBackStack)
    }

    fun enterMainApp() {
        setBottomNavVisible(true)
        bottomNav.selectedItemId = R.id.nav_home
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, HomeFragment())
            .commit()
    }

    private fun switchFragment(fragment: Fragment, addToBackStack: Boolean) {
        val transaction = supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, fragment)
        if (addToBackStack) {
            transaction.addToBackStack(null)
        }
        transaction.commit()
    }
}