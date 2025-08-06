package app.holidays.domain.repo

import app.holidays.data.model.Holiday

interface HolidaysRepository {
    suspend fun getHolidays(year: Int, countryCode: String): List<Holiday>
}