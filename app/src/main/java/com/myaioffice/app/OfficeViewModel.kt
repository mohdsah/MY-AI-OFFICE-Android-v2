package com.myaioffice.app

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel

class OfficeViewModel(app: Application) : AndroidViewModel(app) {
    var loaded by mutableStateOf(true)

    fun createConversation(dept: Department): String {
        return "conv-${dept.name.lowercase()}-${System.currentTimeMillis()}"
    }
}
