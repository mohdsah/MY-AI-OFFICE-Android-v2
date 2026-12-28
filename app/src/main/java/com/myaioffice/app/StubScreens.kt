package com.myaioffice.app

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun SettingsScreen(vm: OfficeViewModel, modifier: Modifier, onBack: () -> Unit, onOpenHub: (String) -> Unit) {
    Column(modifier.padding(16.dp)) {
        Text("Settings", color = Accent)
        Text("Placeholder", color = TextDim)
    }
}

@Composable
fun ChatHomeScreen(vm: OfficeViewModel, modifier: Modifier, onOpen: (String) -> Unit) {
    Column(modifier.padding(16.dp)) {
        Text("Chat", color = Accent)
        Text("Placeholder - pilih jabatan dari Dashboard", color = TextDim)
    }
}

@Composable
fun ChatDetailScreen(vm: OfficeViewModel, id: String, modifier: Modifier, onBack: () -> Unit) {
    Column(modifier.padding(16.dp)) {
        Text("Chat Detail: $id", color = Accent)
    }
}

@Composable
fun ProjectsScreen(
    vm: OfficeViewModel,
    modifier: Modifier,
    autoCreate: Boolean,
    onAutoCreateHandled: () -> Unit,
    selectedProjectId: String?,
    onSelectProject: (String?) -> Unit
) {
    Column(modifier.padding(16.dp)) {
        Text("Projects", color = Accent)
        Text("Placeholder", color = TextDim)
    }
}

@Composable
fun OrchestratorScreen(vm: OfficeViewModel) {
    Text("Orchestrator Placeholder", color = Color.White, modifier = Modifier.padding(16.dp))
}

@Composable
fun MemoryScreen(vm: OfficeViewModel) {
    Text("Memory Placeholder", color = Color.White, modifier = Modifier.padding(16.dp))
}

@Composable
fun KnowledgeScreen(vm: OfficeViewModel) {
    Text("Knowledge Placeholder", color = Color.White, modifier = Modifier.padding(16.dp))
}

@Composable
fun WorkspaceScreen(vm: OfficeViewModel) {
    Text("Workspace Placeholder", color = Color.White, modifier = Modifier.padding(16.dp))
}

@Composable
fun AutomationScreen(vm: OfficeViewModel) {
    Text("Automation Placeholder", color = Color.White, modifier = Modifier.padding(16.dp))
}

@Composable
fun SecurityScreen(vm: OfficeViewModel) {
    Text("Security Placeholder", color = Color.White, modifier = Modifier.padding(16.dp))
}
