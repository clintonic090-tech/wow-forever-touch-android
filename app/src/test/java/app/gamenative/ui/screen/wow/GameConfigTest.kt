package app.gamenative.ui.screen.wow

import app.gamenative.ui.screen.wow.touch.InputPlayStyle
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder
import java.io.File

class GameConfigTest {

    @get:Rule
    val tempFolder = TemporaryFolder()

    private fun configWtf(root: File) = File(root, "${WowClientDownloader.FLAVOR_DIR}/WTF/Config.wtf")

    private fun portals(root: File) = configWtf(root).readLines().filter { it.startsWith("SET portal ") }

    private fun install(branch: String, config: String? = null): File {
        val root = tempFolder.newFolder()
        File(root, WowClientDownloader.BUILD_INFO).writeText(
            "Branch!STRING:0|Product!STRING:0\n$branch|${WowClientDownloader.TARGET_PRODUCT}\n",
        )
        config?.let { configWtf(root).apply { parentFile?.mkdirs() }.writeText(it) }
        return root
    }

    @Test
    fun noRegionPicked_newConfig_usesInstallRegion() {
        val root = install("eu")
        ensureGameConfig(root, "1920x1080", null)
        assertEquals(listOf("SET portal \"EU\""), portals(root))
    }

    @Test
    fun noRegionPicked_keepsExistingPortal() {
        val root = install("us", "SET portal \"EU\"\n")
        ensureGameConfig(root, "1920x1080", null)
        assertEquals(listOf("SET portal \"EU\""), portals(root))
    }

    @Test
    fun pickedRegion_replacesExistingPortal() {
        val root = install("us", "SET portal \"US\"\nSET gxApi \"D3D11\"\n")
        ensureGameConfig(root, "1920x1080", GameRegion.EU)
        assertEquals(listOf("SET portal \"EU\""), portals(root))
    }

    @Test
    fun resolution_alwaysMatchesContainer() {
        val root = install("us", "SET gxFullscreenResolution \"1280x720\"\nSET gxWindowedResolution \"953x720\"\n")
        ensureGameConfig(root, "1920x1080", null)
        assertEquals(
            listOf("SET gxFullscreenResolution \"1920x1080\"", "SET gxWindowedResolution \"1920x1080\""),
            configWtf(root).readLines().filter { it.contains("Resolution ") },
        )
    }

    @Test
    fun touchAndKeyboardMouseModes_disableControllerModeAndForcePcInputStyle() {
        for (style in listOf(InputPlayStyle.TOUCH_DECK, InputPlayStyle.KEYBOARD_MOUSE)) {
            val root = install(
                "us",
                "SET GamePadEnable \"1\"\nSET InputDeviceInterfaceStyle \"1\"\nSET HardwareCursor \"1\"\n",
            )
            ensureGameConfig(root, "1280x720", null, inputStyle = style)
            val lines = configWtf(root).readLines()
            assertEquals(listOf("SET GamePadEnable \"0\""), lines.filter { it.startsWith("SET GamePadEnable ") })
            assertEquals(
                listOf("SET InputDeviceInterfaceStyle \"0\""),
                lines.filter { it.startsWith("SET InputDeviceInterfaceStyle ") },
            )
            assertEquals(
                listOf("SET GamePadCursorAutoEnable \"0\""),
                lines.filter { it.startsWith("SET GamePadCursorAutoEnable ") },
            )
            assertEquals(listOf("SET HardwareCursor \"0\""), lines.filter { it.startsWith("SET HardwareCursor ") })
        }
    }

    @Test
    fun controllerAndHybridModes_reEnableGamepadInConfigWtf() {
        for (style in listOf(InputPlayStyle.CONTROLLER, InputPlayStyle.HYBRID_CONTROLLER_TOUCH)) {
            val root = install(
                "us",
                "SET GamePadEnable \"0\"\nSET InputDeviceInterfaceStyle \"0\"\nSET GamePadCursorAutoEnable \"0\"\n",
            )
            ensureGameConfig(root, "1920x1080", null, inputStyle = style)
            val lines = configWtf(root).readLines()
            assertEquals(listOf("SET GamePadEnable \"1\""), lines.filter { it.startsWith("SET GamePadEnable ") })
            assertEquals(
                listOf("SET InputDeviceInterfaceStyle \"1\""),
                lines.filter { it.startsWith("SET InputDeviceInterfaceStyle ") },
            )
            assertEquals(
                listOf("SET GamePadCursorAutoEnable \"1\""),
                lines.filter { it.startsWith("SET GamePadCursorAutoEnable ") },
            )
        }
    }

    @Test
    fun fishingSoftTargetEnabled_writesSoftTargetInteractCvars() {
        val root = install("us")
        ensureGameConfig(root, "1280x720", null, enableFishingSoftTarget = true)
        val lines = configWtf(root).readLines()
        assertEquals(listOf("SET SoftTargetInteract \"3\""), lines.filter { it.startsWith("SET SoftTargetInteract ") })
        assertEquals(listOf("SET SoftTargetInteractArc \"2\""), lines.filter { it.startsWith("SET SoftTargetInteractArc ") })
        assertEquals(listOf("SET SoftTargetInteractRange \"45\""), lines.filter { it.startsWith("SET SoftTargetInteractRange ") })
        assertEquals(listOf("SET SoftTargetWithLocked \"2\""), lines.filter { it.startsWith("SET SoftTargetWithLocked ") })
    }
}
