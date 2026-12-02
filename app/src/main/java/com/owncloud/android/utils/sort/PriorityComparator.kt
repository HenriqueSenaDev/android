/*
 * Nextcloud - Android Client
 *
 * SPDX-FileCopyrightText: 2026 Nextcloud GmbH and Nextcloud contributors
 * SPDX-License-Identifier: AGPL-3.0-or-later
 */
package com.owncloud.android.utils.sort

internal fun <T> priorityComparator(
    isPrioritized: (T) -> Boolean,
    compareWithinGroup: (T, T) -> Int = { _, _ -> 0 }
): Comparator<T> = Comparator { first, second ->
    val firstHasPriority = isPrioritized(first)
    val secondHasPriority = isPrioritized(second)
    when {
        firstHasPriority && !secondHasPriority -> -1
        !firstHasPriority && secondHasPriority -> 1
        else -> compareWithinGroup(first, second)
    }
}
