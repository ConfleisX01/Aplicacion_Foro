package com.example.foro.components

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.AssistChip
import androidx.compose.material3.AssistChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.foro.classes.TopicsClass

@Composable
fun Topics() {
    var topicSelected by remember { mutableStateOf("") }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .horizontalScroll(state = rememberScrollState())
    ) {
        Row (
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            for (topic in TopicsClass.allTopics) {
                AssistChip(
                    onClick = {
                        topicSelected = topic.name
                    },
                    colors = AssistChipDefaults.assistChipColors(if (topicSelected == topic.name) MaterialTheme.colorScheme.secondaryContainer else MaterialTheme.colorScheme.background),
                    label = { Text(topic.name, color = if (topicSelected == topic.name) MaterialTheme.colorScheme.onSecondaryContainer else MaterialTheme.colorScheme.primary) },
                    leadingIcon = {
                        topic.icon?.let {
                            Icon(
                                it,
                                "Chip Icon",
                                Modifier.size(AssistChipDefaults.IconSize)
                            )
                        }
                    }
                )
            }
        }
    }
}