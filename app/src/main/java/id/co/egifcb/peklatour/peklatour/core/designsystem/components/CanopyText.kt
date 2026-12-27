package id.co.egifcb.peklatour.peklatour.core.designsystem.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.takeOrElse
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.TextLayoutResult
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import id.co.egifcb.peklatour.peklatour.core.designsystem.theme.CanopyTheme

/**
 * Custom text primitive built on [BasicText].
 * Defaults to `CanopyTheme.typography.bodyMd` and inherits [CanopyTheme.contentColor].
 */
@Composable
fun CanopyText(
    text: String,
    modifier: Modifier = Modifier,
    color: Color = Color.Unspecified,
    style: TextStyle = CanopyTheme.typography.bodyMd,
    textAlign: TextAlign = TextAlign.Unspecified,
    textDecoration: TextDecoration? = null,
    overflow: TextOverflow = TextOverflow.Clip,
    softWrap: Boolean = true,
    maxLines: Int = Int.MAX_VALUE,
    minLines: Int = 1,
    onTextLayout: ((TextLayoutResult) -> Unit)? = null,
) {
    val resolvedColor = color.takeOrElse {
        style.color.takeOrElse { CanopyTheme.contentColor }
    }
    val mergedStyle = style.merge(
        TextStyle(
            color = resolvedColor,
            textAlign = textAlign,
            textDecoration = textDecoration,
        )
    )
    BasicText(
        text = text,
        modifier = modifier,
        style = mergedStyle,
        onTextLayout = onTextLayout,
        overflow = overflow,
        softWrap = softWrap,
        maxLines = maxLines,
        minLines = minLines,
    )
}

@Composable
fun CanopyText(
    text: AnnotatedString,
    modifier: Modifier = Modifier,
    color: Color = Color.Unspecified,
    style: TextStyle = CanopyTheme.typography.bodyMd,
    textAlign: TextAlign = TextAlign.Unspecified,
    textDecoration: TextDecoration? = null,
    overflow: TextOverflow = TextOverflow.Clip,
    softWrap: Boolean = true,
    maxLines: Int = Int.MAX_VALUE,
    minLines: Int = 1,
    onTextLayout: ((TextLayoutResult) -> Unit)? = null,
) {
    val resolvedColor = color.takeOrElse {
        style.color.takeOrElse { CanopyTheme.contentColor }
    }
    val mergedStyle = style.merge(
        TextStyle(
            color = resolvedColor,
            textAlign = textAlign,
            textDecoration = textDecoration,
        )
    )
    BasicText(
        text = text,
        modifier = modifier,
        style = mergedStyle,
        onTextLayout = onTextLayout,
        overflow = overflow,
        softWrap = softWrap,
        maxLines = maxLines,
        minLines = minLines,
    )
}

@Composable
private fun CanopyTextPreviewContent() {
    Column(
        modifier = Modifier
            .background(CanopyTheme.colors.background)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        CanopyText("Display Large", style = CanopyTheme.typography.displayLgMobile)
        CanopyText("Pilih Tour Mu", style = CanopyTheme.typography.headlineLg)
        CanopyText("Destinasi Populer", style = CanopyTheme.typography.titleLg)
        CanopyText(
            "Temukan paket pulau, gunung, dan air terjun terbaik di Indonesia.",
            style = CanopyTheme.typography.bodyMd,
            color = CanopyTheme.colors.onSurfaceVariant,
        )
        CanopyText("Rp 450.000/Hari", style = CanopyTheme.typography.monoMd, color = CanopyTheme.colors.primary)
    }
}

@Preview(name = "CanopyText (Light)")
@Composable
private fun CanopyTextLightPreview() {
    CanopyTheme(darkTheme = false) { CanopyTextPreviewContent() }
}

@Preview(name = "CanopyText (Dark)")
@Composable
private fun CanopyTextDarkPreview() {
    CanopyTheme(darkTheme = true) { CanopyTextPreviewContent() }
}
