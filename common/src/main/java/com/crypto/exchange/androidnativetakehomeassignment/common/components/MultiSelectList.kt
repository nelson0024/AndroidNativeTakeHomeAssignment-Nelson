package com.crypto.exchange.androidnativetakehomeassignment.common.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.crypto.exchange.androidnativetakehomeassignment.core.model.StringResource
import com.crypto.exchange.androidnativetakehomeassignment.core.theme.CdcTheme
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check

@Composable
fun <T> MultiSelectList(
    items: List<T>,
    keyOf: (T) -> String,
    titleOf: (T) -> StringResource,
    subtitleOf: (T) -> StringResource?,
    selectedKeys: Set<String>,
    onToggle: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(
            items = items,
            key = { keyOf(it) }
        ) { item ->
            val key = keyOf(item)
            val isSelected = selectedKeys.contains(key)
            MultiSelectRow(
                title = titleOf(item),
                subtitle = subtitleOf(item),
                selected = isSelected,
                onClick = { onToggle(key) }
            )
        }
    }
}

@Composable
private fun MultiSelectRow(
    title: StringResource,
    subtitle: StringResource?,
    selected: Boolean,
    onClick: () -> Unit,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(CdcTheme.color.backgroundSurfacePrimary)
            .clickable(onClick = onClick)
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(
            modifier = Modifier.weight(1f)
        ) {
            Text(
                text = title.resolveCompose(),
                style = CdcTheme.typography.bodyEmphasis,
                color = CdcTheme.color.contentPrimary
            )
            if (subtitle != null) {
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = subtitle.resolveCompose(),
                    style = CdcTheme.typography.subtitle,
                    color = CdcTheme.color.contentTertiary
                )
            }
        }
        RoundCheckbox(
            checked = selected,
            onToggle = onClick
        )
    }
}

@Composable
private fun RoundCheckbox(
    checked: Boolean,
    onToggle: () -> Unit,
) {
    val borderColor = if (checked) CdcTheme.color.borderStatusActive else CdcTheme.color.borderSurfaceDefault
    val fillColor = if (checked) CdcTheme.color.contentActive else CdcTheme.color.commonDark
    Surface(
        modifier = Modifier
            .size(24.dp)
            .clip(CircleShape)
            .clickable { onToggle() },
        shape = CircleShape,
        color = fillColor,
        border = BorderStroke(2.dp, borderColor)
    ) {
        if (checked) {
            Box(contentAlignment = Alignment.Center) {
                Icon(
                    modifier = Modifier.size(16.dp),
                    imageVector = Icons.Filled.Check,
                    contentDescription = null,
                )
            }
        }
    }
}