package com.crypto.exchange.androidnativetakehomeassignment.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.compose.runtime.getValue
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.platform.ViewCompositionStrategy
import androidx.fragment.app.Fragment
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.crypto.exchange.androidnativetakehomeassignment.R
import com.crypto.exchange.androidnativetakehomeassignment.core.theme.CdcTheme
import com.crypto.exchange.androidnativetakehomeassignment.ui.compose.SelectedHobbiesScreen
import com.crypto.exchange.androidnativetakehomeassignment.viewmodel.SelectedHobbiesViewModel
import org.koin.androidx.viewmodel.ext.android.viewModel

class SelectedHobbiesFragment : Fragment() {
    
    private val viewModel: SelectedHobbiesViewModel by viewModel()
    
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return ComposeView(requireContext()).apply {
            setViewCompositionStrategy(ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed)
            setContent {
                CdcTheme {
                    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
                    SelectedHobbiesScreen(
                        uiState = uiState,
                        onNavigateToSelectHobbies = {
                            navigateToSelectHobbies()
                        }
                    )
                }
            }
        }
    }
    
    private fun navigateToSelectHobbies() {
        parentFragmentManager.beginTransaction()
            .add(R.id.fragment_container, SelectHobbiesFragment())
            .addToBackStack("select_hobbies")
            .commit()
    }
}

