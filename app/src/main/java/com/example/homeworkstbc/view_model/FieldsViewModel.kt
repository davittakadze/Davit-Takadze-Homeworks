package com.example.homeworkstbc.view_model

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.homeworkstbc.form.FormField
import com.example.homeworkstbc.R
import com.squareup.moshi.JsonAdapter
import com.squareup.moshi.Moshi
import com.squareup.moshi.Types
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import okio.buffer
import okio.source
import java.io.InputStream

class FieldsViewModel : ViewModel() {
    private val _formSections = MutableStateFlow<List<List<FormField>>>(emptyList())
    val formSections: StateFlow<List<List<FormField>>> = _formSections


    fun loadData(context: Context) {
        viewModelScope.launch {
            val sections = parseFormFromRaw(context)
            if (sections != null) {
                _formSections.value = sections
            }
        }
    }

    private suspend fun parseFormFromRaw(context: Context): List<List<FormField>>? {
        return withContext(Dispatchers.IO) {
            val inputStream: InputStream = context.resources.openRawResource(R.raw.fields)

            val moshi = Moshi.Builder()
                .add(KotlinJsonAdapterFactory())
                .build()

            val listListType = Types.newParameterizedType(
                List::class.java,
                Types.newParameterizedType(List::class.java, FormField::class.java)
            )

            val adapter: JsonAdapter<List<List<FormField>>> =
                moshi.adapter(listListType)

            val source = inputStream.source().buffer()
            val result = adapter.fromJson(source)
            source.close()
            result

        }
    }
}