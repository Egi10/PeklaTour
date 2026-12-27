package id.co.egifcb.peklatour.peklatour.core.designsystem.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsFocusedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.BasicSecureTextField
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.input.InputTransformation
import androidx.compose.foundation.text.input.KeyboardActionHandler
import androidx.compose.foundation.text.input.OutputTransformation
import androidx.compose.foundation.text.input.TextFieldLineLimits
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.text.input.TextObfuscationMode
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import id.co.egifcb.peklatour.peklatour.core.designsystem.icon.CanopyIcon
import id.co.egifcb.peklatour.peklatour.core.designsystem.icon.CanopyIcons
import id.co.egifcb.peklatour.peklatour.core.designsystem.icon.Mail
import id.co.egifcb.peklatour.peklatour.core.designsystem.icon.Visibility
import id.co.egifcb.peklatour.peklatour.core.designsystem.icon.VisibilityOff
import id.co.egifcb.peklatour.peklatour.core.designsystem.theme.CanopyMotion
import id.co.egifcb.peklatour.peklatour.core.designsystem.theme.CanopyTheme
import id.co.egifcb.peklatour.peklatour.core.designsystem.utils.rememberIsReducedMotion

/**
 * Custom text input built purely on state-based [BasicTextField] with Tropical Canopy styling:
 * crisp tonal container, emerald focus ring, inline error state, and optional leading/trailing icons.
 */
@Composable
fun CanopyTextField(
    state: TextFieldState,
    modifier: Modifier = Modifier,
    label: String? = null,
    placeholder: String? = null,
    helperText: String? = null,
    errorText: String? = null,
    enabled: Boolean = true,
    readOnly: Boolean = false,
    lineLimits: TextFieldLineLimits = TextFieldLineLimits.SingleLine,
    inputTransformation: InputTransformation? = null,
    outputTransformation: OutputTransformation? = null,
    leadingIcon: ImageVector? = null,
    trailingIcon: ImageVector? = null,
    onTrailingIconClick: (() -> Unit)? = null,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    onKeyboardAction: KeyboardActionHandler? = null,
    interactionSource: MutableInteractionSource = remember { MutableInteractionSource() },
) {
    val isFocused by interactionSource.collectIsFocusedAsState()
    val hasError = !errorText.isNullOrBlank()
    val colors = CanopyTheme.colors

    CanopyFieldFrame(
        modifier = modifier,
        label = label,
        helperText = helperText,
        errorText = errorText,
        enabled = enabled,
        isFocused = isFocused,
    ) {
        BasicTextField(
            state = state,
            modifier = Modifier.fillMaxWidth(),
            enabled = enabled,
            readOnly = readOnly,
            lineLimits = lineLimits,
            inputTransformation = inputTransformation,
            outputTransformation = outputTransformation,
            textStyle = CanopyTheme.typography.bodyLg.copy(
                color = if (enabled) colors.onSurface else colors.onSurfaceVariant.copy(alpha = 0.6f),
            ),
            cursorBrush = SolidColor(if (hasError) colors.error else colors.primary),
            keyboardOptions = keyboardOptions,
            onKeyboardAction = onKeyboardAction,
            interactionSource = interactionSource,
            decorator = { innerTextField ->
                CanopyFieldDecorator(
                    isEmpty = state.text.isEmpty(),
                    placeholder = placeholder,
                    enabled = enabled,
                    isFocused = isFocused,
                    hasError = hasError,
                    leadingIcon = leadingIcon,
                    trailingContent = when {
                        trailingIcon != null && onTrailingIconClick != null -> {
                            {
                                CanopyIconButton(
                                    icon = trailingIcon,
                                    contentDescription = null,
                                    onClick = onTrailingIconClick,
                                    contentColor = colors.onSurfaceVariant,
                                    modifier = Modifier.size(48.dp),
                                )
                            }
                        }
                        trailingIcon != null -> {
                            {
                                Box(
                                    modifier = Modifier.padding(end = CanopyTheme.spacing.gutterMd),
                                    contentAlignment = Alignment.Center,
                                ) {
                                    CanopyIcon(
                                        imageVector = trailingIcon,
                                        contentDescription = null,
                                        tint = colors.onSurfaceVariant,
                                        modifier = Modifier.size(20.dp),
                                    )
                                }
                            }
                        }
                        else -> null
                    },
                    innerTextField = innerTextField,
                )
            },
        )
    }
}

/**
 * Custom password input built on [BasicSecureTextField] with Tropical Canopy styling
 * and built-in visibility toggle.
 */
@Composable
fun CanopyPasswordField(
    state: TextFieldState,
    modifier: Modifier = Modifier,
    label: String? = null,
    placeholder: String? = null,
    helperText: String? = null,
    errorText: String? = null,
    enabled: Boolean = true,
    leadingIcon: ImageVector? = null,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    onKeyboardAction: KeyboardActionHandler? = null,
    interactionSource: MutableInteractionSource = remember { MutableInteractionSource() },
) {
    var passwordHidden by remember { mutableStateOf(true) }
    val isFocused by interactionSource.collectIsFocusedAsState()
    val hasError = !errorText.isNullOrBlank()
    val colors = CanopyTheme.colors

    CanopyFieldFrame(
        modifier = modifier,
        label = label,
        helperText = helperText,
        errorText = errorText,
        enabled = enabled,
        isFocused = isFocused,
    ) {
        BasicSecureTextField(
            state = state,
            modifier = Modifier.fillMaxWidth(),
            enabled = enabled,
            textObfuscationMode = if (passwordHidden) {
                TextObfuscationMode.RevealLastTyped
            } else {
                TextObfuscationMode.Visible
            },
            textStyle = CanopyTheme.typography.bodyLg.copy(
                color = if (enabled) colors.onSurface else colors.onSurfaceVariant.copy(alpha = 0.6f),
            ),
            cursorBrush = SolidColor(if (hasError) colors.error else colors.primary),
            keyboardOptions = keyboardOptions,
            onKeyboardAction = onKeyboardAction,
            interactionSource = interactionSource,
            decorator = { innerTextField ->
                CanopyFieldDecorator(
                    isEmpty = state.text.isEmpty(),
                    placeholder = placeholder,
                    enabled = enabled,
                    isFocused = isFocused,
                    hasError = hasError,
                    leadingIcon = leadingIcon,
                    trailingContent = {
                        CanopyIconButton(
                            icon = if (passwordHidden) CanopyIcons.VisibilityOff else CanopyIcons.Visibility,
                            contentDescription = if (passwordHidden) "Tampilkan password" else "Sembunyikan password",
                            onClick = { passwordHidden = !passwordHidden },
                            contentColor = colors.onSurfaceVariant,
                            modifier = Modifier.size(48.dp),
                        )
                    },
                    innerTextField = innerTextField,
                )
            },
        )
    }
}

