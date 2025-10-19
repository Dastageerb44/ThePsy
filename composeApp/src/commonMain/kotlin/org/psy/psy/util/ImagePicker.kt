package org.psy.psy.util

import androidx.compose.runtime.Composable

@Composable
expect fun rememberGalleryManager(onResult: (SharedImage?) -> Unit): GalleryManager

expect class GalleryManager(
    onResult: (SharedImage?) -> Unit,
) {
    fun launch()
}

@Composable
expect fun rememberCameraManager(onResult: (SharedImage?) -> Unit): CameraManager

expect class CameraManager(
    onResult: (SharedImage?) -> Unit,
) {
    fun launch()
}

expect class SharedImage

expect fun getPath(image: SharedImage): String?
