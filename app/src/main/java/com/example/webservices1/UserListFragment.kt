package com.example.webservices1

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.webservices1.databinding.FragmentUserListBinding

class UserListFragment : Fragment() {

    private lateinit var binding: FragmentUserListBinding
    private lateinit var userAdapter: UserAdapter
    private lateinit var users: MutableList<User>

    companion object {
        fun newInstance(users: MutableList<User>) = UserListFragment().apply {
            this.users = users
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentUserListBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Set up toolbar with + icon
        binding.toolbar.setTitle("Users")
        binding.toolbar.setNavigationIcon(R.drawable.baseline_add_24) // Ensure you have an icon in drawable
        binding.toolbar.setNavigationOnClickListener {
            (requireActivity() as MainActivity).showRegistrationFragment()
        }

        // Set up RecyclerView
        userAdapter = UserAdapter(users)
        binding.recyclerViewUsers.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerViewUsers.adapter = userAdapter
    }
}