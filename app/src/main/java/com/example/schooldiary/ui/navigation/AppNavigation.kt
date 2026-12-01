package com.example.schooldiary.ui.navigation

import android.net.Uri
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.BottomSheetDefaults
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.ModalBottomSheetProperties
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.bymrd1mm.schooldiary.BellManager
import com.bymrd1mm.schooldiary.CloudSyncCoordinator
import com.bymrd1mm.schooldiary.HomeworkManager
import com.bymrd1mm.schooldiary.MySpaceManager
import com.bymrd1mm.schooldiary.ScheduleManager
import com.bymrd1mm.schooldiary.SettingsManager
import com.bymrd1mm.schooldiary.SyncConflictResolution
import com.example.schooldiary.Tr
import com.example.schooldiary.Zinc400
import com.example.schooldiary.Zinc500
import com.example.schooldiary.Zinc700
import com.example.schooldiary.Zinc800
import com.example.schooldiary.Zinc900
import com.example.schooldiary.ui.screens.BellScheduleScreen
import com.example.schooldiary.ui.screens.CalendarArchiveScreen
import com.example.schooldiary.ui.screens.EditDayScreen
import com.example.schooldiary.ui.screens.HomeScreen
import com.example.schooldiary.ui.screens.MySpaceScreen
import com.example.schooldiary.ui.screens.ScheduleDaysScreen
import com.example.schooldiary.ui.screens.SettingsMainScreen
import com.example.schooldiary.ui.screens.SubjectSelectScreen
import com.example.schooldiary.ui.screens.SubjectSpaceScreen
import com.example.schooldiary.ui.screens.WriteHomeworkScreen
import com.example.schooldiary.ui.screens.hwscreens.UnifiedHomeworkScreen

