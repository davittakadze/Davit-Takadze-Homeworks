package com.example.homeworkstbc.data.repository


import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.net.Uri
import androidx.core.content.FileProvider
import com.example.homeworkstbc.data.common.NetworkConstants.CLOUDINARY_CLOUD_NAME
import com.example.homeworkstbc.data.common.NetworkConstants.CLOUDINARY_PRESET
import com.example.homeworkstbc.data.remote.apiService.CloudinaryApi
import com.example.homeworkstbc.domain.repository.ImageRepository
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.RequestBody.Companion.toRequestBody
import java.io.ByteArrayOutputStream
import java.io.File
import javax.inject.Inject

class ImageRepositoryImpl @Inject constructor(
    private val api: CloudinaryApi,
    @param:ApplicationContext private val context: Context
) : ImageRepository {

    override suspend fun processAndUploadImage(uri: Uri): String? = withContext(Dispatchers.IO) {
        try {
            val inputStream = context.contentResolver.openInputStream(uri)
            val bitmap = BitmapFactory.decodeStream(inputStream)
            inputStream?.close()

            val outputStream = ByteArrayOutputStream()
            bitmap?.compress(Bitmap.CompressFormat.JPEG, 80, outputStream)
            val imageBytes = outputStream.toByteArray()
            bitmap?.recycle()

            val requestFile = imageBytes.toRequestBody("image/jpeg".toMediaTypeOrNull())
            val filePart = MultipartBody.Part.createFormData("file", "profile.jpg", requestFile)

            val presetPart = CLOUDINARY_PRESET.toRequestBody("text/plain".toMediaTypeOrNull())

            val response = api.uploadImage(
                cloudName = CLOUDINARY_CLOUD_NAME,
                file = filePart,
                uploadPreset = presetPart
            )

            if (response.isSuccessful) {
                response.body()?.url
            } else {
                null
            }
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }

    override suspend fun createTempImageFile(): Uri = withContext(Dispatchers.IO) {
        val tmpFile = File.createTempFile("profile_img_", ".jpg", context.cacheDir).apply {
            createNewFile()
            deleteOnExit()
        }

        return@withContext FileProvider.getUriForFile(
            context,
            "com.example.homeworkstbc.fileprovider",
            tmpFile
        )
    }

}