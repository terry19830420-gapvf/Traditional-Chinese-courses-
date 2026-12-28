package com.example.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Slider
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.data.UserPreferences
import com.example.model.PracticeGridStyle
import com.example.model.UiLanguageMode
import kotlin.math.roundToInt

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsBottomSheet(
    preferences: UserPreferences,
    onLanguageChange: (UiLanguageMode) -> Unit,
    onSpeechRateChange: (Float) -> Unit,
    onAudioVolumeChange: (Float) -> Unit,
    onShowZhuyinChange: (Boolean) -> Unit,
    onShowHanVietChange: (Boolean) -> Unit,
    onGridStyleChange: (PracticeGridStyle) -> Unit,
    onDismiss: () -> Unit
) {
    ModalBottomSheet(
        onDismissRequest = onDismiss,
        shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .navigationBarsPadding()
                .padding(horizontal = 20.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Text(
                text = "Cài đặt học tập · 學習設定",
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onSurface
            )

            HorizontalDivider()

            // Language Mode
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    text = "Ngôn ngữ hiển thị · 介面語言",
                    style = MaterialTheme.typography.titleMedium
                )
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    FilterChip(
                        selected = preferences.languageMode == UiLanguageMode.BILINGUAL,
                        onClick = { onLanguageChange(UiLanguageMode.BILINGUAL) },
                        label = { Text("Song ngữ") },
                        modifier = Modifier.testTag("pref_lang_bilingual")
                    )
                    FilterChip(
                        selected = preferences.languageMode == UiLanguageMode.VIETNAMESE,
                        onClick = { onLanguageChange(UiLanguageMode.VIETNAMESE) },
                        label = { Text("Tiếng Việt") },
                        modifier = Modifier.testTag("pref_lang_vi")
                    )
                    FilterChip(
                        selected = preferences.languageMode == UiLanguageMode.CHINESE,
                        onClick = { onLanguageChange(UiLanguageMode.CHINESE) },
                        label = { Text("正體中文") },
                        modifier = Modifier.testTag("pref_lang_zh")
                    )
                }
            }

            // TTS Speed Slider
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                val pct = (preferences.speechRate * 100).roundToInt()
                Text(
                    text = "Tốc độ phát âm Đài Loan · 語速 ($pct%)",
                    style = MaterialTheme.typography.titleMedium
                )
                Slider(
                    value = preferences.speechRate,
                    onValueChange = onSpeechRateChange,
                    valueRange = 0.55f..1.15f,
                    modifier = Modifier.testTag("pref_speech_rate_slider")
                )
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    FilterChip(
                        selected = preferences.speechRate < 0.7f,
                        onClick = { onSpeechRateChange(0.6f) },
                        label = { Text("0.6x Chậm") }
                    )
                    FilterChip(
                        selected = preferences.speechRate in 0.7f..0.95f,
                        onClick = { onSpeechRateChange(0.85f) },
                        label = { Text("0.85x Vừa") }
                    )
                    FilterChip(
                        selected = preferences.speechRate > 0.95f,
                        onClick = { onSpeechRateChange(1.0f) },
                        label = { Text("1.0x Chuẩn") }
                    )
                }
            }

            // Playback Volume Slider (default 80%)
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                val volPct = (preferences.audioVolume * 100).roundToInt()
                Text(
                    text = "Âm lượng phát âm · 播放音量 ($volPct%)",
                    style = MaterialTheme.typography.titleMedium
                )
                Slider(
                    value = preferences.audioVolume,
                    onValueChange = onAudioVolumeChange,
                    valueRange = 0.0f..1.0f,
                    modifier = Modifier.testTag("pref_audio_volume_slider")
                )
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    FilterChip(
                        selected = volPct in 45..55,
                        onClick = { onAudioVolumeChange(0.5f) },
                        label = { Text("50%") },
                        modifier = Modifier.testTag("pref_volume_50")
                    )
                    FilterChip(
                        selected = volPct in 75..85,
                        onClick = { onAudioVolumeChange(0.8f) },
                        label = { Text("80% Mặc định") },
                        modifier = Modifier.testTag("pref_volume_80")
                    )
                    FilterChip(
                        selected = volPct >= 95,
                        onClick = { onAudioVolumeChange(1.0f) },
                        label = { Text("100%") },
                        modifier = Modifier.testTag("pref_volume_100")
                    )
                }
            }

            // Toggles
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text("Hiện chú thích Chú Âm (注音標註)", style = MaterialTheme.typography.titleMedium)
                    Text("Hiển thị ㄅㄆㄇㄈ cạnh chữ Hán", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
                Switch(
                    checked = preferences.showZhuyinRuby,
                    onCheckedChange = onShowZhuyinChange,
                    modifier = Modifier.testTag("pref_toggle_zhuyin")
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text("Hiện từ liên tưởng (漢越聯想詞)", style = MaterialTheme.typography.titleMedium)
                    Text("Gợi ý từ Việt cùng gốc để nhớ nghĩa (không phải cách đọc tiếng Trung)", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
                Switch(
                    checked = preferences.showHanViet,
                    onCheckedChange = onShowHanVietChange,
                    modifier = Modifier.testTag("pref_toggle_hanviet")
                )
            }

            // Grid style
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("Khung ô luyện viết · 練字格線", style = MaterialTheme.typography.titleMedium)
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    FilterChip(
                        selected = preferences.gridStyle == PracticeGridStyle.MI_ZI_GE,
                        onClick = { onGridStyleChange(PracticeGridStyle.MI_ZI_GE) },
                        label = { Text("米字格 · Ô chữ Mễ") }
                    )
                    FilterChip(
                        selected = preferences.gridStyle == PracticeGridStyle.TIAN_ZI_GE,
                        onClick = { onGridStyleChange(PracticeGridStyle.TIAN_ZI_GE) },
                        label = { Text("田字格 · Ô chữ Điền") }
                    )
                }
            }

            HorizontalDivider()

            Text(
                text = "Âm thanh Chú Âm: Bộ Giáo Dục Đài Loan (CC BY 4.0) · Dữ liệu nét viết 214 bộ thủ: MakeMeAHanzi (Arphic Public License).",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            androidx.compose.material3.Surface(
                shape = RoundedCornerShape(14.dp),
                color = MaterialTheme.colorScheme.surfaceContainerLow,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("card_developer_credits")
            ) {
                Column(
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                    verticalArrangement = Arrangement.spacedBy(2.dp)
                ) {
                    Text(
                        text = "開發團隊 · Nhà phát triển",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = "Terry Tai & Denise Do",
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = androidx.compose.ui.text.font.FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))
        }
    }
}
