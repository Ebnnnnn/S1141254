package tw.edu.pu.csim.ebnnnnn.s1141254

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.clickable
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.foundation.gestures.awaitEachGesture
import androidx.compose.foundation.gestures.awaitFirstDown
import androidx.compose.foundation.gestures.drag
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.material3.Button
import androidx.compose.runtime.LaunchedEffect
import com.google.mlkit.common.model.DownloadConditions
import com.google.mlkit.common.model.RemoteModelManager
import com.google.mlkit.vision.digitalink.recognition.DigitalInkRecognition
import com.google.mlkit.vision.digitalink.recognition.DigitalInkRecognitionModel
import com.google.mlkit.vision.digitalink.recognition.DigitalInkRecognitionModelIdentifier
import com.google.mlkit.vision.digitalink.recognition.DigitalInkRecognizerOptions
import com.google.mlkit.vision.digitalink.recognition.Ink
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import tw.edu.pu.csim.ebnnnnn.s1141254.ui.theme.S1141254Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            S1141254Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    ExamScreen(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}
// 筆跡上的一個點：位置與時間（時間第五題會用到）
data class DrawPoint(val position: Offset, val time: Long)
@Composable
fun ExamScreen(modifier: Modifier = Modifier) {

    var hint by remember { mutableStateOf("上下捲動，點選動物") }
    val strokes = remember { mutableStateListOf<List<DrawPoint>>() }
    var message by remember { mutableStateOf("請在畫布塗鴉，再按「辨識」") }

    // 題目的英文名稱，用來比對答案
    var target by remember { mutableStateOf("") }

    // 塗鴉辨識模型
    val model = remember {
        DigitalInkRecognitionModel.builder(
            DigitalInkRecognitionModelIdentifier.fromLanguageTag("zxx-Zsym-x-autodraw")!!
        ).build()
    }
    val recognizer = remember {
        DigitalInkRecognition.getClient(DigitalInkRecognizerOptions.builder(model).build())
    }
    var modelReady by remember { mutableStateOf(false) }

    fun downloadModel() {
        RemoteModelManager.getInstance()
            .download(model, DownloadConditions.Builder().build())
            .addOnSuccessListener { modelReady = true }
            .addOnFailureListener { message = "模型下載失敗，請檢查網路" }
    }

    fun recognize() {
        if (strokes.isEmpty()) {
            message = "請先塗鴉"
            return
        }
        if (target == "") {
            message = "請先點選動物"
            return
        }
        if (!modelReady) {
            message = "模型下載中，請稍後再按"
            downloadModel()
            return
        }

        // 把筆跡轉成 ML Kit 的 Ink
        val inkBuilder = Ink.builder()
        strokes.forEach { stroke ->
            val strokeBuilder = Ink.Stroke.builder()
            stroke.forEach { p ->
                strokeBuilder.addPoint(Ink.Point.create(p.position.x, p.position.y, p.time))
            }
            inkBuilder.addStroke(strokeBuilder.build())
        }

        // 辨識，並比對是否答對
        recognizer.recognize(inkBuilder.build())
            .addOnSuccessListener { result ->
                val answer = result.candidates.firstOrNull()?.text
                message = when {
                    answer == null -> "無法辨識，請再試一次"
                    answer.equals(target, ignoreCase = true) -> "辨識結果: $answer，答對了！"
                    else -> "辨識結果: $answer，與題目不符！"
                }
            }
            .addOnFailureListener { message = "辨識失敗，請再試一次" }
    }

    // 程式一開啟就下載模型
    LaunchedEffect(Unit) { downloadModel() }





    Row(modifier = modifier.fillMaxSize()) {
        // 左側：標題固定，圖片可上下捲動、可點選
        Column(modifier = Modifier.width(160.dp)) {
            Text("動物塗鴉 (林淙瑨)")
            Spacer(modifier = Modifier.height(20.dp))

            Text(hint)
            Spacer(modifier = Modifier.height(20.dp))

            // 只有這個 Column 會捲動
            Column(
                modifier = Modifier
                    .weight(1f)
                    .verticalScroll(rememberScrollState())
            ) {
                Image(
                    painter = painterResource(id = R.drawable.fish),
                    contentDescription = "fish",
                    modifier = Modifier
                        .size(150.dp)
                        .clickable { hint = "請畫出 幸福魚 (fish)"; target = "fish" }
                )

                Image(
                    painter = painterResource(id = R.drawable.sheep),
                    contentDescription = "sheep",
                    modifier = Modifier
                        .size(150.dp)
                        .clickable { hint = "請畫出 喜樂羊 (sheep)"; target = "sheep" }
                )

                Image(
                    painter = painterResource(id = R.drawable.dove),
                    contentDescription = "dove",
                    modifier = Modifier
                        .size(150.dp)
                        .clickable { hint = "請畫出 平安鴿 (dove)"; target = "dove" }
                )
            }
        }
        Spacer(modifier = Modifier.width(10.dp))


        // 右側：按鈕、提示文字、畫布
        Column(
            modifier = Modifier
                .weight(1f)
                .padding(end = 20.dp, bottom = 20.dp)
        ) {
            Row {
                Button(onClick = { recognize() }) {
                    Text("辨識")
                }

                Spacer(modifier = Modifier.width(20.dp))

                Button(onClick = {
                    strokes.clear()
                    message = "請在畫布塗鴉，再按「辨識」"
                }) {
                    Text("清除")
                }

                Spacer(modifier = Modifier.width(20.dp))

                Text(message)
            }

            Canvas(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .border(2.dp, Color.Blue)
                    .pointerInput(Unit) {
                        awaitEachGesture {
                            // 按下：開始新的一筆，提示文字消失
                            val down = awaitFirstDown()
                            val stroke = mutableStateListOf(
                                DrawPoint(down.position, down.uptimeMillis)
                            )
                            strokes.add(stroke)
                            message = ""

                            // 移動：把點加進這一筆
                            drag(down.id) { change ->
                                stroke.add(DrawPoint(change.position, change.uptimeMillis))
                                change.consume()
                            }
                        }
                    }
            ) {
                strokes.forEach { stroke ->
                    // 只點一下：畫一個小圓點
                    if (stroke.size == 1) {
                        drawCircle(Color.Black, radius = 4f, center = stroke[0].position)
                    }
                    // 把相鄰的點連成線
                    for (i in 1 until stroke.size) {
                        drawLine(
                            color = Color.Black,
                            start = stroke[i - 1].position,
                            end = stroke[i].position,
                            strokeWidth = 8f,
                            cap = StrokeCap.Round
                        )
                    }
                }
            }
        }
    }
}