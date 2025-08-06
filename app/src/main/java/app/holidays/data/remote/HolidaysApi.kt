package app.holidays.data.remote

import app.holidays.data.model.Holiday
import retrofit2.http.GET
import retrofit2.http.Path

interface HolidaysApi {

    @GET("/api/v3/PublicHolidays/{year}/{countryCode}")
    suspend fun getHolidays(
        @Path("year") year: Int,
        @Path("countryCode") countryCode: String
    ): List<Holiday>

}