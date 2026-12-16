/*
 * Copyright (C) 2025 The Android Open Source Project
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

package com.android.launcher3.qsb

import android.content.ActivityNotFoundException
import android.content.Intent
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.android.launcher3.R
import javax.inject.Inject

/** Wrapper class for qsb widget inflation to allow easier override */
open class QsbWidgetFactory @Inject constructor() {

    open fun createView(container: ViewGroup): View {
        val view =
            LayoutInflater.from(container.context).inflate(R.layout.otium_askbar, container, false)
        val context = container.context
        view.findViewById<View>(R.id.otium_askbar).setOnClickListener {
            val intent =
                context.packageManager.getLaunchIntentForPackage(AGENT_PACKAGE)?.apply {
                    addFlags(
                        Intent.FLAG_ACTIVITY_NEW_TASK or
                            Intent.FLAG_ACTIVITY_RESET_TASK_IF_NEEDED
                    )
                } ?: Intent(Intent.ACTION_ASSIST).apply {
                    addCategory(Intent.CATEGORY_DEFAULT)
                    addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                }
            try {
                context.startActivity(intent)
            } catch (e: ActivityNotFoundException) {
                Log.w(TAG, "No activity to handle ask bar tap", e)
            }
        }
        return view
    }

    private companion object {
        const val TAG = "OtiumAskBar"
        const val AGENT_PACKAGE = "ai.openclaw.app"
    }
}
