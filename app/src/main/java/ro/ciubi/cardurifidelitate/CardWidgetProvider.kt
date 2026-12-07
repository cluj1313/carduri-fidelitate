package ro.ciubi.cardurifidelitate

import android.app.PendingIntent
import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.widget.RemoteViews

class CardWidgetProvider : AppWidgetProvider() {
    override fun onUpdate(context: Context, manager: AppWidgetManager, ids: IntArray) {
        ids.forEach { updateWidget(context, manager, it) }
    }
    override fun onReceive(context: Context, intent: Intent) {
        super.onReceive(context, intent)
        if (intent.action != ACTION_NEXT) return
        val category = intent.getStringExtra(EXTRA_CATEGORY) ?: return
        val prefs = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
        val key = if (category == LOYALTY) KEY_LOYALTY else KEY_BANK
        val count = if (category == LOYALTY) loyaltyCards.size else bankCards.size
        prefs.edit().putInt(key, (prefs.getInt(key, 0) + 1) % count).apply()
        val manager = AppWidgetManager.getInstance(context)
        manager.getAppWidgetIds(ComponentName(context, CardWidgetProvider::class.java))
            .forEach { updateWidget(context, manager, it) }
    }
    companion object {
        private const val ACTION_NEXT = "ro.ciubi.cardurifidelitate.NEXT_CARD"
        private const val EXTRA_CATEGORY = "category"
        private const val PREFS = "widget_cards"
        private const val KEY_LOYALTY = "loyalty_index"
        private const val KEY_BANK = "bank_index"
        private const val LOYALTY = "loyalty"
        private val loyaltyCards = listOf(
            "SUPERMARKET DEMO" to "Cod demonstrativ •••• 1234",
            "FARMACIE DEMO" to "Cod demonstrativ •••• 5678",
            "BENZINĂRIE DEMO" to "Cod demonstrativ •••• 9012"
        )
        private val bankCards = listOf(
            "CARD BANCAR DEMO 1" to "•••• •••• •••• 4821",
            "CARD BANCAR DEMO 2" to "•••• •••• •••• 7350"
        )
        private fun updateWidget(context: Context, manager: AppWidgetManager, widgetId: Int) {
            val prefs = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            val li = prefs.getInt(KEY_LOYALTY, 0).mod(loyaltyCards.size)
            val bi = prefs.getInt(KEY_BANK, 0).mod(bankCards.size)
            val views = RemoteViews(context.packageName, R.layout.card_widget)
            views.setTextViewText(R.id.loyalty_name, loyaltyCards[li].first)
            views.setTextViewText(R.id.loyalty_detail, loyaltyCards[li].second)
            views.setTextViewText(R.id.bank_name, bankCards[bi].first)
            views.setTextViewText(R.id.bank_detail, bankCards[bi].second)
            views.setOnClickPendingIntent(R.id.loyalty_card_tap, pendingIntent(context, widgetId, LOYALTY))
            views.setOnClickPendingIntent(R.id.bank_card_tap, pendingIntent(context, widgetId, "bank"))
            manager.updateAppWidget(widgetId, views)
        }
        private fun pendingIntent(context: Context, widgetId: Int, category: String): PendingIntent {
            val intent = Intent(context, CardWidgetProvider::class.java).apply {
                action = ACTION_NEXT
                putExtra(EXTRA_CATEGORY, category)
                data = android.net.Uri.parse("cardwidget://$widgetId/$category")
            }
            return PendingIntent.getBroadcast(context, widgetId + if (category == LOYALTY) 100 else 200,
                intent, PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE)
        }
    }
}
