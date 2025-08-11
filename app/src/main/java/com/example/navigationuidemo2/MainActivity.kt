package com.example.navigationuidemo2

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.GravityCompat
import androidx.databinding.DataBindingUtil
import com.example.navigationuidemo2.databinding.ActivityMainBinding
import com.google.android.material.navigation.NavigationView

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val viewModel: SharedViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        // Data binding setup
        binding = DataBindingUtil.setContentView(this, R.layout.activity_main)
        binding.lifecycleOwner = this
        binding.viewModel = viewModel

        Log.d("LIFECYCLE", "MainActivity - onCreate")

        // Navigation drawer setup
        val navView: NavigationView = binding.navView
        val toolbar = binding.topAppBar

        // Open drawer when ☰ icon is clicked
        toolbar.setNavigationOnClickListener {
            binding.drawerLayout.openDrawer(GravityCompat.START)
        }

        // Handle navigation item selection
        navView.setNavigationItemSelectedListener { menuItem ->
            when (menuItem.itemId) {
                R.id.nav_dashboard -> {
                    Toast.makeText(this, "Dashboard clicked", Toast.LENGTH_SHORT).show()
                    true
                }
                R.id.nav_add_tenant -> {
                    startActivity(Intent(this, AddTenant::class.java))
                    true
                }
                R.id.nav_logout -> {
                    Toast.makeText(this, "Logout clicked", Toast.LENGTH_SHORT).show()
                    true
                }
                else -> false
            }.also {
                binding.drawerLayout.closeDrawer(GravityCompat.START)
            }
        }

        // Setup button click listener
        binding.btnAddTenants.setOnClickListener {
            startActivity(Intent(this, AddTenant::class.java))
        }
    }

    override fun onStart() {
        super.onStart()
        Log.d("LIFECYCLE", "MainActivity - onStart")
    }

    override fun onResume() {
        super.onResume()
        Log.d("LIFECYCLE", "MainActivity - onResume")
    }

    override fun onPause() {
        super.onPause()
        Log.d("LIFECYCLE", "MainActivity - onPause")
    }

    override fun onStop() {
        super.onStop()
        Log.d("LIFECYCLE", "MainActivity - onStop")
    }

    override fun onRestart() {
        super.onRestart()
        Log.d("LIFECYCLE", "MainActivity - onRestart")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d("LIFECYCLE", "MainActivity - onDestroy")
    }
}


//| Lifecycle Method | When it's Called                         | Common Use                   |
//| ---------------- | ---------------------------------------- | ---------------------------- |
//| `onCreate()`     | When activity is first created           | Initialize things, set up UI |
//| `onStart()`      | Right before it becomes visible          | Prepare UI updates           |
//| `onResume()`     | Activity is now in foreground            | Resume animations, sensors   |
//| `onPause()`      | Activity is partially obscured           | Pause heavy tasks            |
//| `onStop()`       | Activity no longer visible               | Release resources            |
//| `onDestroy()`    | Activity is finishing or being destroyed | Cleanup                      |
//| `onRestart()`    | After `onStop()`, before `onStart()`     | Re-initialize resources      |



//Drawables Logic
//private lateinit var drawerLayout: DrawerLayout
//private lateinit var navView: NavigationView
//private lateinit var toolbar: MaterialToolbar


//drawerLayout = findViewById(R.id.drawer_layout)
//navView = findViewById(R.id.nav_view)
//toolbar = findViewById(R.id.topAppBar)
//
//// Open drawer when ☰ icon is clicked
//toolbar.setNavigationOnClickListener {
//    drawerLayout.openDrawer(GravityCompat.START)
//}
//// Handle navigation item selection
//navView.setNavigationItemSelectedListener { menuItem ->
//    when (menuItem.itemId) {
//        R.id.nav_dashboard -> {
//            Toast.makeText(this, "Dashboard clicked", Toast.LENGTH_SHORT).show()
//            true
//        }
//        R.id.nav_add_tenant -> {
//            val intent = Intent(this, AddTenant::class.java)
//            startActivityForResult(intent, 1)
//            true
//        }
//        R.id.nav_logout -> {
//            Toast.makeText(this, "Logout clicked", Toast.LENGTH_SHORT).show()
//            true
//        }
//        else -> false
//    }.also {
//        drawerLayout.closeDrawer(GravityCompat.START)
//    }
//}
//
