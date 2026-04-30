package com.example.navigationdrawer
import android.os.Bundle
import android.view.MenuItem
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.ActionBarDrawerToggle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.GravityCompat
import androidx.fragment.app.Fragment
import com.seuprojeto.databinding.ActivityMainBinding
import com.google.android.material.navigation.NavigationView

class MainActivity : AppCompatActivity(),
    NavigationView.OnNavigationItemSelectedListener {

    private lateinit var binding: ActivityMainBinding
    private lateinit var fragmentManager: androidx.fragment.app.FragmentManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)

        val toggle = ActionBarDrawerToggle(
            this,
            binding.drawerLayout,
            binding.toolbar,
            R.string.nav_open,
            R.string.nav_close
        )

        binding.drawerLayout.addDrawerListener(toggle)
        toggle.syncState()

        binding.navigationView.setNavigationItemSelectedListener(this)

        fragmentManager = supportFragmentManager
        openFragment(HomeFragment())


        binding.bottomNavigation.setOnItemSelectedListener {

            when (it.itemId) {
                R.id.bottom_home -> openFragment(HomeFragment())
                R.id.bottom_offers -> openFragment(OffersFragment())
                R.id.bottom_cart -> openFragment(CartFragment())
                R.id.bottom_profile -> openFragment(ProfileFragment())
            }

            true
        }

        binding.fab.setOnClickListener {
            Toast.makeText(this, "Carrinho clicado", Toast.LENGTH_SHORT).show()
        }


        onBackPressedDispatcher.addCallback(this) {
            if (binding.drawerLayout.isDrawerOpen(GravityCompat.START)) {
                binding.drawerLayout.closeDrawer(GravityCompat.START)
            } else {
                finish()
            }
        }
    }

    override fun onNavigationItemSelected(item: MenuItem): Boolean {

        when (item.itemId) {

            R.id.nav_home -> openFragment(HomeFragment())

            R.id.nav_eletronics -> openFragment(EletronicsFragment())

            R.id.nav_fashion -> openFragment(FashionFragment())

            R.id.nav_offers -> openFragment(OffersFragment())

            R.id.nav_cart -> {
                Toast.makeText(this, "Abrindo Carrinho", Toast.LENGTH_SHORT).show()
            }

            R.id.nav_help -> {
                Toast.makeText(this, "Ajuda", Toast.LENGTH_SHORT).show()
            }
        }

        binding.drawerLayout.closeDrawer(GravityCompat.START)
        return true
    }

    private fun openFragment(fragment: Fragment) {

        val fragmentTransaction = fragmentManager.beginTransaction()
        fragmentTransaction.replace(R.id.frame_container, fragment)
        fragmentTransaction.commit()
    }
}