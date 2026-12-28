package com.example.myapplication5

import android.content.Context
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import com.example.myapplication5.databinding.FragmentBBinding
import com.example.myapplication5.databinding.FragmentDBinding

class FragmentD : Fragment() {
    private var _binding: FragmentDBinding? = null
    private val binding get() = _binding!!
    private var listener: FragmentDNavigationList? = null

    override fun onAttach(context: Context) {
        super.onAttach(context)
        if (context !is FragmentDNavigationList) {
            throw Exception("ERROR")
        } else {
            listener = context
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentDBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.btn6.setOnClickListener {
            listener?.onFragmentBOnClick()
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        _binding = null
    }

    companion object {
        const val FRAGMENT_D_TAG = "FragmentD"
        @JvmStatic
        fun newInstance() = FragmentD()
    }
}