@Composable
private fun CanopyFieldFrame(
    label: String?,
    helperText: String?,
    errorText: String?,
    enabled: Boolean,
    isFocused: Boolean,
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit,
) {
    val colors = CanopyTheme.colors
    val hasError = !errorText.isNullOrBlank()

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(CanopyTheme.spacing.gutterXs),
    ) {
        if (!label.isNullOrBlank()) {
            CanopyText(
                text = label,
                style = CanopyTheme.typography.labelMd,
                color = when {
                    hasError -> colors.error
                    isFocused -> colors.primary
                    !enabled -> colors.onSurfaceVariant.copy(alpha = 0.6f)
                    else -> colors.onSurfaceVariant
                },
            )
        }

        content()

        val message = if (hasError) errorText else helperText
        if (!message.isNullOrBlank()) {
            CanopyText(
                text = message,
                style = CanopyTheme.typography.bodyMd,
                color = if (hasError) colors.error else colors.onSurfaceVariant,
            )
        }
    }
}

@Composable
private fun CanopyFieldDecorator(
    isEmpty: Boolean,
    placeholder: String?,
    enabled: Boolean,
    isFocused: Boolean,
    hasError: Boolean,
    leadingIcon: ImageVector?,
    trailingContent: (@Composable () -> Unit)?,
    innerTextField: @Composable () -> Unit,
) {
    val colors = CanopyTheme.colors
    val reducedMotion = rememberIsReducedMotion()

    val borderColor by animateColorAsState(
        targetValue = when {
            hasError -> colors.error
            isFocused -> colors.primary
            !enabled -> colors.outlineVariant.copy(alpha = 0.5f)
            else -> colors.outlineVariant
        },
        animationSpec = CanopyMotion.stateChangeSpec(reducedMotion),
        label = "canopyTextFieldBorder",
    )

    val containerColor = if (enabled) colors.surfaceContainerLowest else colors.surfaceContainerHigh
    val borderWidth = if (isFocused || hasError) CanopyTheme.elevation.borderFocusedWidth else CanopyTheme.elevation.borderWidth

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .defaultMinSize(minHeight = 52.dp)
            .clip(CanopyTheme.shapes.md)
            .background(containerColor, CanopyTheme.shapes.md)
            .border(width = borderWidth, color = borderColor, shape = CanopyTheme.shapes.md)
            .padding(
                start = CanopyTheme.spacing.gutterLg,
                end = if (trailingContent != null) 4.dp else CanopyTheme.spacing.gutterLg,
                top = CanopyTheme.spacing.gutterSm,
                bottom = CanopyTheme.spacing.gutterSm,
            ),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(CanopyTheme.spacing.gutterMd),
    ) {
        if (leadingIcon != null) {
            CanopyIcon(
                imageVector = leadingIcon,
                contentDescription = null,
                tint = if (isFocused) colors.primary else colors.onSurfaceVariant,
                modifier = Modifier.size(20.dp),
            )
        }

        Box(
            modifier = Modifier.weight(1f),
            contentAlignment = Alignment.CenterStart,
        ) {
            if (isEmpty && !placeholder.isNullOrBlank()) {
                CanopyText(
                    text = placeholder,
                    style = CanopyTheme.typography.bodyLg,
                    color = colors.onSurfaceVariant.copy(alpha = 0.65f),
                )
            }
            innerTextField()
        }

        trailingContent?.invoke()
    }
}

@Composable
private fun CanopyTextFieldPreviewContent() {
    val emailState = rememberTextFieldState("budi@peklatour.id")
    val passwordState = rememberTextFieldState("rahasia123")
    val errorState = rememberTextFieldState("invalid-email")
    Column(
        modifier = Modifier
            .background(CanopyTheme.colors.background)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        CanopyTextField(
            state = emailState,
            label = "Email",
            placeholder = "nama@email.com",
            leadingIcon = CanopyIcons.Mail,
        )
        CanopyPasswordField(
            state = passwordState,
            label = "Password",
            placeholder = "Masukkan password",
        )
        CanopyTextField(
            state = errorState,
            label = "Email Error",
            errorText = "Format email tidak valid",
            leadingIcon = CanopyIcons.Mail,
        )
    }
}

@Preview(name = "CanopyTextField (Light)")
@Composable
private fun CanopyTextFieldLightPreview() {
    CanopyTheme(darkTheme = false) { CanopyTextFieldPreviewContent() }
}

@Preview(name = "CanopyTextField (Dark)")
@Composable
private fun CanopyTextFieldDarkPreview() {
    CanopyTheme(darkTheme = true) { CanopyTextFieldPreviewContent() }
}
