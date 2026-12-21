package com.example.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForwardIos
import androidx.compose.material.icons.automirrored.rounded.MenuBook
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.ChatBubbleOutline
import androidx.compose.material.icons.rounded.Construction
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.LocalFireDepartment
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.RecordVoiceOver
import androidx.compose.material.icons.rounded.Style
import androidx.compose.material.icons.rounded.Translate
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.model.AppTab
import com.example.data.model.GrammarAndDialogueData
import com.example.data.model.VocabData
import com.example.data.model.WorkData
import com.example.ui.components.GreekText
import com.example.ui.components.ProgressBarTrack
import com.example.ui.theme.HellenicTheme
import com.example.viewmodel.LearningUiState

@Composable
fun HomeScreen(
    uiState: LearningUiState,
    onNavigate: (AppTab) -> Unit,
    modifier: Modifier = Modifier,
) {
    val totalVocab = VocabData.items.size
    val learnedCount = uiState.learnedVocabIds.size
    val vocabProgress = if (totalVocab > 0) learnedCount.toFloat() / totalVocab else 0f

    val totalDialogues = GrammarAndDialogueData.dialogues.size
    val completedDialogues = uiState.completedDialogueIds.size
    val dialogueProgress = if (totalDialogues > 0) completedDialogues.toFloat() / totalDialogues else 0f

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 12.dp, bottom = 24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        // Hero Banner
        item {
            HeroBannerCard()
        }

        // 2x2 Stats Grid
        item {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    StatProgressCard(
                        title = stringResource(R.string.stat_learned_words),
                        valueText = "$learnedCount / $totalVocab",
                        progress = vocabProgress,
                        icon = Icons.Rounded.Style,
                        accent = HellenicTheme.extended.olive,
                        container = HellenicTheme.extended.oliveContainer,
                        modifier = Modifier.weight(1f),
                    )
                    StatProgressCard(
                        title = stringResource(R.string.stat_completed_dialogues),
                        valueText = "$completedDialogues / $totalDialogues",
                        progress = dialogueProgress,
                        icon = Icons.Rounded.RecordVoiceOver,
                        accent = MaterialTheme.colorScheme.primary,
                        container = MaterialTheme.colorScheme.primaryContainer,
                        modifier = Modifier.weight(1f),
                    )
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    StatBadgeCard(
                        title = stringResource(R.string.stat_streak),
                        valueText = "${uiState.stats.streakDays} ${stringResource(R.string.stat_streak_days)}",
                        subtitle = stringResource(R.string.stat_keep_going),
                        icon = Icons.Rounded.LocalFireDepartment,
                        accent = HellenicTheme.extended.gold,
                        container = HellenicTheme.extended.goldContainer,
                        modifier = Modifier.weight(1f),
                    )
                    StatBadgeCard(
                        title = stringResource(R.string.stat_best_score),
                        valueText = "${uiState.stats.bestQuizScorePercent}%",
                        subtitle = stringResource(R.string.stat_quizzes_taken, uiState.stats.quizzesTaken),
                        icon = Icons.Rounded.EmojiEvents,
                        accent = HellenicTheme.extended.rose,
                        container = HellenicTheme.extended.roseContainer,
                        modifier = Modifier.weight(1f),
                    )
                }
            }
        }

        // Section Heading
        item {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.padding(top = 4.dp),
            ) {
                Icon(
                    imageVector = Icons.Rounded.AutoAwesome,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(20.dp),
                )
                Text(
                    text = stringResource(R.string.section_quick_path),
                    style = MaterialTheme.typography.headlineMedium,
                    color = MaterialTheme.colorScheme.onBackground,
                )
            }
        }

        // 6 Learning Path Cards
        item {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                PathModuleCard(
                    title = "1. الأبجدية اليونانية",
                    badge = "Αβ 24 حرفاً",
                    description = "تعلّم أشكال الحروف الكبيرة والصغيرة، أسماءها بالعربية واليونانية، وطريقة نطقها بدقة.",
                    icon = Icons.Rounded.Translate,
                    accent = MaterialTheme.colorScheme.primary,
                    badgeBg = MaterialTheme.colorScheme.primaryContainer,
                    badgeTextColor = MaterialTheme.colorScheme.onPrimaryContainer,
                    onClick = { onNavigate(AppTab.ALPHABET) },
                    testTag = "home_card_alphabet",
                )
                PathModuleCard(
                    title = "2. المفردات والعبارات",
                    badge = "5 أقسام",
                    description = "بطاقات تعليمية تفاعلية (Flashcards) للتحيات، الأرقام، الطعام، السفر، والحياة اليومية.",
                    icon = Icons.Rounded.Style,
                    accent = HellenicTheme.extended.olive,
                    badgeBg = HellenicTheme.extended.oliveContainer,
                    badgeTextColor = HellenicTheme.extended.onOliveContainer,
                    onClick = { onNavigate(AppTab.VOCAB) },
                    testTag = "home_card_vocab",
                )
                PathModuleCard(
                    title = "3. القواعد الأساسية",
                    badge = "5 دروس",
                    description = "أدوات التعريف، تصريف الأفعال الأساسية (είμαι, έχω)، النفي، والسؤال مع أمثلة صوتية.",
                    icon = Icons.AutoMirrored.Rounded.MenuBook,
                    accent = HellenicTheme.extended.gold,
                    badgeBg = HellenicTheme.extended.goldContainer,
                    badgeTextColor = HellenicTheme.extended.onGoldContainer,
                    onClick = { onNavigate(AppTab.GRAMMAR) },
                    testTag = "home_card_grammar",
                )
                PathModuleCard(
                    title = "4. حوارات يومية مسموعة",
                    badge = "${GrammarAndDialogueData.dialogues.size} حوارات مسموعة",
                    description = "محادثات واقعية في المقهى والمتجر والشارع وموقع البناء مع تشغيل صوتي متسلسل.",
                    icon = Icons.Rounded.ChatBubbleOutline,
                    accent = MaterialTheme.colorScheme.primary,
                    badgeBg = MaterialTheme.colorScheme.primaryContainer,
                    badgeTextColor = MaterialTheme.colorScheme.onPrimaryContainer,
                    onClick = { onNavigate(AppTab.DIALOGUES) },
                    testTag = "home_card_dialogues",
                )
                PathModuleCard(
                    title = "5. الرومانسية والحياة الزوجية",
                    badge = "6 أقسام رومانسية",
                    description = "عبارات الحب، المغازلة، أسماء الدلع، الحياة اليومية، والاعتذار والمصالحة مع النطق الصوتي.",
                    icon = Icons.Rounded.Favorite,
                    accent = HellenicTheme.extended.rose,
                    badgeBg = HellenicTheme.extended.roseContainer,
                    badgeTextColor = HellenicTheme.extended.onRoseContainer,
                    onClick = { onNavigate(AppTab.ROMANCE) },
                    testTag = "home_card_romance",
                )
                PathModuleCard(
                    title = "6. العمل وحدادة المعمار",
                    badge = "${WorkData.items.size} مصطلح وجملة",
                    description = "كل مفردات وجمل تسليح الحديد، الكانات، الأدوات، المخططات الهندسية، والأجور والسلامة المهنية.",
                    icon = Icons.Rounded.Construction,
                    accent = HellenicTheme.extended.steel,
                    badgeBg = HellenicTheme.extended.steelContainer,
                    badgeTextColor = HellenicTheme.extended.onSteelContainer,
                    onClick = { onNavigate(AppTab.WORK) },
                    testTag = "home_card_work",
                )
                PathModuleCard(
                    title = "7. اختبار سريع",
                    badge = "تفاعلي شامل",
                    description = "اختبر معلوماتك في الحروف، المفردات، القواعد، والعمل وحدادة المعمار بـ 8 أسئلة مع تصحيح فوري.",
                    icon = Icons.Rounded.Quiz,
                    accent = HellenicTheme.extended.gold,
                    badgeBg = HellenicTheme.extended.goldContainer,
                    badgeTextColor = HellenicTheme.extended.onGoldContainer,
                    onClick = { onNavigate(AppTab.QUIZ) },
                    testTag = "home_card_quiz",
                )
            }
        }
    }
}

