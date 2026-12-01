package com.example.phanmanhtung_2415053122347

fun String.chuanHoaTen_2347():String = trim()
fun String.viettatTen_2347():String = trim().split(Regex("\\s+"))
    .filter { it.isNotEmpty() }
    .joinToString(""){it.first().uppercaseChar().toString()}
