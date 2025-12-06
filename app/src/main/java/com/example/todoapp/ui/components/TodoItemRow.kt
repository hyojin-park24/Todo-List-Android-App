package com.example.todoapp.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import com.example.todoapp.data.Todo

@Composable
fun TodoItemRow(
    todo: Todo,
    onToggleDone: () -> Unit,
    onDelete: () -> Unit,
    onEdit: () -> Unit
) {
    // 완료된 항목 스타일 정의
    val textStyle: TextStyle =
        if (todo.isDone) {
            MaterialTheme.typography.bodyLarge.copy(
                textDecoration = TextDecoration.LineThrough
            )
        } else {
            MaterialTheme.typography.bodyLarge
        }

    // 완료 여부에 따른 opacity
    val rowAlpha = if (todo.isDone) 0.5f else 1f

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
            .alpha(rowAlpha),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {

        // 왼쪽: 체크박스 + 제목
        Row(modifier = Modifier.weight(1f)) {

            Checkbox(
                checked = todo.isDone,
                onCheckedChange = { onToggleDone() }
            )

            Spacer(modifier = Modifier.width(8.dp))

            Text(
                text = todo.title,
                style = textStyle,
                modifier = Modifier.weight(1f)
            )
        }

        // 오른쪽: 수정 및 삭제 기능
        Row {
            IconButton(onClick = { onEdit() }) {
                Icon(
                    imageVector = Icons.Default.Edit,
                    contentDescription = "Edit Todo"
                )
            }

            IconButton(onClick = { onDelete() }) {
                Icon(
                    imageVector = Icons.Filled.Delete,
                    contentDescription = "Delete Todo"
                )
            }
        }
    }
}