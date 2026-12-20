package xyz.nextalone.nnngram.helpers

import android.content.Context
import org.telegram.messenger.LocaleController
import org.telegram.messenger.R
import org.telegram.messenger.UserConfig
import org.telegram.ui.ActionBar.AlertDialog
import org.telegram.ui.ActionBar.Theme
import xyz.nextalone.gen.Config

object StarsReactionHelper {
    @JvmStatic
    fun shouldHideChannelStarsReaction(currentAccount: Int): Boolean {
        return UserConfig.getInstance(currentAccount).isPremium() && Config.hideChannelStarsReaction
    }

    @JvmStatic
    fun shouldConfirmStarsReaction(currentAccount: Int): Boolean {
        return UserConfig.getInstance(currentAccount).isPremium() && Config.confirmStarsReaction
    }

    @JvmStatic
    fun createConfirmDialog(
        context: Context,
        resourcesProvider: Theme.ResourcesProvider?,
        count: Long,
        onConfirm: Runnable,
        onCancel: Runnable?
    ): AlertDialog {
        var decided = false
        val message = if (count == 1L) {
            LocaleController.getString(R.string.confirmSendStarsReactionOne)
        } else {
            LocaleController.formatString(R.string.confirmSendStarsReactionMany, count)
        }
        val dialog = AlertDialog.Builder(context, resourcesProvider)
            .setTitle(LocaleController.getString(R.string.confirmStarsReaction))
            .setMessage(message)
            .setPositiveButton(LocaleController.getString(R.string.Send)) { _, _ ->
                if (!decided) {
                    decided = true
                    onConfirm.run()
                }
            }
            .setNegativeButton(LocaleController.getString(R.string.Cancel)) { _, _ ->
                if (!decided) {
                    decided = true
                    onCancel?.run()
                }
            }
            .create()
        dialog.setOnDismissListener {
            if (!decided) {
                decided = true
                onCancel?.run()
            }
        }
        return dialog
    }
}
