package com.srdevelopers.retrofit_clean_api_integ_demo.repository

import android.util.Log
import com.srdevelopers.retrofit_clean_api_integ_demo.data.DataOrException
import com.srdevelopers.retrofit_clean_api_integ_demo.model.QuestionsItem
import com.srdevelopers.retrofit_clean_api_integ_demo.network.QuestionApi
import javax.inject.Inject

class QuestionRepository @Inject constructor(private val api: QuestionApi) {
    private val dataOrException = DataOrException<ArrayList<QuestionsItem>, Boolean, Exception>()

    suspend fun getAllQuestions(): DataOrException<ArrayList<QuestionsItem>, Boolean, java.lang.Exception> {
        try {
            dataOrException.loading = true
            dataOrException.data = api.getAllQuestions()
            if (dataOrException.data.toString().isNotEmpty()) dataOrException.loading = false
        } catch (exception: Exception) {
            dataOrException.e = exception
            Log.d(
                "Question api exception", "getallQuestions: ${dataOrException.e!!.localizedMessage}"
            )
        }
        return dataOrException
    }
}