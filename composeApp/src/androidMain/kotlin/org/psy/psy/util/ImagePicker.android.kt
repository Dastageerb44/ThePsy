package org.psy.psy.util

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.core.content.FileProvider
import java.io.File

@Composable
actual fun rememberGalleryManager(onResult: (SharedImage?) -> Unit): GalleryManager {
    val context = LocalContext.current
    val galleryLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia(),
        onResult = { uri ->
            onResult(uri?.let { SharedImage(it) })
        }
    )
    return remember { GalleryManager { galleryLauncher.launch(it) } }
}

actual class GalleryManager actual constructor(
    private val onLaunch: (ActivityResultContracts.PickVisualMedia.VisualMediaType) -> Unit
) {
    actual fun launch() {
        onLaunch(ActivityResultContracts.PickVisualMedia.ImageOnly)
    }
}

@Composable
actual fun rememberCameraManager(onResult: (SharedImage?) -> Unit): CameraManager {
    val context = LocalContext.current
    val cameraLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.TakePicture(),
        onResult = { success ->
            if (success) {
                onResult(SharedImage(tempUri!!))
            }
        }
    )
    return remember { CameraManager(context, cameraLauncher::launch) }
}

private var tempUri: Uri? = null

actual class CameraManager actual constructor(
    private val context: android.content.Context,
    private val onLaunch: (Uri) -> Unit
) {
    actual fun launch() {
        tempUri = FileProvider.getUriForFile(
            context,
            "${context.packageName}.provider",
            File.createTempFile("picture", ".jpg", context.cacheDir)
        )
        onLaunch(tempUri!!)
    }
}

actual typealias SharedImage = Uri

actual fun getPath(image: SharedImage): String? {
    return image.toString()
}