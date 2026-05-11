package com.explicyt.soulconnector.data.repository

import android.net.Uri
import android.util.Log
import com.cloudinary.android.MediaManager
import com.cloudinary.android.callback.ErrorInfo
import com.cloudinary.android.callback.UploadCallback
import kotlinx.coroutines.suspendCancellableCoroutine
import okhttp3.Request
import kotlin.coroutines.resume
import kotlin.coroutines.resumeWithException

class CloudinaryRepository {

    private val uploadPreset = "soulconnector_preset"

    suspend fun uploadImage(uri: Uri, folder: String): String{
        return suspendCancellableCoroutine { continuation ->
            MediaManager.get()
                .upload(uri)
                .option("folder", folder)
                .option("upload_preset", uploadPreset)
                .option("resource_type", "image")
                .callback( object : UploadCallback {
                    override fun onStart(requestId: String) {
                        Log.d("Cloudinary", "Subida iniciada.")
                    }
                    override fun onProgress(requestId: String, bytes: Long, totalBytes: Long) {}

                    override fun onSuccess(requestId: String, resultData: Map<*, *>) {
                        val url = resultData["secure_url"] as? String
                        if ( url != null ) {
                            continuation.resume(url)
                        } else {
                            continuation.resumeWithException(
                                Exception("No se recibió URL de Cloudinary")
                            )
                        }
                    }

                    /**
                     * If the upload fails
                     *
                     */
                    override fun onError(requestId: String?, error: ErrorInfo?) {
                        continuation.resumeWithException(
                            Exception("Error Cloudinary, ${error?.description}")
                        )
                    }

                    /**
                     * Function to retry loading
                     *
                     */
                    override fun onReschedule(requestId: String, error: ErrorInfo?) {
                        continuation.resumeWithException(
                            Exception("Upload repogramado, ${error?.description}")
                        )
                    }


                }).dispatch()
        }
    }


}