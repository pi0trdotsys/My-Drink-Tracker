package com.devqube.drinktracker

import android.app.Application
import android.content.res.Configuration
import androidx.glance.appwidget.updateAll
import com.devqube.drinktracker.data.AppLanguage
import com.devqube.drinktracker.notifications.DailyNudgeWorker
import com.devqube.drinktracker.notifications.Notifier
import com.devqube.drinktracker.notifications.WeeklySummaryWorker
import com.devqube.drinktracker.widget.AlcoholGlanceWidget
import com.devqube.drinktracker.widget.MidnightRefreshWorker
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.drop
import kotlinx.coroutines.launch

class DrinkTrackerApp : Application() {
    override fun onCreate() {
        super.onCreate()
        AppLanguage.refresh(this)
        followLanguage()
        Notifier.createChannels(this)
        WeeklySummaryWorker.schedule(this)
        MidnightRefreshWorker.schedule(this)
        DailyNudgeWorker.schedule(this)
    }

    /** Zmiana języka telefonu albo aplikacji od razu dotyczy też widgetu i nazw powiadomień. */
    private fun followLanguage() {
        CoroutineScope(SupervisorJob() + Dispatchers.Default).launch {
            AppLanguage.polish.drop(1).collect {
                Notifier.createChannels(this@DrinkTrackerApp)
                runCatching { AlcoholGlanceWidget().updateAll(this@DrinkTrackerApp) }
            }
        }
    }

    override fun onConfigurationChanged(newConfig: Configuration) {
        super.onConfigurationChanged(newConfig)
        AppLanguage.refresh(this)
    }
}
