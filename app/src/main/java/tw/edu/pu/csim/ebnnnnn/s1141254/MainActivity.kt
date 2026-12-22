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
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.material3.Button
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

@Composable
fun ExamScreen(modifier: Modifier = Modifier) {

    var hint by remember { mutableStateOf("上下捲動，點選動物") }   // 加這行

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
                        .clickable { hint = "請畫出 幸福魚 (fish)" }
                )

                Image(
                    painter = painterResource(id = R.drawable.sheep),
                    contentDescription = "sheep",
                    modifier = Modifier
                        .size(150.dp)
                        .clickable { hint = "請畫出 喜樂羊 (sheep)" }
                )

                Image(
                    painter = painterResource(id = R.drawable.dove),
                    contentDescription = "dove",
                    modifier = Modifier
                        .size(150.dp)
                        .clickable { hint = "請畫出 平安鴿 (dove)" }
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
                Button(onClick = { }) {
                    Text("辨識")
                }
                Spacer(modifier = Modifier.width(20.dp))
                Button(onClick = { }) {
                    Text("清除")
                }
                Spacer(modifier = Modifier.width(20.dp))

                Text("請在畫布塗鴉，再按「辨識」")
            }
            Canvas(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .border(2.dp, Color.Blue)
            ) {
            }
        }
    }
}