@Composable
private fun HeroBannerCard() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(176.dp)
            .clip(RoundedCornerShape(24.dp)),
    ) {
        Image(
            painter = painterResource(id = R.drawable.img_aegean_hero),
            contentDescription = stringResource(R.string.cd_hero_banner),
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize(),
        )
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.horizontalGradient(
                        colors = listOf(
                            Color(0xD8052A40),
                            Color(0xB3073F60),
                            Color(0x550B5E8A),
                        ),
                    ),
                ),
        )
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp),
            verticalArrangement = Arrangement.SpaceBetween,
        ) {
            Surface(
                color = Color.White.copy(alpha = 0.22f),
                shape = RoundedCornerShape(50),
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                ) {
                    GreekText(
                        text = "Ελληνικά",
                        style = MaterialTheme.typography.labelMedium,
                        color = Color.White,
                        fontWeight = FontWeight.Bold,
                    )
                    Text(
                        text = "•",
                        color = Color.White.copy(alpha = 0.8f),
                        style = MaterialTheme.typography.labelMedium,
                    )
                    Text(
                        text = "من الصفر",
                        color = Color.White,
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.SemiBold,
                    )
                }
            }
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                    text = stringResource(R.string.app_name),
                    style = MaterialTheme.typography.displayMedium,
                    color = Color.White,
                )
                Text(
                    text = stringResource(R.string.home_subtitle),
                    style = MaterialTheme.typography.bodyLarge,
                    color = Color.White.copy(alpha = 0.92f),
                )
            }
        }
    }
}

