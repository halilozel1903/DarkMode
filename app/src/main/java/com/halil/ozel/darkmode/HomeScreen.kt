package com.halil.ozel.darkmode

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun HomeScreen(selected: ThemeMode, onSelect: (ThemeMode) -> Unit) {
    Scaffold { padding ->
        Column(
            Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(padding).padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp),
        ) {
            Hero(selected)
            Text(
                stringResource(R.string.choose_theme),
                Modifier.semantics { heading() },
                style = MaterialTheme.typography.titleLarge,
            )
            Column(Modifier.selectableGroup(), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                ThemeMode.entries.forEach {
                    ThemeOption(it, selected = it == selected, onClick = { onSelect(it) })
                }
            }
        }
    }
}

@Composable
private fun Hero(selected: ThemeMode) {
    val colors = MaterialTheme.colorScheme
    Column(
        Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(32.dp))
            .background(Brush.linearGradient(listOf(colors.primaryContainer, colors.tertiaryContainer)))
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        ThemeIcon(selected.icon, size = 58, color = colors.onPrimaryContainer)
        Text(
            stringResource(R.string.headline),
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            color = colors.onPrimaryContainer,
        )
        Text(stringResource(R.string.subtitle), style = MaterialTheme.typography.bodyLarge, color = colors.onPrimaryContainer)
        Text(
            stringResource(R.string.active_theme, stringResource(selected.label)),
            style = MaterialTheme.typography.titleMedium,
            color = colors.onPrimaryContainer,
        )
    }
}

@Composable
private fun ThemeOption(mode: ThemeMode, selected: Boolean, onClick: () -> Unit) {
    val colors = MaterialTheme.colorScheme
    val container by animateColorAsState(if (selected) colors.primaryContainer else colors.surfaceContainer)
    val content = if (selected) colors.onPrimaryContainer else colors.onSurface
    Row(
        Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(24.dp))
            .background(container)
            // One element for TalkBack: the whole row is the radio button.
            .selectable(selected, role = Role.RadioButton, onClick = onClick)
            .padding(16.dp),
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        ThemeIcon(mode.icon, size = 44, color = content)
        Column(Modifier.weight(1f)) {
            Text(stringResource(mode.label), color = content, fontWeight = FontWeight.Bold)
            Text(stringResource(mode.info), color = content, style = MaterialTheme.typography.bodyMedium)
        }
        RadioButton(
            selected,
            onClick = null,
            colors = RadioButtonDefaults.colors(selectedColor = content),
        )
    }
}

@Composable
private fun ThemeIcon(icon: Int, size: Int, color: Color) {
    Icon(
        painterResource(icon),
        contentDescription = null,
        Modifier.size(size.dp).background(color.copy(alpha = 0.14f), CircleShape).padding((size / 4).dp),
        tint = color,
    )
}

@Preview
@Composable
private fun LightPreview() = DarkModeTheme(dark = false) { HomeScreen(ThemeMode.Light, onSelect = {}) }

@Preview
@Composable
private fun DarkPreview() = DarkModeTheme(dark = true) { HomeScreen(ThemeMode.Dark, onSelect = {}) }
