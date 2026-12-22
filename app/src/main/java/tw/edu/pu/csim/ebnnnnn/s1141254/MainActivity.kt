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
    Row(modifier = modifier.fillMaxSize()) {
        // 左側：你原本的 Column
        Column(modifier = Modifier.width(150.dp)) {
            Text("動物塗鴉 (林淙瑨)")
            Spacer(modifier = Modifier.height(20.dp))

            Text("上下捲動，點選動物")
            Spacer(modifier = Modifier.height(20.dp))

            Image(
                painter = painterResource(id = R.drawable.fish),
                contentDescription = "fish",
                modifier = Modifier.size(150.dp)
            )

            Image(
                painter = painterResource(id = R.drawable.sheep),
                contentDescription = "sheep",
                modifier = Modifier
                    // 空間不夠時，讓羊超出畫面，而不是被縮小
                    .wrapContentHeight(Alignment.Top, unbounded = true)
                    .size(150.dp)
            )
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