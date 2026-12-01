package com.example.schooldiary.ui.screens

import android.Manifest
import android.content.Intent
import android.net.Uri
import android.os.Build
import android.provider.Settings
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.SizeTransform
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandHorizontally
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.shrinkHorizontally
import androidx.compose.animation.shrinkVertically
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.ime
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.AccessAlarm
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowOutward
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.CloudDone
import androidx.compose.material.icons.filled.CloudOff
import androidx.compose.material.icons.filled.CloudSync
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.Group
import androidx.compose.material.icons.filled.Logout
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Sync
import androidx.compose.material.icons.filled.Upload
import androidx.compose.material3.BottomSheetDefaults
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TimePicker
import androidx.compose.material3.TimePickerDefaults
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.material3.rememberTimePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.zIndex
import kotlin.math.roundToInt
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.bymrd1mm.schooldiary.CloudSyncCoordinator
import com.bymrd1mm.schooldiary.GeminiClient
import com.bymrd1mm.schooldiary.GoogleAuthHelper
import com.bymrd1mm.schooldiary.NotificationHelper
import com.bymrd1mm.schooldiary.SettingsManager
import com.bymrd1mm.schooldiary.SyncStatus
import com.example.schooldiary.BlackBg
import com.example.schooldiary.Tr
import com.example.schooldiary.Zinc400
import com.example.schooldiary.Zinc500
import com.example.schooldiary.Zinc700
import com.example.schooldiary.Zinc800
import com.example.schooldiary.Zinc900
import com.example.schooldiary.ui.components.ExportCheckboxItem
import com.example.schooldiary.ui.components.TextAnimated
import kotlinx.coroutines.launch
import java.time.Instant
import java.time.ZoneId
import java.time.format.DateTimeFormatter

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsMainScreen(
    navController: NavController,
    settingsManager: SettingsManager,
    syncCoordinator: CloudSyncCoordinator,
    currentLang: String,
    onLangChange: (String) -> Unit
) {
    val context = LocalContext.current
    val clipboardManager = LocalClipboardManager.current
    val lifecycleOwner = LocalLifecycleOwner.current
    val focusManager = androidx.compose.ui.platform.LocalFocusManager.current
    val density = LocalDensity.current
    val haptic = LocalHapticFeedback.current
    val coroutineScope = rememberCoroutineScope()

    val syncState by syncCoordinator.syncState.collectAsStateWithLifecycle()
    var isSigningIn by remember { mutableStateOf(false) }
    var isSigningOut by remember { mutableStateOf(false) }

    var showCreateCircleDialog by remember { mutableStateOf(false) }
    var showJoinCircleDialog by remember { mutableStateOf(false) }
    var showLeaveCircleConfirm by remember { mutableStateOf(false) }
    var circleNameInput by remember { mutableStateOf("") }
    var circleCodeInput by remember { mutableStateOf("") }

    val isKeyboardOpen = WindowInsets.ime.getBottom(density) > 0
    var isApiKeyFocused by remember { mutableStateOf(false) }
    val collapseForApiKey = isKeyboardOpen && isApiKeyFocused

    var apiKey by remember { mutableStateOf(settingsManager.apiKey) }
    var selectedModel by remember { mutableStateOf(settingsManager.geminiModel) }
    val isUnsaved by remember { derivedStateOf { apiKey != settingsManager.apiKey } }

    var dailyDigestEnabled by remember { mutableStateOf(settingsManager.dailyDigestEnabled) }
    var digestHour by remember { mutableIntStateOf(settingsManager.digestHour) }
    var digestMinute by remember { mutableIntStateOf(settingsManager.digestMinute) }
    var showDigestTimePicker by remember { mutableStateOf(false) }

    var lessonAlertsEnabled by remember { mutableStateOf(settingsManager.lessonAlertsEnabled) }
    var minutesBeforeLesson by remember { mutableIntStateOf(settingsManager.minutesBeforeLesson) }
    var showCustomMinutesDialog by remember { mutableStateOf(false) }
    var pickerMinutes by remember { mutableIntStateOf(minutesBeforeLesson.coerceIn(1, 60)) }
    var hasExactAlarmPermission by remember {
        mutableStateOf(NotificationHelper.canScheduleExactAlarms(context))
    }

    DisposableEffect(lifecycleOwner) {
        val observer = LifecycleEventObserver { _, event ->
            if (event == Lifecycle.Event.ON_RESUME) {
                hasExactAlarmPermission = NotificationHelper.canScheduleExactAlarms(context)
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose { lifecycleOwner.lifecycle.removeObserver(observer) }
    }

    LaunchedEffect(syncState.userId) {
        if (syncState.userId == null) {
            isSigningOut = false
        }
    }

    LaunchedEffect(syncState.dataVersion) {
        dailyDigestEnabled = settingsManager.dailyDigestEnabled
        digestHour = settingsManager.digestHour
        digestMinute = settingsManager.digestMinute
        lessonAlertsEnabled = settingsManager.lessonAlertsEnabled
        minutesBeforeLesson = settingsManager.minutesBeforeLesson
        apiKey = settingsManager.apiKey
        selectedModel = settingsManager.geminiModel
    }

    val notifPermissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) {
            dailyDigestEnabled = true
            settingsManager.dailyDigestEnabled = true
        } else {
            Toast.makeText(
                context,
                Tr.get("notif_permission_needed", currentLang),
                Toast.LENGTH_LONG
            ).show()
        }
    }

    val lessonNotifPermissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) {
            lessonAlertsEnabled = true
            settingsManager.lessonAlertsEnabled = true
        } else {
            Toast.makeText(
                context,
                Tr.get("notif_permission_needed", currentLang),
                Toast.LENGTH_LONG
            ).show()
        }
    }

    fun requestEnableDailyReminder() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
            !NotificationHelper.hasNotificationPermission(context)
        ) {
            notifPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
        } else {
            dailyDigestEnabled = true
            settingsManager.dailyDigestEnabled = true
        }
    }

    fun requestEnableLessonAlert() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
            !NotificationHelper.hasNotificationPermission(context)
        ) {
            lessonNotifPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
        } else {
            lessonAlertsEnabled = true
            settingsManager.lessonAlertsEnabled = true
        }
    }

    var showExportMenu by remember { mutableStateOf(false) }
    var exportSchedule by remember { mutableStateOf(true) }
    var exportSettings by remember { mutableStateOf(false) }
    var exportSpace by remember { mutableStateOf(false) }
    var exportApi by remember { mutableStateOf(false) }
    var exportArchived by remember { mutableStateOf(true) }

    var showModelSheet by remember { mutableStateOf(false) }
    var availableModels by remember { mutableStateOf<List<String>>(emptyList()) }
    var isModelsLoading by remember { mutableStateOf(false) }
    var modelsError by remember { mutableStateOf<String?>(null) }

    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    val modelSheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    val customMinutesSheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)

    val SMOOTH_STIFFNESS = 200f
    val SMOOTH_DAMPING = 0.9f

    fun loadModels() {
        if (settingsManager.apiKey.isBlank()) {
            modelsError = Tr.get("no_api_key", currentLang)
            isModelsLoading = false
            return
        }
        isModelsLoading = true
        modelsError = null
        coroutineScope.launch {
            val result = GeminiClient.fetchAvailableModels(settingsManager.apiKey)
            result.onSuccess { models ->
                availableModels = models
                isModelsLoading = false
            }.onFailure {
                modelsError = Tr.get("error_loading_models", currentLang)
                isModelsLoading = false
            }
        }
    }

    LaunchedEffect(showModelSheet) {
        if (showModelSheet) {
            loadModels()
        }
    }

    val exportLauncher =
        rememberLauncherForActivityResult(ActivityResultContracts.CreateDocument("application/zip")) { uri ->
            if (uri != null) {
                val fileUri = settingsManager.exportData(
                    exportSchedule,
                    exportSettings,
                    exportSpace,
                    exportApi,
                    exportArchived
                )
                if (fileUri != null) {
                    try {
                        context.contentResolver.openInputStream(fileUri)?.use { input ->
                            context.contentResolver.openOutputStream(uri)
                                ?.use { output -> input.copyTo(output) }
                        }
                        Toast.makeText(
                            context,
                            Tr.get("export_success", currentLang),
                            Toast.LENGTH_SHORT
                        ).show()
                    } catch (e: Exception) {
                        Toast.makeText(
                            context,
                            Tr.get("error_save", currentLang),
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                }
            }
        }

    val importLauncher =
        rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
            if (uri != null) {
                if (settingsManager.importData(uri)) {
                    Toast.makeText(
                        context,
                        Tr.get("import_success", currentLang),
                        Toast.LENGTH_LONG
                    ).show()
                } else {
                    Toast.makeText(context, Tr.get("error_read", currentLang), Toast.LENGTH_SHORT)
                        .show()
                }
            }
        }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(BlackBg)
            .statusBarsPadding()
            .imePadding()
            .pointerInput(Unit) {
                detectTapGestures(onTap = {
                    focusManager.clearFocus()
                })
            }
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp)
        ) {

            // --- HEADER ТА ВЕРХНІ КАРТКИ ---
            AnimatedVisibility(
                visible = !collapseForApiKey,
                enter = expandVertically(
                    animationSpec = tween(260, easing = FastOutSlowInEasing)
                ) + fadeIn(animationSpec = tween(240)),
                exit = shrinkVertically(
                    animationSpec = tween(220, easing = FastOutSlowInEasing)
                ) + fadeOut(animationSpec = tween(180))
            ) {
                Column {
                    // 1. Заголовок і кнопки керування
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        IconButton(onClick = { navController.popBackStack() }) {
                            Icon(
                                Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = "Back",
                                tint = Color.White
                            )
                        }
                        Spacer(modifier = Modifier.width(8.dp))
                        TextAnimated(
                            text = Tr.get("settings", currentLang),
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.weight(1f))
                        IconButton(
                            onClick = {
                                val intent =
                                    context.packageManager.getLaunchIntentForPackage(context.packageName)
                                context.startActivity(Intent.makeRestartActivityTask(intent?.component))
                                Runtime.getRuntime().exit(0)
                            },
                            modifier = Modifier
                                .background(Zinc800, CircleShape)
                                .size(40.dp)
                        ) { Icon(Icons.Default.Refresh, null, tint = Color.White) }
                        Spacer(modifier = Modifier.width(12.dp))
                        val flag = when (currentLang) {
                            "ua" -> "🇺🇦"; "ru" -> "🇷🇺"; else -> "🇬🇧"
                        }
                        Box(
                            modifier = Modifier
                                .defaultMinSize(minWidth = 48.dp, minHeight = 48.dp)
                                .clip(RoundedCornerShape(10.dp))
                                .background(Zinc800)
                                .clickable {
                                    val nextLang = when (currentLang) {
                                        "ua" -> "ru"; "ru" -> "en"; else -> "ua"
                                    }
                                    settingsManager.currentLanguage = nextLang
                                    onLangChange(nextLang)
                                }
                                .padding(horizontal = 12.dp, vertical = 10.dp)
                                .testTag("language_toggle_btn"),
                            contentAlignment = Alignment.Center
                        ) {
                            AnimatedContent(
                                targetState = flag,
                                transitionSpec = {
                                    (fadeIn(tween(200)) + scaleIn(initialScale = 0.85f))
                                        .togetherWith(fadeOut(tween(150)) + scaleOut(targetScale = 0.85f))
                                },
                                label = "langFlagAnim"
                            ) { currentFlag ->
                                Text(text = currentFlag, fontSize = 20.sp)
                            }
                        }
                    }

                    // 2. Картки розкладу та дзвінків (однаковий стиль)
                    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .defaultMinSize(minHeight = 48.dp)
                                .clip(RoundedCornerShape(16.dp))
                                .clickable { navController.navigate("settings_bells") }
                                .testTag("settings_bells_btn"),
                            colors = CardDefaults.cardColors(containerColor = Zinc900),
                            shape = RoundedCornerShape(16.dp)
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(20.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    TextAnimated(
                                        text = Tr.get("bells", currentLang),
                                        fontSize = 18.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                    TextAnimated(
                                        text = Tr.get("lessons_and_bells", currentLang),
                                        color = Zinc500,
                                        fontSize = 12.sp
                                    )
                                }
                                Icon(
                                    imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                                    contentDescription = Tr.get("bells", currentLang),
                                    tint = Zinc500
                                )
                            }
                        }
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .defaultMinSize(minHeight = 48.dp)
                                .clip(RoundedCornerShape(16.dp))
                                .clickable { navController.navigate("schedule_days") }
                                .testTag("settings_schedule_btn"),
                            colors = CardDefaults.cardColors(containerColor = Zinc900),
                            shape = RoundedCornerShape(16.dp)
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(20.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    TextAnimated(
                                        text = Tr.get("schedule_lessons_title", currentLang),
                                        fontSize = 18.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                    TextAnimated(
                                        text = Tr.get("schedule_lessons_desc", currentLang),
                                        color = Zinc500,
                                        fontSize = 12.sp
                                    )
                                }
                                Icon(
                                    imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                                    contentDescription = Tr.get("schedule_lessons_title", currentLang),
                                    tint = Zinc500
                                )
                            }
                        }
                    }
                    Spacer(modifier = Modifier.height(18.dp))

                    // 3. Хмарна синхронізація
                    TextAnimated(
                        text = Tr.get("cloud_sync_section", currentLang),
                        color = Zinc500,
                        fontSize = 12.sp,
                        modifier = Modifier.padding(start = 8.dp, bottom = 6.dp)
                    )
                    Card(
                        colors = CardDefaults.cardColors(containerColor = Zinc900),
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("cloud_sync_card")
                    ) {
                        AnimatedContent(
                            targetState = syncState.userId != null,
                            transitionSpec = {
                                (fadeIn(tween(220, easing = FastOutSlowInEasing)) togetherWith
                                    fadeOut(tween(150, easing = FastOutSlowInEasing))) using SizeTransform(
                                    clip = true,
                                    sizeAnimationSpec = { _, _ ->
                                        tween(220, easing = FastOutSlowInEasing)
                                    }
                                )
                            },
                            label = "cloudAuthTransition"
                        ) { isSignedIn ->
                            Column(modifier = Modifier.padding(16.dp)) {
                                if (!isSignedIn) {
                                    TextAnimated(
                                        text = Tr.get("cloud_sync_desc", currentLang),
                                        color = Zinc400,
                                        fontSize = 13.sp,
                                        lineHeight = 18.sp
                                    )
                                    Spacer(modifier = Modifier.height(14.dp))
                                    Button(
                                        onClick = {
                                            if (isSigningIn) return@Button
                                            isSigningIn = true
                                            coroutineScope.launch {
                                                when (val res = GoogleAuthHelper.signInWithGoogle(context)) {
                                                    is GoogleAuthHelper.SignInResult.Success -> {
                                                        syncCoordinator.onInteractiveSignInSuccess(res.user)
                                                    }
                                                    is GoogleAuthHelper.SignInResult.Error -> {
                                                        Toast.makeText(context, res.message, Toast.LENGTH_LONG).show()
                                                    }
                                                    GoogleAuthHelper.SignInResult.Cancelled -> Unit
                                                }
                                                isSigningIn = false
                                            }
                                        },
                                        enabled = !isSigningIn,
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .defaultMinSize(minHeight = 48.dp)
                                            .testTag("google_sign_in_btn"),
                                        colors = ButtonDefaults.buttonColors(
                                            containerColor = Color.White,
                                            contentColor = Color.Black,
                                            disabledContainerColor = Zinc700,
                                            disabledContentColor = Zinc400
                                        ),
                                        shape = RoundedCornerShape(12.dp)
                                    ) {
                                        if (isSigningIn) {
                                            CircularProgressIndicator(
                                                color = Color.Black,
                                                strokeWidth = 2.dp,
                                                modifier = Modifier.size(18.dp)
                                            )
                                        } else {
                                            Icon(
                                                imageVector = Icons.Default.CloudSync,
                                                contentDescription = null,
                                                modifier = Modifier.size(18.dp)
                                            )
                                            Spacer(modifier = Modifier.width(8.dp))
                                            TextAnimated(
                                                text = Tr.get("sign_in_google", currentLang),
                                                color = Color.Black,
                                                fontWeight = FontWeight.Bold,
                                                fontSize = 14.sp
                                            )
                                        }
                                    }
                                } else {
                                    val isSyncing = syncState.status == SyncStatus.SYNCING
                                    val syncTransition = rememberInfiniteTransition(label = "cloudSyncAnim")
                                    val syncRotation by syncTransition.animateFloat(
                                        initialValue = 0f,
                                        targetValue = 360f,
                                        animationSpec = infiniteRepeatable(
                                            animation = tween(1050, easing = LinearEasing),
                                            repeatMode = RepeatMode.Restart
                                        ),
                                        label = "cloudSyncRotation"
                                    )
                                    val syncPulseAlpha by syncTransition.animateFloat(
                                        initialValue = 0.35f,
                                        targetValue = 1f,
                                        animationSpec = infiniteRepeatable(
                                            animation = tween(650, easing = LinearEasing),
                                            repeatMode = RepeatMode.Reverse
                                        ),
                                        label = "cloudSyncPulse"
                                    )

                                    val (statusColor, statusText, statusIcon) = when (syncState.status) {
                                        SyncStatus.SYNCED -> Triple(
                                            Color.White,
                                            Tr.get("sync_status_synced", currentLang),
                                            Icons.Default.CloudDone
                                        )
                                        SyncStatus.SYNCING -> Triple(
                                            Color.White,
                                            Tr.get("sync_status_syncing", currentLang),
                                            Icons.Default.Sync
                                        )
                                        SyncStatus.OFFLINE -> Triple(
                                            Zinc500,
                                            Tr.get("sync_status_offline", currentLang),
                                            Icons.Default.CloudOff
                                        )
                                        SyncStatus.ERROR -> Triple(
                                            Zinc400,
                                            Tr.get("sync_status_error", currentLang),
                                            Icons.Default.CloudOff
                                        )
                                        SyncStatus.SIGNED_OUT -> Triple(
                                            Zinc500,
                                            "",
                                            Icons.Default.CloudOff
                                        )
                                    }

                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        Box(
                                            modifier = Modifier
                                                .size(40.dp)
                                                .clip(CircleShape)
                                                .background(Zinc800),
                                            contentAlignment = Alignment.Center
                                        ) {
                                            Icon(
                                                imageVector = statusIcon,
                                                contentDescription = statusText,
                                                tint = statusColor,
                                                modifier = Modifier
                                                    .size(20.dp)
                                                    .graphicsLayer {
                                                        rotationZ = if (isSyncing) syncRotation else 0f
                                                    }
                                            )
                                        }
                                        Spacer(modifier = Modifier.width(12.dp))
                                        Column(modifier = Modifier.weight(1f)) {
                                            Text(
                                                text = syncState.userDisplayName?.takeIf { it.isNotBlank() }
                                                    ?: syncState.userEmail
                                                    ?: "Google",
                                                color = Color.White,
                                                fontWeight = FontWeight.Bold,
                                                fontSize = 15.sp,
                                                maxLines = 1,
                                                overflow = TextOverflow.Ellipsis
                                            )
                                            if (!syncState.userEmail.isNullOrBlank() &&
                                                !syncState.userDisplayName.isNullOrBlank()
                                            ) {
                                                Text(
                                                    text = syncState.userEmail!!,
                                                    color = Zinc500,
                                                    fontSize = 12.sp,
                                                    maxLines = 1,
                                                    overflow = TextOverflow.Ellipsis
                                                )
                                            }
                                        }
                                        Box(
                                            modifier = Modifier
                                                .size(8.dp)
                                                .alpha(if (isSyncing) syncPulseAlpha else 1f)
                                                .clip(CircleShape)
                                                .background(statusColor)
                                        )
                                    }

                                    Spacer(modifier = Modifier.height(10.dp))

                                    val lastSyncFormatted = if (syncState.lastSyncedMillis > 0L) {
                                        val timeStr = Instant.ofEpochMilli(syncState.lastSyncedMillis)
                                            .atZone(ZoneId.systemDefault())
                                            .format(DateTimeFormatter.ofPattern("HH:mm"))
                                        " • ${Tr.get("last_sync", currentLang)} $timeStr"
                                    } else {
                                        ""
                                    }
                                    TextAnimated(
                                        text = "$statusText$lastSyncFormatted",
                                        color = if (syncState.status == SyncStatus.SYNCED || isSyncing) Zinc400 else statusColor,
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.Medium
                                    )

                                    val syncProgressAlpha by animateFloatAsState(
                                        targetValue = if (isSyncing) 1f else 0f,
                                        animationSpec = tween(200, easing = FastOutSlowInEasing),
                                        label = "cloudProgressAlpha"
                                    )
                                    Box(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(top = 8.dp)
                                            .height(2.dp)
                                    ) {
                                        if (syncProgressAlpha > 0.01f) {
                                            LinearProgressIndicator(
                                                modifier = Modifier
                                                    .fillMaxSize()
                                                    .alpha(syncProgressAlpha)
                                                    .clip(CircleShape),
                                                color = Color.White,
                                                trackColor = Zinc800
                                            )
                                        }
                                    }

                                    if (!syncState.errorMessage.isNullOrBlank()) {
                                        Spacer(modifier = Modifier.height(4.dp))
                                        Text(
                                            text = syncState.errorMessage!!,
                                            color = Zinc400,
                                            fontSize = 11.sp,
                                            maxLines = 2,
                                            overflow = TextOverflow.Ellipsis
                                        )
                                    }

                                    Spacer(modifier = Modifier.height(12.dp))
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                                    ) {
                                        Button(
                                            onClick = { syncCoordinator.syncNow() },
                                            enabled = !isSyncing && !isSigningOut,
                                            modifier = Modifier
                                                .weight(1f)
                                                .defaultMinSize(minHeight = 48.dp)
                                                .testTag("sync_now_btn"),
                                            colors = ButtonDefaults.buttonColors(
                                                containerColor = Zinc800,
                                                contentColor = Color.White,
                                                disabledContainerColor = Zinc800,
                                                disabledContentColor = Zinc400
                                            ),
                                            shape = RoundedCornerShape(12.dp)
                                        ) {
                                            Icon(
                                                imageVector = Icons.Default.Sync,
                                                contentDescription = null,
                                                modifier = Modifier
                                                    .size(16.dp)
                                                    .graphicsLayer {
                                                        rotationZ = if (isSyncing) syncRotation else 0f
                                                    }
                                            )
                                            Spacer(modifier = Modifier.width(6.dp))
                                            TextAnimated(
                                                text = if (isSyncing) {
                                                    Tr.get("sync_status_syncing", currentLang)
                                                } else {
                                                    Tr.get("sync_now", currentLang)
                                                },
                                                color = Color.White,
                                                fontSize = 13.sp,
                                                fontWeight = FontWeight.SemiBold,
                                                maxLines = 1,
                                                overflow = TextOverflow.Ellipsis
                                            )
                                        }

                                        OutlinedButton(
                                            onClick = {
                                                if (isSigningOut) return@OutlinedButton
                                                isSigningOut = true
                                                coroutineScope.launch {
                                                    try {
                                                        syncCoordinator.signOut(context)
                                                    } finally {
                                                        isSigningOut = false
                                                    }
                                                }
                                            },
                                            enabled = !isSigningOut,
                                            modifier = Modifier
                                                .defaultMinSize(minHeight = 48.dp)
                                                .testTag("sign_out_btn"),
                                            border = BorderStroke(1.dp, Zinc700),
                                            colors = ButtonDefaults.outlinedButtonColors(
                                                contentColor = Zinc400
                                            ),
                                            shape = RoundedCornerShape(12.dp)
                                        ) {
                                            if (isSigningOut) {
                                                CircularProgressIndicator(
                                                    color = Zinc400,
                                                    strokeWidth = 2.dp,
                                                    modifier = Modifier.size(16.dp)
                                                )
                                            } else {
                                                Icon(
                                                    imageVector = Icons.Default.Logout,
                                                    contentDescription = Tr.get("sign_out", currentLang),
                                                    modifier = Modifier.size(16.dp)
                                                )
                                                Spacer(modifier = Modifier.width(6.dp))
                                                TextAnimated(
                                                    text = Tr.get("sign_out", currentLang),
                                                    color = Zinc400,
                                                    fontSize = 13.sp
                                                )
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(18.dp))

                    // 3.5. Навчальне коло / Учебный круг (обмін ДЗ з однокласниками)
                    TextAnimated(
                        text = Tr.get("circle_section", currentLang),
                        color = Zinc500,
                        fontSize = 12.sp,
                        modifier = Modifier.padding(start = 8.dp, bottom = 6.dp)
                    )
                    Card(
                        colors = CardDefaults.cardColors(containerColor = Zinc900),
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("study_circle_card")
                    ) {
                        val circleMode = when {
                            syncState.userId == null -> 0
                            syncState.circle != null -> 2
                            !syncState.circleLoaded && syncState.conflictData == null -> 3
                            else -> 1
                        }
                        AnimatedContent(
                            targetState = circleMode,
                            transitionSpec = {
                                (fadeIn(tween(220, easing = FastOutSlowInEasing)) togetherWith
                                    fadeOut(tween(150, easing = FastOutSlowInEasing))) using SizeTransform(
                                    clip = true,
                                    sizeAnimationSpec = { _, _ ->
                                        tween(220, easing = FastOutSlowInEasing)
                                    }
                                )
                            },
                            label = "studyCircleTransition"
                        ) { mode ->
                            Column(modifier = Modifier.padding(16.dp)) {
                                when (mode) {
                                    0 -> {
                                        Row(verticalAlignment = Alignment.CenterVertically) {
                                            Icon(
                                                imageVector = Icons.Default.Group,
                                                contentDescription = null,
                                                tint = Zinc500,
                                                modifier = Modifier.size(20.dp)
                                            )
                                            Spacer(modifier = Modifier.width(12.dp))
                                            TextAnimated(
                                                text = Tr.get("circle_signed_out_desc", currentLang),
                                                color = Zinc400,
                                                fontSize = 13.sp,
                                                lineHeight = 18.sp
                                            )
                                        }
                                    }

                                    3 -> {
                                        Row(
                                            verticalAlignment = Alignment.CenterVertically,
                                            modifier = Modifier.fillMaxWidth()
                                        ) {
                                            CircularProgressIndicator(
                                                color = Zinc400,
                                                strokeWidth = 2.dp,
                                                modifier = Modifier.size(18.dp)
                                            )
                                            Spacer(modifier = Modifier.width(12.dp))
                                            TextAnimated(
                                                text = Tr.get("sync_status_syncing", currentLang),
                                                color = Zinc400,
                                                fontSize = 13.sp
                                            )
                                        }
                                    }

                                    1 -> {
                                        Row(verticalAlignment = Alignment.CenterVertically) {
                                            Icon(
                                                imageVector = Icons.Default.Group,
                                                contentDescription = null,
                                                tint = Color.White,
                                                modifier = Modifier.size(20.dp)
                                            )
                                            Spacer(modifier = Modifier.width(12.dp))
                                            TextAnimated(
                                                text = Tr.get("circle_empty_desc", currentLang),
                                                color = Zinc400,
                                                fontSize = 13.sp,
                                                lineHeight = 18.sp
                                            )
                                        }
                                        if (!syncState.circleError.isNullOrBlank()) {
                                            Spacer(modifier = Modifier.height(8.dp))
                                            Text(
                                                text = syncState.circleError!!,
                                                color = Color.White,
                                                fontSize = 12.sp
                                            )
                                        }
                                        Spacer(modifier = Modifier.height(14.dp))
                                        Row(
                                            modifier = Modifier.fillMaxWidth(),
                                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                                        ) {
                                            Button(
                                                onClick = {
                                                    syncCoordinator.clearCircleError()
                                                    circleNameInput = ""
                                                    showCreateCircleDialog = true
                                                },
                                                enabled = !syncState.circleBusy,
                                                modifier = Modifier
                                                    .weight(1f)
                                                    .defaultMinSize(minHeight = 48.dp)
                                                    .testTag("circle_create_btn"),
                                                colors = ButtonDefaults.buttonColors(
                                                    containerColor = Color.White,
                                                    contentColor = Color.Black,
                                                    disabledContainerColor = Zinc700,
                                                    disabledContentColor = Zinc400
                                                ),
                                                shape = RoundedCornerShape(12.dp)
                                            ) {
                                                if (syncState.circleBusy) {
                                                    CircularProgressIndicator(
                                                        color = Color.Black,
                                                        strokeWidth = 2.dp,
                                                        modifier = Modifier.size(16.dp)
                                                    )
                                                } else {
                                                    TextAnimated(
                                                        text = Tr.get("circle_create_btn", currentLang),
                                                        color = Color.Black,
                                                        fontWeight = FontWeight.Bold,
                                                        fontSize = 13.sp,
                                                        maxLines = 1,
                                                        overflow = TextOverflow.Ellipsis
                                                    )
                                                }
                                            }

                                            OutlinedButton(
                                                onClick = {
                                                    syncCoordinator.clearCircleError()
                                                    circleCodeInput = ""
                                                    showJoinCircleDialog = true
                                                },
                                                enabled = !syncState.circleBusy,
                                                modifier = Modifier
                                                    .weight(1f)
                                                    .defaultMinSize(minHeight = 48.dp)
                                                    .testTag("circle_join_btn"),
                                                border = BorderStroke(1.dp, Zinc700),
                                                colors = ButtonDefaults.outlinedButtonColors(
                                                    contentColor = Color.White
                                                ),
                                                shape = RoundedCornerShape(12.dp)
                                            ) {
                                                TextAnimated(
                                                    text = Tr.get("circle_join_btn", currentLang),
                                                    color = Color.White,
                                                    fontWeight = FontWeight.SemiBold,
                                                    fontSize = 13.sp,
                                                    maxLines = 1,
                                                    overflow = TextOverflow.Ellipsis
                                                )
                                            }
                                        }
                                    }

                                    else -> {
                                        val circle = syncState.circle
                                        if (circle != null) {
                                            val isOwner = circle.ownerUid == syncState.userId
                                            Row(
                                                verticalAlignment = Alignment.CenterVertically,
                                                modifier = Modifier.fillMaxWidth()
                                            ) {
                                                Box(
                                                    modifier = Modifier
                                                        .size(40.dp)
                                                        .clip(CircleShape)
                                                        .background(Zinc800),
                                                    contentAlignment = Alignment.Center
                                                ) {
                                                    Icon(
                                                        imageVector = Icons.Default.Group,
                                                        contentDescription = null,
                                                        tint = Color.White,
                                                        modifier = Modifier.size(20.dp)
                                                    )
                                                }
                                                Spacer(modifier = Modifier.width(12.dp))
                                                Column(modifier = Modifier.weight(1f)) {
                                                    Text(
                                                        text = circle.name,
                                                        color = Color.White,
                                                        fontWeight = FontWeight.Bold,
                                                        fontSize = 15.sp,
                                                        maxLines = 1,
                                                        overflow = TextOverflow.Ellipsis
                                                    )
                                                    TextAnimated(
                                                        text = "${Tr.get("circle_members_count", currentLang)} ${circle.members.size}",
                                                        color = Zinc500,
                                                        fontSize = 12.sp
                                                    )
                                                }
                                            }

                                            Spacer(modifier = Modifier.height(12.dp))

                                            Row(
                                                modifier = Modifier
                                                    .fillMaxWidth()
                                                    .clip(RoundedCornerShape(12.dp))
                                                    .background(Zinc800)
                                                    .border(1.dp, Zinc700, RoundedCornerShape(12.dp))
                                                    .padding(start = 14.dp, end = 4.dp, top = 6.dp, bottom = 6.dp),
                                                verticalAlignment = Alignment.CenterVertically
                                            ) {
                                                Column(modifier = Modifier.weight(1f)) {
                                                    TextAnimated(
                                                        text = Tr.get("circle_code_label", currentLang),
                                                        color = Zinc500,
                                                        fontSize = 11.sp
                                                    )
                                                    Text(
                                                        text = circle.inviteCode,
                                                        color = Color.White,
                                                        fontSize = 18.sp,
                                                        fontFamily = FontFamily.Monospace,
                                                        fontWeight = FontWeight.Bold,
                                                        letterSpacing = 3.sp,
                                                        style = TextStyle(fontFeatureSettings = "tnum")
                                                    )
                                                }
                                                IconButton(
                                                    onClick = {
                                                        clipboardManager.setText(AnnotatedString(circle.inviteCode))
                                                        Toast.makeText(
                                                            context,
                                                            Tr.get("copied", currentLang),
                                                            Toast.LENGTH_SHORT
                                                        ).show()
                                                    },
                                                    modifier = Modifier
                                                        .size(48.dp)
                                                        .testTag("circle_copy_code_btn")
                                                ) {
                                                    Icon(
                                                        imageVector = Icons.Default.ContentCopy,
                                                        contentDescription = Tr.get("copied", currentLang),
                                                        tint = Color.White,
                                                        modifier = Modifier.size(18.dp)
                                                    )
                                                }
                                                IconButton(
                                                    onClick = {
                                                        val sendIntent = Intent(Intent.ACTION_SEND).apply {
                                                            type = "text/plain"
                                                            putExtra(
                                                                Intent.EXTRA_TEXT,
                                                                "${Tr.get("circle_share_text", currentLang)} ${circle.inviteCode}"
                                                            )
                                                        }
                                                        runCatching {
                                                            context.startActivity(
                                                                Intent.createChooser(
                                                                    sendIntent,
                                                                    Tr.get("circle_code_label", currentLang)
                                                                )
                                                            )
                                                        }
                                                    },
                                                    modifier = Modifier
                                                        .size(48.dp)
                                                        .testTag("circle_share_code_btn")
                                                ) {
                                                    Icon(
                                                        imageVector = Icons.Default.Share,
                                                        contentDescription = Tr.get("circle_code_label", currentLang),
                                                        tint = Color.White,
                                                        modifier = Modifier.size(18.dp)
                                                    )
                                                }
                                            }

                                            Spacer(modifier = Modifier.height(10.dp))

                                            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                                circle.members.forEach { member ->
                                                    val isMe = member.uid == syncState.userId
                                                    val isMemberOwner = member.uid == circle.ownerUid
                                                    Row(
                                                        modifier = Modifier
                                                            .fillMaxWidth()
                                                            .defaultMinSize(minHeight = 36.dp),
                                                        verticalAlignment = Alignment.CenterVertically
                                                    ) {
                                                        Text(
                                                            text = member.name,
                                                            color = if (isMe) Color.White else Zinc400,
                                                            fontSize = 13.sp,
                                                            fontWeight = if (isMe) FontWeight.SemiBold else FontWeight.Normal,
                                                            maxLines = 1,
                                                            overflow = TextOverflow.Ellipsis,
                                                            modifier = Modifier.weight(1f)
                                                        )
                                                        if (isMe) {
                                                            TextAnimated(
                                                                text = Tr.get("circle_you", currentLang),
                                                                color = Zinc500,
                                                                fontSize = 11.sp,
                                                                modifier = Modifier.padding(horizontal = 6.dp)
                                                            )
                                                        } else if (isMemberOwner) {
                                                            TextAnimated(
                                                                text = Tr.get("circle_owner", currentLang),
                                                                color = Zinc500,
                                                                fontSize = 11.sp,
                                                                modifier = Modifier.padding(horizontal = 6.dp)
                                                            )
                                                        }
                                                        if (isOwner && !isMe) {
                                                            IconButton(
                                                                onClick = {
                                                                    syncCoordinator.removeCircleMember(member.uid)
                                                                },
                                                                modifier = Modifier.size(40.dp)
                                                            ) {
                                                                Icon(
                                                                    imageVector = Icons.Default.Close,
                                                                    contentDescription = Tr.get("delete", currentLang),
                                                                    tint = Zinc500,
                                                                    modifier = Modifier.size(16.dp)
                                                                )
                                                            }
                                                        }
                                                    }
                                                }
                                            }

                                            if (!syncState.circleError.isNullOrBlank()) {
                                                Spacer(modifier = Modifier.height(6.dp))
                                                Text(
                                                    text = syncState.circleError!!,
                                                    color = Zinc400,
                                                    fontSize = 12.sp
                                                )
                                            }

                                            Spacer(modifier = Modifier.height(10.dp))

                                            OutlinedButton(
                                                onClick = { showLeaveCircleConfirm = true },
                                                enabled = !syncState.circleBusy,
                                                modifier = Modifier
                                                    .fillMaxWidth()
                                                    .defaultMinSize(minHeight = 48.dp)
                                                    .testTag("circle_leave_btn"),
                                                border = BorderStroke(1.dp, Zinc700),
                                                colors = ButtonDefaults.outlinedButtonColors(
                                                    contentColor = Zinc400
                                                ),
                                                shape = RoundedCornerShape(12.dp)
                                            ) {
                                                if (syncState.circleBusy) {
                                                    CircularProgressIndicator(
                                                        color = Zinc400,
                                                        strokeWidth = 2.dp,
                                                        modifier = Modifier.size(16.dp)
                                                    )
                                                } else {
                                                    TextAnimated(
                                                        text = if (isOwner) {
                                                            Tr.get("circle_disband_btn", currentLang)
                                                        } else {
                                                            Tr.get("circle_leave_btn", currentLang)
                                                        },
                                                        color = Zinc400,
                                                        fontSize = 13.sp,
                                                        fontWeight = FontWeight.Medium
                                                    )
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(18.dp))

                    // 4. Нагадування та сповіщення
                    TextAnimated(
                        text = Tr.get("reminders_section", currentLang),
                        color = Zinc500,
                        fontSize = 12.sp,
                        modifier = Modifier.padding(start = 8.dp, bottom = 6.dp)
                    )
                    Card(
                        colors = CardDefaults.cardColors(containerColor = Zinc900),
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .animateContentSize(
                                animationSpec = tween(220, easing = FastOutSlowInEasing)
                            )
                            .testTag("reminders_card")
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Notifications,
                                    contentDescription = null,
                                    tint = if (dailyDigestEnabled) Color.White else Zinc500,
                                    modifier = Modifier.size(20.dp)
                                )
                                Spacer(modifier = Modifier.width(12.dp))
                                Column(modifier = Modifier.weight(1f)) {
                                    TextAnimated(
                                        text = Tr.get("daily_digest_title", currentLang),
                                        color = Color.White,
                                        fontSize = 15.sp,
                                        fontWeight = FontWeight.SemiBold
                                    )
                                    TextAnimated(
                                        text = Tr.get("daily_digest_desc", currentLang),
                                        color = Zinc500,
                                        fontSize = 12.sp
                                    )
                                }
                                Spacer(modifier = Modifier.width(8.dp))
                                Switch(
                                    checked = dailyDigestEnabled,
                                    onCheckedChange = { checked ->
                                        if (checked) {
                                            requestEnableDailyReminder()
                                        } else {
                                            dailyDigestEnabled = false
                                            settingsManager.dailyDigestEnabled = false
                                        }
                                    },
                                    colors = SwitchDefaults.colors(
                                        checkedThumbColor = Color.Black,
                                        checkedTrackColor = Color.White,
                                        uncheckedThumbColor = Zinc400,
                                        uncheckedTrackColor = Zinc800,
                                        uncheckedBorderColor = Zinc700
                                    ),
                                    modifier = Modifier.testTag("daily_digest_switch")
                                )
                            }

                            AnimatedVisibility(visible = dailyDigestEnabled) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(top = 12.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    TextAnimated(
                                        text = Tr.get("digest_time", currentLang),
                                        color = Zinc400,
                                        fontSize = 13.sp
                                    )
                                    Box(
                                        modifier = Modifier
                                            .defaultMinSize(minWidth = 72.dp, minHeight = 48.dp)
                                            .clip(RoundedCornerShape(10.dp))
                                            .background(Zinc800)
                                            .border(1.dp, Zinc700, RoundedCornerShape(10.dp))
                                            .clickable { showDigestTimePicker = true }
                                            .padding(horizontal = 14.dp, vertical = 10.dp)
                                            .testTag("digest_time_btn"),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Text(
                                            text = "%02d:%02d".format(digestHour, digestMinute),
                                            color = Color.White,
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 14.sp,
                                            style = TextStyle(fontFeatureSettings = "tnum")
                                        )
                                    }
                                }
                            }

                            HorizontalDivider(
                                color = Zinc800,
                                thickness = 1.dp,
                                modifier = Modifier.padding(vertical = 14.dp)
                            )

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = Icons.Default.AccessAlarm,
                                    contentDescription = null,
                                    tint = if (lessonAlertsEnabled) Color.White else Zinc500,
                                    modifier = Modifier.size(20.dp)
                                )
                                Spacer(modifier = Modifier.width(12.dp))
                                Column(modifier = Modifier.weight(1f)) {
                                    TextAnimated(
                                        text = Tr.get("lesson_alerts_title", currentLang),
                                        color = Color.White,
                                        fontSize = 15.sp,
                                        fontWeight = FontWeight.SemiBold
                                    )
                                    TextAnimated(
                                        text = Tr.get("lesson_alerts_desc", currentLang),
                                        color = Zinc500,
                                        fontSize = 12.sp
                                    )
                                }
                                Spacer(modifier = Modifier.width(8.dp))
                                Switch(
                                    checked = lessonAlertsEnabled,
                                    onCheckedChange = { checked ->
                                        if (checked) {
                                            requestEnableLessonAlert()
                                        } else {
                                            lessonAlertsEnabled = false
                                            settingsManager.lessonAlertsEnabled = false
                                        }
                                    },
                                    colors = SwitchDefaults.colors(
                                        checkedThumbColor = Color.Black,
                                        checkedTrackColor = Color.White,
                                        uncheckedThumbColor = Zinc400,
                                        uncheckedTrackColor = Zinc800,
                                        uncheckedBorderColor = Zinc700
                                    ),
                                    modifier = Modifier.testTag("lesson_alerts_switch")
                                )
                            }

                            AnimatedVisibility(visible = lessonAlertsEnabled) {
                                Column(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(top = 12.dp)
                                ) {
                                    TextAnimated(
                                        text = Tr.get("minutes_before_label", currentLang),
                                        color = Zinc400,
                                        fontSize = 13.sp,
                                        modifier = Modifier.padding(bottom = 8.dp)
                                    )
                                    val presetOptions = listOf(5, 10, 15)
                                    val isCustomSelected = minutesBeforeLesson !in presetOptions
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        presetOptions.forEach { mins ->
                                            val selected = minutesBeforeLesson == mins
                                            Box(
                                                modifier = Modifier
                                                    .weight(1f)
                                                    .defaultMinSize(minHeight = 48.dp)
                                                    .clip(RoundedCornerShape(10.dp))
                                                    .background(if (selected) Color.White else Zinc800)
                                                    .border(
                                                        1.dp,
                                                        if (selected) Color.White else Zinc700,
                                                        RoundedCornerShape(10.dp)
                                                    )
                                                    .clickable {
                                                        minutesBeforeLesson = mins
                                                        settingsManager.minutesBeforeLesson = mins
                                                    }
                                                    .padding(horizontal = 6.dp, vertical = 10.dp)
                                                    .testTag("lesson_minutes_${mins}_btn"),
                                                contentAlignment = Alignment.Center
                                            ) {
                                                TextAnimated(
                                                    text = "$mins ${Tr.get("min_short", currentLang)}",
                                                    color = if (selected) Color.Black else Zinc400,
                                                    fontSize = 13.sp,
                                                    fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                                                    maxLines = 1,
                                                    overflow = TextOverflow.Ellipsis
                                                )
                                            }
                                        }

                                        Box(
                                            modifier = Modifier
                                                .weight(1f)
                                                .defaultMinSize(minHeight = 48.dp)
                                                .clip(RoundedCornerShape(10.dp))
                                                .background(if (isCustomSelected) Color.White else Zinc800)
                                                .border(
                                                    1.dp,
                                                    if (isCustomSelected) Color.White else Zinc700,
                                                    RoundedCornerShape(10.dp)
                                                )
                                                .clickable {
                                                    pickerMinutes = minutesBeforeLesson.coerceIn(1, 60)
                                                    showCustomMinutesDialog = true
                                                }
                                                .padding(horizontal = 6.dp, vertical = 10.dp)
                                                .testTag("lesson_minutes_custom_btn"),
                                            contentAlignment = Alignment.Center
                                        ) {
                                            TextAnimated(
                                                text = if (isCustomSelected) {
                                                    "$minutesBeforeLesson ${Tr.get("min_short", currentLang)}"
                                                } else {
                                                    Tr.get("custom_minutes_btn", currentLang)
                                                },
                                                color = if (isCustomSelected) Color.Black else Zinc400,
                                                fontSize = 13.sp,
                                                fontWeight = if (isCustomSelected) FontWeight.Bold else FontWeight.Medium,
                                                maxLines = 1,
                                                overflow = TextOverflow.Ellipsis
                                            )
                                        }
                                    }

                                    if (!hasExactAlarmPermission && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
                                        Spacer(modifier = Modifier.height(10.dp))
                                        Column(
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .clip(RoundedCornerShape(10.dp))
                                                .background(Zinc800)
                                                .border(1.dp, Zinc700, RoundedCornerShape(10.dp))
                                                .padding(12.dp)
                                        ) {
                                            TextAnimated(
                                                text = Tr.get("exact_alarm_needed", currentLang),
                                                color = Zinc400,
                                                fontSize = 12.sp
                                            )
                                            Spacer(modifier = Modifier.height(8.dp))
                                            OutlinedButton(
                                                onClick = {
                                                    val intent = Intent(
                                                        Settings.ACTION_REQUEST_SCHEDULE_EXACT_ALARM,
                                                        Uri.parse("package:${context.packageName}")
                                                    )
                                                    runCatching { context.startActivity(intent) }
                                                },
                                                modifier = Modifier
                                                    .fillMaxWidth()
                                                    .defaultMinSize(minHeight = 48.dp)
                                                    .testTag("exact_alarm_allow_btn"),
                                                border = BorderStroke(1.dp, Zinc700),
                                                colors = ButtonDefaults.outlinedButtonColors(
                                                    contentColor = Color.White
                                                ),
                                                shape = RoundedCornerShape(10.dp),
                                                contentPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp)
                                            ) {
                                                TextAnimated(
                                                    text = Tr.get("exact_alarm_allow_btn", currentLang),
                                                    color = Color.White,
                                                    fontSize = 12.sp,
                                                    fontWeight = FontWeight.SemiBold
                                                )
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(18.dp))
                }
            }

            // --- БЛОК API ---
            val apiSpacerHeight by animateDpAsState(
                targetValue = if (collapseForApiKey) 40.dp else 0.dp,
                animationSpec = tween(220, easing = FastOutSlowInEasing),
                label = "apiSpacerAnim"
            )
            Spacer(modifier = Modifier.height(apiSpacerHeight))

            TextAnimated(
                text = Tr.get("api_setup", currentLang),
                color = Zinc500,
                fontSize = 12.sp,
                modifier = Modifier.padding(start = 8.dp)
            )

            Card(
                colors = CardDefaults.cardColors(containerColor = Zinc900),
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .animateContentSize(
                        animationSpec = tween(220, easing = FastOutSlowInEasing)
                    )
            ) {
                Column(modifier = Modifier.padding(13.dp)) {
                    // Інлайн опис моделі (чистий плоский текст без підкреслень та бейджів)
                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        TextAnimated(
                            text = Tr.get("uses_model", currentLang),
                            color = Zinc500,
                            fontSize = 11.sp
                        )
                        Text(
                            text = selectedModel,
                            color = Color.White,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Medium,
                            modifier = Modifier
                                .clickable {
                                    if (settingsManager.apiKey.isBlank()) {
                                        Toast.makeText(
                                            context,
                                            Tr.get("no_api_key", currentLang),
                                            Toast.LENGTH_SHORT
                                        ).show()
                                    } else {
                                        showModelSheet = true
                                    }
                                }
                        )
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(40.dp)
                    ) {
                        val commonTextStyle = TextStyle(
                            color = if (!isUnsaved && apiKey.isNotEmpty()) Zinc500 else Color.White,
                            fontSize = 13.sp,
                            lineHeight = 16.sp
                        )

                        BasicTextField(
                            value = apiKey,
                            onValueChange = { apiKey = it },
                            textStyle = commonTextStyle,
                            cursorBrush = SolidColor(Color.White),
                            singleLine = true,
                            modifier = Modifier
                                .weight(1f)
                                .fillMaxHeight()
                                .background(Zinc800, RoundedCornerShape(10.dp))
                                .onFocusChanged { isApiKeyFocused = it.isFocused }
                                .padding(horizontal = 10.dp),
                            decorationBox = { innerTextField ->
                                Box(contentAlignment = Alignment.CenterStart) {
                                    if (apiKey.isEmpty()) TextAnimated(
                                        text = Tr.get("api_key_hint", currentLang),
                                        color = Zinc700,
                                        fontSize = 13.sp,
                                        lineHeight = 16.sp
                                    )
                                    innerTextField()
                                }
                            }
                        )

                        AnimatedVisibility(
                            visible = isUnsaved,
                            enter = fadeIn(tween(300)) + expandHorizontally(),
                            exit = fadeOut(tween(300)) + shrinkHorizontally()
                        ) {
                            Box(
                                modifier = Modifier
                                    .padding(start = 8.dp)
                                    .size(50.dp)
                                    .clip(RoundedCornerShape(10.dp))
                                    .background(Color.White)
                                    .clickable {
                                        settingsManager.apiKey = apiKey
                                        focusManager.clearFocus()
                                        Toast.makeText(
                                            context,
                                            Tr.get("key_saved", currentLang),
                                            Toast.LENGTH_SHORT
                                        ).show()
                                    },
                                contentAlignment = Alignment.Center
                            ) { Icon(Icons.Default.Check, null, tint = Color.Black) }
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))
                    Row(
                        modifier = Modifier
                            .clip(RoundedCornerShape(8.dp))
                            .clickable {
                                context.startActivity(
                                    Intent(
                                        Intent.ACTION_VIEW,
                                        Uri.parse("https://aistudio.google.com/app/apikey")
                                    )
                                )
                            }
                            .padding(vertical = 4.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        TextAnimated(
                            text = Tr.get("get_key", currentLang),
                            color = Zinc500,
                            fontSize = 11.sp
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Icon(
                            Icons.Default.ArrowOutward,
                            null,
                            tint = Zinc500,
                            modifier = Modifier.size(10.dp)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(150.dp))
        }

        // --- НИЖНІ КНОПКИ ---
        AnimatedVisibility(
            visible = !isKeyboardOpen,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .zIndex(1f),
            enter = slideInVertically(
                animationSpec = spring(
                    stiffness = SMOOTH_STIFFNESS,
                    dampingRatio = SMOOTH_DAMPING
                )
            ) { it } + fadeIn(tween(400)),
            exit = slideOutVertically(
                animationSpec = spring(
                    stiffness = SMOOTH_STIFFNESS,
                    dampingRatio = SMOOTH_DAMPING
                )
            ) { it } + fadeOut(tween(300))
        ) {
            Box {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(140.dp)
                        .align(Alignment.BottomCenter)
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(
                                    Color.Transparent,
                                    BlackBg.copy(alpha = 0.8f),
                                    BlackBg
                                ), startY = 0f, endY = Float.POSITIVE_INFINITY
                            )
                        )
                )
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .align(Alignment.BottomCenter)
                        .padding(16.dp)
                        .navigationBarsPadding(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Card(
                        modifier = Modifier
                            .weight(1f)
                            .height(56.dp)
                            .clip(RoundedCornerShape(16.dp))
                            .clickable { showExportMenu = true },
                        colors = CardDefaults.cardColors(containerColor = Zinc900),
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxSize(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.Center
                        ) {
                            Icon(
                                Icons.Default.Upload,
                                null,
                                tint = Color.White
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            TextAnimated(
                                text = Tr.get(
                                    "export",
                                    currentLang
                                ), fontWeight = FontWeight.Bold
                            )
                        }
                    }
                    Card(
                        modifier = Modifier
                            .weight(1f)
                            .height(56.dp)
                            .clip(RoundedCornerShape(16.dp))
                            .clickable {
                                importLauncher.launch(
                                    arrayOf(
                                        "application/zip",
                                        "application/json"
                                    )
                                )
                            },
                        colors = CardDefaults.cardColors(containerColor = Zinc900),
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxSize(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.Center
                        ) {
                            Icon(
                                Icons.Default.Download,
                                null,
                                tint = Color.White
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            TextAnimated(
                                text = Tr.get(
                                    "import",
                                    currentLang
                                ), fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }
        }

        // ModalBottomSheet для експорту
        if (showExportMenu) {
            ModalBottomSheet(
                onDismissRequest = { showExportMenu = false },
                sheetState = sheetState,
                containerColor = Zinc900,
                contentColor = Color.White,
                dragHandle = { BottomSheetDefaults.DragHandle(color = Zinc700) }
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .navigationBarsPadding()
                        .padding(horizontal = 24.dp)
                        .padding(top = 8.dp, bottom = 24.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 24.dp)
                    ) {
                        TextAnimated(
                            text = Tr.get("export_options", currentLang),
                            fontSize = 22.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.weight(1f)
                        )
                        TextAnimated(
                            text = Tr.get("select_all", currentLang),
                            color = Color.White,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier
                                .clip(RoundedCornerShape(8.dp))
                                .clickable {
                                    exportSchedule = true
                                    exportSettings = true
                                    exportSpace = true
                                    exportApi = true
                                    exportArchived = true
                                }
                                .padding(8.dp)
                        )
                    }

                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        ExportCheckboxItem(
                            label = Tr.get("item_schedule", currentLang),
                            checked = exportSchedule,
                            onChecked = { exportSchedule = it })
                        ExportCheckboxItem(
                            label = Tr.get("item_archived", currentLang),
                            checked = exportArchived,
                            onChecked = { exportArchived = it })
                        ExportCheckboxItem(
                            label = Tr.get("item_settings", currentLang),
                            checked = exportSettings,
                            onChecked = { exportSettings = it })
                        ExportCheckboxItem(
                            label = Tr.get("item_myspace", currentLang),
                            checked = exportSpace,
                            onChecked = { exportSpace = it })
                        ExportCheckboxItem(
                            label = Tr.get("item_api", currentLang),
                            checked = exportApi,
                            onChecked = { exportApi = it })
                    }

                    Spacer(modifier = Modifier.height(32.dp))

                    AnimatedVisibility(
                        visible = exportSchedule || exportSettings || exportSpace || exportApi,
                        enter = fadeIn() + scaleIn(),
                        exit = fadeOut() + scaleOut()
                    ) {
                        Button(
                            onClick = {
                                showExportMenu = false
                                exportLauncher.launch("school_diary_backup.zip")
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(56.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Color.White,
                                contentColor = Color.Black
                            ),
                            shape = RoundedCornerShape(16.dp),
                            elevation = ButtonDefaults.buttonElevation(4.dp)
                        ) {
                            TextAnimated(
                                text = Tr.get("export_btn", currentLang),
                                color = Color.Black,
                                fontWeight = FontWeight.Bold,
                                fontSize = 16.sp
                            )
                        }
                    }
                }
            }
        }

        // ModalBottomSheet для вибору моделі
        if (showModelSheet) {
            ModalBottomSheet(
                onDismissRequest = { showModelSheet = false },
                sheetState = modelSheetState,
                containerColor = Zinc900,
                contentColor = Color.White,
                dragHandle = { BottomSheetDefaults.DragHandle(color = Zinc700) }
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .navigationBarsPadding()
                        .padding(horizontal = 24.dp)
                        .padding(top = 8.dp, bottom = 24.dp)
                ) {
                    TextAnimated(
                        text = Tr.get("select_model_sheet_title", currentLang),
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(bottom = 16.dp)
                    )

                    if (isModelsLoading) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(150.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                CircularProgressIndicator(
                                    color = Color.White,
                                    modifier = Modifier.size(36.dp)
                                )
                                TextAnimated(
                                    text = Tr.get("loading_models", currentLang),
                                    color = Zinc500,
                                    fontSize = 14.sp
                                )
                            }
                        }
                    } else if (modelsError != null) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 24.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Text(
                                text = modelsError ?: Tr.get("error_loading_models", currentLang),
                                color = Zinc500,
                                fontSize = 14.sp
                            )
                            Button(
                                onClick = { loadModels() },
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = Color.White,
                                    contentColor = Color.Black
                                ),
                                shape = RoundedCornerShape(12.dp)
                            ) {
                                Text(
                                    text = Tr.get("retry", currentLang),
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    } else {
                        LazyColumn(
                            modifier = Modifier
                                .fillMaxWidth()
                                .heightIn(max = 400.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            items(availableModels) { model ->
                                val isSelected = model == selectedModel
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clip(RoundedCornerShape(12.dp))
                                        .background(Zinc800)
                                        .clickable {
                                            settingsManager.geminiModel = model
                                            selectedModel = model
                                            showModelSheet = false
                                            Toast.makeText(
                                                context,
                                                Tr.get("saved", currentLang),
                                                Toast.LENGTH_SHORT
                                            ).show()
                                        }
                                        .padding(16.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = model,
                                        color = Color.White,
                                        fontSize = 14.sp,
                                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                                        modifier = Modifier.weight(1f)
                                    )
                                    if (isSelected) {
                                        Icon(
                                            Icons.Default.Check,
                                            null,
                                            tint = Color.White,
                                            modifier = Modifier.size(18.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        if (showDigestTimePicker) {
            val timeState = rememberTimePickerState(
                initialHour = digestHour,
                initialMinute = digestMinute,
                is24Hour = true
            )
            val digestSheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
            ModalBottomSheet(
                onDismissRequest = { showDigestTimePicker = false },
                sheetState = digestSheetState,
                containerColor = Zinc900,
                contentColor = Color.White,
                dragHandle = { BottomSheetDefaults.DragHandle(color = Zinc700) }
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .navigationBarsPadding()
                        .padding(horizontal = 24.dp)
                        .padding(top = 4.dp, bottom = 24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    TextAnimated(
                        text = Tr.get("digest_time", currentLang),
                        color = Color.White,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 16.dp)
                    )
                    TimePicker(
                        state = timeState,
                        colors = TimePickerDefaults.colors(
                            clockDialColor = Zinc800,
                            selectorColor = Color.White,
                            clockDialSelectedContentColor = Color.Black,
                            clockDialUnselectedContentColor = Color.White,
                            timeSelectorSelectedContainerColor = Zinc800,
                            timeSelectorUnselectedContainerColor = BlackBg,
                            timeSelectorSelectedContentColor = Color.White,
                            timeSelectorUnselectedContentColor = Zinc500
                        )
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        OutlinedButton(
                            onClick = { showDigestTimePicker = false },
                            modifier = Modifier
                                .weight(1f)
                                .height(52.dp),
                            border = BorderStroke(1.dp, Zinc700),
                            colors = ButtonDefaults.outlinedButtonColors(contentColor = Zinc400),
                            shape = RoundedCornerShape(14.dp)
                        ) {
                            TextAnimated(Tr.get("cancel", currentLang), color = Zinc400)
                        }
                        Button(
                            onClick = {
                                digestHour = timeState.hour
                                digestMinute = timeState.minute
                                settingsManager.digestHour = timeState.hour
                                settingsManager.digestMinute = timeState.minute
                                showDigestTimePicker = false
                            },
                            modifier = Modifier
                                .weight(1.4f)
                                .height(52.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Color.White,
                                contentColor = Color.Black
                            ),
                            shape = RoundedCornerShape(14.dp)
                        ) {
                            TextAnimated(
                                text = Tr.get("save", currentLang),
                                color = Color.Black,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }
        }

        if (showCustomMinutesDialog) {
            ModalBottomSheet(
                onDismissRequest = { showCustomMinutesDialog = false },
                sheetState = customMinutesSheetState,
                containerColor = Zinc900,
                contentColor = Color.White,
                dragHandle = { BottomSheetDefaults.DragHandle(color = Zinc700) }
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .navigationBarsPadding()
                        .padding(horizontal = 24.dp)
                        .padding(top = 4.dp, bottom = 24.dp)
                ) {
                    TextAnimated(
                        text = Tr.get("custom_minutes_title", currentLang),
                        color = Color.White,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    TextAnimated(
                        text = Tr.get("custom_minutes_hint", currentLang),
                        color = Zinc500,
                        fontSize = 13.sp
                    )

                    Spacer(modifier = Modifier.height(22.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        IconButton(
                            onClick = {
                                if (pickerMinutes > 1) {
                                    pickerMinutes -= 1
                                    haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                                }
                            },
                            enabled = pickerMinutes > 1,
                            modifier = Modifier
                                .size(48.dp)
                                .clip(CircleShape)
                                .background(Zinc800)
                                .border(1.dp, Zinc700, CircleShape)
                                .testTag("custom_minutes_minus_btn")
                        ) {
                            Icon(
                                imageVector = Icons.Default.Remove,
                                contentDescription = "-",
                                tint = if (pickerMinutes > 1) Color.White else Zinc500
                            )
                        }

                        Text(
                            text = "$pickerMinutes ${Tr.get("min_short", currentLang)}",
                            color = Color.White,
                            fontSize = 38.sp,
                            fontWeight = FontWeight.Bold,
                            textAlign = TextAlign.Center,
                            style = TextStyle(fontFeatureSettings = "tnum"),
                            modifier = Modifier.padding(horizontal = 16.dp)
                        )

                        IconButton(
                            onClick = {
                                if (pickerMinutes < 60) {
                                    pickerMinutes += 1
                                    haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                                }
                            },
                            enabled = pickerMinutes < 60,
                            modifier = Modifier
                                .size(48.dp)
                                .clip(CircleShape)
                                .background(Zinc800)
                                .border(1.dp, Zinc700, CircleShape)
                                .testTag("custom_minutes_plus_btn")
                        ) {
                            Icon(
                                imageVector = Icons.Default.Add,
                                contentDescription = "+",
                                tint = if (pickerMinutes < 60) Color.White else Zinc500
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    Slider(
                        value = pickerMinutes.toFloat(),
                        onValueChange = { raw ->
                            val next = raw.roundToInt().coerceIn(1, 60)
                            if (next != pickerMinutes) {
                                pickerMinutes = next
                                haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                            }
                        },
                        valueRange = 1f..60f,
                        colors = SliderDefaults.colors(
                            thumbColor = Color.White,
                            activeTrackColor = Color.White,
                            inactiveTrackColor = Zinc800,
                            activeTickColor = Color.Transparent,
                            inactiveTickColor = Color.Transparent
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("custom_minutes_slider")
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = "1 ${Tr.get("min_short", currentLang)}",
                            color = Zinc500,
                            fontSize = 11.sp
                        )
                        Text(
                            text = "60 ${Tr.get("min_short", currentLang)}",
                            color = Zinc500,
                            fontSize = 11.sp
                        )
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        listOf(1, 3, 20, 30, 45, 60).forEach { preset ->
                            val selected = pickerMinutes == preset
                            Box(
                                modifier = Modifier
                                    .weight(1f)
                                    .defaultMinSize(minHeight = 48.dp)
                                    .clip(RoundedCornerShape(10.dp))
                                    .background(if (selected) Color.White else Zinc800)
                                    .border(
                                        1.dp,
                                        if (selected) Color.White else Zinc700,
                                        RoundedCornerShape(10.dp)
                                    )
                                    .clickable {
                                        pickerMinutes = preset
                                        haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                                    }
                                    .testTag("custom_minutes_preset_${preset}_btn"),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = "$preset",
                                    color = if (selected) Color.Black else Zinc400,
                                    fontSize = 13.sp,
                                    fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(22.dp))

                    Button(
                        onClick = {
                            val mins = pickerMinutes.coerceIn(1, 60)
                            minutesBeforeLesson = mins
                            settingsManager.minutesBeforeLesson = mins
                            showCustomMinutesDialog = false
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(52.dp)
                            .testTag("custom_minutes_save_btn"),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color.White,
                            contentColor = Color.Black
                        ),
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        TextAnimated(
                            text = Tr.get("save", currentLang),
                            color = Color.Black,
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }

        if (showCreateCircleDialog) {
            val createSheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
            ModalBottomSheet(
                onDismissRequest = { showCreateCircleDialog = false },
                sheetState = createSheetState,
                containerColor = Zinc900,
                contentColor = Color.White,
                dragHandle = { BottomSheetDefaults.DragHandle(color = Zinc700) }
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .navigationBarsPadding()
                        .imePadding()
                        .padding(horizontal = 24.dp)
                        .padding(top = 4.dp, bottom = 24.dp)
                ) {
                    TextAnimated(
                        text = Tr.get("circle_create_btn", currentLang),
                        color = Color.White,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    OutlinedTextField(
                        value = circleNameInput,
                        onValueChange = { if (it.length <= 60) circleNameInput = it },
                        singleLine = true,
                        label = { TextAnimated(Tr.get("circle_name_label", currentLang), color = Zinc500, fontSize = 13.sp) },
                        placeholder = { TextAnimated(Tr.get("circle_default_name", currentLang), color = Zinc700, fontSize = 14.sp) },
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedTextColor = Color.White,
                            unfocusedTextColor = Color.White,
                            focusedBorderColor = Color.White,
                            unfocusedBorderColor = Zinc700,
                            cursorColor = Color.White
                        ),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("circle_name_input")
                    )
                    Spacer(modifier = Modifier.height(20.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        OutlinedButton(
                            onClick = { showCreateCircleDialog = false },
                            modifier = Modifier
                                .weight(1f)
                                .height(52.dp),
                            border = BorderStroke(1.dp, Zinc700),
                            colors = ButtonDefaults.outlinedButtonColors(contentColor = Zinc400),
                            shape = RoundedCornerShape(14.dp)
                        ) {
                            TextAnimated(Tr.get("cancel", currentLang), color = Zinc400)
                        }
                        Button(
                            onClick = {
                                syncCoordinator.createStudyCircle(
                                    rawName = circleNameInput,
                                    defaultName = Tr.get("circle_default_name", currentLang)
                                )
                                showCreateCircleDialog = false
                            },
                            modifier = Modifier
                                .weight(1.4f)
                                .height(52.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Color.White,
                                contentColor = Color.Black
                            ),
                            shape = RoundedCornerShape(14.dp)
                        ) {
                            TextAnimated(
                                text = Tr.get("circle_create_btn", currentLang),
                                color = Color.Black,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }
        }

        if (showJoinCircleDialog) {
            val joinSheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
            ModalBottomSheet(
                onDismissRequest = { showJoinCircleDialog = false },
                sheetState = joinSheetState,
                containerColor = Zinc900,
                contentColor = Color.White,
                dragHandle = { BottomSheetDefaults.DragHandle(color = Zinc700) }
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .navigationBarsPadding()
                        .imePadding()
                        .padding(horizontal = 24.dp)
                        .padding(top = 4.dp, bottom = 24.dp)
                ) {
                    TextAnimated(
                        text = Tr.get("circle_join_btn", currentLang),
                        color = Color.White,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    OutlinedTextField(
                        value = circleCodeInput,
                        onValueChange = { raw ->
                            val clean = raw.uppercase().filter { it.isLetterOrDigit() }.take(6)
                            circleCodeInput = clean
                        },
                        singleLine = true,
                        textStyle = TextStyle(
                            color = Color.White,
                            fontFamily = FontFamily.Monospace,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 3.sp,
                            fontFeatureSettings = "tnum"
                        ),
                        label = { TextAnimated(Tr.get("circle_code_label", currentLang), color = Zinc500, fontSize = 13.sp) },
                        placeholder = { TextAnimated(Tr.get("circle_code_hint", currentLang), color = Zinc700, fontSize = 14.sp) },
                        keyboardOptions = KeyboardOptions(capitalization = KeyboardCapitalization.Characters),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedTextColor = Color.White,
                            unfocusedTextColor = Color.White,
                            focusedBorderColor = Color.White,
                            unfocusedBorderColor = Zinc700,
                            cursorColor = Color.White
                        ),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("circle_code_input")
                    )
                    Spacer(modifier = Modifier.height(20.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        OutlinedButton(
                            onClick = { showJoinCircleDialog = false },
                            modifier = Modifier
                                .weight(1f)
                                .height(52.dp),
                            border = BorderStroke(1.dp, Zinc700),
                            colors = ButtonDefaults.outlinedButtonColors(contentColor = Zinc400),
                            shape = RoundedCornerShape(14.dp)
                        ) {
                            TextAnimated(Tr.get("cancel", currentLang), color = Zinc400)
                        }
                        Button(
                            enabled = circleCodeInput.length == 6,
                            onClick = {
                                syncCoordinator.joinStudyCircle(
                                    rawCode = circleCodeInput,
                                    invalidCodeMessage = Tr.get("circle_invalid_code", currentLang)
                                )
                                showJoinCircleDialog = false
                            },
                            modifier = Modifier
                                .weight(1.4f)
                                .height(52.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Color.White,
                                contentColor = Color.Black,
                                disabledContainerColor = Zinc800,
                                disabledContentColor = Zinc500
                            ),
                            shape = RoundedCornerShape(14.dp)
                        ) {
                            TextAnimated(
                                text = Tr.get("circle_join_confirm", currentLang),
                                color = if (circleCodeInput.length == 6) Color.Black else Zinc500,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }
        }

        if (showLeaveCircleConfirm) {
            val isOwner = syncState.circle?.ownerUid == syncState.userId
            val leaveSheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
            ModalBottomSheet(
                onDismissRequest = { showLeaveCircleConfirm = false },
                sheetState = leaveSheetState,
                containerColor = Zinc900,
                contentColor = Color.White,
                dragHandle = { BottomSheetDefaults.DragHandle(color = Zinc700) }
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .navigationBarsPadding()
                        .padding(horizontal = 24.dp)
                        .padding(top = 4.dp, bottom = 24.dp)
                ) {
                    TextAnimated(
                        text = if (isOwner) {
                            Tr.get("circle_disband_btn", currentLang)
                        } else {
                            Tr.get("circle_leave_btn", currentLang)
                        },
                        color = Color.White,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    TextAnimated(
                        text = Tr.get("circle_leave_confirm", currentLang),
                        color = Zinc400,
                        fontSize = 14.sp,
                        lineHeight = 20.sp
                    )
                    Spacer(modifier = Modifier.height(22.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        OutlinedButton(
                            onClick = { showLeaveCircleConfirm = false },
                            modifier = Modifier
                                .weight(1f)
                                .height(52.dp),
                            border = BorderStroke(1.dp, Zinc700),
                            colors = ButtonDefaults.outlinedButtonColors(contentColor = Color.White),
                            shape = RoundedCornerShape(14.dp)
                        ) {
                            TextAnimated(Tr.get("cancel", currentLang), color = Color.White)
                        }
                        Button(
                            onClick = {
                                showLeaveCircleConfirm = false
                                syncCoordinator.leaveOrDisbandStudyCircle()
                            },
                            modifier = Modifier
                                .weight(1.4f)
                                .height(52.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Color.White,
                                contentColor = Color.Black
                            ),
                            shape = RoundedCornerShape(14.dp)
                        ) {
                            TextAnimated(
                                text = if (isOwner) {
                                    Tr.get("circle_disband_btn", currentLang)
                                } else {
                                    Tr.get("circle_leave_btn", currentLang)
                                },
                                color = Color.Black,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }
        }
    }
}