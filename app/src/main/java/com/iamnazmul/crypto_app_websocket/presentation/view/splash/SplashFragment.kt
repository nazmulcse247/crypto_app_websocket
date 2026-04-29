package com.iamnazmul.crypto_app_websocket.presentation.view.splash

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.findNavController
import com.iamnazmul.crypto_app_websocket.domain.model.State
import com.iamnazmul.crypto_app_websocket.databinding.FragmentSplashBinding
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class SplashFragment : Fragment() {
    private var _binding: FragmentSplashBinding? = null
    private val binding get() = _binding!!

    private val viewModel by viewModels<SplashViewModel>()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentSplashBinding.inflate(inflater, container, false)
        val view = binding.root
        return view
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        observeData()
    }

    private fun observeData() = lifecycleScope.launch {
        viewLifecycleOwner.lifecycle.repeatOnLifecycle(Lifecycle.State.CREATED) {
            viewModel.state.collect { state ->
                when (state) {
                    is State.Success -> {
                        navigateToHome()
                    }

                    is State.Loading -> {
                        binding.appIcon.visibility = View.VISIBLE
                        binding.loading.visibility = View.VISIBLE
                        binding.error.visibility = View.GONE
                    }

                    is State.Error -> {
                        binding.error.text = state.message

                        binding.error.visibility = View.VISIBLE
                        binding.appIcon.visibility = View.GONE
                        binding.loading.visibility = View.GONE
                    }
                }
            }
        }
    }

    private fun navigateToHome() {
        val action = SplashFragmentDirections.actionSplashFragmentToCryptoListFragment()
        findNavController().navigate(action)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}