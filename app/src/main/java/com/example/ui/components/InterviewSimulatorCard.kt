package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.listSaver
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshots.SnapshotStateMap
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.CareerData
import com.example.model.AppState
import com.example.ui.QaViewModel
import com.example.ui.theme.LocalQaColors
import kotlin.math.roundToInt

private val stringMapSaver = listSaver<SnapshotStateMap<String, String>, String>(
    save = { map -> map.entries.flatMap { listOf(it.key, it.value) } },
    restore = { flat ->
        mutableStateMapOf<String, String>().apply {
            for (i in 0 until flat.size - 1 step 2) {
                put(flat[i], flat[i + 1])
            }
        }
    }
)

private val boolMapSaver = listSaver<SnapshotStateMap<String, Boolean>, String>(
    save = { map -> map.filterValues { it }.keys.toList() },
    restore = { keys ->
        mutableStateMapOf<String, Boolean>().apply {
            keys.forEach { put(it, true) }
        }
    }
)

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun InterviewSimulatorCard(
    state: AppState,
    viewModel: QaViewModel
) {
    val qa = LocalQaColors.current
    var selectedCategory by rememberSaveable { mutableStateOf("الكل") }
    var reviewOnly by rememberSaveable { mutableStateOf(false) }

    val expandedMap = rememberSaveable(saver = boolMapSaver) { mutableStateMapOf() }
    val revealedMap = rememberSaveable(saver = boolMapSaver) { mutableStateMapOf() }
    val draftsMap = rememberSaveable(saver = stringMapSaver) { mutableStateMapOf() }

    val allQuestions = CareerData.INTERVIEW
    val masteredCount = allQuestions.count { state.progress["iv:${it.id}"] == "mastered" }
    val reviewCount = allQuestions.count { state.progress["iv:${it.id}"] == "review" }
    val masteredPct = if (allQuestions.isNotEmpty()) {
        ((masteredCount.toDouble() / allQuestions.size) * 100.0).roundToInt()
    } else 0

    val filtered = allQuestions.filter { item ->
        val catOk = selectedCategory == "الكل" || item.category == selectedCategory
        val reviewOk = !reviewOnly || state.progress["iv:${item.id}"] == "review"
        catOk && reviewOk
    }

    SectionCard {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "🎤 محاكي مقابلات العمل (${allQuestions.size})",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.weight(1f)
            )
            Text(
                text = "أتقنت $masteredCount/${allQuestions.size}",
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.Bold
            )
        }
        Spacer(modifier = Modifier.height(6.dp))
        QaProgressBar(pct = masteredPct)
        Spacer(modifier = Modifier.height(6.dp))
        Text(
            text = "اكتب إجابتك بنفسك أولاً، ثم قارنها بالإجابة النموذجية وقيّم جاهزيتك.",
            style = MaterialTheme.typography.bodySmall,
            color = qa.muted
        )
        Spacer(modifier = Modifier.height(10.dp))

        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(CareerData.INTERVIEW_CATEGORIES) { cat ->
                QaFilterChip(
                    text = cat,
                    selected = selectedCategory == cat,
                    onClick = { selectedCategory = cat },
                    testTag = "interview_cat_${cat.hashCode()}"
                )
            }
            if (reviewCount > 0 || reviewOnly) {
                item {
                    QaFilterChip(
                        text = "للمراجعة ($reviewCount)",
                        selected = reviewOnly,
                        onClick = { reviewOnly = !reviewOnly },
                        testTag = "interview_filter_review"
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        if (filtered.isEmpty()) {
            Text(
                text = "لا توجد أسئلة مطابقة للتصفية الحالية.",
                style = MaterialTheme.typography.bodyMedium,
                color = qa.muted,
                modifier = Modifier.padding(vertical = 8.dp)
            )
        } else {
            filtered.forEachIndexed { idx, qaItem ->
                if (idx > 0) HorizontalDivider(color = qa.border)
                val isOpen = expandedMap[qaItem.id] == true
                val isRevealed = revealedMap[qaItem.id] == true
                val rating = state.progress["iv:${qaItem.id}"] ?: ""
                val draft = draftsMap[qaItem.id] ?: ""

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("interview_q_${qaItem.id}")
                            .clickable { expandedMap[qaItem.id] = !isOpen }
                            .padding(vertical = 4.dp)
                    ) {
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Surface(
                                shape = RoundedCornerShape(4.dp),
                                color = MaterialTheme.colorScheme.background
                            ) {
                                Text(
                                    text = qaItem.category,
                                    fontSize = 11.sp,
                                    color = qa.muted,
                                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                )
                            }
                            if (rating == "mastered") {
                                Surface(
                                    shape = RoundedCornerShape(4.dp),
                                    color = qa.okBg
                                ) {
                                    Text(
                                        text = "أجدتها ✓",
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = qa.ok,
                                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                    )
                                }
                            } else if (rating == "review") {
                                Surface(
                                    shape = RoundedCornerShape(4.dp),
                                    color = qa.warnBg
                                ) {
                                    Text(
                                        text = "للمراجعة 🔁",
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = qa.warn,
                                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                    )
                                }
                            }
                        }
                        Spacer(modifier = Modifier.height(4.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "${idx + 1}. ${qaItem.q}",
                                fontWeight = FontWeight.Medium,
                                color = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.weight(1f)
                            )
                            Icon(
                                imageVector = if (isOpen) Icons.Filled.ExpandLess else Icons.Filled.ExpandMore,
                                contentDescription = if (isOpen) "طي السؤال" else "فتح محاكاة الإجابة",
                                tint = MaterialTheme.colorScheme.primary
                            )
                        }
                    }

                    AnimatedVisibility(visible = isOpen) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(top = 8.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            OutlinedTextField(
                                value = draft,
                                onValueChange = { draftsMap[qaItem.id] = it },
                                label = { Text("مسودة إجابتك") },
                                placeholder = { Text("اكتب النقاط الأساسية التي ستقولها للمحاور…") },
                                minLines = 2,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("interview_draft_${qaItem.id}")
                            )

                            OutlinedButton(
                                onClick = { revealedMap[qaItem.id] = !isRevealed },
                                modifier = Modifier.testTag("interview_reveal_${qaItem.id}")
                            ) {
                                Text(if (isRevealed) "إخفاء الإجابة النموذجية" else "كشف الإجابة النموذجية ومقارنتها")
                            }

                            AnimatedVisibility(visible = isRevealed) {
                                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                    SectionCard(
                                        borderColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.45f),
                                        containerColor = MaterialTheme.colorScheme.background
                                    ) {
                                        Text(
                                            text = "الإجابة النموذجية:",
                                            style = MaterialTheme.typography.labelLarge,
                                            fontWeight = FontWeight.Bold,
                                            color = MaterialTheme.colorScheme.primary
                                        )
                                        Spacer(modifier = Modifier.height(4.dp))
                                        Text(
                                            text = qaItem.a,
                                            style = MaterialTheme.typography.bodyMedium
                                        )
                                    }

                                    Text(
                                        text = "تقييمك الذاتي:",
                                        style = MaterialTheme.typography.labelMedium,
                                        color = qa.muted
                                    )
                                    FlowRow(
                                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                                        verticalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        QaFilterChip(
                                            text = "✅ أجدتها",
                                            selected = rating == "mastered",
                                            onClick = {
                                                viewModel.setProgress(
                                                    "iv:${qaItem.id}",
                                                    if (rating == "mastered") null else "mastered"
                                                )
                                            },
                                            testTag = "interview_mastered_${qaItem.id}"
                                        )
                                        QaFilterChip(
                                            text = "🔁 تحتاج مراجعة",
                                            selected = rating == "review",
                                            onClick = {
                                                viewModel.setProgress(
                                                    "iv:${qaItem.id}",
                                                    if (rating == "review") null else "review"
                                                )
                                            },
                                            testTag = "interview_review_${qaItem.id}"
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
