package com.vipers.ecommerce.domain.util

private val nameRegex = Regex("^[a-zA-Z ]+$")
private val emailRegex = Regex("^([a-zA-Z0-9_\\-\\.]+)@((\\[[0-9]{1,3}\\.[0-9]{1,3}\\.[0-9]{1,3}\\.)|(([a-zA-Z0-9\\-]+\\.)+))([a-zA-Z]{2,4}|[0-9]{1,3})(\\]?)$")

fun String.isValidName(): Boolean = nameRegex.matches(this)
fun String.isValidEmail(): Boolean = emailRegex.matches(this)
