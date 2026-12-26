package com.example.ui.components

import android.content.Context
import android.text.format.DateFormat
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.snapping.rememberSnapFlingBehavior
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material3.BasicAlertDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TimePicker
import androidx.compose.material3.rememberTimePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.DialogProperties
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.launch
import kotlin.math.abs

private const val TIME_PICKER_PREFS = "vigil_ui_prefs"
private const val KEY_TIME_PICKER_STYLE = "preferred_time_picker_style"

enum class VigilTimePickerMode(val storageKey: String) {
    CLOCK("clock"),
    WHEEL("wheel");

    companion object {
        fun load(context: Context): VigilTimePickerMode {
            val raw = context.getSharedPreferences(TIME_PICKER_PREFS, Context.MODE_PRIVATE)
                .getString(KEY_TIME_PICKER_STYLE, CLOCK.storageKey)
            return entries.firstOrNull { it.storageKey == raw } ?: CLOCK
        }

        fun save(context: Context, mode: VigilTimePickerMode) {
            context.getSharedPreferences(TIME_PICKER_PREFS, Context.MODE_PRIVATE)
                .edit()
                .putString(KEY_TIME_PICKER_STYLE, mode.storageKey)
                .apply()
        }
    }
}

/**
 * Unified dual-mode time picker dialog following Material 3's compact layout:
 * a small Clock / Slot-Wheel icon toggle sits in the bottom-left corner across
 * from Cancel and Set Time, saving space and remembering the preferred mode.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun VigilTimePickerDialog(
    title: String,
    initialHour: Int,
    initialMinute: Int,
    confirmLabel: String = "Set Time",
    onConfirm: (hour24: Int, minute: Int) -> Unit,
    onDismiss: () -> Unit,
) {
    val context = LocalContext.current
    val is24Hour = remember(context) { DateFormat.is24HourFormat(context) }
    var mode by remember { mutableStateOf(VigilTimePickerMode.load(context)) }
    var selectedHour24 by remember(initialHour, initialMinute) {
        mutableIntStateOf(initialHour.coerceIn(0, 23))
    }
    var selectedMinute by remember(initialHour, initialMinute) {
        mutableIntStateOf(initialMinute.coerceIn(0, 59))
    }

    BasicAlertDialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false),
    ) {
        Surface(
            shape = RoundedCornerShape(28.dp),
            color = MaterialTheme.colorScheme.surfaceContainerHigh,
            tonalElevation = 6.dp,
            modifier = Modifier
                .padding(horizontal = 24.dp)
                .fillMaxWidth()
                .widthIn(max = 360.dp)
                .wrapContentHeight(),
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 24.dp, end = 24.dp, top = 24.dp, bottom = 14.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 16.dp),
                )

                AnimatedContent(
                    targetState = mode,
                    transitionSpec = { fadeIn() togetherWith fadeOut() },
                    label = "time_picker_mode_transition",
                ) { activeMode ->
                    when (activeMode) {
                        VigilTimePickerMode.CLOCK -> ClockDialPickerContent(
                            hour24 = selectedHour24,
                            minute = selectedMinute,
                            is24Hour = is24Hour,
                            onTimeChanged = { h, m ->
                                selectedHour24 = h
                                selectedMinute = m
                            },
                        )
                        VigilTimePickerMode.WHEEL -> ClassicWheelTimePickerContent(
                            hour24 = selectedHour24,
                            minute = selectedMinute,
                            is24Hour = is24Hour,
                            onTimeChanged = { h, m ->
                                selectedHour24 = h
                                selectedMinute = m
                            },
                        )
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                // Compact M3 action bar: small mode-toggle icon in bottom-left, Cancel/Set Time on right
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    val isClock = mode == VigilTimePickerMode.CLOCK
                    val toggleDesc = if (isClock) "Switch to wheel picker" else "Switch to clock dial"
                    IconButton(
                        onClick = {
                            val next = if (isClock) VigilTimePickerMode.WHEEL else VigilTimePickerMode.CLOCK
                            mode = next
                            VigilTimePickerMode.save(context, next)
                        },
                        modifier = Modifier
                            .testTag("time_picker_mode_toggle")
                            .semantics { contentDescription = toggleDesc },
                    ) {
                        if (isClock) {
                            SlotWheelIcon(
                                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.size(22.dp),
                            )
                        } else {
                            Icon(
                                imageVector = Icons.Rounded.Schedule,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.size(22.dp),
                            )
                        }
                    }

                    Spacer(modifier = Modifier.weight(1f))

                    TextButton(
                        onClick = onDismiss,
                        modifier = Modifier.testTag("time_picker_cancel_button"),
                    ) {
                        Text("Cancel")
                    }
                    TextButton(
                        onClick = { onConfirm(selectedHour24, selectedMinute) },
                        modifier = Modifier.testTag("time_picker_confirm_button"),
                    ) {
                        Text(confirmLabel, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}

/** Crisp 3-band roller icon suggesting the classic alarm slot-wheel time picker. */
@Composable
private fun SlotWheelIcon(
    tint: Color,
    modifier: Modifier = Modifier,
) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        val strokePx = w * 0.08f
        // Center highlighted slot pill
        drawRoundRect(
            color = tint,
            topLeft = Offset(w * 0.12f, h * 0.36f),
            size = Size(w * 0.76f, h * 0.28f),
            cornerRadius = CornerRadius(w * 0.10f, w * 0.10f),
            style = Stroke(width = strokePx),
        )
        // Center tick bars (two digits side-by-side)
        drawRoundRect(
            color = tint,
            topLeft = Offset(w * 0.26f, h * 0.455f),
            size = Size(w * 0.18f, h * 0.09f),
            cornerRadius = CornerRadius(w * 0.04f, w * 0.04f),
        )
        drawRoundRect(
            color = tint,
            topLeft = Offset(w * 0.56f, h * 0.455f),
            size = Size(w * 0.18f, h * 0.09f),
            cornerRadius = CornerRadius(w * 0.04f, w * 0.04f),
        )
        // Top faded wheel row bars
        drawRoundRect(
            color = tint.copy(alpha = 0.42f),
            topLeft = Offset(w * 0.24f, h * 0.15f),
            size = Size(w * 0.20f, h * 0.085f),
            cornerRadius = CornerRadius(w * 0.04f, w * 0.04f),
        )
        drawRoundRect(
            color = tint.copy(alpha = 0.42f),
            topLeft = Offset(w * 0.56f, h * 0.15f),
            size = Size(w * 0.20f, h * 0.085f),
            cornerRadius = CornerRadius(w * 0.04f, w * 0.04f),
        )
        // Bottom faded wheel row bars
        drawRoundRect(
            color = tint.copy(alpha = 0.42f),
            topLeft = Offset(w * 0.24f, h * 0.765f),
            size = Size(w * 0.20f, h * 0.085f),
            cornerRadius = CornerRadius(w * 0.04f, w * 0.04f),
        )
        drawRoundRect(
            color = tint.copy(alpha = 0.42f),
            topLeft = Offset(w * 0.56f, h * 0.765f),
            size = Size(w * 0.20f, h * 0.085f),
            cornerRadius = CornerRadius(w * 0.04f, w * 0.04f),
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun ClockDialPickerContent(
    hour24: Int,
    minute: Int,
    is24Hour: Boolean,
    onTimeChanged: (hour24: Int, minute: Int) -> Unit,
) {
    val tpState = rememberTimePickerState(
        initialHour = hour24,
        initialMinute = minute,
        is24Hour = is24Hour,
    )
    LaunchedEffect(tpState) {
        snapshotFlow { tpState.hour to tpState.minute }
            .distinctUntilChanged()
            .collect { (h, m) -> onTimeChanged(h, m) }
    }
    Box(
        modifier = Modifier.fillMaxWidth(),
        contentAlignment = Alignment.Center,
    ) {
        TimePicker(state = tpState)
    }
}

@Composable
private fun ClassicWheelTimePickerContent(
    hour24: Int,
    minute: Int,
    is24Hour: Boolean,
    onTimeChanged: (hour24: Int, minute: Int) -> Unit,
) {
    val itemHeight = 44.dp
    val wheelHeight = itemHeight * 5
    val fadeSurface = MaterialTheme.colorScheme.surfaceContainerHigh

    val hours = remember(is24Hour) {
        if (is24Hour) (0..23).map { it.toString().padStart(2, '0') }
        else (1..12).map { it.toString().padStart(2, '0') }
    }
    val minutes = remember {
        (0..59).map { it.toString().padStart(2, '0') }
    }
    val periods = remember { listOf("AM", "PM") }

    var currentHourIndex by remember(is24Hour) {
        val initIdx = if (is24Hour) hour24 else {
            val h12 = when {
                hour24 == 0 -> 12
                hour24 > 12 -> hour24 - 12
                else -> hour24
            }
            h12 - 1
        }
        mutableIntStateOf(initIdx)
    }
    var currentMinuteIndex by remember { mutableIntStateOf(minute) }
    var currentPeriodIndex by remember { mutableIntStateOf(if (hour24 >= 12) 1 else 0) }

    val emitTime: (Int, Int, Int) -> Unit = { hIdx, mIdx, pIdx ->
        val nextHour24 = if (is24Hour) {
            hIdx.coerceIn(0, 23)
        } else {
            val h12 = (hIdx.coerceIn(0, 11)) + 1
            when {
                pIdx == 0 && h12 == 12 -> 0
                pIdx == 0 -> h12
                h12 == 12 -> 12
                else -> h12 + 12
            }
        }
        onTimeChanged(nextHour24, mIdx.coerceIn(0, 59))
    }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(wheelHeight)
            .clip(RoundedCornerShape(18.dp))
            .background(fadeSurface),
        contentAlignment = Alignment.Center,
    ) {
        // Center highlighted "slot machine" selection band
        Surface(
            shape = RoundedCornerShape(12.dp),
            color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.72f),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.secondary.copy(alpha = 0.35f)),
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp)
                .height(itemHeight),
        ) {}

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center,
        ) {
            WheelColumn(
                items = hours,
                selectedIndex = currentHourIndex,
                infinite = true,
                itemHeight = itemHeight,
                testTag = "time_wheel_hour",
                onValueSelected = { idx ->
                    currentHourIndex = idx
                    emitTime(idx, currentMinuteIndex, currentPeriodIndex)
                },
                modifier = Modifier.weight(1f),
            )

            Text(
                text = ":",
                style = MaterialTheme.typography.headlineMedium.copy(
                    fontWeight = FontWeight.Bold,
                    fontFeatureSettings = "tnum",
                ),
                color = MaterialTheme.colorScheme.onSecondaryContainer,
                modifier = Modifier.padding(horizontal = 2.dp),
            )

            WheelColumn(
                items = minutes,
                selectedIndex = currentMinuteIndex,
                infinite = true,
                itemHeight = itemHeight,
                testTag = "time_wheel_minute",
                onValueSelected = { idx ->
                    currentMinuteIndex = idx
                    emitTime(currentHourIndex, idx, currentPeriodIndex)
                },
                modifier = Modifier.weight(1f),
            )

            if (!is24Hour) {
                Spacer(modifier = Modifier.width(6.dp))
                WheelColumn(
                    items = periods,
                    selectedIndex = currentPeriodIndex,
                    infinite = false,
                    itemHeight = itemHeight,
                    testTag = "time_wheel_period",
                    onValueSelected = { idx ->
                        currentPeriodIndex = idx
                        emitTime(currentHourIndex, currentMinuteIndex, idx)
                    },
                    modifier = Modifier.width(72.dp),
                )
            }
        }

        // Top & bottom fade masks for drum depth
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(itemHeight * 1.9f)
                .align(Alignment.TopCenter)
                .background(
                    Brush.verticalGradient(
                        colors = listOf(fadeSurface, fadeSurface.copy(alpha = 0f)),
                    )
                ),
        )
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(itemHeight * 1.9f)
                .align(Alignment.BottomCenter)
                .background(
                    Brush.verticalGradient(
                        colors = listOf(fadeSurface.copy(alpha = 0f), fadeSurface),
                    )
                ),
        )
    }
}

