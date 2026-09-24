package com.template.ui.navigation

import kotlinx.serialization.Serializable

@Serializable
internal sealed class AppDestination {
    @Serializable
    data object Splash : AppDestination()
}
