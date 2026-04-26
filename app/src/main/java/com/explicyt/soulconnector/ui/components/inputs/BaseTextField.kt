package com.explicyt.soulconnector.ui.components.inputs

import android.graphics.BlurMaskFilter
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text

import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.innerShadow
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Color.Companion.Cyan
import androidx.compose.ui.graphics.Paint
import androidx.compose.ui.graphics.drawscope.drawIntoCanvas
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.graphics.shadow.Shadow
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.explicyt.soulconnector.ui.theme.TransparentBlack
import com.explicyt.soulconnector.ui.theme.nunitoFamily

@Composable
fun BaseTextField(
    label: String,
    placeholder: String,
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var isFocused by remember { mutableStateOf(false) }

    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(5.dp)

    ) {

        Text(
            text = label,
            color = Color.White,
            fontFamily = nunitoFamily,
            fontWeight = FontWeight.Bold,
            fontSize = 18.sp,
            lineHeight = 22.sp,
        )

        Box(
            modifier = modifier
                .fillMaxWidth()
        ) {
            if (isFocused) {
                Canvas(
                    modifier = Modifier
                        .matchParentSize()
                        .padding(0.dp)
                ) {
                    drawIntoCanvas {
                        it.nativeCanvas.drawRoundRect(
                            0f, 0f, size.width, size.height,
                            size.height / 2, size.height / 2,
                            Paint().asFrameworkPaint().apply {
                                isAntiAlias = true
                                style = android.graphics.Paint.Style.STROKE
                                strokeWidth = 8f //intensidad del glow
                                maskFilter = BlurMaskFilter(
                                    16f, BlurMaskFilter.Blur.NORMAL
                                )//Para expandir el glow
                                color = Cyan.copy(alpha = 0.8f).toArgb()
                            }
                        )
                    }
                }
            }

            TextField(
                value = value,
                onValueChange = onValueChange,
                placeholder = {
                    Text(
                        text = placeholder,
                        fontFamily = nunitoFamily,
                        fontWeight = FontWeight.Normal,
                        fontSize = 15.sp,
                        lineHeight = 18.sp,
                    )
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(2.dp)
                    .onFocusChanged { isFocused = it.isFocused }
                    .innerShadow(
                        shape = CircleShape,
                        shadow = Shadow(
                            radius = 10.dp,
                            spread = 2.dp,
                            color = TransparentBlack,
                            offset = DpOffset(x = 6.dp, 7.dp)
                        )
                    )
                    .innerShadow(
                        shape = CircleShape,
                        shadow = Shadow(
                            radius = 10.dp,
                            spread = 2.dp,
                            color = TransparentBlack,
                            offset = DpOffset(x = (-6).dp, (-7).dp)
                        )
                    ),
                shape = CircleShape,
                colors = TextFieldDefaults.colors(
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent,
                    unfocusedContainerColor = Color.Black.copy(alpha = 0.5f),
                    focusedContainerColor = Color.Black.copy(alpha = 0.5f),
                    focusedTextColor = Color.White,
                    unfocusedTextColor = Color.White,
                    cursorColor = Cyan
                ),
                singleLine = true,
                prefix = {
                    Spacer(modifier = Modifier.width(8.dp))
                },
            )
        }
    }
}
