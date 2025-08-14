package com.example.common

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog

@Composable
fun CollectionNameChangeDialog(
    headText: String? = null,
    prefilledText: String = "",
    onDismiss: () -> Unit,
    onConfirm: (String) -> Unit
) {
    var collectionName by remember { mutableStateOf(prefilledText) }
    var isError by remember { mutableStateOf(false) }
    val maxLength = 200

    Dialog(onDismissRequest = onDismiss) {
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp)
        ) {
            Column(
                modifier = Modifier.padding(16.dp)
            ) {
                Row(
                    modifier = Modifier.padding(start = 16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    headText?.let { Text(text = it) }

                    Spacer(modifier = Modifier.weight(1f))

                    IconButton(onClick = onDismiss) {
                        Icon(imageVector = Icons.Default.Close, contentDescription = null)
                    }
                }

                TextField(
                    value = collectionName,
                    onValueChange = { newText ->
                        collectionName = newText

                        isError = newText.length > maxLength || newText.isBlank()
                    },
                    modifier = Modifier
                        .padding(16.dp),
                    placeholder = { Text("Придумайте название коллекции") },
                    isError = isError,
                    supportingText = {
                        when {
                            isError && collectionName.isBlank() -> Text(
                                text = "Поле не может быть пустым",
                                color = MaterialTheme.colorScheme.error
                            )

                            isError && collectionName.length > maxLength -> Text(
                                text = "Максимум $maxLength символов. ${collectionName.length}/$maxLength",
                                color = MaterialTheme.colorScheme.error
                            )

                            else -> Text("${collectionName.length}/$maxLength")
                        }
                    },
                    maxLines = 2,
                    trailingIcon = {
                        if (collectionName.isNotBlank()) {
                            Icon(
                                painter = painterResource(id = R.drawable.cancel_24px),
                                contentDescription = null,
                                modifier = Modifier.clickable { collectionName = "" },
                            )
                        }
                    },
                    singleLine = true
                )

                Spacer(modifier = Modifier.padding(16.dp))

                Button(
                    onClick = {
                        onConfirm(collectionName)
                        onDismiss()
                    },
                    enabled = !isError && collectionName.isNotBlank(),
                    modifier = Modifier.align(Alignment.End)
                ) {
                    Text("Готово")
                }
            }
        }
    }
}