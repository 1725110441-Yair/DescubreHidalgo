package com.example.ui.screens

import android.media.MediaPlayer
import android.media.audiofx.LoudnessEnhancer
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.scaleIn
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Celebration
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import com.example.R
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

private data class PartyParticle(
    val xFraction: Float,
    val yOffset: Float,
    val speed: Float,
    val radiusDp: Float,
    val hueOffset: Float,
    val isDiamond: Boolean
)

/**
 * Pantalla Secreta / Easter Egg con colores vibrantes, animaciones continuas,
 * confeti interactivo y reproducción automática en bucle al entrar (se detiene al salir).
 */
@Composable
fun SecretScreen(
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    var visible by rememberSaveable { mutableStateOf(false) }
    var tapCombo by remember { mutableIntStateOf(0) }

    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current
    val mediaPlayer = remember(context) {
        MediaPlayer.create(context, R.raw.musica_secreta)?.apply {
            isLooping = true
            setVolume(1.0f, 1.0f)
        }
    }

    DisposableEffect(lifecycleOwner, mediaPlayer) {
        val loudnessEnhancer = mediaPlayer?.let { player ->
            try {
                LoudnessEnhancer(player.audioSessionId).apply {
                    setTargetGain(600)
                    enabled = true
                }
            } catch (_: Throwable) {
                null
            }
        }

        if (mediaPlayer != null && !mediaPlayer.isPlaying) {
            mediaPlayer.start()
        }

        val observer = LifecycleEventObserver { _, event ->
            when (event) {
                Lifecycle.Event.ON_PAUSE -> {
                    if (mediaPlayer?.isPlaying == true) {
                        mediaPlayer.pause()
                    }
                }
                Lifecycle.Event.ON_RESUME -> {
                    if (mediaPlayer != null && !mediaPlayer.isPlaying) {
                        mediaPlayer.start()
                    }
                }
                else -> Unit
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)

        onDispose {
            lifecycleOwner.lifecycle.removeObserver(observer)
            try {
                loudnessEnhancer?.release()
            } catch (_: Throwable) {
                // Ignorar en dispositivos sin soporte
            }
            mediaPlayer?.let { player ->
                try {
                    if (player.isPlaying) {
                        player.stop()
                    }
                } catch (_: IllegalStateException) {
                    // Ignorar si ya fue detenido
                } finally {
                    player.release()
                }
            }
        }
    }

    LaunchedEffect(Unit) {
        visible = true
    }

    val infiniteTransition = rememberInfiniteTransition(label = "party_loop")
    val hueShift by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 3600, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "hue_shift"
    )
    val beatPulse by infiniteTransition.animateFloat(
        initialValue = 1.0f,
        targetValue = 1.035f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 420, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "beat_pulse"
    )
    val confettiProgress by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 4500, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "confetti_fall"
    )

    val tapPopScale by animateFloatAsState(
        targetValue = if (tapCombo % 2 == 1) 1.05f else 1.0f,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness = Spring.StiffnessMedium
        ),
        label = "tap_pop"
    )

    val rainbowColors = remember(hueShift) {
        listOf(
            Color.hsv((hueShift + 0f) % 360f, 0.90f, 0.98f),
            Color.hsv((hueShift + 60f) % 360f, 0.90f, 0.98f),
            Color.hsv((hueShift + 120f) % 360f, 0.88f, 0.96f),
            Color.hsv((hueShift + 180f) % 360f, 0.90f, 0.98f),
            Color.hsv((hueShift + 240f) % 360f, 0.88f, 0.98f),
            Color.hsv((hueShift + 300f) % 360f, 0.90f, 0.98f),
            Color.hsv((hueShift + 360f) % 360f, 0.90f, 0.98f)
        )
    }

    val particles = remember {
        listOf(
            PartyParticle(0.08f, 0.1f, 1.0f, 10f, 10f, true),
            PartyParticle(0.18f, 0.55f, 1.4f, 8f, 55f, false),
            PartyParticle(0.28f, 0.25f, 0.9f, 12f, 110f, true),
            PartyParticle(0.42f, 0.72f, 1.2f, 9f, 165f, false),
            PartyParticle(0.56f, 0.15f, 1.5f, 11f, 210f, true),
            PartyParticle(0.68f, 0.45f, 1.1f, 7f, 260f, false),
            PartyParticle(0.79f, 0.82f, 1.3f, 12f, 305f, true),
            PartyParticle(0.91f, 0.30f, 1.0f, 9f, 340f, false),
            PartyParticle(0.14f, 0.88f, 1.6f, 7f, 30f, true),
            PartyParticle(0.84f, 0.65f, 1.25f, 10f, 195f, false)
        )
    }

    val bgBrush = Brush.linearGradient(
        colors = listOf(
            Color.hsv((hueShift + 275f) % 360f, 0.85f, 0.32f),
            Color.hsv((hueShift + 325f) % 360f, 0.88f, 0.42f),
            Color.hsv((hueShift + 190f) % 360f, 0.85f, 0.36f)
        )
    )

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(bgBrush),
        contentAlignment = Alignment.TopCenter
    ) {
        // Confeti y destellos multicolores continuos
        Canvas(modifier = Modifier.fillMaxSize()) {
            particles.forEachIndexed { index, particle ->
                val yFrac = (particle.yOffset + confettiProgress * particle.speed) % 1.0f
                val sway = sin((confettiProgress * 2 * PI + index).toFloat()) * 18.dp.toPx()
                val cx = size.width * particle.xFraction + sway
                val cy = size.height * yFrac
                val color = Color.hsv((hueShift + particle.hueOffset) % 360f, 0.92f, 1f).copy(alpha = 0.78f)
                val r = particle.radiusDp.dp.toPx()

                if (particle.isDiamond) {
                    rotate(degrees = (hueShift * 2f + index * 35f) % 360f, pivot = Offset(cx, cy)) {
                        drawRect(
                            color = color,
                            topLeft = Offset(cx - r, cy - r),
                            size = androidx.compose.ui.geometry.Size(r * 2f, r * 2f)
                        )
                    }
                } else {
                    drawCircle(
                        color = color,
                        radius = r,
                        center = Offset(cx, cy)
                    )
                }
            }

            // Ondas luminosas que pulsan al ritmo
            val pulseRadius = size.minDimension * (0.42f + (beatPulse - 1.0f) * 3.5f)
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(
                        Color.hsv((hueShift + 45f) % 360f, 0.9f, 1f).copy(alpha = 0.22f),
                        Color.Transparent
                    ),
                    center = Offset(size.width * 0.5f, size.height * 0.32f),
                    radius = pulseRadius
                ),
                radius = pulseRadius,
                center = Offset(size.width * 0.5f, size.height * 0.32f)
            )
        }

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 560.dp),
            contentPadding = PaddingValues(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            item {
                AnimatedVisibility(
                    visible = visible,
                    enter = fadeIn(
                        animationSpec = spring(stiffness = Spring.StiffnessLow)
                    ) + scaleIn(
                        initialScale = 0.82f,
                        animationSpec = spring(
                            dampingRatio = Spring.DampingRatioMediumBouncy,
                            stiffness = Spring.StiffnessLow
                        )
                    )
                ) {
                    Card(
                        shape = RoundedCornerShape(30.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = Color(0xFF151226).copy(alpha = 0.88f)
                        ),
                        border = BorderStroke(
                            width = 3.dp,
                            brush = Brush.sweepGradient(colors = rainbowColors)
                        ),
                        elevation = CardDefaults.cardElevation(defaultElevation = 10.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(20.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(16.dp)
                        ) {
                            Surface(
                                shape = RoundedCornerShape(50),
                                color = Color.Transparent,
                                border = BorderStroke(
                                    width = 1.5.dp,
                                    brush = Brush.horizontalGradient(rainbowColors)
                                )
                            ) {
                                Box(
                                    modifier = Modifier
                                        .background(
                                            brush = Brush.horizontalGradient(
                                                colors = listOf(
                                                    Color.hsv((hueShift + 300f) % 360f, 0.85f, 0.90f),
                                                    Color.hsv((hueShift + 30f) % 360f, 0.90f, 0.95f),
                                                    Color.hsv((hueShift + 185f) % 360f, 0.85f, 0.90f)
                                                )
                                            )
                                        )
                                        .padding(horizontal = 16.dp, vertical = 7.dp)
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                                    ) {
                                        Icon(
                                            imageVector = Icons.Filled.AutoAwesome,
                                            contentDescription = null,
                                            tint = Color.White,
                                            modifier = Modifier.size(16.dp)
                                        )
                                        Text(
                                            text = "MODO FIESTA DESBLOQUEADO",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = Color.White,
                                            fontWeight = FontWeight.ExtraBold
                                        )
                                        Icon(
                                            imageVector = Icons.Filled.Celebration,
                                            contentDescription = null,
                                            tint = Color.White,
                                            modifier = Modifier.size(16.dp)
                                        )
                                    }
                                }
                            }

                            // Marco arcoíris pulsante e interactivo al tocar
                            Surface(
                                shape = RoundedCornerShape(26.dp),
                                tonalElevation = 8.dp,
                                border = BorderStroke(
                                    width = 4.dp,
                                    brush = Brush.linearGradient(
                                        colors = rainbowColors,
                                        start = Offset(
                                            cos(hueShift * PI / 180.0).toFloat() * 300f,
                                            0f
                                        ),
                                        end = Offset(
                                            300f,
                                            sin(hueShift * PI / 180.0).toFloat() * 300f + 400f
                                        )
                                    )
                                ),
                                modifier = Modifier
                                    .fillMaxWidth(0.86f)
                                    .aspectRatio(0.82f)
                                    .scale(beatPulse * tapPopScale)
                                    .clickable(
                                        interactionSource = remember { MutableInteractionSource() },
                                        indication = null
                                    ) {
                                        tapCombo++
                                    }
                            ) {
                                Image(
                                    painter = painterResource(id = R.drawable.persona_secreta),
                                    contentDescription = "Foto especial de la pantalla secreta",
                                    contentScale = ContentScale.Crop,
                                    modifier = Modifier
                                        .fillMaxSize()
                                        .clip(RoundedCornerShape(26.dp))
                                        .testTag("secret_person_image")
                                )
                            }

                            Text(
                                text = if (tapCombo == 0) {
                                    "¡Encontraste el Rincón Secreto!"
                                } else {
                                    "¡Puro ritmo Six Seven! x$tapCombo"
                                },
                                style = MaterialTheme.typography.headlineSmall.copy(
                                    brush = Brush.horizontalGradient(rainbowColors)
                                ),
                                fontWeight = FontWeight.ExtraBold,
                                textAlign = TextAlign.Center,
                                modifier = Modifier.testTag("secret_title_text")
                            )

                            Text(
                                text = "Para quien camina con la mejor vibra por tierras hidalguenses. ¡Que no falten los pastes, el color y la fiesta!",
                                style = MaterialTheme.typography.bodyLarge,
                                color = Color.White.copy(alpha = 0.92f),
                                textAlign = TextAlign.Center,
                                modifier = Modifier.testTag("secret_dedication_text")
                            )

                            Button(
                                onClick = onBackClick,
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = Color.hsv((hueShift + 175f) % 360f, 0.85f, 0.92f),
                                    contentColor = Color(0xFF0A0A14)
                                ),
                                shape = RoundedCornerShape(16.dp),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(52.dp)
                                    .testTag("secret_back_button")
                            ) {
                                Text(
                                    text = "Volver al inicio",
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }
                Spacer(modifier = Modifier.height(16.dp))
            }
        }
    }
}
