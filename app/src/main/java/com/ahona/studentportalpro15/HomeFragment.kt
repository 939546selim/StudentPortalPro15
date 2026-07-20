package com.ahona.studentportalpro15

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.ahona.studentportalpro15.databinding.FragmentHomeBinding


class HomeFragment : Fragment() {

    private fun openFragment(fragment: Fragment) {

        parentFragmentManager.beginTransaction()
            .replace(R.id.fragmentContainer, fragment)
            .addToBackStack(null)
            .commit()

    }

    private var _binding: FragmentHomeBinding? = null

    private val binding
        get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        _binding = FragmentHomeBinding.inflate(
            inflater,
            container,
            false
        )


        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)


        binding.tvWelcome.text = "Welcome, Selim! 👋"



        binding.btnViewStudents.setOnClickListener {

            openFragment(StudentFragment())

        }

        binding.btnProfile.setOnClickListener {
            // Open Profile Fragment
            openFragment(ProfileFragment())
        }

        binding.btnSettings.setOnClickListener {

            // Open Settings Fragment

            openFragment(SettingsFragment())
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()

        _binding = null
    }
}