package com.example.lumaglass.ui

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.spring
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.ArrowForward
import androidx.compose.material.icons.rounded.DarkMode
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.LightMode
import androidx.compose.material.icons.rounded.MusicNote
import androidx.compose.material.icons.rounded.NotificationsNone
import androidx.compose.material.icons.rounded.Waves
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun GlassHomeScreen(
    model: GlassViewModel,
    darkTheme: Boolean = model.darkTheme ?: false
) {
    BackHandler(model.detailsVisible) { model.hideDetails() }
    val colors = MaterialTheme.colorScheme
    Box(Modifier.fillMaxSize().background(colors.background)) {
        // Soft blurred color fields create depth without expensive per-frame rendering.
        Box(Modifier.align(Alignment.TopEnd).padding(top = 40.dp, end = 14.dp).size(220.dp)
            .blur(65.dp).background(Color(0x777D7CFF), CircleShape))
        Box(Modifier.align(Alignment.CenterStart).padding(start = 4.dp).size(180.dp)
            .blur(70.dp).background(Color(0x6657CFC1), CircleShape))

        Column(
            Modifier.fillMaxSize().verticalScroll(rememberScrollState())
                .padding(horizontal = 22.dp)
                .padding(top = 54.dp, bottom = 112.dp + WindowInsets.navigationBars.asPaddingValues().calculateBottomPadding()),
            verticalArrangement = Arrangement.spacedBy(22.dp)
        ) {
            Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                Column(Modifier.weight(1f)) {
                    Text("MONDAY, OCTOBER 21", style = MaterialTheme.typography.labelMedium,
                        color = colors.onSurfaceVariant, letterSpacing = 1.4.sp)
                    Text("Good morning", style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.SemiBold, color = colors.onSurface)
                }
                GlassIconButton(onClick = { model.toggleTheme(darkTheme) }) {
                    Icon(if (darkTheme) Icons.Rounded.LightMode else Icons.Rounded.DarkMode,
                        contentDescription = "Сменить тему", tint = colors.onSurface)
                }
                Spacer(Modifier.width(10.dp))
                GlassIconButton(onClick = {}) {
                    Icon(Icons.Rounded.NotificationsNone, contentDescription = "Уведомления", tint = colors.onSurface)
                }
            }

            GlassPanel(Modifier.fillMaxWidth().height(216.dp)) {
                Box(Modifier.fillMaxSize().background(
                    Brush.linearGradient(listOf(Color(0xFF8788E8), Color(0xFF5BBDB3), Color(0xFF8DC8D8))),
                    RoundedCornerShape(28.dp)))
                Column(Modifier.fillMaxSize().padding(24.dp), verticalArrangement = Arrangement.SpaceBetween) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Rounded.Waves, null, tint = Color.White)
                        Spacer(Modifier.width(8.dp))
                        Text("YOUR SPACE", color = Color.White.copy(alpha = .9f), letterSpacing = 1.7.sp,
                            style = MaterialTheme.typography.labelMedium)
                    }
                    Column {
                        Text("Make room\nfor what matters.", color = Color.White,
                            fontSize = 29.sp, lineHeight = 35.sp, fontWeight = FontWeight.Medium)
                        Spacer(Modifier.height(12.dp))
                        Text("A little calm goes a long way.", color = Color.White.copy(alpha = .82f))
                    }
                }
            }

            Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                Text("Your moments", Modifier.weight(1f), style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.SemiBold, color = colors.onSurface)
                Text("See all  →", color = colors.primary, style = MaterialTheme.typography.labelLarge)
            }
            AnimatedContent(
                targetState = model.selectedTab,
                transitionSpec = {
                    (fadeIn(animationSpec = spring()) + slideInVertically { it / 3 }) togetherWith
                        (fadeOut(animationSpec = spring()) + slideOutVertically { -it / 3 })
                },
                label = "moment-card"
            ) { selectedTab ->
                MomentCard(
                modifier = Modifier.fillMaxWidth().pointerInput(model.selectedTab) {
                    var drag by mutableFloatStateOf(0f)
                    detectHorizontalDragGestures(onHorizontalDrag = { _, amount -> drag += amount },
                        onDragEnd = {
                            if (drag < -45f) model.selectTab(model.selectedTab + 1)
                            if (drag > 45f) model.selectTab(model.selectedTab - 1)
                            drag = 0f
                        })
                },
                index = selectedTab,
                onClick = model::showDetails
                )
            }
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.align(Alignment.CenterHorizontally)) {
                repeat(3) { i -> Box(Modifier.size(if (i == model.selectedTab) 20.dp else 6.dp, 6.dp)
                    .clip(CircleShape).background(if (i == model.selectedTab) colors.primary else colors.onSurface.copy(alpha = .18f))) }
            }
            Text("A softer rhythm", style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.SemiBold, color = colors.onSurface)
            GlassPanel(Modifier.fillMaxWidth()) {
                Row(Modifier.padding(18.dp), verticalAlignment = Alignment.CenterVertically) {
                    Box(Modifier.size(48.dp).clip(RoundedCornerShape(16.dp)).background(colors.primary.copy(.13f)), Alignment.Center) {
                        Icon(Icons.Rounded.MusicNote, null, tint = colors.primary)
                    }
                    Column(Modifier.weight(1f).padding(start = 14.dp)) {
                        Text("Quiet focus", fontWeight = FontWeight.Medium, color = colors.onSurface)
                        Text("A playlist for a clear mind", color = colors.onSurfaceVariant, style = MaterialTheme.typography.bodySmall)
                    }
                    Icon(Icons.Rounded.ArrowForward, null, tint = colors.onSurfaceVariant)
                }
            }
        }

        GlassPanel(Modifier.align(Alignment.BottomCenter).fillMaxWidth().padding(horizontal = 26.dp)
            .padding(bottom = 20.dp + WindowInsets.navigationBars.asPaddingValues().calculateBottomPadding())) {
            Row(Modifier.fillMaxWidth().padding(horizontal = 18.dp, vertical = 13.dp),
                horizontalArrangement = Arrangement.SpaceAround, verticalAlignment = Alignment.CenterVertically) {
                repeat(3) { i ->
                    val selected = i == model.selectedTab
                    Column(Modifier.clip(RoundedCornerShape(18.dp)).clickable { model.selectTab(i) }.padding(horizontal = 15.dp, vertical = 4.dp),
                        horizontalAlignment = Alignment.CenterHorizontally) {
                        Icon(if (i == 0) Icons.Rounded.Home else if (i == 1) Icons.Rounded.Waves else Icons.Rounded.MusicNote,
                            contentDescription = listOf("Главная", "Моменты", "Музыка")[i],
                            tint = if (selected) colors.primary else colors.onSurfaceVariant)
                        Text(listOf("Home", "Moments", "Sounds")[i], fontSize = 10.sp,
                            color = if (selected) colors.primary else colors.onSurfaceVariant)
                    }
                }
            }
        }

        AnimatedVisibility(visible = model.detailsVisible, modifier = Modifier.align(Alignment.BottomCenter),
            enter = fadeIn() + slideInVertically(initialOffsetY = { it }, animationSpec = spring()),
            exit = fadeOut() + slideOutVertically(targetOffsetY = { it }, animationSpec = spring())) {
            Box(Modifier.fillMaxSize().background(Color.Black.copy(alpha = .28f)).clickable { model.hideDetails() },
                contentAlignment = Alignment.BottomCenter) {
                GlassPanel(Modifier.fillMaxWidth().clickable(enabled = false) {}.padding(0.dp)) {
                    Column(Modifier.fillMaxWidth().padding(28.dp).padding(bottom = 25.dp)) {
                        Box(Modifier.width(38.dp).height(4.dp).clip(CircleShape).background(colors.onSurface.copy(.25f)).align(Alignment.CenterHorizontally))
                        Spacer(Modifier.height(26.dp))
                        Text(momentTitle(model.selectedTab), style = MaterialTheme.typography.headlineSmall,
                            fontWeight = FontWeight.SemiBold, color = colors.onSurface)
                        Spacer(Modifier.height(10.dp))
                        Text("Take a breath. Let the noise settle, and give yourself a moment to be here.",
                            color = colors.onSurfaceVariant, style = MaterialTheme.typography.bodyLarge)
                        Spacer(Modifier.height(26.dp))
                        Text("DONE", Modifier.align(Alignment.End).clip(CircleShape).clickable { model.hideDetails() }
                            .background(colors.primary.copy(.14f)).padding(horizontal = 22.dp, vertical = 12.dp),
                            color = colors.primary, fontWeight = FontWeight.SemiBold, letterSpacing = 1.sp)
                    }
                }
            }
        }
    }
}

