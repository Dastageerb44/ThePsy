package org.psy.psy.util

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import platform.UIKit.*

@Composable
actual fun rememberGalleryManager(onResult: (SharedImage?) -> Unit): GalleryManager {
    val imagePicker = remember { UIImagePickerController() }
    val galleryDelegate = remember { GalleryDelegate(onResult) }
    return remember {
        imagePicker.sourceType = UIImagePickerControllerSourceType.UIImagePickerControllerSourceTypePhotoLibrary
        imagePicker.delegate = galleryDelegate
        GalleryManager(imagePicker)
    }
}

actual class GalleryManager actual constructor(
    private val imagePicker: UIImagePickerController
) {
    actual fun launch() {
        UIApplication.sharedApplication.keyWindow?.rootViewController?.presentViewController(
            imagePicker,
            true,
            null
        )
    }
}

@Composable
actual fun rememberCameraManager(onResult: (SharedImage?) -> Unit): CameraManager {
    val imagePicker = remember { UIImagePickerController() }
    val cameraDelegate = remember { CameraDelegate(onResult) }
    return remember {
        imagePicker.sourceType = UIImagePickerControllerSourceType.UIImagePickerControllerSourceTypeCamera
        imagePicker.delegate = cameraDelegate
        CameraManager(imagePicker)
    }
}

actual class CameraManager actual constructor(
    private val imagePicker: UIImagePickerController
) {
    actual fun launch() {
        UIApplication.sharedApplication.keyWindow?.rootViewController?.presentViewController(
            imagePicker,
            true,
            null
        )
    }
}

private class GalleryDelegate(
    private val onResult: (SharedImage?) -> Unit
) : NSObject(), UIImagePickerControllerDelegateProtocol, UINavigationControllerDelegateProtocol {
    override fun imagePickerController(
        picker: UIImagePickerController,
        didFinishPickingMediaWithInfo: Map<Any?, *>,
    ) {
        val image = didFinishPickingMediaWithInfo[UIImagePickerControllerOriginalImage] as? UIImage
        onResult(image?.let { SharedImage(it) })
        picker.dismissViewControllerAnimated(true, null)
    }

    override fun imagePickerControllerDidCancel(picker: UIImagePickerController) {
        onResult(null)
        picker.dismissViewControllerAnimated(true, null)
    }
}

private class CameraDelegate(
    private val onResult: (SharedImage?) -> Unit
) : NSObject(), UIImagePickerControllerDelegateProtocol, UINavigationControllerDelegateProtocol {
    override fun imagePickerController(
        picker: UIImagePickerController,
        didFinishPickingMediaWithInfo: Map<Any?, *>,
    ) {
        val image = didFinishPickingMediaWithInfo[UIImagePickerControllerOriginalImage] as? UIImage
        onResult(image?.let { SharedImage(it) })
        picker.dismissViewControllerAnimated(true, null)
    }

    override fun imagePickerControllerDidCancel(picker: UIImagePickerController) {
        onResult(null)
        picker.dismissViewControllerAnimated(true, null)
    }
}

actual data class SharedImage(val image: UIImage)

actual fun getPath(image: SharedImage): String? {
    val imageData = UIImageJPEGRepresentation(image.image, 1.0)
    val tempDir = NSTemporaryDirectory()
    val tempFile = tempDir + "/" + NSUUID.UUID().UUIDString() + ".jpg"
    imageData?.writeToFile(tempFile, true)
    return tempFile
}