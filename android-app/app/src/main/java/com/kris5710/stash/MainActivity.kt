package com.kris5710.stash

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid
import androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridCells
import androidx.compose.foundation.lazy.staggeredgrid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.Folder
import androidx.compose.material.icons.filled.GridView
import androidx.compose.material.icons.filled.Image
import androidx.compose.material.icons.filled.Link
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material.icons.filled.VideoLibrary
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.AssistChip
import androidx.compose.material3.AssistChipDefaults
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Ink = Color(0xFF17191F)
private val Panel = Color(0xFF22252D)
private val Muted = Color(0xFF9DA3B1)
private val Accent = Color(0xFFE8A16A)

data class SavedPreview(
    val title: String,
    val source: String,
    val kind: String,
    val height: Int,
    val colors: List<Color>
)

private val sampleItems = listOf(
    SavedPreview("Quiet places to travel", "Pinterest", "Image", 210, listOf(Color(0xFF597C79), Color(0xFFB7A58A))),
    SavedPreview("A little creative inspiration", "Instagram", "Social", 155, listOf(Color(0xFF754F62), Color(0xFFC18D78))),
    SavedPreview("Workspace ideas", "Website", "Link", 190, listOf(Color(0xFF46566C), Color(0xFF9AA6A7))),
    SavedPreview("Design systems explained", "YouTube", "Video", 230, listOf(Color(0xFF8C624C), Color(0xFFD6AE82))),
    SavedPreview("Notes for later", "Local file", "File", 145, listOf(Color(0xFF62617D), Color(0xFFAAA4C5))),
    SavedPreview("Weekend moodboard", "X", "Social", 185, listOf(Color(0xFF56715C), Color(0xFFB0B58A)))
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            StashTheme {
                StashHome()
            }
        }
    }
}

