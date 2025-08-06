package app.holidays.data.repo_impl

import app.holidays.data.model.Holiday
import app.holidays.data.remote.HolidaysApi
import app.holidays.domain.repo.HolidaysRepository
import javax.inject.Inject

class HolidaysRepositoryImpl @Inject constructor(
    private val holidaysApi: HolidaysApi
) : HolidaysRepository {
    override suspend fun getHolidays(
        year: Int,
        countryCode: String
    ): List<Holiday> {
        return holidaysApi.getHolidays(year, countryCode)
    }
}