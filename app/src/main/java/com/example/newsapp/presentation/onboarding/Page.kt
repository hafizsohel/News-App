package com.example.newsapp.presentation.onboarding

import androidx.annotation.DrawableRes
import com.example.newsapp.R

data class Page(
    val title: String,
    val description: String,

    @DrawableRes val image: Int
)

val pages = listOf(
    Page(
        title = "Lorem Ipsum is simply dummy text!",
        description = "Lorem Ipsum has been the industry's standard dummy text ever since the 1500s.",
        image =R.drawable.onboarding1
    ),
    Page(
        title = "Contrary to popular belief!",
        description = "It has roots in a piece of classical Latin literature from 45 BC, making it over 2000 years old.",
        image = R.drawable.onboarding2
    ),
    Page(
        title = "On the other hand!",
        description = "They cannot foresee the pain and trouble that are bound to ensue; and equal blame belongs to those who fail in their duty through weakness of will.",
        image = R.drawable.onboarding3
    )
)