@Composable
private fun StashTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = Accent,
            background = Ink,
            surface = Panel,
            onPrimary = Ink,
            onBackground = Color(0xFFF4F1EC),
            onSurface = Color(0xFFF4F1EC)
        ),
        content = content
    )
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
private fun StashHome() {
    var query by remember { mutableStateOf("") }
    var selectedFilter by remember { mutableStateOf("All") }
    var showAddDialog by remember { mutableStateOf(false) }
    val filters = listOf("All", "Images", "Videos", "Social", "Links", "Files")
    val visibleItems = sampleItems.filter {
        (selectedFilter == "All" ||
            (selectedFilter == "Images" && it.kind == "Image") ||
            (selectedFilter == "Videos" && it.kind == "Video") ||
            (selectedFilter == "Social" && it.kind == "Social") ||
            (selectedFilter == "Links" && it.kind == "Link") ||
            (selectedFilter == "Files" && it.kind == "File")) &&
            (query.isBlank() || it.title.contains(query, ignoreCase = true) ||
                it.source.contains(query, ignoreCase = true))
    }

    Scaffold(
        containerColor = Ink,
        contentWindowInsets = WindowInsets.navigationBars,
        floatingActionButton = {
            FloatingActionButton(
                onClick = { showAddDialog = true },
                containerColor = Accent,
                contentColor = Ink,
                shape = CircleShape
            ) {
                Icon(Icons.Default.Add, contentDescription = "Add content")
            }
        },
        bottomBar = {
            BottomAppBar(containerColor = Ink, contentColor = Muted) {
                Spacer(Modifier.weight(1f))
                Icon(Icons.Default.GridView, contentDescription = "Home", tint = Accent)
                Spacer(Modifier.weight(1f))
                Icon(Icons.Default.Folder, contentDescription = "Collections")
                Spacer(Modifier.weight(1f))
                Icon(Icons.Default.Bookmark, contentDescription = "Saved")
                Spacer(Modifier.weight(1f))
                Icon(Icons.Default.Settings, contentDescription = "Settings")
                Spacer(Modifier.weight(1f))
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 18.dp)
        ) {
            Spacer(Modifier.height(18.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Column(modifier = Modifier.weight(1f)) {
                    Text("stash", fontSize = 31.sp, fontWeight = FontWeight.Bold, color = Color.White)
                    Text("YOUR PERSONAL CONTENT LIBRARY", fontSize = 9.sp, letterSpacing = 2.sp, color = Muted)
                }
                Surface(shape = CircleShape, color = Panel, modifier = Modifier.size(42.dp)) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(Icons.Default.Tune, contentDescription = "Filters", tint = Accent)
                    }
                }
            }
            Spacer(Modifier.height(22.dp))
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(16.dp))
                    .background(Panel)
                    .padding(horizontal = 14.dp, vertical = 14.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(Icons.Default.Search, contentDescription = null, tint = Muted)
                Spacer(Modifier.width(10.dp))
                BasicTextField(
                    value = query,
                    onValueChange = { query = it },
                    singleLine = true,
                    textStyle = MaterialTheme.typography.bodyMedium.copy(color = Color.White),
                    decorationBox = { inner ->
                        Box {
                            if (query.isEmpty()) Text("Search your saves...", color = Muted)
                            inner()
                        }
                    },
                    modifier = Modifier.fillMaxWidth()
                )
            }
            Spacer(Modifier.height(14.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(7.dp)) {
                filters.forEach { filter ->
                    AssistChip(
                        onClick = { selectedFilter = filter },
                        label = { Text(filter, fontSize = 12.sp) },
                        colors = AssistChipDefaults.assistChipColors(
                            containerColor = if (selectedFilter == filter) Accent else Panel,
                            labelColor = if (selectedFilter == filter) Ink else Muted
                        ),
                        border = null
                    )
                }
            }
            Spacer(Modifier.height(12.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("Recently saved", fontSize = 17.sp, fontWeight = FontWeight.SemiBold, color = Color.White)
                Spacer(Modifier.weight(1f))
                Text("${visibleItems.size} items", color = Muted, fontSize = 12.sp)
            }
            Spacer(Modifier.height(12.dp))
            LazyVerticalStaggeredGrid(
                columns = StaggeredGridCells.Fixed(2),
                verticalItemSpacing = 12.dp,
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                items(visibleItems) { item ->
                    PreviewCard(item)
                }
            }
        }
    }

    if (showAddDialog) {
        AlertDialog(
            onDismissRequest = { showAddDialog = false },
            containerColor = Panel,
            title = { Text("Add to Stash", color = Color.White) },
            text = {
                Text(
                    "Your quick-save options will appear here. Android sharing and file picking are added in the next implementation phase.",
                    color = Muted
                )
            },
            confirmButton = {
                TextButton(onClick = { showAddDialog = false }) {
                    Text("Got it", color = Accent)
                }
            }
        )
    }
}

@Composable
private fun PreviewCard(item: SavedPreview) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(18.dp))
            .background(Panel)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(item.height.dp)
                .background(Brush.linearGradient(item.colors)),
            contentAlignment = Alignment.Center
        ) {
            val icon = when (item.kind) {
                "Video" -> Icons.Default.VideoLibrary
                "File" -> Icons.Default.Description
                "Link" -> Icons.Default.Link
                "Image" -> Icons.Default.Image
                else -> Icons.Default.Bookmark
            }
            Icon(icon, contentDescription = null, tint = Color.White.copy(alpha = 0.8f), modifier = Modifier.size(34.dp))
            Surface(
                color = Color.Black.copy(alpha = 0.38f),
                shape = RoundedCornerShape(30.dp),
                modifier = Modifier.align(Alignment.TopStart).padding(9.dp)
            ) {
                Text(item.source, color = Color.White, fontSize = 10.sp, modifier = Modifier.padding(horizontal = 9.dp, vertical = 5.dp))
            }
        }
        Column(Modifier.padding(11.dp)) {
            Text(item.title, color = Color.White, fontWeight = FontWeight.Medium, fontSize = 13.sp)
            Spacer(Modifier.height(4.dp))
            Text(item.kind, color = Muted, fontSize = 11.sp)
        }
    }
}
