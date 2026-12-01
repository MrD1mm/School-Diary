@file:OptIn(
    androidx.compose.foundation.ExperimentalFoundationApi::class,
    androidx.compose.material3.ExperimentalMaterial3Api::class
)

package com.bymrd1mm.schooldiary

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.Color
import androidx.core.view.WindowCompat
import com.example.schooldiary.BlackBg
import com.example.schooldiary.Zinc900
import com.example.schooldiary.ui.navigation.AppContent


class MainActivity : ComponentActivity() {
    private var pendingNavigationRoute by mutableStateOf<String?>(null)

    override fun onCreate(savedInstanceState: Bundle?) {
        setTheme(R.style.Theme_SchoolDiary)
        super.onCreate(savedInstanceState)
        window.navigationBarColor = android.graphics.Color.BLACK
        WindowCompat.setDecorFitsSystemWindows(window, false)

        pendingNavigationRoute = intent?.getStringExtra(NotificationHelper.EXTRA_NAVIGATE_TO)
        ReminderScheduler(applicationContext).rescheduleAll()
        CloudSyncCoordinator.getInstance(applicationContext).initialize()

        setContent {
            MaterialTheme(
                colorScheme = darkColorScheme(
                    background = BlackBg,
                    surface = Zinc900,
                    onSurface = Color.White
                )
            ) {
                AppContent(
                    pendingRoute = pendingNavigationRoute,
                    onPendingRouteConsumed = { pendingNavigationRoute = null }
                )
            }
        }
    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        setIntent(intent)
        val route = intent.getStringExtra(NotificationHelper.EXTRA_NAVIGATE_TO)
        if (!route.isNullOrBlank()) {
            pendingNavigationRoute = route
        }
    }
}

