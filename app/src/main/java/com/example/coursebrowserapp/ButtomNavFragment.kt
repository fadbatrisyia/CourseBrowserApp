package com.example.coursebrowserapp

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels

class BottomNavFragment : Fragment() {



    private val viewModel: NavViewModel by activityViewModels()


    override fun onViewCreated(
        view: View,
        savedInstanceState: Bundle?
    ) {
        super.onViewCreated(view, savedInstanceState)


        viewModel.destination.observe(viewLifecycleOwner) { id ->


        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
    }
}