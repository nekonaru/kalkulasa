package id.kalkulasa.presentation.widget

import android.app.PendingIntent
import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.RemoteViews
import id.kalkulasa.MainActivity
import id.kalkulasa.R

/** Home screen quick actions: open the app, cashier or stock in one tap. */
class KalkulasaWidget : AppWidgetProvider() {
    override fun onUpdate(
        context: Context,
        appWidgetManager: AppWidgetManager,
        appWidgetIds: IntArray,
    ) {
        appWidgetIds.forEach { id ->
            val views = RemoteViews(context.packageName, R.layout.widget_layout)
            views.setOnClickPendingIntent(
                R.id.widget_root,
                link(context, null, requestCode = 0),
            )
            views.setOnClickPendingIntent(
                R.id.widget_cashier,
                link(context, "kalkulasa://cashier", requestCode = 1),
            )
            views.setOnClickPendingIntent(
                R.id.widget_stock,
                link(context, "kalkulasa://stock", requestCode = 2),
            )
            appWidgetManager.updateAppWidget(id, views)
        }
    }

    private fun link(context: Context, uri: String?, requestCode: Int): PendingIntent {
        val intent = Intent(context, MainActivity::class.java).apply {
            if (uri != null) {
                action = Intent.ACTION_VIEW
                data = Uri.parse(uri)
            }
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP
        }
        return PendingIntent.getActivity(
            context,
            requestCode,
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE,
        )
    }
}
