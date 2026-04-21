package studio.axzet.keynest.features.passwords.domain.usecases

import android.content.Context
import javax.inject.Inject

class CopyToClipboardUseCase @Inject constructor() {
    operator fun invoke(text: String, context: Context, label: String = "KeyNest") {
        val clipboardManager = context.getSystemService(Context.CLIPBOARD_SERVICE) as android.content.ClipboardManager
        val clip = android.content.ClipData.newPlainText(label, text)
        clipboardManager.setPrimaryClip(clip)
    }
}