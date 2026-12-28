package com.example.myapplication5

import android.content.Context
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.example.myapplication5.databinding.FragmentBBinding

class FragmentB : Fragment() {
    private var _binding: FragmentBBinding? = null
    private val binding get() = _binding!!
    private var listener: FragmentBNavigationListener? = null

    override fun onAttach(context: Context) {
        super.onAttach(context)
        if (context !is FragmentBNavigationListener) {
            throw Exception("ERROR")
        } else {
            listener = context
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentBBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.btn3.setOnClickListener {
            listener?.onFragmentCWithText("Hello fragment C")
        }

        binding.ret.setOnClickListener {
            listener?.onBackClick()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    companion object {
        const val FRAGMENT_B_TAG = "FragmentB"

        @JvmStatic
        fun newInstance() = FragmentB()
    }
}