package com.pdm0126.labo4_pdm.Navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

sealed interface Routes : NavKey {

    @Serializable
    data object Tasks : Routes
}
