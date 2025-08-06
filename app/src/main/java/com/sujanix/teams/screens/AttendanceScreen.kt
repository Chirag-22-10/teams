package com.sujanix.teams.screens

import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContentProviderCompat.requireContext
import com.sujanix.teams.R
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale


private val weekFormat = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())


@Composable
fun AttendanceScreen() {
    Column(modifier = Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = "Attendance",
            modifier = Modifier.fillMaxWidth(),
            fontSize = 20.sp,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(16.dp))
        CalenderManage()
    }
}

@Composable
fun CalenderManage() {
    val context = LocalContext.current
    val calendarState = remember { mutableStateOf(Calendar.getInstance()) }
    val startOfWeek = remember(calendarState.value) { getStartOfWeek(calendarState.value) }
    val endOfWeek = remember(calendarState.value) { getEndOfWeek(calendarState.value) }


    val weekRange = context.getString(
        R.string.week_range,
        weekFormat.format(startOfWeek.time),
        weekFormat.format(endOfWeek.time)
    )

    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center) {
        IconButton(onClick = {
            calendarState.value = (calendarState.value.clone() as Calendar).apply {
                add(Calendar.WEEK_OF_YEAR, -1)
            }
        }) {
            Icon(imageVector = Icons.Default.ArrowBack, contentDescription = "Back")
        }
        Spacer(
            modifier = Modifier
                .height(0.dp)
                .width(16.dp)
        )
        Text(text = weekRange, modifier = Modifier.padding(top = 11.dp))
        Spacer(
            modifier = Modifier
                .height(0.dp)
                .width(16.dp)
        )
        IconButton(onClick = {
            calendarState.value = (calendarState.value.clone() as Calendar).apply {
                add(Calendar.WEEK_OF_YEAR, 1)
            }
        }) {
            Icon(imageVector = Icons.Default.ArrowForward, contentDescription = "Back")
        }
    }
}


fun getStartOfWeek(calendar: Calendar): Calendar {
    val newCal = calendar.clone() as Calendar
    newCal.firstDayOfWeek = Calendar.MONDAY
    newCal.set(Calendar.DAY_OF_WEEK, Calendar.MONDAY)
    newCal.set(Calendar.HOUR_OF_DAY, 0)
    newCal.set(Calendar.MINUTE, 0)
    newCal.set(Calendar.SECOND, 0)
    newCal.set(Calendar.MILLISECOND, 0)
    return newCal
}

fun getEndOfWeek(calendar: Calendar): Calendar {
    val newCal = calendar.clone() as Calendar
    newCal.firstDayOfWeek = Calendar.MONDAY
    newCal.set(Calendar.DAY_OF_WEEK, Calendar.FRIDAY)
    newCal.set(Calendar.HOUR_OF_DAY, 23)
    newCal.set(Calendar.MINUTE, 59)
    newCal.set(Calendar.SECOND, 59)
    newCal.set(Calendar.MILLISECOND, 999)
    return newCal
}