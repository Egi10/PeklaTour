package id.co.egifcb.peklatour.peklatour.core.designsystem.components

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.semantics.ProgressBarRangeInfo
import androidx.compose.ui.semantics.progressBarRangeInfo
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import id.co.egifcb.peklatour.peklatour.core.designsystem.theme.CanopyTheme

/**
 * Custom Canvas circular loading indicator without Material dependency.
 */
@Composable
fun CanopyCircularProgress(
    modifier: Modifier = Modifier,
    color: Color = CanopyTheme.colors.primary,
    trackColor: Color = color.copy(alpha = 0.18f),
    size: Dp = 28.dp,
    strokeWidth: Dp = 3.dp,
) {
    val transition = rememberInfiniteTransition(label = "canopyProgress")
    val startAngle by transition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 900, easing = LinearEasing),
            repeatMode = RepeatMode.Restart,
        ),
        label = "canopyProgressAngle",
    )

    Canvas(
        modifier = modifier
            .size(size)
            .semantics { progressBarRangeInfo = ProgressBarRangeInfo.Indeterminate },
    ) {
        val strokePx = strokeWidth.toPx()
        val inset = strokePx / 2f
        val arcSize = Size(width = this.size.width - strokePx, height = this.size.height - strokePx)
        val topLeft = Offset(inset, inset)
        val stroke = Stroke(width = strokePx, cap = StrokeCap.Round)

        drawArc(
            color = trackColor,
            startAngle = 0f,
            sweepAngle = 360f,
            useCenter = false,
            topLeft = topLeft,
            size = arcSize,
            style = stroke,
        )
        drawArc(
            color = color,
            startAngle = startAngle,
            sweepAngle = 95f,
            useCenter = false,
            topLeft = topLeft,
            size = arcSize,
            style = stroke,
        )
    }
}

@Composable
fun CanopyLoadingInline(
    modifier: Modifier = Modifier,
    label: String? = null,
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = CanopyTheme.spacing.gutterXl),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(CanopyTheme.spacing.gutterMd),
    ) {
        CanopyCircularProgress(size = 32.dp)
        if (!label.isNullOrBlank()) {
            CanopyText(
                text = label,
                style = CanopyTheme.typography.bodyMd,
                color = CanopyTheme.colors.onSurfaceVariant,
            )
        }
    }
}

@Composable
fun CanopyLoadingScreen(
    modifier: Modifier = Modifier,
    label: String? = "Memuat...",
) {
    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center,
    ) {
        CanopyLoadingInline(label = label)
    }
}

@Preview(name = "CanopyLoading (Light)")
@Composable
private fun CanopyLoadingLightPreview() {
    CanopyTheme(darkTheme = false) {
        CanopyLoadingInline(
            label = "Memuat paket tour...",
            modifier = Modifier.background(CanopyTheme.colors.background),
        )
    }
}

@Preview(name = "CanopyLoading (Dark)")
@Composable
private fun CanopyLoadingDarkPreview() {
    CanopyTheme(darkTheme = true) {
        CanopyLoadingInline(
            label = "Memuat paket tour...",
            modifier = Modifier.background(CanopyTheme.colors.background),
        )
    }
}
