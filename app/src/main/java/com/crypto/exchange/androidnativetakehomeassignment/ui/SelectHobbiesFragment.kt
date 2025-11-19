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
import com.crypto.exchange.androidnativetakehomeassignment.core.theme.CdcTheme
import com.crypto.exchange.androidnativetakehomeassignment.ui.compose.SelectHobbiesScreen
import com.crypto.exchange.androidnativetakehomeassignment.viewmodel.SelectHobbiesViewModel
import org.koin.androidx.viewmodel.ext.android.viewModel

class SelectHobbiesFragment : Fragment() {

    private val viewModel: SelectHobbiesViewModel by viewModel()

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
                    SelectHobbiesScreen(
                        uiState = uiState,
                        onQueryChange = viewModel::updateSearchQuery,
                        onToggle = viewModel::toggleSelection
                    )
                }
            }
        }
    }
}