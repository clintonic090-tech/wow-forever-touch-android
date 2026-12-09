package app.gamenative.ui.screen.wow

import android.content.Context
import timber.log.Timber
import java.io.File
import java.io.InputStream

/**
 * Installs or removes bundled first-party WoW Forever Touch companion add-ons
 * (such as [FISHING_ADDON_NAME]) in `<gameRoot>/_forever_/Interface/AddOns/` without
 * touching any other player-installed add-ons.
 */
object BuiltInAddonInstaller {
    const val FISHING_ADDON_NAME = "WoWForeverFishing"
    const val FISHING_ADDON_ASSET_DIR = "addons/WoWForeverFishing"
    val FISHING_ADDON_FILES = listOf(
        "WoWForeverFishing.toc",
        "WoWForeverFishing.lua",
    )

    fun fishingAddonDir(gameRoot: File): File =
        File(gameRoot, "${WowClientDownloader.FLAVOR_DIR}/Interface/AddOns/$FISHING_ADDON_NAME")

    /**
     * Ensures [FISHING_ADDON_NAME] is installed and up to date when [enabled] is true,
     * or cleanly removed when [enabled] is false.
     */
    fun syncFishingAddon(context: Context, gameRoot: File, enabled: Boolean): Boolean {
        val targetDir = fishingAddonDir(gameRoot)
        return syncAddonFiles(
            targetDir = targetDir,
            files = FISHING_ADDON_FILES,
            enabled = enabled,
            openSource = { fileName -> context.assets.open("$FISHING_ADDON_ASSET_DIR/$fileName") },
        )
    }

    internal fun syncAddonFiles(
        targetDir: File,
        files: List<String>,
        enabled: Boolean,
        openSource: (String) -> InputStream,
    ): Boolean {
        if (!enabled) {
            if (targetDir.exists()) {
                val deleted = targetDir.deleteRecursively()
                Timber.i("Removed built-in add-on %s (deleted=%s)", targetDir.name, deleted)
                return deleted
            }
            return false
        }

        if (!targetDir.exists() && !targetDir.mkdirs()) {
            Timber.w("Could not create add-on directory %s", targetDir)
            return false
        }

        var wroteAny = false
        for (fileName in files) {
            val dest = File(targetDir, fileName)
            val bytes = openSource(fileName).use { it.readBytes() }
            val existing = if (dest.isFile) dest.readBytes() else null
            if (existing == null || !existing.contentEquals(bytes)) {
                dest.writeBytes(bytes)
                wroteAny = true
            }
        }
        Timber.i("Synced built-in add-on %s at %s (updated=%s)", targetDir.name, targetDir, wroteAny)
        return true
    }
}
