package com.hashsoft.audiotape.ui.list

import androidx.collection.IntSet
import androidx.collection.intSetOf
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.hashsoft.audiotape.R
import com.hashsoft.audiotape.ui.AudioCallbackArgument
import com.hashsoft.audiotape.ui.DisplayTapeItem
import com.hashsoft.audiotape.ui.bar.DeleteTapeSelectionBar
import com.hashsoft.audiotape.ui.bar.TapeBar
import com.hashsoft.audiotape.ui.item.TapeCheckItem
import com.hashsoft.audiotape.ui.item.TapeItem
import com.hashsoft.audiotape.ui.resource.treeListToAnnotatedString

@Composable
fun TapeList(
    modifier: Modifier = Modifier,
    displayTapeList: List<DisplayTapeItem>,
    sortOrder: Int,
    deleteMode: Boolean = false,
    deleteIdsSet: IntSet = intSetOf(),
    onSortChange: (sortOrder: Int) -> Unit = {},
    onDeleteClick: () -> Unit = {},
    onCloseSelected: () -> Unit = {},
    onCheckedChange: (checked: Boolean, index: Int) -> Unit,
    onSelectedAllCheck: () -> Unit,
    onTapeDelete: () -> Unit,
    audioCallback: (AudioCallbackArgument) -> Unit,
) {
    LazyColumn(
        modifier = modifier
    ) {
        if (deleteMode) {
            stickyHeader {
                DeleteTapeSelectionBar(
                    deleteIdsSet.size,
                    displayTapeList.size,
                    onClose = onCloseSelected,
                    onSelectAll = onSelectedAllCheck,
                    onDelete = onTapeDelete
                )
            }
        } else {
            if (displayTapeList.isNotEmpty()) {
                item { TapeBar(sortOrder, onSortChange, onDeleteClick) }
            }
        }
        items(displayTapeList.size) {
            val item = displayTapeList[it]
            val tape = item.audioTape
            val title = treeListToAnnotatedString(
                item.treeList,
                stringResource(R.string.path_separator),
                default = item.audioTape.folderPath
            )
            if (deleteMode) {
                TapeCheckItem(
                    index = it,
                    title = title,
                    tape.folderPath,
                    currentNo = item.currentAudioNo,
                    item.audioList.size,
                    tape.currentName,
                    tape.position,
                    tape.sortOrder,
                    repeat = tape.repeat,
                    speed = tape.speed,
                    volume = tape.volume,
                    pitch = tape.pitch,
                    tape.createTime,
                    tape.lastPlayedAt,
                    item.isCurrent,
                    item.isPlaying,
                    item.status,
                    isChecked = deleteIdsSet.contains(it),
                    onCheckedChange = onCheckedChange
                )
            } else {
                TapeItem(
                    index = it,
                    title = title,
                    tape.folderPath,
                    currentNo = item.currentAudioNo,
                    item.audioList.size,
                    tape.currentName,
                    tape.position,
                    tape.sortOrder,
                    repeat = tape.repeat,
                    speed = tape.speed,
                    volume = tape.volume,
                    pitch = tape.pitch,
                    tape.createTime,
                    tape.lastPlayedAt,
                    item.isCurrent,
                    item.isPlaying,
                    item.status,
                    audioCallback = audioCallback
                )
            }
        }
    }
}
