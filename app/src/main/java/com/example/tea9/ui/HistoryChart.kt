package com.example.tea9.ui

import android.util.TypedValue

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import com.example.tea9.practice.TestResult
import com.jjoe64.graphview.GraphView
import com.jjoe64.graphview.DefaultLabelFormatter
import com.jjoe64.graphview.series.DataPoint
import com.jjoe64.graphview.series.LineGraphSeries
import java.text.SimpleDateFormat
import java.util.Date

@Composable
internal fun HistoryChart(results: List<TestResult>) {
    val locale = LocalConfiguration.current.locales[0]
    val primary = MaterialTheme.colorScheme.primary.toArgb()
    val label = MaterialTheme.colorScheme.onSurfaceVariant.toArgb()
    val grid = MaterialTheme.colorScheme.outlineVariant.toArgb()
    Card(Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerHighest)) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text("Typing speed", style = MaterialTheme.typography.titleMedium)
            Text("CPM · all completed tests", style = MaterialTheme.typography.bodySmall)
            AndroidView(
                factory = { GraphView(it) },
                modifier = Modifier.fillMaxWidth().height(220.dp).semantics {
                    contentDescription = "Typing speed history: " + results.joinToString { "${it.cpm} CPM" }
                },
                update = { graph ->
                    graph.removeAllSeries()
                    val series = LineGraphSeries(results.mapIndexed { index, result ->
                        DataPoint(index.toDouble(), result.cpm.toDouble())
                    }.toTypedArray())
                    series.color = primary
                    series.isDrawDataPoints = true
                    series.dataPointsRadius = 4 * graph.resources.displayMetrics.density
                    series.thickness = (2 * graph.resources.displayMetrics.density).toInt()
                    graph.addSeries(series)
                    graph.viewport.setXAxisBoundsManual(true)
                    graph.viewport.setMinX(0.0)
                    graph.viewport.setMaxX((results.size - 1).coerceAtLeast(1).toDouble())
                    graph.viewport.setYAxisBoundsManual(true)
                    graph.viewport.setMinY(0.0)
                    graph.viewport.setMaxY((results.maxOf { it.cpm } * 1.2).coerceAtLeast(10.0))
                    graph.gridLabelRenderer.apply {
                        horizontalLabelsColor = label
                        verticalLabelsColor = label
                        gridColor = grid
                        textSize = TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_SP, 11f, graph.resources.displayMetrics)
                        numHorizontalLabels = minOf(results.size.coerceAtLeast(2), 3)
                        numVerticalLabels = 3
                        labelFormatter = object : DefaultLabelFormatter() {
                            override fun formatLabel(value: Double, isValueX: Boolean): String {
                                if (!isValueX) return value.toInt().toString()
                                val item = results.getOrNull(value.toInt()) ?: return ""
                                return SimpleDateFormat("d MMM", locale).format(Date(item.completedAt))
                            }
                        }
                    }
                },
            )
            Text("Average ${results.map { it.cpm }.average().toInt()} CPM", style = MaterialTheme.typography.bodySmall)
        }
    }
}
