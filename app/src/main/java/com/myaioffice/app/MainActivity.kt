package com.myaioffice.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Chat
import androidx.compose.material.icons.filled.AccountTree
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.MoreHoriz
import androidx.compose.material.icons.filled.Smartphone
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.lifecycle.ViewModelProvider

enum class OfficeTab(val label: String, val icon: ImageVector) {
    DASHBOARD("Home", Icons.Default.Home),
    CHAT("Chat", Icons.AutoMirrored.Filled.Chat),
    PROJECTS("Projects", Icons.Default.AccountTree),
    PHONE("Phone", Icons.Default.Smartphone),
    MORE("More", Icons.Default.MoreHoriz)
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(android.graphics.Color.TRANSPARENT),
            navigationBarStyle = SystemBarStyle.dark(android.graphics.Color.TRANSPARENT)
        )
        val vm = ViewModelProvider(this)[OfficeViewModel::class.java]
        setContent { OfficeTheme { OfficeApp(vm) } }
    }
}

@Composable
fun OfficeApp(vm: OfficeViewModel) {
    var tabName by rememberSaveable { mutableStateOf(OfficeTab.DASHBOARD.name) }
    var conversationId by rememberSaveable { mutableStateOf<String?>(null) }
    var projectId by rememberSaveable { mutableStateOf<String?>(null) }
    var showSettings by rememberSaveable { mutableStateOf(false) }
    var hubPage by rememberSaveable { mutableStateOf<String?>(null) }
    var quick by remember { mutableStateOf<QuickAction?>(null) }
    var showDepartments by rememberSaveable { mutableStateOf(false) }
    val tab = OfficeTab.entries.firstOrNull { it.name == tabName } ?: OfficeTab.DASHBOARD

    BackHandler(enabled = showSettings) { showSettings = false }
    BackHandler(enabled = showDepartments) { showDepartments = false }
    BackHandler(enabled = !showSettings && !showDepartments && tab == OfficeTab.CHAT && conversationId != null) { conversationId = null }
    BackHandler(enabled = !showSettings && !showDepartments && tab == OfficeTab.PROJECTS && projectId != null) { projectId = null }
    BackHandler(enabled = !showSettings && !showDepartments && tab != OfficeTab.DASHBOARD && conversationId == null && projectId == null) {
        tabName = OfficeTab.DASHBOARD.name
    }

    Scaffold(
        containerColor = Navy,
        bottomBar = {
            NavigationBar(containerColor = Panel) {
                OfficeTab.entries.forEach { t ->
                    NavigationBarItem(
                        selected = tab == t && !showSettings && !showDepartments,
                        onClick = {
                            showSettings = false
                            showDepartments = false
                            tabName = t.name
                        },
                        icon = { Icon(t.icon, contentDescription = t.label, tint = if (tab == t) Accent else TextDim) },
                        label = { Text(t.label) }
                    )
                }
            }
        }
    ) { pad ->
        val content = Modifier.padding(pad).consumeWindowInsets(pad).imePadding()
        if (!vm.loaded) {
            Box(Modifier.fillMaxSize().padding(pad), contentAlignment = Alignment.Center) {
                CircularProgressIndicator(color = Accent)
            }
        } else if (showSettings) {
            SettingsScreen(vm, content, onBack = { showSettings = false }, onOpenHub = { hubPage = it; showSettings = false })
        } else if (showDepartments) {
            DepartmentsListScreen(onBack = { showDepartments = false }, onSelect = { dept ->
                conversationId = vm.createConversation(dept)
                showDepartments = false
                tabName = OfficeTab.CHAT.name
            })
        } else if (hubPage != null) {
            BackHandler { hubPage = null }
            Box(content) {
                when (hubPage) {
                    "orch" -> OrchestratorScreen(vm)
                    "memory" -> MemoryScreen(vm)
                    "knowledge" -> KnowledgeScreen(vm)
                    "workspace" -> WorkspaceScreen(vm)
                    "auto" -> AutomationScreen(vm)
                    "security" -> SecurityScreen(vm)
                    else -> Text("Halaman tidak dijumpai")
                }
            }
        } else {
            when (tab) {
                OfficeTab.DASHBOARD -> DashboardScreen(
                    vm, content,
                    onQuick = { action ->
                        when (action) {
                            QuickAction.NEW_PROJECT -> { quick = action; tabName = OfficeTab.PROJECTS.name }
                            QuickAction.NEW_TASK -> { quick = action; tabName = OfficeTab.PROJECTS.name }
                            QuickAction.NEW_NOTE -> { quick = action; tabName = OfficeTab.MORE.name }
                            QuickAction.ASK_MANAGER -> {
                                conversationId = vm.createConversation(Department.MANAGER)
                                tabName = OfficeTab.CHAT.name
                            }
                            QuickAction.OPEN_DEPARTMENTS -> showDepartments = true
                            QuickAction.OPEN_PHONE -> tabName = OfficeTab.PHONE.name
                        }
                    },
                    onOpenSettings = { showSettings = true },
                    onOpenProject = { id -> projectId = id; tabName = OfficeTab.PROJECTS.name }
                )
                OfficeTab.CHAT -> {
                    val id = conversationId
                    if (id == null) {
                        ChatHomeScreen(vm, content, onOpen = { conversationId = it })
                    } else {
                        ChatDetailScreen(vm, id, content, onBack = { conversationId = null })
                    }
                }
                OfficeTab.PROJECTS -> ProjectsScreen(
                    vm, content,
                    autoCreate = quick == QuickAction.NEW_PROJECT,
                    onAutoCreateHandled = { quick = null },
                    selectedProjectId = projectId,
                    onSelectProject = { projectId = it }
                )
                OfficeTab.PHONE -> PhoneManagerScreen(content)
                OfficeTab.MORE -> MoreScreen(vm, content, onOpenSettings = { showSettings = true }, onOpenHub = { hubPage = it })
            }
        }
    }
}
