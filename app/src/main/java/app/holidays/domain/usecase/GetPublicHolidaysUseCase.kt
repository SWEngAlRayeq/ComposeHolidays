package app.holidays.domain.usecase

import app.holidays.domain.repo.HolidaysRepository
import javax.inject.Inject

class GetPublicHolidaysUseCase @Inject constructor(
    private val publicHolidaysRepository: HolidaysRepository
) {
    suspend operator fun invoke(year: Int, countryCode: String) =
        publicHolidaysRepository.getHolidays(year, countryCode)
}