package com.explicyt.soulconnector.ui.components.buttons

import android.accessibilityservice.GestureDescription
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.explicyt.soulconnector.ui.theme.nunitoFamily


/**
 * Principal buttons with Icons.
 *
 */
@Composable
fun AppIconButton(
    modifier: Modifier = Modifier,
    label: String,
    icon: Painter,
    onClick: () -> Unit,
    containerColor: Color,
    contentColor: Color,
    iconContentDescription: String? = null
) {

    FilledTonalButton(
        onClick = onClick,
        modifier = modifier
            .fillMaxWidth()
            .height(60.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = containerColor,
            contentColor = contentColor
        )
    ) {
        Box(
            modifier = Modifier.fillMaxWidth(),
            contentAlignment = Alignment.Center
        ){

            Icon(
                painter = icon,
                tint = null,
                modifier = Modifier
                    .size(24.dp)
                    .align(Alignment.CenterStart),
                contentDescription = iconContentDescription
            )

            Text(label,
                fontFamily = nunitoFamily,
                fontWeight = FontWeight.Normal)

        }
    }

}