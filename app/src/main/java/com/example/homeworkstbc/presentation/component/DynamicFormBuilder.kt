package com.example.homeworkstbc.presentation.component

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.homeworkstbc.presentation.screen.form_field.model.FieldType
import com.example.homeworkstbc.presentation.screen.form_field.model.FormFieldUI
import com.example.homeworkstbc.presentation.theme.Black
import com.example.homeworkstbc.presentation.theme.Blue
import com.example.homeworkstbc.presentation.theme.GetTheme
import com.example.homeworkstbc.presentation.theme.Gray

@Composable
fun DynamicFormBuilder(
    section: List<List<FormFieldUI>>,
    userAnswers: Map<Int, String>,
    errorFields: Set<Int>,
    onValueChange: (Int, String) -> Unit,
    onSubmit: () -> Unit
) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        items(section) { forms ->

            Card(
                shape = RoundedCornerShape(12.dp),
                elevation = CardDefaults.cardElevation(8.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 16.dp),
                colors = CardDefaults.cardColors(containerColor = GetTheme.colors.background)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    forms.forEachIndexed { index, field ->

                        val currentValue = userAnswers[field.fieldId] ?: ""
                        val isError = errorFields.contains(field.fieldId)

                        when (field.fieldType) {
                            FieldType.INPUT -> {
                                MyInputField(
                                    field = field,
                                    value = currentValue,
                                    onValueChange = { newValue ->
                                        onValueChange(field.fieldId, newValue)
                                    })
                            }

                            FieldType.CHOOSER -> {
                                MyChooserField(
                                    field = field,
                                    value = currentValue,
                                )
                            }
                        }
                        if (index < forms.lastIndex) {
                            Spacer(modifier = Modifier.height(12.dp))
                        }
                    }
                }
            }
        }

        item {
            Spacer(modifier = Modifier.height(24.dp))
            Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.CenterEnd) {
                Button(
                    onClick = onSubmit,
                    modifier = Modifier.wrapContentWidth().height(48.dp),
                    shape = RoundedCornerShape(24.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Blue)
                ) {
                    Text("Register", color = GetTheme.colors.textPrimary, style = GetTheme.typography.medium)
                    Spacer(Modifier.width(8.dp))
                    Icon(Icons.AutoMirrored.Filled.ArrowForward, null, Modifier.size(16.dp))
                }
            }
            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

@Composable
private fun MyInputField(
    field: FormFieldUI,
    value: String,
    onValueChange: (String) -> Unit,
) {
    FormFieldWrapper(iconUrl = field.icon) {
        BasicTextField(
            value = value,
            onValueChange = { onValueChange(it) },
            modifier = Modifier.fillMaxWidth(),
            textStyle = TextStyle(
                color = GetTheme.colors.textPrimary,
                fontSize = 16.sp,
            ),
            keyboardOptions = KeyboardOptions(
                keyboardType = if (field.keyboard == "number") KeyboardType.Number
                else KeyboardType.Text
            ),
            decorationBox = { innerTextField ->
                if (value.isEmpty()) {
                    Text(
                        text = field.hint, color = Gray, style = GetTheme.typography.medium
                    )
                }
                innerTextField()
            })
    }
}

@Composable
private fun MyChooserField(
    field: FormFieldUI,
    value: String,
) {
    FormFieldWrapper(
        iconUrl = field.icon,
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 4.dp)
        ) {
            Text(
                text = value.ifEmpty { field.hint },
                color = if (value.isEmpty()) Gray else Black,
                fontSize = 16.sp
            )
        }
    }
}