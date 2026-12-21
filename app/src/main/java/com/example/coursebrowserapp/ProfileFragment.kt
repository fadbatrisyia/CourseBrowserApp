package com.example.coursebrowserapp

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.coursebrowserapp.databinding.FragmentProfileBinding

class ProfileFragment : Fragment() {

    private var _binding: FragmentProfileBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        _binding = FragmentProfileBinding.inflate(
            inflater, container, false
        )

        return binding.root
    }

    override fun onViewCreated(
        view: View,
        savedInstanceState: Bundle?
    ) {
        super.onViewCreated(view, savedInstanceState)

        val name = arguments?.getString("NAME") ?: "Unknown"
        val matric = arguments?.getString("MATRIC") ?: "Unknown"

        binding.tvName.text = "Name: $name"
        binding.tvMatric.text = "Matric: $matric"
    }

    companion object {

        fun newInstance(
            name: String,
            matric: String
        ): ProfileFragment {

            val fragment = ProfileFragment()

            val bundle = Bundle()

            bundle.putString("NAME", name)
            bundle.putString("MATRIC", matric)

            fragment.arguments = bundle

            return fragment
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}