package ro.ciubi.cardurifidelitate
import android.app.Activity
import android.os.Bundle
import android.widget.TextView
class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val message = TextView(this).apply {
            text = "Carduri – prototip widget\n\nAdaugă widgetul «Carduri» pe ecranul principal.\n\nAtinge fiecare card din widget pentru a trece la următorul card demonstrativ.\n\nAcest prototip folosește exclusiv date fictive. Nu introduce PIN-uri sau CVC-uri reale."
            textSize = 18f
            setPadding(32, 48, 32, 32)
        }
        setContentView(message)
    }
}
