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
import id.kalkulasa.core.util.RupiahFormatter

/**
 * Home screen widget: today revenue and low-stock count cached by the home
 * screen, plus quick actions to open the app, cashier or stock in one tap.
 */
class KalkulasaWidget : AppWidgetProvider() {
    override fun onUpdate(
        context: Context,
        appWidgetManager: AppWidgetManager,
        appWidgetIds: IntArray,
    ) {
        // Cache written by HomeViewModel on every home refresh. Negative means
        // "not written yet", so the lines stay hidden until the first refresh.
        val prefs = context.getSharedPreferences(WIDGET_PREFS, Context.MODE_PRIVATE)
        val revenue = prefs.getLong(KEY_REVENUE, -1L)
        val lowStock = prefs.getInt(KEY_LOW_STOCK, -1)

        appWidgetIds.forEach { id ->
            val views = RemoteViews(context.packageName, R.layout.widget_layout)
            if (revenue >= 0L) {
                views.setTextViewText(
                    R.id.widget_revenue,
                    context.getString(R.string.widget_revenue, RupiahFormatter.format(revenue)),
                )
            }
            if (lowStock >= 0) {
                views.setTextViewText(
                    R.id.widget_low_stock,
                    context.resources.getQuantityString(R.plurals.widget_low_stock, lowStock, lowStock),
                )
            }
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

    companion object {
        const val WIDGET_PREFS = "kalkulasa_widget"
        const val KEY_REVENUE = "omzet_today"
        const val KEY_LOW_STOCK = "low_stock"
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
