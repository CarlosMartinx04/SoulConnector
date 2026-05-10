package com.explicyt.soulconnector.ui.screens.register.steps

import android.os.Message
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.snapping.rememberSnapFlingBehavior
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.explicyt.soulconnector.ui.theme.Aqua
import com.explicyt.soulconnector.ui.theme.nunitoFamily
import java.time.format.TextStyle
import java.time.LocalDate

import java.time.YearMonth
import java.time.LocalTime
import java.time.Month
import java.util.Locale


private val months = Month.entries.map {
    it.getDisplayName(TextStyle.SHORT, Locale.forLanguageTag("es")).uppercase().replace(".", "")
}
private val currentYear = LocalDate.now().year
private val years = (currentYear - 18 downTo currentYear - 80).map { it.toString() }

@Composable
fun StepBirthDay(
    day: Int,
    month: Int,
    year: Int,
    onDayChange: (Int) -> Unit,
    onMonthChange: (Int) -> Unit,
    onYearChange: (Int) -> Unit,
    errorMessage: String?,
) {

    val daysInMonth = remember(month, year) {
        YearMonth.of(year, month).lengthOfMonth()
    }
    val days = remember(daysInMonth) {
        (1..daysInMonth).map { it.toString().padStart(2, '0') }
    }

    LaunchedEffect(daysInMonth) {
        if (day > daysInMonth) onDayChange(daysInMonth)
    }

    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
//        Text(
//            text = "¿Cuando naciste?",
//            color = Color.White,
//            fontFamily = nunitoFamily,
//            fontWeight = FontWeight.Bold,
//            fontSize = 28.sp,
//            lineHeight = 34.sp,
//        )
//
//        Text(
//            text = "Solo mostramos tu edad, nunca tu fecha exacta",
//            color = Color.White.copy(alpha = 0.7f),
//            fontFamily = nunitoFamily,
//            fontSize = 28.sp,
//        )

        Text(
            color = Color.White,
            fontFamily = nunitoFamily,
            fontWeight = FontWeight.Bold,
            fontSize = 28.sp,
            lineHeight = 34.sp,
            text = "¿Cuando naciste?"
        )


        Text(
            fontFamily = nunitoFamily,
            fontWeight = FontWeight.Normal,
            fontSize = 28.sp,
            lineHeight = 34.sp,
            text = buildAnnotatedString {
                pushStyle(style = SpanStyle(color = Color.White.copy(alpha = 0.7f)))
                append("Solo mostramos tu edad, ")
                withStyle(SpanStyle(color = Aqua.copy(alpha = 0.7f))) {
                    append("nunca")
                }
                append(" tu edad exacta")
            }
        )

        Spacer(modifier = Modifier.height(4.dp))

        Row(modifier = Modifier.fillMaxWidth()) {
            Text(
                text = "DIA",
                color = Aqua.copy(alpha = 0.8f),
                fontFamily = nunitoFamily,
                fontWeight = FontWeight.Bold,
                fontSize = 15.sp,
                textAlign = TextAlign.Center,
                modifier = Modifier.weight(1f)
            )
            Text(
                text = "MES",
                color = Aqua.copy(alpha = 0.8f),
                fontFamily = nunitoFamily,
                fontWeight = FontWeight.Bold,
                fontSize = 15.sp,
                textAlign = TextAlign.Center,
                modifier = Modifier.weight(1.6f)
            )
            Text(
                text = "AÑO",
                color = Aqua.copy(alpha = 0.8f),
                fontFamily = nunitoFamily,
                fontWeight = FontWeight.Bold,
                fontSize = 15.sp,
                textAlign = TextAlign.Center,
                modifier = Modifier.weight(1.4f)
            )
        }

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(20.dp))
                .background(Color.White.copy(alpha = 0.07f))
        ) {

            Box(
                modifier = Modifier
                    .align(Alignment.Center)
                    .fillMaxWidth()
                    .height(48.dp)
                    .padding(horizontal = 12.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(Aqua.copy(alpha = 0.15f))
            )

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 8.dp),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                WheelColumn(
                    items = days,
                    selectedIndex = (day - 1).coerceIn(0, days.lastIndex),
                    onItemSelected = { onDayChange(it + 1) },
                    modifier = Modifier.weight(1f)
                )

                Text("·", color = Aqua, fontSize = 24.sp, fontWeight = FontWeight.Bold)

                WheelColumn(
                    items = months,
                    selectedIndex = month - 1,
                    onItemSelected = { onMonthChange(it+1) },
                    modifier = Modifier.weight(1.6f)
                )

                Text("·", color = Aqua, fontSize = 24.sp, fontWeight = FontWeight.Bold)

                WheelColumn(
                    items = years,
                    selectedIndex = years.indexOf(year.toString()).coerceAtLeast(0),
                    onItemSelected = { onYearChange(years[it].toInt()) },
                    modifier = Modifier.weight(1.4f)
                )
            }

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
                    .align(Alignment.TopCenter)
                    .background(
                        Brush.verticalGradient(
                            listOf(Color.Black.copy(alpha = 0.55f), Color.Transparent)
                        )
                    )
            )

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
                    .align(Alignment.BottomCenter)
                    .background(
                        Brush.verticalGradient(
                            listOf(Color.Transparent, Color.Black.copy(alpha = 0.55f))
                        )
                    )
            )

            errorMessage?.let {
                Text(
                    text = it,
                    color = Color.Red,
                    fontFamily = nunitoFamily,
                    fontWeight = FontWeight.Bold,
                    fontSize = 14.sp,
                    modifier = Modifier.padding(horizontal = 4.dp)
                )
            }

        }
    }
}


@Composable
private fun WheelColumn(
    modifier: Modifier = Modifier,
    items: List<String>,
    selectedIndex: Int,
    onItemSelected: (Int) -> Unit,
) {
    val itemHeight = 48.dp
    val listState = rememberLazyListState()
    val snapBehavior = rememberSnapFlingBehavior(listState)

    val centerIndex by remember {
        derivedStateOf {
            val offset = listState.firstVisibleItemScrollOffset
            val index = listState.firstVisibleItemIndex
            if (offset > itemHeight.value / 2) index + 1 else index
        }
    }

    LaunchedEffect(centerIndex) {
        if (centerIndex in items.indices) onItemSelected(centerIndex)
    }

    LaunchedEffect(Unit) {
        listState.scrollToItem(selectedIndex)
    }

    LaunchedEffect(items.size) {
        val safeIndex = selectedIndex.coerceIn(0, items.lastIndex)
        listState.scrollToItem(safeIndex)
    }

    LazyColumn(
        state = listState,
        flingBehavior = snapBehavior,
        modifier = modifier.height(itemHeight * 3),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        item { Spacer(Modifier.height(itemHeight)) }

        items(items.size) { index ->
            val isSelected = index == centerIndex
            Box(
                modifier = Modifier
                    .height(itemHeight)
                    .fillMaxWidth()
                    .alpha(if (isSelected) 1f else 0.3f),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = items[index],
                    color = Color.White,
                    fontFamily = nunitoFamily,
                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                    fontSize = if (isSelected) 17.sp else 13.sp,
                    textAlign = TextAlign.Center,
                )
            }
        }

        item { Spacer(Modifier.height(itemHeight)) }

    }

}












