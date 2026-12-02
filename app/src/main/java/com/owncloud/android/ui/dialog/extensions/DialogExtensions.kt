/*
 * Nextcloud - Android Client
 *
 * SPDX-FileCopyrightText: 2026 Alper Ozturk <alper.ozturk@nextcloud.com>
 * SPDX-License-Identifier: AGPL-3.0-or-later
 */

package com.owncloud.android.ui.dialog.extensions

import android.app.Dialog
import android.content.DialogInterface
import android.widget.Button
import androidx.appcompat.app.AlertDialog
import com.google.android.material.button.MaterialButton
import com.owncloud.android.utils.theme.ViewThemeUtils

fun Dialog?.themeButtons(util: ViewThemeUtils?) {
    val material = util?.material ?: return
    val getButton: (Int) -> Button? = when (this) {
        is AlertDialog -> this::getButton
        is android.app.AlertDialog -> this::getButton
        else -> return
    }

    (getButton(DialogInterface.BUTTON_POSITIVE) as? MaterialButton)?.let {
        material.colorMaterialButtonPrimaryTonal(it)
    }
    (getButton(DialogInterface.BUTTON_NEGATIVE) as? MaterialButton)?.let {
        material.colorMaterialButtonPrimaryBorderless(it)
    }
    (getButton(DialogInterface.BUTTON_NEUTRAL) as? MaterialButton)?.let {
        material.colorMaterialButtonPrimaryBorderless(it)
    }
}
