package com.srdevelopers.retrofit_clean_api_integ_demo.di

import com.srdevelopers.retrofit_clean_api_integ_demo.network.QuestionApi
import com.srdevelopers.retrofit_clean_api_integ_demo.repository.QuestionRepository
import com.srdevelopers.retrofit_clean_api_integ_demo.util.Constants
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {
    @Singleton
    @Provides
    fun provideQuestionApi(): QuestionApi {
        return Retrofit.Builder().baseUrl(Constants.BASE_URL)
            .addConverterFactory(GsonConverterFactory.create()).build().create(
                QuestionApi::class.java
            )
    }

    @Singleton
    @Provides
    fun provideQuestionRepository(api: QuestionApi) = QuestionRepository(api)
}