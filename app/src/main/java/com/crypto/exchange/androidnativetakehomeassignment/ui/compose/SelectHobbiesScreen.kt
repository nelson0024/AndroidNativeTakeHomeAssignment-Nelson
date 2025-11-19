package com.crypto.exchange.androidnativetakehomeassignment.ui.compose

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.crypto.exchange.androidnativetakehomeassignment.R
import com.crypto.exchange.androidnativetakehomeassignment.common.components.MultiSelectList
import com.crypto.exchange.androidnativetakehomeassignment.common.components.PrimaryButton
import com.crypto.exchange.androidnativetakehomeassignment.core.theme.CdcTheme
import com.crypto.exchange.androidnativetakehomeassignment.viewmodel.HobbyUiModel
import com.crypto.exchange.androidnativetakehomeassignment.viewmodel.SelectHobbiesUiState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Clear
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import com.crypto.exchange.androidnativetakehomeassignment.core.theme.CdcColor

@Composable
fun SelectHobbiesScreen(
    uiState: SelectHobbiesUiState,
    onQueryChange: (String) -> Unit,
    onToggle: (String) -> Unit,
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(CdcTheme.color.backgroundApp)
    ) {
        when (uiState) {
            is SelectHobbiesUiState.Loading -> LoadingState()
            is SelectHobbiesUiState.Success -> SuccessState(
                hobbies = uiState.hobbies,
                selectedNames = uiState.selectedNames,
                query = uiState.searchQuery,
                onQueryChange = onQueryChange,
                onToggle = onToggle,
            )
        }
    }
}

@Composable
private fun LoadingState() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .windowInsetsPadding(WindowInsets.navigationBars),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            CircularProgressIndicator(
                color = CdcTheme.color.contentActive
            )
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = stringResource(R.string.loading_all_hobbies),
                style = CdcTheme.typography.body,
                color = CdcTheme.color.contentSecondary
            )
        }
    }
}

@Composable
private fun SuccessState(
    hobbies: List<HobbyUiModel>,
    selectedNames: Set<String>,
    query: String,
    onQueryChange: (String) -> Unit,
    onToggle: (String) -> Unit,
) {
    Column(
        modifier = Modifier.fillMaxSize()
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(CdcTheme.color.backgroundSurfacePrimary)
                .windowInsetsPadding(WindowInsets.statusBars)
                .padding(16.dp)
        ) {
            Text(
                text = stringResource(R.string.select_hobbies_title),
                style = CdcTheme.typography.heading1,
                color = CdcTheme.color.contentPrimary
            )
            Spacer(modifier = Modifier.height(12.dp))
            OutlinedTextField(
                value = query,
                onValueChange = onQueryChange,
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        shape = RoundedCornerShape(8.dp),
                        color = CdcTheme.color.commonDark
                    ),
                shape = RoundedCornerShape(8.dp),
                placeholder = {
                    Text(
                        text = stringResource(R.string.search_hobbies_hint),
                        style = CdcTheme.typography.body,
                        color = CdcTheme.color.contentTertiary
                    )
                },
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Filled.Search,
                        contentDescription = null,
                        tint = CdcTheme.color.contentSecondary
                    )
                },
                trailingIcon = {
                    if (query.isNotEmpty()) {
                        IconButton(onClick = { onQueryChange("") }) {
                            Icon(
                                imageVector = Icons.Filled.Clear,
                                contentDescription = null,
                                tint = CdcTheme.color.contentSecondary
                            )
                        }
                    }
                }
            )
        }

        val q = query.trim()

        val filtered = if (q.isEmpty()) hobbies else hobbies.filter { hobby ->
            hobby.displayName.resolveCompose().contains(q, ignoreCase = true)
        }

        if (filtered.isEmpty()) {
            EmptyCard()
        } else {
            MultiSelectList(
                items = filtered,
                keyOf = { it.name },
                titleOf = { it.displayName },
                subtitleOf = { it.numberOfSelections },
                selectedKeys = selectedNames,
                onToggle = onToggle,
                modifier = Modifier.padding(
                    PaddingValues(
                        start = 20.dp,
                        top = 20.dp,
                        end = 20.dp,
                        bottom = WindowInsets.navigationBars.asPaddingValues()
                            .calculateBottomPadding()
                    )
                )
            )
        }
    }
}

@Composable
private fun EmptyCard() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(
                PaddingValues(
                    start = 20.dp,
                    top = 20.dp,
                    end = 20.dp,
                    bottom = WindowInsets.navigationBars.asPaddingValues().calculateBottomPadding()
                )
            ),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = stringResource(R.string.no_hobbies_found),
            style = CdcTheme.typography.bodyEmphasis,
            color = CdcTheme.color.contentPrimary,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = stringResource(R.string.try_different_search),
            style = CdcTheme.typography.body,
            color = CdcTheme.color.contentSecondary,
            textAlign = TextAlign.Center
        )
    }
}