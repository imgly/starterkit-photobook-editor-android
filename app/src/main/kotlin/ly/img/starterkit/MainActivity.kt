package ly.img.starterkit

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.Surface
import ly.img.editor.configuration.photobook.PhotobookApp
import ly.img.editor.core.theme.EditorTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            EditorTheme {
                Surface {
                    PhotobookApp(
                        license = null, // pass your license, or null for evaluation mode (watermark)
                        onExit = { finish() },
                    )
                }
            }
        }
    }
}