@Composable
private fun WheelColumn(
    items: List<String>,
    selectedIndex: Int,
    infinite: Boolean,
    itemHeight: androidx.compose.ui.unit.Dp,
    testTag: String,
    onValueSelected: (Int) -> Unit,
    modifier: Modifier = Modifier,
) {
    val count = items.size
    val virtualCount = if (infinite) count * 400 else count
    val baseLoopOffset = remember(count, infinite) {
        if (infinite) {
            val mid = virtualCount / 2
            mid - (mid % count)
        } else 0
    }
    val initialVirtualIndex = remember(count, infinite) {
        baseLoopOffset + selectedIndex.coerceIn(0, (count - 1).coerceAtLeast(0))
    }

    val listState = rememberLazyListState(initialFirstVisibleItemIndex = initialVirtualIndex)
    val flingBehavior = rememberSnapFlingBehavior(lazyListState = listState)
    val scope = rememberCoroutineScope()
    val haptic = LocalHapticFeedback.current

    val centeredVirtualIndex by remember {
        derivedStateOf {
            val info = listState.layoutInfo
            val visible = info.visibleItemsInfo
            if (visible.isEmpty()) return@derivedStateOf initialVirtualIndex
            val viewportCenter = info.viewportStartOffset + (info.viewportEndOffset - info.viewportStartOffset) / 2
            visible.minByOrNull { abs((it.offset + it.size / 2) - viewportCenter) }?.index
                ?: initialVirtualIndex
        }
    }

    var lastEmitted by remember { mutableIntStateOf(selectedIndex.coerceIn(0, (count - 1).coerceAtLeast(0))) }
    var initialized by remember { mutableStateOf(false) }

    LaunchedEffect(listState) {
        snapshotFlow { centeredVirtualIndex }
            .distinctUntilChanged()
            .collect { vIdx ->
                val logical = ((vIdx % count) + count) % count
                if (!initialized) {
                    initialized = true
                    lastEmitted = logical
                    return@collect
                }
                if (logical != lastEmitted) {
                    lastEmitted = logical
                    haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                    onValueSelected(logical)
                }
            }
    }

    LazyColumn(
        state = listState,
        flingBehavior = flingBehavior,
        contentPadding = PaddingValues(vertical = itemHeight * 2),
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
            .height(itemHeight * 5)
            .testTag(testTag),
    ) {
        items(virtualCount) { vIdx ->
            val logical = ((vIdx % count) + count) % count
            val distance = abs(vIdx - centeredVirtualIndex)
            val isCentered = distance == 0
            val textAlpha = when (distance) {
                0 -> 1f
                1 -> 0.50f
                else -> 0.24f
            }
            val textSize = when (distance) {
                0 -> 26.sp
                1 -> 20.sp
                else -> 16.sp
            }
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(itemHeight)
                    .clickable {
                        scope.launch { listState.animateScrollToItem(vIdx) }
                    },
            ) {
                Text(
                    text = items[logical],
                    textAlign = TextAlign.Center,
                    style = MaterialTheme.typography.headlineMedium.copy(
                        fontSize = textSize,
                        fontWeight = if (isCentered) FontWeight.Bold else FontWeight.Medium,
                        fontFeatureSettings = "tnum",
                    ),
                    color = if (isCentered) {
                        MaterialTheme.colorScheme.onSecondaryContainer
                    } else {
                        MaterialTheme.colorScheme.onSurface
                    },
                    modifier = Modifier.alpha(textAlpha),
                )
            }
        }
    }
}
