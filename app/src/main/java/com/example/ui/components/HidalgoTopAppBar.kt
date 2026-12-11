package com.example.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Landscape
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.ui.navigation.DescubreHidalgoScreen

/**
 * TopAppBar personalizado estilo Woof con botón de retroceso dinámico,
 * botón para compartir recomendaciones (Intent.ACTION_SEND) y Easter Egg de 7 toques.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HidalgoTopAppBar(
    currentScreen: DescubreHidalgoScreen,
    canNavigateBack: Boolean,
    onNavigateUp: () -> Unit,
    onShareClick: () -> Unit,
    onEasterEggTriggered: () -> Unit,
    modifier: Modifier = Modifier
) {
    var titleTapCount by remember { mutableIntStateOf(0) }
    val titleInteractionSource = remember { MutableInteractionSource() }

    TopAppBar(
        modifier = modifier,
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = MaterialTheme.colorScheme.surface,
            titleContentColor = MaterialTheme.colorScheme.onSurface,
            navigationIconContentColor = MaterialTheme.colorScheme.primary,
            actionIconContentColor = MaterialTheme.colorScheme.primary
        ),
        navigationIcon = {
            if (canNavigateBack) {
                IconButton(
                    onClick = onNavigateUp,
                    modifier = Modifier.testTag("top_bar_back_button")
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = stringResource(R.string.action_back)
                    )
                }
            }
        },
        title = {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier
                    .then(
                        if (currentScreen == DescubreHidalgoScreen.Inicio) {
                            Modifier.clickable(
                                interactionSource = titleInteractionSource,
                                indication = null
                            ) {
                                titleTapCount++
                                if (titleTapCount >= 7) {
                                    titleTapCount = 0
                                    onEasterEggTriggered()
                                }
                            }
                        } else {
                            Modifier
                        }
                    )
                    .padding(vertical = 4.dp)
                    .testTag("top_bar_title")
            ) {
                if (currentScreen == DescubreHidalgoScreen.Inicio) {
                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = MaterialTheme.colorScheme.primaryContainer,
                        modifier = Modifier.size(34.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Landscape,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onPrimaryContainer,
                            modifier = Modifier.padding(6.dp)
                        )
                    }
                }
                Text(
                    text = stringResource(currentScreen.titleRes),
                    style = MaterialTheme.typography.titleLarge,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        },
        actions = {
            IconButton(
                onClick = onShareClick,
                modifier = Modifier.testTag("top_bar_share_button")
            ) {
                Icon(
                    imageVector = Icons.Filled.Share,
                    contentDescription = stringResource(R.string.action_share)
                )
            }
        }
    )
}
