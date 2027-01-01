package com.example.shenrenaudio

import android.media.MediaPlayer
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                SoundBoardScreen()
            }
        }
    }
}

data class SoundItem(val label: String, val resId: Int)

@Composable
fun SoundBoardScreen() {
    val context = LocalContext.current

    val sounds = listOf(
        SoundItem("冰冰冰", R.raw.sound1),
        SoundItem("法！！！", R.raw.sound2),
        SoundItem("咯咯咯咯", R.raw.sound3),
        SoundItem("啊哈哈哈哈哈", R.raw.sound4),
        SoundItem("MJ", R.raw.sound5),
        SoundItem("奶娃笑", R.raw.sound6),
        SoundItem("小猫嘲笑", R.raw.sound7),
        SoundItem("防空警报", R.raw.sound8),
        SoundItem("gat out", R.raw.sound9),
        SoundItem("钢管", R.raw.sound10),
        SoundItem("你已经很好", R.raw.sound11),
        SoundItem("67676767", R.raw.sound12)
    )

    var player by remember { mutableStateOf<MediaPlayer?>(null) }
    var playingIndex by remember { mutableStateOf<Int?>(null) }

    fun stopCurrent() {
        player?.let {
            try { it.stop() } catch (_: Exception) {}
            it.release()
        }
        player = null
        playingIndex = null
    }

    fun playAt(index: Int) {
        if (playingIndex == index) {
            stopCurrent()
            return
        }
        stopCurrent()
        val mp = MediaPlayer.create(context, sounds[index].resId)
        mp.setOnCompletionListener {
            stopCurrent()
        }
        mp.start()
        player = mp
        playingIndex = index
    }

    Box(modifier = Modifier.fillMaxSize()) {
        Image(
            painter = painterResource(id = R.drawable.cover),
            contentDescription = "背景",
            contentScale = ContentScale.FillBounds,
            modifier = Modifier.fillMaxSize()
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Button(
                onClick = { stopCurrent() },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(72.dp)
            ) {
                Text("停止播放", fontSize = 22.sp, fontWeight = FontWeight.Bold)
            }

            Spacer(modifier = Modifier.height(16.dp))

            Column(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                for (row in 0 until 4) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(1f),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        for (col in 0 until 3) {
                            val index = row * 3 + col
                            Button(
                                onClick = { playAt(index) },
                                modifier = Modifier
                                    .weight(1f)
                                    .fillMaxHeight()
                            ) {
                                Text(
                                    text = sounds[index].label,
                                    fontSize = 16.sp
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
