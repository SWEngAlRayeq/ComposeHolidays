package app.holidays.di

import app.holidays.data.remote.HolidaysApi
import app.holidays.data.repo_impl.HolidaysRepositoryImpl
import app.holidays.domain.repo.HolidaysRepository
import app.holidays.domain.usecase.GetPublicHolidaysUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    fun provideBaseUrl() = "https://date.nager.at"

    @Provides
    @Singleton
    fun provideLoggingInterceptor(): HttpLoggingInterceptor {
        return HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        }
    }

    @Provides
    @Singleton
    fun provideOkHttpClient(
        loggingInterceptor: HttpLoggingInterceptor
    ): OkHttpClient {
        return OkHttpClient.Builder()
            .addInterceptor(loggingInterceptor)
            .build()
    }

    @Provides
    @Singleton
    fun provideApi(
        baseUrl: String,
        okHttpClient: OkHttpClient
    ): HolidaysApi {
        return Retrofit.Builder()
            .baseUrl(baseUrl)
            .client(okHttpClient)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(HolidaysApi::class.java)
    }

    @Provides
    @Singleton
    fun provideRepository(api: HolidaysApi): HolidaysRepository =
        HolidaysRepositoryImpl(api)

    @Provides
    @Singleton
    fun provideUseCase(repo: HolidaysRepository): GetPublicHolidaysUseCase =
        GetPublicHolidaysUseCase(repo)
}

