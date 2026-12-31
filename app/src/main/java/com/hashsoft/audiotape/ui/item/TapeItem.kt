package com.hashsoft.audiotape.ui.item

import androidx.compose.foundation.background
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FolderOpen
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import com.hashsoft.audiotape.R
import com.hashsoft.audiotape.data.AudioTapeSortOrder
import com.hashsoft.audiotape.data.ItemStatus
import com.hashsoft.audiotape.ui.AudioCallbackArgument
import com.hashsoft.audiotape.ui.resource.treeListToAnnotatedString
import com.hashsoft.audiotape.ui.theme.AudioTapeTheme
import com.hashsoft.audiotape.ui.theme.TapeListItemHorizonalPadding
import com.hashsoft.audiotape.ui.theme.TapeListItemVerticalPadding
import com.hashsoft.audiotape.ui.theme.currentItemBackgroundColor
import com.hashsoft.audiotape.ui.theme.currentItemContentColor
import com.hashsoft.audiotape.ui.theme.defaultSurfaceContentColor
import com.hashsoft.audiotape.ui.theme.libraryAlpha
import com.hashsoft.audiotape.ui.theme.libraryColor
import com.hashsoft.audiotape.ui.theme.smallFontSize


/**
 * テープリストのアイテムを表示するComposable関数
 *
 * @param index リスト内でのインデックス
 * @param title タイトル
 * @param folderPath フォルダパス
 * @param currentName 現在再生中のファイル名
 * @param position 再生位置
 * @param sortOrder ソート順
 * @param repeat リピート設定
 * @param speed 再生速度
 * @param volume 音量
 * @param pitch ピッチ
 * @param createTime 作成日時
 * @param lastPlayedAt 最終再生日時
 * @param isCurrent 現在再生中かどうか
 * @param status 状態
 * @param audioCallback オーディオ関連のコールバック
 */
@Composable
fun TapeItem(
    index: Int,
    title: AnnotatedString,
    folderPath: String,
    currentNo: Int,
    count: Int,
    currentName: String,
    position: Long,
    sortOrder: AudioTapeSortOrder,
    repeat: Boolean,
    speed: Float,
    volume: Float,
    pitch: Float,
    createTime: Long,
    lastPlayedAt: Long,
    isCurrent: Boolean,
    isPlaying: Boolean,
    status: ItemStatus,
    audioCallback: (AudioCallbackArgument) -> Unit = {}
) {
    Surface(
        contentColor = if (isCurrent) libraryColor(
            status,
            currentItemContentColor
        ) else libraryColor(status, defaultSurfaceContentColor)
    ) {
        Row(
            modifier = Modifier
                .combinedClickable(onClick = {
                    audioCallback(AudioCallbackArgument.TapeSelected(index))
                }, onLongClick = {
                    audioCallback(AudioCallbackArgument.TapeSelected(index, true))
                })
                .background(color = if (isCurrent) currentItemBackgroundColor else MaterialTheme.colorScheme.background)
                .padding(vertical = TapeListItemVerticalPadding)
                .alpha(libraryAlpha(status))
        ) {
            Column(
                modifier = Modifier
                    .weight(1.0f)
                    .padding(start = TapeListItemHorizonalPadding)
            ) {
                Text(
                    text = title,
                    overflow = TextOverflow.StartEllipsis,
                    maxLines = 1
                )
                CurrentAudioNameItem(
                    currentNo,
                    count,
                    position,
                    currentName,
                    isPlaying,
                    LocalTextStyle.current.copy(fontSize = smallFontSize)
                )
                PlaybackValueItem(
                    volume,
                    speed,
                    pitch,
                    isRepeat = repeat,
                    sortOrder,
                    LocalTextStyle.current.copy(fontSize = smallFontSize)
                )
                AdaptiveTapeTimeItem(
                    lastPlayedAt,
                    createTime,
                    LocalTextStyle.current.copy(fontSize = smallFontSize)
                )
            }
            IconButton(
                onClick = { audioCallback(AudioCallbackArgument.TapeFolderOpen(folderPath)) },
                modifier = Modifier
                    .align(Alignment.CenterVertically)
            ) {
                Icon(
                    Icons.Default.FolderOpen,
                    null
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun TapeItemPreview() {
    AudioTapeTheme {
        TapeItem(
            1,
            treeListToAnnotatedString(
                listOf("sdcard", "directory"),
                stringResource(R.string.path_separator)
            ),
            "path",
            3,
            10,
            "01 みえないつばさ",
            100,
            AudioTapeSortOrder.ARTIST_ASC,
            false,
            1.0f,
            1.0f,
            1.0f,
            1000,
            500,
            isCurrent = true,
            isPlaying = true,
            status = ItemStatus.Missing,
        )
    }
}
