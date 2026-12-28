@file:OptIn(ExperimentalMaterial3Api::class)

package com.myaioffice.app

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

enum class QuickAction { NEW_PROJECT, NEW_TASK, NEW_NOTE, ASK_MANAGER, OPEN_DEPARTMENTS, OPEN_PHONE }

data class FeatureCard(val title: String, val subtitle: String, val icon: ImageVector, val action: QuickAction)

@Composable
fun DashboardScreen(
    vm: OfficeViewModel,
    modifier: Modifier,
    onQuick: (QuickAction) -> Unit,
    onOpenSettings: () -> Unit,
    onOpenProject: (String) -> Unit
) {
    val features = listOf(
        FeatureCard("AI Assistant", "Chat & Command", Icons.Default.ChatBubble, QuickAction.ASK_MANAGER),
        FeatureCard("Departments", "AI Teams", Icons.Default.Groups, QuickAction.OPEN_DEPARTMENTS),
        FeatureCard("Projects", "Manage Projects", Icons.Default.AccountTree, QuickAction.NEW_PROJECT),
        FeatureCard("Phone Manager", "Clean & Optimize", Icons.Default.Smartphone, QuickAction.OPEN_PHONE),
        FeatureCard("File Workspace", "Files & Documents", Icons.Default.Folder, QuickAction.NEW_NOTE),
        FeatureCard("Automation", "Tasks & Schedule", Icons.Default.Settings, QuickAction.NEW_TASK),
        FeatureCard("Knowledge Base", "Docs & Reference", Icons.Default.MenuBook, QuickAction.NEW_NOTE),
        FeatureCard("Security Center", "Privacy & Scan", Icons.Default.Shield, QuickAction.NEW_NOTE),
        FeatureCard("Quality Control", "Test & Report", Icons.Default.CheckCircle, QuickAction.NEW_TASK)
    )

    LazyColumn(
        modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Row(
                Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        Modifier.size(40.dp).clip(CircleShape).background(Accent),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("M", color = Color.Black, fontWeight = FontWeight.Bold, fontSize = 20.sp)
                    }
                    Spacer(Modifier.width(12.dp))
                    Column {
                        Text("MY AI OFFICE v2.0", color = Accent, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                        Text("AI Central Control Hub", color = TextDim, fontSize = 12.sp)
                    }
                }
                IconButton(onClick = onOpenSettings) {
                    Icon(Icons.Default.Notifications, contentDescription = null, tint = Accent)
                }
            }
        }

        item {
            Box(
                Modifier
                    .fillMaxWidth()
                    .height(140.dp)
                    .clip(RoundedCornerShape(20.dp))
                    .background(Panel)
            ) {
                Column(Modifier.padding(20.dp)) {
                    Text("AI Command Center", color = Accent, fontWeight = FontWeight.Bold, fontSize = 20.sp)
                    Text("Your Personal AI Office", color = Color.White, fontSize = 14.sp)
                }
                Icon(
                    Icons.Default.SmartToy,
                    contentDescription = null,
                    tint = Accent,
                    modifier = Modifier
                        .align(Alignment.CenterEnd)
                        .padding(end = 20.dp)
                        .size(80.dp)
                )
            }
        }

        item {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                features.chunked(3).forEach { rowItems ->
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        rowItems.forEach { card ->
                            FeatureCardItem(card, Modifier.weight(1f)) { onQuick(card.action) }
                        }
                        repeat(3 - rowItems.size) {
                            Spacer(Modifier.weight(1f))
                        }
                    }
                }
            }
        }

        item {
            OfficeCard {
                Text("System Overview", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                Spacer(Modifier.height(16.dp))
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
                    CircularStat("Storage", 0.64f, "82.4 GB / 128 GB", Accent)
                    CircularStat("RAM", 0.58f, "4.7 GB / 8 GB", Success)
                    CircularStat("Battery", 0.86f, "Good", Success)
                }
            }
        }
    }
}

@Composable
fun FeatureCardItem(card: FeatureCard, modifier: Modifier, onClick: () -> Unit) {
    Card(
        onClick = onClick,
        modifier = modifier.height(100.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Panel)
    ) {
        Column(
            Modifier.fillMaxSize().padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Icon(card.icon, contentDescription = null, tint = Accent, modifier = Modifier.size(28.dp))
            Spacer(Modifier.height(6.dp))
            Text(card.title, color = Color.White, fontSize = 12.sp, fontWeight = FontWeight.Medium, textAlign = TextAlign.Center)
            Text(card.subtitle, color = TextDim, fontSize = 10.sp, textAlign = TextAlign.Center)
        }
    }
}

@Composable
fun CircularStat(label: String, progress: Float, detail: String, color: Color) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Box(contentAlignment = Alignment.Center) {
            CircularProgressIndicator(
                progress = { progress },
                modifier = Modifier.size(72.dp),
                color = color,
                trackColor = PanelHigh,
                strokeWidth = 6.dp
            )
            Text("${(progress * 100).toInt()}%", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 14.sp)
        }
        Spacer(Modifier.height(6.dp))
        Text(label, color = Color.White, fontSize = 12.sp, fontWeight = FontWeight.Medium)
        Text(detail, color = TextDim, fontSize = 10.sp)
    }
}
