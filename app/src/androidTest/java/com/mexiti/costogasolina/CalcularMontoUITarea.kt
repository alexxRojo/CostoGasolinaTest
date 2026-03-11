package com.mexiti.costogasolina

import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performTextInput
import org.junit.Rule
import org.junit.Test
import java.text.NumberFormat

class CalcularMontoUITarea {


    @get :Rule
    val composeTestRule = createComposeRule()

    @Test
    fun calcularMontoTest_20l_24_95() {
        composeTestRule.setContent {
            CostGasLayout()
        }

        composeTestRule.onNodeWithText("Ingresa precio por litro de Gasolina")
            .performTextInput("22.35")
        composeTestRule.onNodeWithText("Litros")
            .performTextInput("40.0")

        val montoEsperado = NumberFormat.getCurrencyInstance().format(894.0)

        composeTestRule.onNodeWithText("Monto Total: $montoEsperado")
            .assertExists("No se encontró ningún textfield con este texto")


    }
}
