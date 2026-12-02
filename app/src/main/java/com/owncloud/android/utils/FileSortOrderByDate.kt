/*
 * Nextcloud - Android Client
 *
 * SPDX-FileCopyrightText: 2022 Álvaro Brey <alvaro@alvarobrey.com>
 * SPDX-FileCopyrightText: 2017 Sven R. Kunze <srkunze@mail.de>
 * SPDX-License-Identifier: AGPL-3.0-or-later OR GPL-2.0-only
 */
package com.owncloud.android.utils

import com.owncloud.android.datamodel.OCFile
import com.owncloud.android.lib.resources.trashbin.model.TrashbinFile
import java.io.File

/**
 * Sorts list by Date.
 */
class FileSortOrderByDate(name: String, ascending: Boolean) : FileSortOrder(name, ascending) {
    /**
     * Sorts list by Date.
     *
     * @param files list of files to sort
     */
    override fun sortCloudFiles(
        files: MutableList<OCFile>,
        foldersBeforeFiles: Boolean,
        favoritesFirst: Boolean
    ): MutableList<OCFile> {
        val sortedByDate = sortByTimestamp(files) { it.modificationTimestamp }
        return super.sortCloudFiles(sortedByDate, foldersBeforeFiles, favoritesFirst)
    }

    /**
     * Sorts list by Date.
     *
     * @param files list of files to sort
     */
    override fun sortTrashbinFiles(files: MutableList<TrashbinFile>): List<TrashbinFile> {
        val sortedByDate = sortByTimestamp(files) { it.deletionTimestamp }
        return super.sortTrashbinFiles(sortedByDate)
    }

    /**
     * Sorts list by Date.
     *
     * @param files list of files to sort
     */
    override fun sortLocalFiles(files: MutableList<File>): List<File> = sortByTimestamp(files) { it.lastModified() }

    private fun <T> sortByTimestamp(files: MutableList<T>, timestamp: (T) -> Long): MutableList<T> {
        val multiplier = sortMultiplier
        files.sortWith { first, second -> multiplier * timestamp(first).compareTo(timestamp(second)) }
        return files
    }
}
