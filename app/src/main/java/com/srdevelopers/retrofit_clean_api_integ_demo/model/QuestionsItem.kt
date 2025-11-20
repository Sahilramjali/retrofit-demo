package com.srdevelopers.retrofit_clean_api_integ_demo.model

data class QuestionsItem(
    val answer: String,
    val category: String,
    val choices: List<String>,
    val question: String
)