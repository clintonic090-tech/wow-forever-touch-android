package app.gamenative.ui.screen.wow

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder
import java.io.ByteArrayInputStream
import java.io.File

class BuiltInAddonInstallerTest {

    @get:Rule
    val tempFolder = TemporaryFolder()

    @Test
    fun syncAddonFiles_installsUpdatesAndRemovesWithoutTouchingOtherAddons() {
        val gameRoot = tempFolder.newFolder()
        val addonsRoot = File(gameRoot, "${WowClientDownloader.FLAVOR_DIR}/Interface/AddOns")
        val neighborAddon = File(addonsRoot, "Details").apply { mkdirs() }
        val neighborFile = File(neighborAddon, "Details.toc").apply { writeText("## Title: Details\n") }

        val targetDir = BuiltInAddonInstaller.fishingAddonDir(gameRoot)
        val v1Sources = mapOf(
            "WoWForeverFishing.toc" to "## Interface: 16001\nWoWForeverFishing.lua\n".toByteArray(),
            "WoWForeverFishing.lua" to "-- v1\n".toByteArray(),
        )

        assertTrue(
            BuiltInAddonInstaller.syncAddonFiles(
                targetDir = targetDir,
                files = BuiltInAddonInstaller.FISHING_ADDON_FILES,
                enabled = true,
                openSource = { ByteArrayInputStream(v1Sources.getValue(it)) },
            ),
        )
        assertTrue(File(targetDir, "WoWForeverFishing.toc").isFile)
        assertEquals("-- v1\n", File(targetDir, "WoWForeverFishing.lua").readText())
        assertTrue(neighborFile.isFile)

        // Updating overwrites changed files cleanly
        val v2Sources = v1Sources + ("WoWForeverFishing.lua" to "-- v2\n".toByteArray())
        assertTrue(
            BuiltInAddonInstaller.syncAddonFiles(
                targetDir = targetDir,
                files = BuiltInAddonInstaller.FISHING_ADDON_FILES,
                enabled = true,
                openSource = { ByteArrayInputStream(v2Sources.getValue(it)) },
            ),
        )
        assertEquals("-- v2\n", File(targetDir, "WoWForeverFishing.lua").readText())

        // Disabling removes ONLY WoWForeverFishing and leaves other addons intact
        assertTrue(
            BuiltInAddonInstaller.syncAddonFiles(
                targetDir = targetDir,
                files = BuiltInAddonInstaller.FISHING_ADDON_FILES,
                enabled = false,
                openSource = { error("Should not open sources when disabled") },
            ),
        )
        assertFalse(targetDir.exists())
        assertTrue(neighborFile.isFile)
    }
}
