package br.com.leitorqr

import org.junit.Assert.assertTrue
import org.junit.Test

class PaletaAcessivelTest {

    private fun luminancia(hex: String): Double {
        require(hex.matches(Regex("^#[0-9A-Fa-f]{6}$"))) { "Cor inválida: $hex" }
        val channels = listOf(1, 3, 5).map { start ->
            hex.substring(start, start + 2).toInt(16) / 255.0
        }
        val linear = channels.map { value ->
            if (value <= 0.04045) value / 12.92
            else Math.pow((value + 0.055) / 1.055, 2.4)
        }
        return 0.2126 * linear[0] + 0.7152 * linear[1] + 0.0722 * linear[2]
    }

    private fun contraste(foreground: String, background: String): Double {
        val values = listOf(luminancia(foreground), luminancia(background)).sortedDescending()
        return (values[0] + 0.05) / (values[1] + 0.05)
    }

    private fun textoAA(label: String, foreground: String, background: String) {
        val ratio = contraste(foreground, background)
        assertTrue("$label precisa de pelo menos 4,5:1; encontrado %.2f:1".format(ratio), ratio >= 4.5)
    }

    @Test
    fun temaClaroMantemContrasteDeTextoEAcoes() {
        textoAA("Texto principal claro", "#30242D", "#FBF7F6")
        textoAA("Texto secundário claro", "#62545F", "#FBF7F6")
        textoAA("Botão primário claro", "#FFFFFF", "#6D3F67")
        textoAA("Ação dourada clara", "#FFFFFF", "#805B1D")
        textoAA("Ação de sucesso clara", "#FFFFFF", "#36664F")
        textoAA("Erro claro", "#FFFFFF", "#A02F42")
        textoAA("Rosa antigo claro", "#9C4568", "#F3E1E8")
    }

    @Test
    fun temaEscuroMantemContrasteDeTextoEAcoes() {
        textoAA("Texto principal escuro", "#F8F0F6", "#211A22")
        textoAA("Texto secundário escuro", "#D3C3D0", "#211A22")
        textoAA("Botão primário escuro", "#211A22", "#C69AC0")
        textoAA("Ação dourada escura", "#4A3B25", "#E7C47E")
        textoAA("Ação de sucesso escura", "#2D4538", "#9BC8AA")
        textoAA("Erro escuro", "#4C2B35", "#F0A0AC")
        textoAA("Rosa antigo escuro", "#E2A0B7", "#4C303E")
    }

    @Test
    fun indicadoresNaoTextuaisMantemContrasteMinimoTresParaUm() {
        assertTrue(contraste("#7D6C78", "#FFFCFB") >= 3.0)
        assertTrue(contraste("#8B788F", "#2B222D") >= 3.0)
        assertTrue(contraste("#87517B", "#FBF7F6") >= 3.0)
        assertTrue(contraste("#E5B0D5", "#211A22") >= 3.0)
    }
}
