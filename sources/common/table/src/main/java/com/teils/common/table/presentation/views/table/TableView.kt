package com.teils.common.table.presentation.views.table

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

/**
 * # TableView
 *
 * Компонент таблицы
 *
 * @param rows матрица из элементов любого типа
 * @param columnCount количество столбцов
 * @param modifier модификатор Compose
 * @param borderColor устанавливает цвет разделителей внутри таблицы
 * @param cell Composable функция с реализацией ui одной ячейки.
 * Если в матрице элемент отсутствует, передается null, иначе содержание ячейки из матрицы.
 */
@Composable
fun <T : Any> TableView(
    rows: List<List<T>>,
    columnCount: Int,
    modifier: Modifier = Modifier,
    borderColor: Color = MaterialTheme.colorScheme.onSurfaceVariant.copy(0.3f),
    cell: @Composable (content: T?) -> Unit
) {
    val horizontalScrollState = rememberScrollState()

    Row(
        modifier
            .horizontalScroll(state = horizontalScrollState, overscrollEffect = null)
            .height(IntrinsicSize.Min)
    ) {
        for (columnIndex in 0 until columnCount) {
            Column(Modifier.width(IntrinsicSize.Max)) {
                rows.forEachIndexed { rowIndex, row ->
                    cell(row.getOrNull(columnIndex))

                    if (rowIndex < rows.size - 1) {
                        HorizontalDivider(
                            modifier = Modifier.fillMaxWidth(),
                            thickness = 1.dp,
                            color = borderColor,
                        )
                    }
                }
            }

            if (columnIndex < columnCount - 1) {
                VerticalDivider(
                    modifier = Modifier.fillMaxHeight(),
                    thickness = 1.dp,
                    color = borderColor,
                )
            }
        }
    }
}