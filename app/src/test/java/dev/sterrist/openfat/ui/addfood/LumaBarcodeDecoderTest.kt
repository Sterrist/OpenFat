package dev.sterrist.openfat.ui.addfood

import com.google.zxing.BarcodeFormat
import com.google.zxing.MultiFormatWriter
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class LumaBarcodeDecoderTest {
    /** Кадр с штрихкодом: белое поле вокруг, [stride] больше ширины, как у реальных кадров камеры. */
    private fun frame(code: String, format: BarcodeFormat, stride: Int = 0): Triple<ByteArray, Int, Pair<Int, Int>> {
        val matrix = MultiFormatWriter().encode(code, format, 300, 120)
        val width = matrix.width + 80
        val height = matrix.height + 40
        val rowStride = if (stride > 0) stride else width
        val luma = ByteArray(rowStride * height) { 255.toByte() }
        for (y in 0 until matrix.height) for (x in 0 until matrix.width) {
            if (matrix[x, y]) luma[(y + 20) * rowStride + x + 40] = 0
        }
        return Triple(luma, rowStride, width to height)
    }

    @Test
    fun readsEan13() {
        val (luma, stride, size) = frame("4600051000019", BarcodeFormat.EAN_13)
        assertEquals("4600051000019",LumaBarcodeDecoder().decode(luma, stride, size.first, size.second))
    }

    @Test
    fun readsEan8WithPaddedRows() {
        val (luma, stride, size) = frame("96385074", BarcodeFormat.EAN_8, stride = 480)
        assertEquals("96385074", LumaBarcodeDecoder().decode(luma, stride, size.first, size.second))
    }

    @Test
    fun emptyFrameGivesNull() {
        val luma = ByteArray(400 * 200) { 200.toByte() }
        assertNull(LumaBarcodeDecoder().decode(luma, 400, 400, 200))
    }
}
