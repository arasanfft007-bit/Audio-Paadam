package com.example.util

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.net.Uri
import com.example.data.model.SamacheerSubject

object ExternalIntents {

    fun shareLessonOnWhatsApp(
        context: Context,
        subjectId: String,
        lessonTitle: String,
        unitLabel: String,
        lines: List<String>
    ) {
        val subject = SamacheerSubject.fromId(subjectId)
        val previewPoints = lines.take(5).joinToString("\n• ", prefix = "• ")
        val shareText = buildString {
            append("🎧 *Audio Paadam - 10th Samacheer Kalvi (2026–2027)*\n")
            append("📘 *${subject.tamilTitle}* ($unitLabel)\n")
            append("📖 *$lessonTitle*\n\n")
            append("$previewPoints\n\n")
            append("Tamil Nadu Govt School 10th Students-க்காக உருவாக்கப்பட்ட ஆடியோ பாடம்!")
        }

        val whatsappIntent = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            setPackage("com.whatsapp")
            putExtra(Intent.EXTRA_TEXT, shareText)
        }
        try {
            context.startActivity(whatsappIntent)
        } catch (_: ActivityNotFoundException) {
            val fallback = Intent(Intent.ACTION_SEND).apply {
                type = "text/plain"
                putExtra(Intent.EXTRA_TEXT, shareText)
            }
            context.startActivity(Intent.createChooser(fallback, "பாடத்தைப் பகிரவும்"))
        }
    }

    fun dialSupportPhone(context: Context, phone: String) {
        val cleanPhone = phone.filter { it.isDigit() || it == '+' }
        val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:$cleanPhone"))
        try {
            context.startActivity(intent)
        } catch (_: Exception) {
        }
    }

    fun openWhatsAppSupport(context: Context, phone: String) {
        val digits = phone.filter { it.isDigit() }
        val intlPhone = if (digits.length == 10) "91$digits" else digits
        val url = "https://wa.me/$intlPhone?text=${Uri.encode("வணக்கம்! Audio Paadam 10th Tamil Medium App குறித்துத் தொடர்பு கொள்கிறேன்.")}"
        openWebUrl(context, url)
    }

    fun openWebUrl(context: Context, url: String) {
        val safeUrl = if (url.startsWith("http://") || url.startsWith("https://")) {
            url
        } else {
            "https://$url"
        }
        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(safeUrl))
        try {
            context.startActivity(intent)
        } catch (_: Exception) {
        }
    }
}
