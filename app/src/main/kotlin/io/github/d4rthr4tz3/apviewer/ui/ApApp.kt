package io.github.d4rthr4tz3.apviewer.ui

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.saveable.rememberSaveableStateHolder
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner
import androidx.lifecycle.viewmodel.compose.viewModel
import io.github.d4rthr4tz3.apviewer.ui.feed.FeedRoute
import io.github.d4rthr4tz3.apviewer.ui.multiworld.MultiworldEditScreen
import io.github.d4rthr4tz3.apviewer.ui.multiworld.MultiworldEditViewModel
import io.github.d4rthr4tz3.apviewer.ui.navigation.Destination
import io.github.d4rthr4tz3.apviewer.ui.navigation.NavEntry
import io.github.d4rthr4tz3.apviewer.ui.navigation.Navigator
import io.github.d4rthr4tz3.apviewer.ui.overview.OverviewRoute
import io.github.d4rthr4tz3.apviewer.ui.settings.SettingsRoute
import io.github.d4rthr4tz3.apviewer.ui.slot.SlotSettingsScreen

/** Widest a list or form is drawn; on wider windows it is centered instead of stretched. */
private val FormMaxWidth = 600.dp

/**
 * Root of the app: shows the screen on top of the back stack. [openFeed] names a multiworld whose
 * feed to open on top of the overview, for example from a notification; [onFeedOpened] confirms it.
 */
@Composable
fun ApApp(
    openFeed: String? = null,
    onFeedOpened: () -> Unit = {},
    navigator: Navigator = viewModel(),
) {
    LaunchedEffect(openFeed) {
        if (openFeed == null) return@LaunchedEffect
        while (navigator.pop()) Unit
        navigator.push(Destination.Feed(openFeed))
        onFeedOpened()
    }
    val entry = navigator.current
    val stateHolder = rememberSaveableStateHolder()
    BackHandler(enabled = navigator.stack.size > 1) { navigator.pop() }
    // A surface sets the content color, so text without an explicit color is readable too.
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background,
        contentColor = MaterialTheme.colorScheme.onBackground,
    ) {
        Box(modifier = Modifier.fillMaxSize().safeDrawingPadding()) {
            stateHolder.SaveableStateProvider(entry.id) {
                CompositionLocalProvider(LocalViewModelStoreOwner provides entry) {
                    Screen(entry = entry, navigator = navigator)
                }
            }
        }
    }
}

/**
 * Limits [content] to [maxWidth] and centers it. The feed is not limited: its hints table uses
 * the whole width of a landscape window.
 */
@Composable
private fun CenteredColumn(maxWidth: Dp = FormMaxWidth, content: @Composable () -> Unit) {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        Box(modifier = Modifier.widthIn(max = maxWidth).fillMaxHeight()) { content() }
    }
}

@Composable
private fun Screen(entry: NavEntry, navigator: Navigator) {
    when (val destination = entry.destination) {
        Destination.Overview -> CenteredColumn {
            OverviewRoute(
                onOpenFeed = { navigator.push(Destination.Feed(it)) },
                onAddMultiworld = { navigator.push(Destination.MultiworldEdit(null)) },
                onOpenSettings = { navigator.push(Destination.Settings) },
            )
        }

        is Destination.Feed -> FeedRoute(
            multiworldId = destination.multiworldId,
            onBack = { navigator.pop() },
            onEdit = { navigator.push(Destination.MultiworldEdit(destination.multiworldId)) },
        )

        is Destination.MultiworldEdit -> {
            val viewModel = containerViewModel(owner = entry) {
                MultiworldEditViewModel(it, destination.multiworldId)
            }
            CenteredColumn {
                MultiworldEditScreen(
                    viewModel = viewModel,
                    onClose = { navigator.pop() },
                    onSaved = {
                        if (viewModel.isNew) {
                            navigator.replace(Destination.Feed(viewModel.id))
                        } else {
                            navigator.pop()
                        }
                    },
                    onRemoved = {
                        while (navigator.current.destination != Destination.Overview) {
                            navigator.pop()
                        }
                    },
                    onOpenSlot = { index ->
                        navigator.push(Destination.SlotSettings(index), parent = entry)
                    },
                )
            }
        }

        is Destination.SlotSettings -> {
            val parent = checkNotNull(entry.parent) { "Slot settings need the multiworld draft" }
            val parentDestination = parent.destination as Destination.MultiworldEdit
            val viewModel = containerViewModel(owner = parent) {
                MultiworldEditViewModel(it, parentDestination.multiworldId)
            }
            CenteredColumn {
                SlotSettingsScreen(
                    viewModel = viewModel,
                    slotIndex = destination.slotIndex,
                    onBack = { navigator.pop() },
                )
            }
        }

        Destination.Settings -> CenteredColumn { SettingsRoute(onBack = { navigator.pop() }) }
    }
}
