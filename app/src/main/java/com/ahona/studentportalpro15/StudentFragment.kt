package com.ahona.studentportalpro15

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import com.ahona.studentportalpro15.databinding.FragmentStudentBinding




class StudentFragment : Fragment() {

    private var _binding : FragmentStudentBinding? = null

    private val binding
        get() = _binding!!


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        _binding = FragmentStudentBinding.inflate(
            inflater,
            container,
            false
        )

        return binding.root

    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnDeleteStudent.setOnClickListener {
            val dialog = DeleteStudentDialogFragment()

            dialog.show(parentFragmentManager,"DeleteDialog")
        }

        parentFragmentManager.setFragmentResultListener(
            "delete_request",
            viewLifecycleOwner
        ) { requestKey, bundle ->

            val confirmed = bundle.getBoolean("confirmed")

            if (confirmed) {

                Toast.makeText(
                    requireContext(),
                    "Student Deleted!",
                    Toast.LENGTH_SHORT
                ).show()

            }
        }

    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

}