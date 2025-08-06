package app.holidays.presentation.viemodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import app.holidays.data.model.Holiday
import app.holidays.domain.usecase.GetPublicHolidaysUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HolidaysViewModel @Inject constructor(
    private val getPublicHolidaysUseCase: GetPublicHolidaysUseCase
) : ViewModel() {

    var holidays by mutableStateOf<List<Holiday>>(emptyList())
        private set

    var selectedYear by mutableStateOf(2025)
    var selectedCountry by mutableStateOf("EG")
    var isLoading by mutableStateOf(false)
    var error by mutableStateOf<String?>(null)


    fun fetchHolidays() {
        viewModelScope.launch {
            try {
                isLoading = true
                holidays = getPublicHolidaysUseCase(selectedYear, selectedCountry)
            } catch (e: Exception) {
                error = e.message
            } finally {
                isLoading = false
            }
        }
    }

}