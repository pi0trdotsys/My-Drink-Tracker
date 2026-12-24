package com.devqube.drinktracker.widget

import android.content.Context
import android.content.Intent
import androidx.glance.appwidget.GlanceAppWidget
import androidx.glance.appwidget.GlanceAppWidgetReceiver
import com.devqube.drinktracker.data.AppLanguage

class AlcoholWidgetReceiver : GlanceAppWidgetReceiver() {
    override val glanceAppWidget: GlanceAppWidget = AlcoholGlanceWidget()

    /** Proces w tle dostaje nową konfigurację z opóźnieniem, więc język odświeżamy przed narysowaniem widgetu. */
    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action == Intent.ACTION_LOCALE_CHANGED) AppLanguage.refresh(context)
        super.onReceive(context, intent)
    }
}
