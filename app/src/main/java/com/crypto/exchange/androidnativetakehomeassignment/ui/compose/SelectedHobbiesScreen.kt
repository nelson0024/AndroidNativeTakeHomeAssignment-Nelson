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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.pluralStringResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.crypto.exchange.androidnativetakehomeassignment.R
import com.crypto.exchange.androidnativetakehomeassignment.common.components.PrimaryButton
import com.crypto.exchange.androidnativetakehomeassignment.common.components.SecondaryButton
import com.crypto.exchange.androidnativetakehomeassignment.core.theme.CdcTheme
import com.crypto.exchange.androidnativetakehomeassignment.viewmodel.HobbyUiModel
import com.crypto.exchange.androidnativetakehomeassignment.viewmodel.SelectedHobbiesUiState
import kotlinx.collections.immutable.ImmutableList

@Composable
fun SelectedHobbiesScreen(
    uiState: SelectedHobbiesUiState,
    onNavigateToSelectHobbies: () -> Unit = {}
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(CdcTheme.color.backgroundApp)
    ) {
        when (uiState) {
            is SelectedHobbiesUiState.Loading -> LoadingState()
            is SelectedHobbiesUiState.Empty -> EmptyState(
                onSelectHobbiesClick = onNavigateToSelectHobbies
            )
            is SelectedHobbiesUiState.Success -> SuccessState(
                hobbies = uiState.hobbies,
                onSelectMoreHobbiesClick = onNavigateToSelectHobbies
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
                modifier = Modifier.size(48.dp),
                color = CdcTheme.color.contentActive,
                strokeWidth = 4.dp
            )
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = stringResource(R.string.loading_hobbies),
                style = CdcTheme.typography.body,
                color = CdcTheme.color.contentSecondary
            )
        }
    }
}

@Composable
private fun EmptyState(
    onSelectHobbiesClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .windowInsetsPadding(WindowInsets.navigationBars),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 32.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "🎯",
                style = CdcTheme.typography.titleLarge,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(24.dp))
            Text(
                text = stringResource(R.string.empty_state_title),
                style = CdcTheme.typography.heading2,
                color = CdcTheme.color.contentPrimary,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = stringResource(R.string.empty_state_description),
                style = CdcTheme.typography.bodyParagraph,
                color = CdcTheme.color.contentSecondary,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(32.dp))
            PrimaryButton(
                text = stringResource(R.string.select_hobbies_button),
                onClick = onSelectHobbiesClick
            )
        }
    }
}

@Composable
private fun SuccessState(
    hobbies: ImmutableList<HobbyUiModel>,
    onSelectMoreHobbiesClick: () -> Unit
) {
    Column(
        modifier = Modifier.fillMaxSize()
    ) {
        // Header - extends into status bar area
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(CdcTheme.color.backgroundSurfacePrimary)
                .windowInsetsPadding(WindowInsets.statusBars)
                .padding(start = 16.dp, end = 16.dp, top = 16.dp, bottom = 24.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(
                    modifier = Modifier.weight(1f)
                ) {
                    Text(
                        text = stringResource(R.string.my_selected_hobbies_title),
                        style = CdcTheme.typography.heading1,
                        color = CdcTheme.color.contentPrimary
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = pluralStringResource(
                            R.plurals.hobbies_count,
                            hobbies.size,
                            hobbies.size
                        ),
                        style = CdcTheme.typography.body,
                        color = CdcTheme.color.contentSecondary
                    )
                }
                Spacer(modifier = Modifier.width(16.dp))
                SecondaryButton(
                    text = stringResource(R.string.add_more_button),
                    onClick = onSelectMoreHobbiesClick
                )
            }
        }

        // List of hobbies
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(
                start = 20.dp,
                top = 20.dp,
                end = 20.dp,
                bottom = 20.dp + WindowInsets.navigationBars.asPaddingValues().calculateBottomPadding()
            ),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(
                items = hobbies,
                key = { it.name }
            ) { hobby ->
                HobbyCard(hobby = hobby)
            }
        }
    }
}

@Composable
private fun HobbyCard(hobby: HobbyUiModel) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(CdcTheme.color.backgroundSurfacePrimary)
            .padding(20.dp)
    ) {
        Text(
            text = hobby.displayName.resolveCompose(),
            style = CdcTheme.typography.bodyEmphasis,
            color = CdcTheme.color.contentPrimary
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = hobby.numberOfSelections.resolveCompose(),
            style = CdcTheme.typography.subtitle,
            color = CdcTheme.color.contentTertiary
        )
    }
}