@Composable
fun AppContent(
    pendingRoute: String? = null,
    onPendingRouteConsumed: () -> Unit = {}
) {
    var showContent by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) { showContent = true }
    AnimatedVisibility(
        visible = showContent,
        enter = fadeIn(animationSpec = tween(600))
    ) {
        AppNavigation(
            pendingRoute = pendingRoute,
            onPendingRouteConsumed = onPendingRouteConsumed
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppNavigation(
    pendingRoute: String? = null,
    onPendingRouteConsumed: () -> Unit = {}
) {
    val navController = rememberNavController()
    val context = LocalContext.current
    val hwManager = remember { HomeworkManager(context) }
    val scheduleManager = remember { ScheduleManager(context) }
    val bellManager = remember { BellManager(context) }
    val mySpaceManager = remember { MySpaceManager(context) }
    val settingsManager = remember { SettingsManager(context) }
    val syncCoordinator = remember { CloudSyncCoordinator.getInstance(context) }
    val syncState by syncCoordinator.syncState.collectAsStateWithLifecycle()
    var lang by remember { mutableStateOf(settingsManager.currentLanguage) }

    LaunchedEffect(syncState.dataVersion) {
        val updatedLang = settingsManager.currentLanguage
        if (updatedLang != lang) {
            lang = updatedLang
        }
    }

    LaunchedEffect(pendingRoute) {
        if (!pendingRoute.isNullOrBlank()) {
            navController.navigate(pendingRoute) {
                launchSingleTop = true
            }
            onPendingRouteConsumed()
        }
    }

    NavHost(
        navController = navController,
        startDestination = "home",
        enterTransition = {
            slideInHorizontally(
                initialOffsetX = { (it * 0.22f).toInt() },
                animationSpec = tween(260, easing = FastOutSlowInEasing)
            ) + fadeIn(tween(260, easing = FastOutSlowInEasing))
        },
        exitTransition = {
            slideOutHorizontally(
                targetOffsetX = { -(it * 0.12f).toInt() },
                animationSpec = tween(240, easing = FastOutSlowInEasing)
            ) + fadeOut(tween(180))
        },
        popEnterTransition = {
            slideInHorizontally(
                initialOffsetX = { -(it * 0.14f).toInt() },
                animationSpec = tween(240, easing = FastOutSlowInEasing)
            ) + fadeIn(tween(240))
        },
        popExitTransition = {
            slideOutHorizontally(
                targetOffsetX = { (it * 0.24f).toInt() },
                animationSpec = tween(220, easing = FastOutSlowInEasing)
            ) + fadeOut(tween(180))
        }
    ) {
        composable("home") {
            HomeScreen(
                navController = navController,
                hwManager = hwManager,
                scheduleManager = scheduleManager,
                bellManager = bellManager,
                syncRevision = syncState.dataVersion,
                lang = lang
            )
        }
        composable("settings_main") {
            SettingsMainScreen(
                navController = navController,
                settingsManager = settingsManager,
                syncCoordinator = syncCoordinator,
                currentLang = lang,
                onLangChange = { newLang -> lang = newLang }
            )
        }
        composable("settings_bells") { BellScheduleScreen(navController, bellManager, lang) }
        composable("schedule_days") {
            ScheduleDaysScreen(
                navController = navController,
                scheduleManager = scheduleManager,
                lang = lang
            )
        }
        composable("edit_day/{dayKey}") { entry ->
            EditDayScreen(
                navController,
                scheduleManager,
                bellManager,
                entry.arguments?.getString("dayKey") ?: "MONDAY",
                lang
            )
        }

        // --- НОВИЙ ГОЛОВНИЙ ЕКРАН ДЛЯ ДЗ ---
        composable("unified_hw") {
            UnifiedHomeworkScreen(
                navController = navController,
                hwManager = hwManager,
                scheduleManager = scheduleManager,
                bellManager = bellManager,
                settingsManager = settingsManager,
                syncRevision = syncState.dataVersion,
                lang = lang
            )
        }

        composable("subject_select") { SubjectSelectScreen(navController, scheduleManager, lang) }
        composable("write_hw/{subject}/{icon}") { entry ->
            WriteHomeworkScreen(
                navController,
                hwManager,
                scheduleManager,
                settingsManager,
                Uri.decode(entry.arguments?.getString("subject") ?: ""),
                Uri.decode(entry.arguments?.getString("icon") ?: ""),
                lang
            )
        }
        composable("my_space") {
            MySpaceScreen(
                navController,
                mySpaceManager,
                scheduleManager,
                lang
            )
        }
        composable("subject_space/{subjectName}") { entry ->
            SubjectSpaceScreen(
                navController,
                mySpaceManager,
                Uri.decode(entry.arguments?.getString("subjectName") ?: ""),
                lang
            )
        }
        composable("calendar") { CalendarArchiveScreen(navController, hwManager, lang) }
    }

    if (syncState.conflictData != null) {
        val conflictSheetState = rememberModalBottomSheetState(
            skipPartiallyExpanded = true,
            confirmValueChange = { false }
        )
        ModalBottomSheet(
            onDismissRequest = {},
            sheetState = conflictSheetState,
            containerColor = Zinc900,
            contentColor = Color.White,
            dragHandle = { BottomSheetDefaults.DragHandle(color = Zinc700) },
            properties = ModalBottomSheetProperties(shouldDismissOnBackPress = false)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .navigationBarsPadding()
                    .padding(horizontal = 24.dp)
                    .padding(top = 4.dp, bottom = 24.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    text = Tr.get("sync_conflict_title", lang),
                    color = Color.White,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = Tr.get("sync_conflict_desc", lang),
                    color = Zinc400,
                    fontSize = 14.sp,
                    lineHeight = 20.sp
                )
                Spacer(modifier = Modifier.height(4.dp))
                Button(
                    onClick = { syncCoordinator.resolveConflict(SyncConflictResolution.MERGE) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp)
                        .testTag("conflict_merge_btn"),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.White,
                        contentColor = Color.Black
                    ),
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Text(Tr.get("sync_merge", lang), fontWeight = FontWeight.Bold)
                }
                OutlinedButton(
                    onClick = { syncCoordinator.resolveConflict(SyncConflictResolution.USE_CLOUD) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                        .testTag("conflict_cloud_btn"),
                    border = BorderStroke(1.dp, Zinc700),
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = Color.White),
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Text(Tr.get("sync_use_cloud", lang))
                }
                OutlinedButton(
                    onClick = { syncCoordinator.resolveConflict(SyncConflictResolution.OVERWRITE_CLOUD) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                        .testTag("conflict_local_btn"),
                    border = BorderStroke(1.dp, Zinc700),
                    colors = ButtonDefaults.outlinedButtonColors(
                        containerColor = Zinc800,
                        contentColor = Color.White
                    ),
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Text(Tr.get("sync_use_local", lang))
                }
            }
        }
    }
}






















