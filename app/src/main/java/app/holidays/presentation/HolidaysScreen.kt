package app.holidays.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import app.holidays.presentation.viemodel.HolidaysViewModel

@Composable
fun HolidaysScreen(viewModel: HolidaysViewModel = hiltViewModel()) {

    val holidays = viewModel.holidays
    val isLoading = viewModel.isLoading
    val error = viewModel.error

    val years = (2023..2030).toList()
    val countries = mapOf(
        "EG" to "Egypt",
        "US" to "USA",
        "DE" to "Germany",
        "FR" to "France",
        "GB" to "United Kingdom",
        "IT" to "Italy",
        "CA" to "Canada",
        "AU" to "Australia",
        "BR" to "Brazil",
        "IN" to "India",
        "JP" to "Japan",
        "CN" to "China",
        "MX" to "Mexico",
        "RU" to "Russia",
        "ZA" to "South Africa",
        "SA" to "Saudi Arabia",
        "TR" to "Turkey",
        "AR" to "Argentina",
        "KR" to "South Korea",
        "ES" to "Spain"
    )
    Column(
        modifier = Modifier
            .fillMaxSize()
            .systemBarsPadding()
            .background(Color(0xFF121212))
            .padding(16.dp)
    ) {
        Text(
            text = "📜 Public Holidays",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White
        )

        Spacer(modifier = Modifier.height(16.dp))


        Row(verticalAlignment = Alignment.CenterVertically) {
            DropdownMenuBox(
                label = "Year",
                items = years.map { it.toString() },
                selectedItem = viewModel.selectedYear.toString(),
                onItemSelected = { viewModel.selectedYear = it.toInt() }
            )

            Spacer(modifier = Modifier.width(16.dp))


            DropdownMenuBox(
                label = "Country",
                items = countries.keys.toList(),
                selectedItem = viewModel.selectedCountry,
                onItemSelected = { viewModel.selectedCountry = it }
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = { viewModel.fetchHolidays() },
            modifier = Modifier.align(Alignment.CenterHorizontally),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1DB954))
        ) {
            Text("🔍 Load Holidays", color = Color.White)
        }

        Spacer(modifier = Modifier.height(16.dp))

        when {
            isLoading -> CircularProgressIndicator(color = Color.White, modifier = Modifier.align(Alignment.CenterHorizontally))
            error != null -> Text("❌ $error", color = Color.Red)
            holidays.isNotEmpty() -> {
                LazyColumn {
                    items(holidays) { holiday ->
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 8.dp),
                            colors = CardDefaults.cardColors(containerColor = Color.White),
                            elevation = CardDefaults.cardElevation(8.dp),
                            shape = RoundedCornerShape(16.dp)
                        ) {
                            Column(
                                modifier = Modifier.padding(16.dp)
                            ) {
                                Text(holiday.date, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                                Text(holiday.localName, fontSize = 16.sp)
                                Text(holiday.name, fontSize = 14.sp, color = Color.Gray)
                            }
                        }
                    }
                }
            }
        }
    }

}