package com.example.myapplication5

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.myapplication5.databinding.FragmentCBinding

class FragmentC : Fragment() {
    private var _binding: FragmentCBinding? = null
    private val binding get() = _binding!!
    private var listener: FragmentCNavigationListener? = null

    override fun onAttach(context: Context) {
        super.onAttach(context)
        if (context !is FragmentCNavigationListener) {
            throw Exception("ERROR")
        } else {
            listener = context
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentCBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val text = arguments?.getString(FRAGMENT_С_NEW_TEXT_EXTRA_KEY)
        if (!text.isNullOrEmpty()) {
            binding.textView.text = text
        }

        binding.btn4.setOnClickListener {
            listener?.onFragmentDClick()
        }

        binding.btn5.setOnClickListener {
            listener?.onFragmentAClick()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    companion object {
        const val FRAGMENT_С_TAG = "FragmentС"
        private const val FRAGMENT_С_NEW_TEXT_EXTRA_KEY = "NEW_TEXT_EXTRA_KEY"

        @JvmStatic
        fun newInstance() = FragmentC()
        fun newInstance(newText: String) = FragmentC().apply {
            arguments = Bundle().apply { putString(FRAGMENT_С_NEW_TEXT_EXTRA_KEY, newText) }

        }
    }
}