package com.srdevelopers.retrofit_clean_api_integ_demo.network

import com.srdevelopers.retrofit_clean_api_integ_demo.model.Questions
import retrofit2.http.GET
import javax.inject.Singleton

@Singleton
interface QuestionApi {
    @GET("world.json")
    suspend fun getAllQuestions():Questions
}