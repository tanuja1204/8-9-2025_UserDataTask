package com.example.webservices1

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.webservices1.databinding.ActivityMainBinding

data class User(val id: Int, var name: String, val email: String)

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val users = mutableListOf(
        User(1, "Alice", "alice@example.com"),
        User(2, "Bob", "bob@example.com"),
        User(3, "Charlie", "charlie@example.com")
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        if (savedInstanceState == null) {
            showUserListFragment()
        }
    }

    fun showUserListFragment() {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, UserListFragment.newInstance(users))
            .commit()
    }

    fun showRegistrationFragment() {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, RegistrationFragment.newInstance(users))
            .addToBackStack(null)
            .commit()
    }

    fun addNewUser(name: String, email: String) {
        val newId = users.size + 1
        users.add(0, User(newId, name, email))  // Add to 0th position
        showUserListFragment()
    }
}

