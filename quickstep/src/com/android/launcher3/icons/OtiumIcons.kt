/*
 * Copyright (C) 2026 The OTIUM Authors
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.android.launcher3.icons

import androidx.annotation.DrawableRes
import com.android.launcher3.R

/** OTIUM icon overrides: apps that ship the OTIUM art get it instead of their own launcher icon. */
object OtiumIcons {
    private val PACKAGE_ICONS: Map<String, Int> =
        mapOf(
            "com.x8bit.bitwarden" to R.mipmap.ic_otium_bitwarden,
            "org.fossify.calendar" to R.mipmap.ic_otium_calendar,
            "me.hackerchick.catima" to R.mipmap.ic_otium_catima,
            "app.comaps.fdroid" to R.mipmap.ic_otium_comaps,
            "org.fossify.contacts" to R.mipmap.ic_otium_contacts,
            "io.element.android.x" to R.mipmap.ic_otium_element,
            "app.alextran.immich" to R.mipmap.ic_otium_gallery,
            "org.fossify.gallery" to R.mipmap.ic_otium_gallery,
            "io.homeassistant.companion.android.minimal" to R.mipmap.ic_otium_home_assistant,
            "org.jellyfin.mobile" to R.mipmap.ic_otium_jellyfin,
            "com.fsck.k9" to R.mipmap.ic_otium_k9_mail,
            "org.grakovne.lissen" to R.mipmap.ic_otium_lissen,
            "org.fossify.messages" to R.mipmap.ic_otium_messages,
            "org.schabi.newpipe" to R.mipmap.ic_otium_newpipe,
            "de.astubenbord.paperless_mobile" to R.mipmap.ic_otium_paperless,
            "org.askanen.kromite" to R.mipmap.ic_otium_kromite,
            "org.fossify.phone" to R.mipmap.ic_otium_phone,
            "com.eddyizm.degoogled.tempus" to R.mipmap.ic_otium_tempus,
            "de.wger.flutter" to R.mipmap.ic_otium_wger,
        )

    /** Returns the OTIUM icon resource for [packageName], or 0 if the app has no override. */
    @DrawableRes fun iconFor(packageName: String): Int = PACKAGE_ICONS[packageName] ?: 0
}
