package com.example.schooldiary.ui.screens

import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.SizeTransform
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.BottomSheetDefaults
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.bymrd1mm.schooldiary.BellManager
import com.bymrd1mm.schooldiary.HomeworkManager
import com.bymrd1mm.schooldiary.LessonTimerEngine
import com.bymrd1mm.schooldiary.LessonTimerState
import com.bymrd1mm.schooldiary.ScheduleManager
import com.bymrd1mm.schooldiary.rememberLessonTimerState
import com.example.schooldiary.BlackBg
import com.example.schooldiary.Tr
import com.example.schooldiary.Zinc500
import com.example.schooldiary.Zinc700
import com.example.schooldiary.Zinc800
import com.example.schooldiary.Zinc900
import com.example.schooldiary.ui.components.AnimatedCard

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    navController: NavController,
    hwManager: HomeworkManager,
    scheduleManager: ScheduleManager,
    bellManager: BellManager,
    syncRevision: Int = 0,
    lang: String
) {
    var hwCount by remember { mutableIntStateOf(0) }
    var schedule by remember { mutableStateOf(scheduleManager.getSchedule()) }
    var bells by remember { mutableStateOf(bellManager.getBells()) }
    var showInfoDialog by remember { mutableStateOf(false) }
    val context = LocalContext.current

    LaunchedEffect(syncRevision) {
        hwCount = hwManager.getMergedActiveHomeworkList().size
        schedule = scheduleManager.getSchedule()
        bells = bellManager.getBells()
    }

    val timerState by rememberLessonTimerState(schedule = schedule, bells = bells)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BlackBg)
            .statusBarsPadding()
            .navigationBarsPadding()
            .verticalScroll(rememberScrollState())
            .padding(20.dp)
    ) {

        // --- ВЕРХНЯ ПАНЕЛЬ ---
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    Tr.get("app_name", lang),
                    color = Zinc500,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold
                )
            }

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                IconButton(
                    onClick = { showInfoDialog = true },
                    modifier = Modifier
                        .background(Zinc900, CircleShape)
                        .testTag("home_info_btn")
                ) {
                    Icon(Icons.Default.Info, contentDescription = "Info", tint = Color.White)
                }
                IconButton(
                    onClick = { navController.navigate("settings_main") },
                    modifier = Modifier
                        .background(Zinc900, CircleShape)
                        .testTag("home_settings_btn")
                ) {
                    Icon(
                        Icons.Default.Settings,
                        contentDescription = "Settings",
                        tint = Color.White
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(22.dp))
        Text(Tr.get("hello", lang), color = Zinc500, fontSize = 13.sp, letterSpacing = 2.sp)
        Text(
            Tr.get("what_to_do", lang),
            color = Color.White,
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold,
            lineHeight = 38.sp
        )
        Spacer(modifier = Modifier.height(34.dp))

        // --- LIVE LESSON TIMER CARD ---
        LessonTimerCard(
            state = timerState,
            lang = lang,
            onSetupClick = { navController.navigate("settings_main") }
        )

        Spacer(modifier = Modifier.height(14.dp))

        // --- КАРТКИ МЕНЮ ---
        Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
            AnimatedCard(
                onClick = { navController.navigate("subject_select") },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(140.dp)
                    .testTag("home_write_hw_card")
            ) {
                Column(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.SpaceBetween,
                    horizontalAlignment = Alignment.Start
                ) {
                    Text("✏️", fontSize = 32.sp)
                    Column {
                        Text(
                            text = Tr.get("write_hw", lang),
                            color = Color.White,
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold,
                            style = TextStyle(
                                platformStyle = androidx.compose.ui.text.PlatformTextStyle(
                                    includeFontPadding = false
                                )
                            )
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = Tr.get("add_new_task", lang),
                            color = Zinc500,
                            fontSize = 13.sp,
                            style = TextStyle(
                                platformStyle = androidx.compose.ui.text.PlatformTextStyle(
                                    includeFontPadding = false
                                )
                            )
                        )
                    }
                }
            }

            AnimatedCard(
                onClick = { navController.navigate("unified_hw") },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(140.dp)
                    .testTag("home_view_hw_card")
            ) {
                Column(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.SpaceBetween,
                    horizontalAlignment = Alignment.Start
                ) {
                    Text("👀", fontSize = 32.sp)
                    Column {
                        Text(
                            Tr.get("view_hw", lang),
                            color = Color.White,
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold,
                            style = TextStyle(
                                platformStyle = androidx.compose.ui.text.PlatformTextStyle(
                                    includeFontPadding = false
                                )
                            )
                        )
                        Spacer(modifier = Modifier.height(6.dp))

                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                Tr.get("active_tasks", lang) + " ",
                                color = Zinc500,
                                fontSize = 13.sp,
                                style = TextStyle(
                                    platformStyle = androidx.compose.ui.text.PlatformTextStyle(
                                        includeFontPadding = false
                                    )
                                )
                            )
                            Spacer(modifier = Modifier.width(6.dp))

                            Box(
                                contentAlignment = Alignment.Center,
                                modifier = Modifier
                                    .height(24.dp)
                                    .defaultMinSize(minWidth = 24.dp)
                                    .background(Zinc700, shape = CircleShape)
                                    .padding(horizontal = 7.dp)
                            ) {
                                AnimatedContent(
                                    targetState = hwCount,
                                    transitionSpec = {
                                        (fadeIn(tween(200)) + scaleIn(initialScale = 0.85f))
                                            .togetherWith(fadeOut(tween(150)) + scaleOut(targetScale = 0.85f))
                                    },
                                    label = "hwCountAnim"
                                ) { count ->
                                    Text(
                                        text = "$count",
                                        color = Color.White,
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.Bold,
                                        textAlign = TextAlign.Center,
                                        style = TextStyle(
                                            fontFeatureSettings = "tnum",
                                            platformStyle = androidx.compose.ui.text.PlatformTextStyle(
                                                includeFontPadding = false
                                            )
                                        )
                                    )
                                }
                            }
                        }
                    }
                }
            }

            val interactionSource = remember { MutableInteractionSource() }
            val isPressed by interactionSource.collectIsPressedAsState()
            val scale by animateFloatAsState(
                targetValue = if (isPressed) 0.97f else 1f,
                label = "scale"
            )
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(140.dp)
                    .scale(scale)
                    .testTag("home_myspace_card")
                    .clickable(
                        interactionSource = interactionSource,
                        indication = null
                    ) { navController.navigate("my_space") },
                shape = RoundedCornerShape(28.dp),
                colors = CardDefaults.cardColors(containerColor = Zinc900)
            ) {
                Box(modifier = Modifier.fillMaxSize()) {
                    Canvas(modifier = Modifier.fillMaxSize()) {
                        drawRect(
                            brush = Brush.radialGradient(
                                colors = listOf(
                                    Zinc700,
                                    Zinc900
                                ),
                                center = Offset(size.width * 0.8f, size.height * 0.2f),
                                radius = size.width * 0.8f
                            )
                        )
                        val starOffsets = listOf(
                            Offset(size.width * 0.1f, size.height * 0.2f),
                            Offset(size.width * 0.4f, size.height * 0.15f),
                            Offset(size.width * 0.8f, size.height * 0.3f),
                            Offset(size.width * 0.6f, size.height * 0.6f)
                        ); starOffsets.forEach {
                        drawCircle(
                            Color.White.copy(alpha = 0.5f),
                            radius = 2.dp.toPx(),
                            center = it
                        )
                    }
                    }
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(24.dp),
                        contentAlignment = Alignment.CenterStart
                    ) {
                        Text(
                            text = Tr.get("my_space", lang),
                            color = Color.White,
                            fontSize = 32.sp,
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 1.sp,
                            style = TextStyle(
                                platformStyle = androidx.compose.ui.text.PlatformTextStyle(
                                    includeFontPadding = false
                                )
                            )
                        )
                    }
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(24.dp),
                        contentAlignment = Alignment.CenterEnd
                    ) { Icon(Icons.AutoMirrored.Filled.ArrowForward, null, tint = Zinc500) }
                }
            }
        }
        Spacer(modifier = Modifier.height(12.dp))
    }

    // --- ШТОРКА ПРО ДОДАТОК ---
    if (showInfoDialog) {
        val appVersion = remember {
            try {
                val pInfo = context.packageManager.getPackageInfo(context.packageName, 0)
                pInfo.versionName
            } catch (e: Exception) {
                "1.0"
            }
        }
        val appIcon = remember { context.packageManager.getApplicationIcon(context.packageName) }
        val infoSheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)

        ModalBottomSheet(
            onDismissRequest = { showInfoDialog = false },
            sheetState = infoSheetState,
            containerColor = Zinc900,
            contentColor = Color.White,
            dragHandle = { BottomSheetDefaults.DragHandle(color = Zinc700) }
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .navigationBarsPadding()
                    .padding(horizontal = 24.dp)
                    .padding(top = 8.dp, bottom = 28.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                AsyncImage(
                    model = appIcon,
                    contentDescription = null,
                    modifier = Modifier
                        .size(64.dp)
                        .clip(RoundedCornerShape(18.dp))
                )

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = "School Diary",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = "v$appVersion",
                    fontSize = 13.sp,
                    color = Zinc500,
                    textAlign = TextAlign.Center,
                    style = TextStyle(fontFeatureSettings = "tnum")
                )

                Spacer(modifier = Modifier.height(28.dp))

                Button(
                    onClick = {
                        try {
                            val intent = Intent(
                                Intent.ACTION_VIEW,
                                Uri.parse("https://t.me/SchoolDiaryProject")
                            )
                            context.startActivity(intent)
                        } catch (e: Exception) {
                            Toast.makeText(context, "Error", Toast.LENGTH_SHORT).show()
                        }
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.White,
                        contentColor = Color.Black
                    ),
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp)
                ) {
                    Text(
                        text = "Telegram Channel",
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}

@Composable
private fun LessonTimerCard(
    state: LessonTimerState,
    lang: String,
    onSetupClick: () -> Unit
) {
    var lastBeforeFar by remember { mutableStateOf<LessonTimerState.BeforeSchoolFar?>(null) }
    var lastBeforeSchool by remember { mutableStateOf<LessonTimerState.BeforeSchool?>(null) }
    var lastInLesson by remember { mutableStateOf<LessonTimerState.InLesson?>(null) }
    var lastInBreak by remember { mutableStateOf<LessonTimerState.InBreak?>(null) }

    when (state) {
        is LessonTimerState.BeforeSchoolFar -> lastBeforeFar = state
        is LessonTimerState.BeforeSchool -> lastBeforeSchool = state
        is LessonTimerState.InLesson -> lastInLesson = state
        is LessonTimerState.InBreak -> lastInBreak = state
        else -> Unit
    }

    val phaseIndex = when (state) {
        is LessonTimerState.NoSchedule -> 0
        is LessonTimerState.BeforeSchoolFar -> 1
        is LessonTimerState.BeforeSchool -> 2
        is LessonTimerState.InLesson -> 3
        is LessonTimerState.InBreak -> 4
        is LessonTimerState.AfterSchool -> 5
    }

    val rawProgress = when (state) {
        is LessonTimerState.InLesson -> state.progress.coerceIn(0f, 1f)
        is LessonTimerState.InBreak -> state.progress.coerceIn(0f, 1f)
        else -> 0f
    }
    val animatedProgress by animateFloatAsState(
        targetValue = rawProgress,
        animationSpec = tween(450, easing = FastOutSlowInEasing),
        label = "timerProgressAnim"
    )

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 4.dp, bottom = 2.dp)
            .testTag("lesson_timer_card")
    ) {
        AnimatedContent(
            targetState = phaseIndex,
            transitionSpec = {
                (fadeIn(tween(260, easing = FastOutSlowInEasing)) togetherWith
                    fadeOut(tween(180, easing = FastOutSlowInEasing))) using SizeTransform(
                    clip = false,
                    sizeAnimationSpec = { _, _ ->
                        tween(240, easing = FastOutSlowInEasing)
                    }
                )
            },
            label = "lessonTimerPhaseTransition"
        ) { targetPhase ->
            Column(modifier = Modifier.fillMaxWidth()) {
                when (targetPhase) {
                    0 -> {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = Tr.get("timer_no_schedule", lang),
                                color = Zinc500,
                                fontSize = 13.sp,
                                maxLines = 2,
                                overflow = TextOverflow.Ellipsis,
                                modifier = Modifier.weight(1f)
                            )
                            Spacer(modifier = Modifier.width(12.dp))
                            Button(
                                onClick = onSetupClick,
                                modifier = Modifier
                                    .defaultMinSize(minHeight = 48.dp)
                                    .testTag("timer_setup_btn"),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = Zinc900,
                                    contentColor = Color.White
                                ),
                                border = BorderStroke(1.dp, Zinc800),
                                shape = RoundedCornerShape(12.dp)
                            ) {
                                Text(
                                    text = Tr.get("timer_setup_btn", lang),
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.SemiBold
                                )
                            }
                        }
                    }

                    1 -> {
                        val s = lastBeforeFar ?: return@Column
                        Text(
                            text = "${Tr.get("timer_first_lesson", lang)} • ${s.firstLesson.start} • ${s.firstLesson.lesson.icon} ${s.firstLesson.lesson.subject}",
                            color = Zinc500,
                            fontSize = 13.sp,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            style = TextStyle(fontFeatureSettings = "tnum")
                        )
                    }

                    2 -> {
                        val s = lastBeforeSchool ?: return@Column
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.Bottom,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column(horizontalAlignment = Alignment.Start) {
                                Text(
                                    text = LessonTimerEngine.formatCountdown(s.remainingSeconds),
                                    color = Color.White,
                                    fontSize = 28.sp,
                                    fontWeight = FontWeight.Bold,
                                    style = TextStyle(
                                        fontFeatureSettings = "tnum",
                                        platformStyle = androidx.compose.ui.text.PlatformTextStyle(
                                            includeFontPadding = false
                                        )
                                    )
                                )
                                Spacer(modifier = Modifier.height(2.dp))
                                Text(
                                    text = Tr.get("timer_until_start", lang),
                                    color = Zinc500,
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Medium,
                                    style = TextStyle(
                                        platformStyle = androidx.compose.ui.text.PlatformTextStyle(
                                            includeFontPadding = false
                                        )
                                    )
                                )
                            }

                            Spacer(modifier = Modifier.width(16.dp))

                            Column(
                                modifier = Modifier.weight(1f),
                                horizontalAlignment = Alignment.End
                            ) {
                                Text(
                                    text = "${s.nextLesson.lesson.icon} ${s.nextLesson.lesson.subject}",
                                    color = Color.White,
                                    fontSize = 23.sp,
                                    fontWeight = FontWeight.Bold,
                                    lineHeight = 27.sp,
                                    maxLines = 2,
                                    overflow = TextOverflow.Ellipsis,
                                    textAlign = TextAlign.End,
                                    style = TextStyle(
                                        platformStyle = androidx.compose.ui.text.PlatformTextStyle(
                                            includeFontPadding = false
                                        )
                                    )
                                )
                                val meta = buildString {
                                    append(s.nextLesson.start)
                                    if (s.nextLesson.lesson.room.isNotBlank()) {
                                        append(" • ${Tr.get("timer_room", lang)} ${s.nextLesson.lesson.room}")
                                    }
                                }
                                Spacer(modifier = Modifier.height(3.dp))
                                Text(
                                    text = meta,
                                    color = Zinc500,
                                    fontSize = 12.sp,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                    textAlign = TextAlign.End,
                                    style = TextStyle(
                                        fontFeatureSettings = "tnum",
                                        platformStyle = androidx.compose.ui.text.PlatformTextStyle(
                                            includeFontPadding = false
                                        )
                                    )
                                )
                            }
                        }
                    }

                    3 -> {
                        val s = lastInLesson ?: return@Column
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.Bottom,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column(horizontalAlignment = Alignment.Start) {
                                Text(
                                    text = LessonTimerEngine.formatCountdown(s.remainingSeconds),
                                    color = Color.White,
                                    fontSize = 28.sp,
                                    fontWeight = FontWeight.Bold,
                                    style = TextStyle(
                                        fontFeatureSettings = "tnum",
                                        platformStyle = androidx.compose.ui.text.PlatformTextStyle(
                                            includeFontPadding = false
                                        )
                                    )
                                )
                                Spacer(modifier = Modifier.height(2.dp))
                                Text(
                                    text = Tr.get("timer_until_end", lang),
                                    color = Zinc500,
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Medium,
                                    style = TextStyle(
                                        platformStyle = androidx.compose.ui.text.PlatformTextStyle(
                                            includeFontPadding = false
                                        )
                                    )
                                )
                            }

                            Spacer(modifier = Modifier.width(16.dp))

                            Column(
                                modifier = Modifier.weight(1f),
                                horizontalAlignment = Alignment.End
                            ) {
                                Text(
                                    text = "${s.currentLesson.lesson.icon} ${s.currentLesson.lesson.subject}",
                                    color = Color.White,
                                    fontSize = 24.sp,
                                    fontWeight = FontWeight.Bold,
                                    lineHeight = 28.sp,
                                    maxLines = 2,
                                    overflow = TextOverflow.Ellipsis,
                                    textAlign = TextAlign.End,
                                    style = TextStyle(
                                        platformStyle = androidx.compose.ui.text.PlatformTextStyle(
                                            includeFontPadding = false
                                        )
                                    )
                                )
                                if (s.currentLesson.lesson.room.isNotBlank()) {
                                    Spacer(modifier = Modifier.height(3.dp))
                                    Text(
                                        text = "${Tr.get("timer_room", lang)} ${s.currentLesson.lesson.room}",
                                        color = Zinc500,
                                        fontSize = 12.sp,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis,
                                        textAlign = TextAlign.End,
                                        style = TextStyle(
                                            fontFeatureSettings = "tnum",
                                            platformStyle = androidx.compose.ui.text.PlatformTextStyle(
                                                includeFontPadding = false
                                            )
                                        )
                                    )
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(5.dp))
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(3.dp)
                                .clip(CircleShape)
                                .background(Zinc800)
                        ) {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth(animatedProgress)
                                    .fillMaxHeight()
                                    .clip(CircleShape)
                                    .background(Color.White)
                            )
                        }

                        s.nextLesson?.let { next ->
                            Spacer(modifier = Modifier.height(8.dp))
                            val nextRoom = if (next.lesson.room.isNotBlank()) {
                                " (${Tr.get("timer_room", lang)} ${next.lesson.room})"
                            } else ""
                            Text(
                                text = "${Tr.get("timer_next", lang)}: ${next.lesson.icon} ${next.lesson.subject} • ${next.start}$nextRoom",
                                color = Zinc500,
                                fontSize = 12.sp,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                                style = TextStyle(fontFeatureSettings = "tnum")
                            )
                        }
                    }

                    4 -> {
                        val s = lastInBreak ?: return@Column
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.Bottom,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column(horizontalAlignment = Alignment.Start) {
                                Text(
                                    text = LessonTimerEngine.formatCountdown(s.remainingSeconds),
                                    color = Color.White,
                                    fontSize = 28.sp,
                                    fontWeight = FontWeight.Bold,
                                    style = TextStyle(
                                        fontFeatureSettings = "tnum",
                                        platformStyle = androidx.compose.ui.text.PlatformTextStyle(
                                            includeFontPadding = false
                                        )
                                    )
                                )
                                Spacer(modifier = Modifier.height(2.dp))
                                Text(
                                    text = Tr.get("timer_until_start", lang),
                                    color = Zinc500,
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Medium,
                                    style = TextStyle(
                                        platformStyle = androidx.compose.ui.text.PlatformTextStyle(
                                            includeFontPadding = false
                                        )
                                    )
                                )
                            }

                            Spacer(modifier = Modifier.width(16.dp))

                            Column(
                                modifier = Modifier.weight(1f),
                                horizontalAlignment = Alignment.End
                            ) {
                                Text(
                                    text = "${s.nextLesson.lesson.icon} ${s.nextLesson.lesson.subject}",
                                    color = Color.White,
                                    fontSize = 24.sp,
                                    fontWeight = FontWeight.Bold,
                                    lineHeight = 28.sp,
                                    maxLines = 2,
                                    overflow = TextOverflow.Ellipsis,
                                    textAlign = TextAlign.End,
                                    style = TextStyle(
                                        platformStyle = androidx.compose.ui.text.PlatformTextStyle(
                                            includeFontPadding = false
                                        )
                                    )
                                )
                                val nextMeta = buildString {
                                    append(s.nextLesson.start)
                                    if (s.nextLesson.lesson.room.isNotBlank()) {
                                        append(" • ${Tr.get("timer_room", lang)} ${s.nextLesson.lesson.room}")
                                    }
                                }
                                Spacer(modifier = Modifier.height(3.dp))
                                Text(
                                    text = nextMeta,
                                    color = Zinc500,
                                    fontSize = 12.sp,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                    textAlign = TextAlign.End,
                                    style = TextStyle(
                                        fontFeatureSettings = "tnum",
                                        platformStyle = androidx.compose.ui.text.PlatformTextStyle(
                                            includeFontPadding = false
                                        )
                                    )
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(5.dp))
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(3.dp)
                                .clip(CircleShape)
                                .background(Zinc800)
                        ) {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth(animatedProgress)
                                    .fillMaxHeight()
                                    .clip(CircleShape)
                                    .background(Color.White)
                            )
                        }
                    }

                    else -> {
                        Text(
                            text = Tr.get("timer_after_school", lang),
                            color = Zinc500,
                            fontSize = 13.sp,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
            }
        }
    }
}