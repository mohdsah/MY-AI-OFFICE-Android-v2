package com.myaioffice.app

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

data class PhoneTool(val title: String, val subtitle: String, val icon: ImageVector)

@Composable
fun PhoneManagerScreen(modifier: Modifier) {
    val tools = listOf(
        PhoneTool("Smart Cleaner", "Clean junk, cache & temporary files", Icons.Default.CleaningServices),
        PhoneTool("Storage Analyzer", "See what is using your storage", Icons.Default.Storage),
        PhoneTool("Duplicate Files", "Find and remove duplicate files", Icons.Default.ContentCopy),
        PhoneTool("Large Files", "Find large files and free space", Icons.Default.InsertDriveFile),
        PhoneTool("App Manager", "Manage apps, size and usage", Icons.Default.Apps),
        PhoneTool("Battery Monitor", "Battery usage and optimization", Icons.Default.BatteryChargingFull),
        PhoneTool("Device Health", "RAM, temperature and system status", Icons.Default.MonitorHeart)
    )

    Column(modifier.fillMaxSize()) {
        Row(
            Modifier.fillMaxWidth().padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Phone Manager", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 20.sp)
        }
        Text(
            "Samsung Galaxy A34 \u2022 Android 16",
            color = TextDim,
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp)
        )

        LazyColumn(
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            items(tools) { tool ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = Panel),
                    shape = MaterialTheme.shapes.medium
                ) {
                    Row(
                        Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(tool.icon, contentDescription = null, tint = Accent, modifier = Modifier.size(28.dp))
                        Spacer(Modifier.width(16.dp))
                        Column(Modifier.weight(1f)) {
                            Text(tool.title, color = Color.White, fontWeight = FontWeight.Medium)
                            Text(tool.subtitle, color = TextDim, fontSize = 12.sp)
                        }
                        Icon(Icons.Default.ChevronRight, contentDescription = null, tint = TextDim)
                    }
                }
            }
        }
    }
}

@Composable
fun DepartmentsListScreen(onBack: () -> Unit, onSelect: (Department) -> Unit) {
    val depts = listOf(
        Triple("CEO AI Office", "Strategy, planning & coordination", Icons.Default.WorkspacePremium),
        Triple("IT Department", "Coding, development & system", Icons.Default.Code),
        Triple("Research Department", "Analysis, information & study", Icons.Default.Science),
        Triple("Project Department", "Project control & progress", Icons.Default.TrackChanges),
        Triple("Creative Department", "Design, media & content", Icons.Default.Palette),
        Triple("Finance Department", "Budget, cost & report", Icons.Default.BarChart),
        Triple("Phone Support", "Device, cleaning & optimization", Icons.Default.Smartphone)
    )

    val mapping = mapOf(
        "CEO AI Office" to Department.MANAGER,
        "IT Department" to Department.PROGRAMMER,
        "Research Department" to Department.RESEARCHER,
        "Project Department" to Department.PROJECT_MANAGER,
        "Creative Department" to Department.DESIGNER,
        "Finance Department" to Department.AUDITOR,
        "Phone Support" to Department.SECRETARY
    )

    Column(Modifier.fillMaxSize()) {
        Row(Modifier.fillMaxWidth().padding(8.dp), verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = onBack) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = Accent)
            }
            Text("Departments", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 20.sp)
        }
        LazyColumn(
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            items(depts) { (title, subtitle, icon) ->
                Card(
                    onClick = { mapping[title]?.let(onSelect) },
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = Panel)
                ) {
                    Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                        Icon(icon, contentDescription = null, tint = Accent, modifier = Modifier.size(28.dp))
                        Spacer(Modifier.width(16.dp))
                        Column(Modifier.weight(1f)) {
                            Text(title, color = Color.White, fontWeight = FontWeight.Medium)
                            Text(subtitle, color = TextDim, fontSize = 12.sp)
                        }
                        Icon(Icons.Default.ChevronRight, contentDescription = null, tint = TextDim)
                    }
                }
            }
        }
    }
}

@Composable
fun MoreScreen(vm: OfficeViewModel, modifier: Modifier, onOpenSettings: () -> Unit, onOpenHub: (String) -> Unit) {
    Column(modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("More", color = Accent, fontWeight = FontWeight.Bold, fontSize = 22.sp)
        OfficeCard(onClick = onOpenSettings) {
            Text("Settings", color = Color.White, fontWeight = FontWeight.Medium)
            Text("App preferences & account", color = TextDim, fontSize = 12.sp)
        }
        OfficeCard(onClick = { onOpenHub("knowledge") }) {
            Text("Knowledge Base", color = Color.White, fontWeight = FontWeight.Medium)
            Text("Docs & Reference", color = TextDim, fontSize = 12.sp)
        }
        OfficeCard(onClick = { onOpenHub("workspace") }) {
            Text("File Workspace", color = Color.White, fontWeight = FontWeight.Medium)
            Text("Files & Documents", color = TextDim, fontSize = 12.sp)
        }
        OfficeCard(onClick = { onOpenHub("auto") }) {
            Text("Automation", color = Color.White, fontWeight = FontWeight.Medium)
            Text("Tasks & Schedule", color = TextDim, fontSize = 12.sp)
        }
        OfficeCard(onClick = { onOpenHub("security") }) {
            Text("Security Center", color = Color.White, fontWeight = FontWeight.Medium)
            Text("Privacy & Scan", color = TextDim, fontSize = 12.sp)
        }
        OfficeCard(onClick = { onOpenHub("orch") }) {
            Text("AI Orchestrator", color = Color.White, fontWeight = FontWeight.Medium)
            Text("Advanced workflows", color = TextDim, fontSize = 12.sp)
        }
    }
}