@Composable
private fun StatProgressCard(
    title: String,
    valueText: String,
    progress: Float,
    icon: ImageVector,
    accent: Color,
    container: Color,
    modifier: Modifier = Modifier,
) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                Box(
                    modifier = Modifier
                        .size(34.dp)
                        .clip(CircleShape)
                        .background(container),
                    contentAlignment = Alignment.Center,
                ) {
                    Icon(
                        imageVector = icon,
                        contentDescription = null,
                        tint = accent,
                        modifier = Modifier.size(18.dp),
                    )
                }
                Text(
                    text = title,
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 2,
                )
            }
            GreekText(
                text = valueText,
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.onSurface,
                fontWeight = FontWeight.Bold,
            )
            ProgressBarTrack(
                progress = progress,
                color = accent,
                trackColor = container,
                heightDp = 7,
            )
        }
    }
}

@Composable
private fun StatBadgeCard(
    title: String,
    valueText: String,
    subtitle: String,
    icon: ImageVector,
    accent: Color,
    container: Color,
    modifier: Modifier = Modifier,
) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                Box(
                    modifier = Modifier
                        .size(34.dp)
                        .clip(CircleShape)
                        .background(container),
                    contentAlignment = Alignment.Center,
                ) {
                    Icon(
                        imageVector = icon,
                        contentDescription = null,
                        tint = accent,
                        modifier = Modifier.size(18.dp),
                    )
                }
                Text(
                    text = title,
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 2,
                )
            }
            Text(
                text = valueText,
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.onSurface,
                fontWeight = FontWeight.Bold,
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = accent,
                fontWeight = FontWeight.SemiBold,
                maxLines = 1,
            )
        }
    }
}

@Composable
private fun PathModuleCard(
    title: String,
    badge: String,
    description: String,
    icon: ImageVector,
    accent: Color,
    badgeBg: Color,
    badgeTextColor: Color,
    onClick: () -> Unit,
    testTag: String,
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .testTag(testTag)
            .clip(RoundedCornerShape(20.dp))
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.Top,
            horizontalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .background(badgeBg),
                contentAlignment = Alignment.Center,
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = accent,
                    modifier = Modifier.size(24.dp),
                )
            }
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(6.dp),
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                ) {
                    Surface(
                        color = badgeBg,
                        shape = RoundedCornerShape(50),
                    ) {
                        Text(
                            text = badge,
                            style = MaterialTheme.typography.labelSmall,
                            color = badgeTextColor,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 3.dp),
                        )
                    }
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.ArrowForwardIos,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.6f),
                        modifier = Modifier.size(15.dp),
                    )
                }
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onSurface,
                )
                Text(
                    text = description,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
    }
}
