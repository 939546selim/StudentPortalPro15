package com.ahona.studentportalpro15

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.ahona.studentportalpro15.databinding.FragmentProfileBinding

class ProfileFragment : Fragment() {

    private fun openChildFragnent(fragment:Fragment){
        childFragmentManager
            .beginTransaction()
            .replace(R.id.profileFragmentContainer,fragment)
            .addToBackStack(null)
            .commit()

    }

    private var _Binding : FragmentProfileBinding? = null

    private val binding get() = _Binding!!


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        _Binding = FragmentProfileBinding.inflate(inflater,container,false)

        return binding.root


    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        if(savedInstanceState==null){
            openChildFragnent(PersonalFragment())
        }

        binding.btnPersonal.setOnClickListener {

            openChildFragnent(PersonalFragment())


        }

        binding.btnEducation.setOnClickListener {

            openChildFragnent(EducationFragment())
        }


    }

    override fun onDestroyView() {
        super.onDestroyView()

        _Binding = null


    }

}