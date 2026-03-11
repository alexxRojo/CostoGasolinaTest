package com.mexiti.costogasolina

import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performTextInput
import org.junit.Rule
import org.junit.Test
import java.text.NumberFormat

class CalcularMontoUITest {

    @get :Rule
    val composeTestRule = createComposeRule()

    @Test
    fun calcularMontoTest_20l_24_95() {
        composeTestRule.setContent {
            CostGasLayout()
        }

        composeTestRule.onNodeWithText("Ingresa precio por litro de Gasolina")
            .performTextInput("24.95")
        composeTestRule.onNodeWithText("Litros")
            .performTextInput("20.0")

        val montoEsperado = NumberFormat.getCurrencyInstance().format(499.0)

        composeTestRule.onNodeWithText("Monto Total: $montoEsperado")
            .assertExists("No se encontró ningun textfieldcon este texto")


    }
}