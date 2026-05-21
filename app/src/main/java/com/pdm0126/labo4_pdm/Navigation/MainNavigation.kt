package com.pdm0126.labo4_pdm.Navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.pdm0126.labo4_pdm.View.TaskScreen
import com.pdm0126.labo4_pdm.ViewModel.GeneralViewModel

@Composable
fun MainNavigation() {
    val backStack = rememberNavBackStack(Routes.Tasks)

    val viewModel: GeneralViewModel = viewModel()

    NavDisplay(
        backStack = backStack,
        onBack = { backStack.removeLastOrNull() },
        entryProvider = entryProvider {

            entry<Routes.Tasks> {
                TaskScreen(
                    viewModel = viewModel,

                )
            }
        }
    )
}