@Composable
private fun GlassPanel(modifier: Modifier = Modifier, content: @Composable () -> Unit) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(28.dp),
        color = MaterialTheme.colorScheme.surface.copy(alpha = .74f),
        border = BorderStroke(
            1.dp,
            MaterialTheme.colorScheme.onSurface.copy(alpha = .10f)
        ),
        tonalElevation = 2.dp,
        shadowElevation = 8.dp
    ) { Box { content() } }
}

@Composable
private fun GlassIconButton(onClick: () -> Unit, content: @Composable () -> Unit) {
    Surface(modifier = Modifier.size(44.dp).clip(CircleShape).clickable(onClick = onClick),
        shape = CircleShape, color = MaterialTheme.colorScheme.surface.copy(alpha = .72f), shadowElevation = 4.dp) {
        Box(contentAlignment = Alignment.Center) { content() }
    }
}

@Composable
private fun MomentCard(modifier: Modifier, index: Int, onClick: () -> Unit) {
    val colors = MaterialTheme.colorScheme
    val titles = listOf("A moment of\nstillness", "Find your\nnext small joy", "Breathe in,\nlet go")
    val tags = listOf("MINDFULNESS · 4 MIN", "DAILY INTENTION", "RESET · 2 MIN")
    GlassPanel(modifier.clip(RoundedCornerShape(25.dp)).clickable(onClick = onClick)) {
        Row(Modifier.fillMaxWidth().padding(20.dp), verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) {
                Text(tags[index], color = colors.primary, style = MaterialTheme.typography.labelSmall, letterSpacing = 1.sp)
                Spacer(Modifier.height(10.dp))
                Text(titles[index], color = colors.onSurface, style = MaterialTheme.typography.titleLarge, lineHeight = 28.sp, fontWeight = FontWeight.Medium)
                Spacer(Modifier.height(8.dp))
                Text("A pause, just for you", color = colors.onSurfaceVariant, style = MaterialTheme.typography.bodySmall)
            }
            Box(Modifier.size(70.dp).clip(RoundedCornerShape(23.dp)).background(
                Brush.linearGradient(listOf(Color(0xFFB9A9EA), Color(0xFF8DD0C5)))), Alignment.Center) {
                Icon(Icons.Rounded.Waves, null, tint = Color.White, modifier = Modifier.size(35.dp))
            }
        }
    }
}

private fun momentTitle(index: Int) = listOf("A moment of stillness", "Find your next small joy", "Breathe in, let go")[index]
