package id.co.egifcb.peklatour.peklatour.core.designsystem.utils

import android.text.Html
import java.text.NumberFormat
import java.text.SimpleDateFormat
import java.util.Locale

private val IndonesianLocale: Locale = Locale.forLanguageTag("id-ID")

/**
 * Formatting helpers aligned with Pekla Tour's Voice & Content Strategy:
 * - Rupiah with thousand dots ("Rp 450.000", "Rp 450.000/Hari")
 * - Clear Indonesian duration units ("3 Hari 2 Malam")
 */
object CanopyFormat {

    fun formatRupiah(amount: Long): String {
        val formatter = NumberFormat.getNumberInstance(IndonesianLocale).apply {
            maximumFractionDigits = 0
            minimumFractionDigits = 0
        }
        return "Rp ${formatter.format(amount)}"
    }

    fun formatRupiah(amount: Int): String = formatRupiah(amount.toLong())

    fun formatRupiahPerDay(amount: Long): String = "${formatRupiah(amount)}/Hari"

    fun formatRupiah(raw: String): String {
        val cleaned = raw.trim().toDoubleOrNull()?.toLong() ?: return raw
        return formatRupiah(cleaned)
    }

    fun formatDuration(days: Int, nights: Int = (days - 1).coerceAtLeast(0)): String =
        when {
            days <= 0 -> ""
            nights <= 0 -> "$days Hari"
            else -> "$days Hari $nights Malam"
        }

    fun formatDate(
        rawDate: String,
        fromPattern: String = "dd/MM/yyyy",
        toPattern: String = "EEEE, dd MMMM yyyy",
    ): String = runCatching {
        val input = SimpleDateFormat(fromPattern, IndonesianLocale)
        val parsed = input.parse(rawDate) ?: return rawDate
        SimpleDateFormat(toPattern, IndonesianLocale).format(parsed)
    }.getOrDefault(rawDate)

    fun stripHtml(rawHtml: String): String =
        Html.fromHtml(rawHtml, Html.FROM_HTML_MODE_COMPACT).toString().trim()
}
