package com.srdevelopers.retrofit_clean_api_integ_demo.data

data class DataOrException<T,Boolean,E:Exception> (
    var data:T?=null,
    var loading:Boolean?=null,
    var e:E?=null
)