package com.srdevelopers.retrofit_clean_api_integ_demo.screens

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import com.srdevelopers.retrofit_clean_api_integ_demo.component.Questions

@Composable
fun Home(viewModel: QuestionViewModel = hiltViewModel(), modifier: Modifier) {
    Questions(viewModel = viewModel,modifier=modifier)
}