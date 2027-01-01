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

import androidx.annotation.StringRes
import com.android.launcher3.R

/** Names people know for the apps setup brings. Setup's own list uses the same words, so an app is found again by its name. */
object OtiumNames {
    private val PACKAGE_NAMES: Map<String, Int> =
        mapOf(
            "org.askanen.kromite" to R.string.otium_name_browser,
            "com.x8bit.bitwarden" to R.string.otium_name_passwords,
            "com.fsck.k9" to R.string.otium_name_mail,
            "org.fossify.phone" to R.string.otium_name_phone,
            "org.fossify.messages" to R.string.otium_name_messages,
            "org.fossify.contacts" to R.string.otium_name_contacts,
            "org.fossify.calendar" to R.string.otium_name_calendar,
            "app.alextran.immich" to R.string.otium_name_photos,
            "org.fossify.gallery" to R.string.otium_name_photos,
            "io.element.android.x" to R.string.otium_name_chat,
            "app.comaps.fdroid" to R.string.otium_name_maps,
            "de.astubenbord.paperless_mobile" to R.string.otium_name_documents,
            "de.wger.flutter" to R.string.otium_name_workouts,
            "org.schabi.newpipe" to R.string.otium_name_videos,
            "me.hackerchick.catima" to R.string.otium_name_cards,
        )

    /** Returns the name for [packageName], or 0 if the app keeps its own. */
    @StringRes fun nameFor(packageName: String?): Int = PACKAGE_NAMES[packageName] ?: 0
}
