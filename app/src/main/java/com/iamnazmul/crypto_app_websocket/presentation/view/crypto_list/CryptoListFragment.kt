package com.iamnazmul.crypto_app_websocket.presentation.view.crypto_list

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.iamnazmul.crypto_app_websocket.databinding.FragmentCryptoListBinding
import com.iamnazmul.crypto_app_websocket.presentation.adapter.CryptoAdapter
import com.iamnazmul.crypto_app_websocket.presentation.adapter.PagerAdapter
import com.iamnazmul.crypto_app_websocket.presentation.util.parsedList
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class CryptoListFragment : Fragment() {
    private var _binding: FragmentCryptoListBinding? = null
    private val binding get() = _binding!!

    private val viewModel by viewModels<CryptoListViewModel>()
    private lateinit var cryptoAdapter: CryptoAdapter
    private lateinit var pagerAdapter: PagerAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentCryptoListBinding.inflate(inflater, container, false)
        val view = binding.root
        return view
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        searchBarOnClick()
        setupRecyclerView()
        setupPagerRecyclerView()
    }

    private fun searchBarOnClick() {
        binding.searchBar.setOnClickListener {
            //navigateToSearch()
        }
    }

    private fun setupRecyclerView() {
        cryptoAdapter = CryptoAdapter()
        binding.cryptoRV.apply {
            adapter = cryptoAdapter
            layoutManager = LinearLayoutManager(context)
        }

        cryptoAdapter.setOnClick { cryptoModel ->
            //navigateToDetails(cryptoModel)
        }
    }

    private fun setupPagerRecyclerView() {
        pagerAdapter = PagerAdapter(viewModel.cryptoList.size)
        binding.pagerRV.apply {
            itemAnimator = null
            adapter = pagerAdapter
            layoutManager = LinearLayoutManager(context, RecyclerView.HORIZONTAL, false)
        }

        updatePage()

        pagerAdapter.setOnClick { position ->
            updatePage(position)
        }
    }

    private fun updatePage(position: Int = 0) {
        val parsedList = viewModel.cryptoList.parsedList(position)
        cryptoAdapter.cryptoList = parsedList

        viewModel.connectSocket(ArrayList(parsedList)) { cryptoModelList ->
            val parsedList = cryptoModelList.parsedList(position)
            cryptoAdapter.cryptoList = parsedList
        }
    }

    /*private fun navigateToDetails(cryptoModel: CryptoModel) {
        val action =
            CryptoListFragmentDirections.actionCryptoListFragmentToCryptoDetailsFragment(cryptoModel)
        findNavController().navigate(action)
    }*/

    /*private fun navigateToSearch() {
        val action = CryptoListFragmentDirections.actionCryptoListFragmentToSearchFragment()
        findNavController().navigate(action)
    }*/

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}


