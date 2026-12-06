package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.dataset.ElementDatabase
import com.example.data.local.ElementProgressEntity
import com.example.data.model.*
import com.example.domain.QuizConfig
import com.example.ui.components.BohrAtomVisualizer
import com.example.ui.components.TagPill
import com.example.ui.components.blockAccentColor
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.theme.LocalPeriodicColors

@Composable
fun PeriodicTableScreen(
    currentLevel: LearningLevel,
    progressMap: Map<Int, ElementProgressEntity>,
    compareElementZs: List<Int>,
    onSelectElement: (Int) -> Unit,
    onToggleCompareElement: (Int) -> Unit,
    onOpenCompareSheet: () -> Unit,
    modifier: Modifier = Modifier
) {
    var searchQuery by remember { mutableStateOf("") }
    var selectedBlock by remember { mutableStateOf<ElementBlock?>(null) }
    var selectedPeriod by remember { mutableStateOf<Int?>(null) }
    var selectedGroup by remember { mutableStateOf<Int?>(null) }
    var selectedCategory by remember { mutableStateOf<ElementCategory?>(null) }
    var compareMode by remember { mutableStateOf(false) }
    var listViewMode by remember { mutableStateOf(false) }

    val matchingZs = remember(searchQuery, selectedBlock, selectedPeriod, selectedGroup, selectedCategory) {
        val q = searchQuery.trim().lowercase()
        ElementDatabase.allElements.filter { el ->
            val qOk = q.isEmpty() ||
                el.name.lowercase().contains(q) ||
                el.symbol.lowercase().contains(q) ||
                el.atomicNumber.toString() == q
            val bOk = selectedBlock == null || el.block == selectedBlock
            val pOk = selectedPeriod == null || el.period == selectedPeriod
            val gOk = selectedGroup == null || el.group == selectedGroup
            val cOk = selectedCategory == null || el.category == selectedCategory
            qOk && bOk && pOk && gOk && cOk
        }.map { it.atomicNumber }.toSet()
    }

    val byPosition = remember {
        ElementDatabase.allElements.associateBy { it.tableRow to it.tableColumn }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        // Header + Mode toggles
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "Interactive Periodic Table",
                    style = MaterialTheme.typography.headlineSmall
                )
                Text(
                    text = "All 118 IUPAC elements • ${matchingZs.size} shown",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                FilledTonalIconButton(
                    onClick = { listViewMode = !listViewMode },
                    modifier = Modifier.testTag("toggle_table_view_btn")
                ) {
                    Icon(
                        imageVector = if (listViewMode) Icons.Filled.GridView else Icons.Filled.ViewList,
                        contentDescription = "Switch Grid or List View"
                    )
                }
                FilledTonalButton(
                    onClick = {
                        if (compareMode && compareElementZs.size >= 2) {
                            onOpenCompareSheet()
                        } else {
                            compareMode = !compareMode
                        }
                    },
                    modifier = Modifier.testTag("compare_mode_btn")
                ) {
                    Icon(Icons.Filled.CompareArrows, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(Modifier.width(4.dp))
                    Text(
                        if (compareMode) "Compare (${compareElementZs.size})" else "Compare",
                        style = MaterialTheme.typography.labelLarge
                    )
                }
            }
        }

        // Search bar
        OutlinedTextField(
            value = searchQuery,
            onValueChange = { searchQuery = it },
            placeholder = { Text("Search name, symbol, or atomic number (1–118)...") },
            leadingIcon = { Icon(Icons.Filled.Search, contentDescription = "Search elements") },
            trailingIcon = {
                if (searchQuery.isNotEmpty()) {
                    IconButton(onClick = { searchQuery = "" }) {
                        Icon(Icons.Filled.Close, contentDescription = "Clear search")
                    }
                }
            },
            singleLine = true,
            shape = MaterialTheme.shapes.medium,
            modifier = Modifier
                .fillMaxWidth()
                .testTag("periodic_search_input")
        )

        // Block & Quick Filters Row
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            FilterChip(
                selected = selectedBlock == null && selectedPeriod == null && selectedGroup == null && selectedCategory == null,
                onClick = {
                    selectedBlock = null; selectedPeriod = null; selectedGroup = null; selectedCategory = null
                },
                label = { Text("All 118") }
            )
            ElementBlock.entries.forEach { block ->
                FilterChip(
                    selected = selectedBlock == block,
                    onClick = { selectedBlock = if (selectedBlock == block) null else block },
                    label = { Text(block.title) },
                    modifier = Modifier.testTag("filter_block_${block.code}")
                )
            }
            // Period quick chips
            (1..7).forEach { p ->
                FilterChip(
                    selected = selectedPeriod == p,
                    onClick = { selectedPeriod = if (selectedPeriod == p) null else p },
                    label = { Text("P$p") }
                )
            }
            // Key Groups
            listOf(1, 2, 13, 14, 15, 16, 17, 18).forEach { g ->
                FilterChip(
                    selected = selectedGroup == g,
                    onClick = { selectedGroup = if (selectedGroup == g) null else g },
                    label = { Text("Grp $g") }
                )
            }
            ElementCategory.entries.forEach { cat ->
                FilterChip(
                    selected = selectedCategory == cat,
                    onClick = { selectedCategory = if (selectedCategory == cat) null else cat },
                    label = { Text(cat.displayName) }
                )
            }
        }

        if (compareMode) {
            Surface(
                shape = MaterialTheme.shapes.small,
                color = MaterialTheme.colorScheme.secondaryContainer,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "Tap elements to select (${compareElementZs.mapNotNull { ElementDatabase.getByZ(it)?.symbol }.joinToString(" vs ")})",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSecondaryContainer,
                        modifier = Modifier.weight(1f)
                    )
                    TextButton(onClick = { compareMode = false }) {
                        Text("Done")
                    }
                }
            }
        }

        if (listViewMode) {
            val filteredList = remember(matchingZs) {
                ElementDatabase.allElements.filter { it.atomicNumber in matchingZs }
            }
            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(8.dp),
                contentPadding = PaddingValues(bottom = 16.dp)
            ) {
                items(filteredList, key = { it.atomicNumber }) { el ->
                    val prog = progressMap[el.atomicNumber]
                    val inCompare = el.atomicNumber in compareElementZs
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {
                                if (compareMode) onToggleCompareElement(el.atomicNumber)
                                else onSelectElement(el.atomicNumber)
                            },
                        shape = MaterialTheme.shapes.medium,
                        color = MaterialTheme.colorScheme.surface,
                        border = BorderStroke(
                            width = if (inCompare && compareMode) 2.dp else 1.dp,
                            color = if (inCompare && compareMode) MaterialTheme.colorScheme.primary else el.category.color.copy(alpha = 0.4f)
                        )
                    ) {
                        Row(
                            modifier = Modifier.padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(48.dp)
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(el.category.color.copy(alpha = 0.18f)),
                                contentAlignment = Alignment.Center
                            ) {
                                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                    Text(
                                        "${el.atomicNumber}",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = el.category.color
                                    )
                                    Text(
                                        el.symbol,
                                        style = MaterialTheme.typography.titleMedium,
                                        fontWeight = FontWeight.Bold,
                                        color = el.category.color
                                    )
                                }
                            }
                            Column(modifier = Modifier.weight(1f)) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    Text(el.name, style = MaterialTheme.typography.titleMedium)
                                    if (el.isConfigException) {
                                        TagPill("Exception", LocalPeriodicColors.current.xpGold)
                                    }
                                    if (prog?.mastered == true) {
                                        Icon(
                                            Icons.Filled.CheckCircle,
                                            contentDescription = "Mastered",
                                            tint = LocalPeriodicColors.current.success,
                                            modifier = Modifier.size(16.dp)
                                        )
                                    }
                                }
                                Text(
                                    "${el.electronicConfiguration} • ${el.massWithUnit}",
                                    style = MaterialTheme.typography.bodySmall,
                                    fontFamily = JetBrainsMonoFontFamily,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                }
            }
        } else {
            // Complete 18-column x 7-period + 2-row Lanthanoids/Actinoids Grid
            val hScroll = rememberScrollState()
            val vScroll = rememberScrollState()
            Column(
                modifier = Modifier
                    .weight(1f)
                    .verticalScroll(vScroll)
            ) {
                Column(
                    modifier = Modifier
                        .horizontalScroll(hScroll)
                        .padding(bottom = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    // Group Header Numbers 1..18
                    Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                        Box(modifier = Modifier.width(26.dp))
                        for (col in 1..18) {
                            Box(
                                modifier = Modifier.width(58.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = "$col",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }

                    // Main Periods 1..7
                    for (row in 1..7) {
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(4.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "$row",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.width(26.dp),
                                textAlign = TextAlign.Center
                            )
                            for (col in 1..18) {
                                val el = byPosition[row to col]
                                if (el != null) {
                                    PeriodicTile(
                                        element = el,
                                        highlighted = el.atomicNumber in matchingZs,
                                        mastered = progressMap[el.atomicNumber]?.mastered == true,
                                        selectedForCompare = compareMode && el.atomicNumber in compareElementZs,
                                        onClick = {
                                            if (compareMode) onToggleCompareElement(el.atomicNumber)
                                            else onSelectElement(el.atomicNumber)
                                        }
                                    )
                                } else if (row == 6 && col == 3) {
                                    FBlockMarkerTile("57–71", "La–Lu", LocalPeriodicColors.current.fBlock)
                                } else if (row == 7 && col == 3) {
                                    FBlockMarkerTile("89–103", "Ac–Lr", LocalPeriodicColors.current.fBlock)
                                } else {
                                    Spacer(modifier = Modifier.size(58.dp, 64.dp))
                                }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    // Lanthanoids (Row 9) & Actinoids (Row 10)
                    listOf(9 to "4f", 10 to "5f").forEach { (row, seriesLabel) ->
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(4.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = seriesLabel,
                                style = MaterialTheme.typography.labelSmall,
                                color = LocalPeriodicColors.current.fBlock,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.width(26.dp),
                                textAlign = TextAlign.Center
                            )
                            for (col in 1..18) {
                                val el = byPosition[row to col]
                                if (el != null) {
                                    PeriodicTile(
                                        element = el,
                                        highlighted = el.atomicNumber in matchingZs,
                                        mastered = progressMap[el.atomicNumber]?.mastered == true,
                                        selectedForCompare = compareMode && el.atomicNumber in compareElementZs,
                                        onClick = {
                                            if (compareMode) onToggleCompareElement(el.atomicNumber)
                                            else onSelectElement(el.atomicNumber)
                                        }
                                    )
                                } else {
                                    Spacer(modifier = Modifier.size(58.dp, 64.dp))
                                }
                            }
                        }
                    }
                }

                // Category Color Legend
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = "Color Legend • Scroll horizontally to explore all 18 groups",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(modifier = Modifier.height(6.dp))
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    ElementCategory.entries.forEach { cat ->
                        TagPill(cat.displayName, cat.color)
                    }
                }
            }
        }
    }
}

@Composable
private fun PeriodicTile(
    element: ChemicalElement,
    highlighted: Boolean,
    mastered: Boolean,
    selectedForCompare: Boolean,
    onClick: () -> Unit
) {
    val tileColor = element.category.color
    val borderColor = when {
        selectedForCompare -> MaterialTheme.colorScheme.primary
        mastered -> LocalPeriodicColors.current.success
        else -> tileColor.copy(alpha = 0.55f)
    }

    Surface(
        modifier = Modifier
            .size(width = 58.dp, height = 64.dp)
            .alpha(if (highlighted) 1f else 0.22f)
            .clickable(onClick = onClick)
            .testTag("element_tile_${element.atomicNumber}"),
        shape = RoundedCornerShape(10.dp),
        color = tileColor.copy(alpha = if (selectedForCompare) 0.30f else 0.14f),
        border = BorderStroke(if (selectedForCompare || mastered) 1.8.dp else 1.dp, borderColor)
    ) {
        Box(modifier = Modifier.fillMaxSize().padding(4.dp)) {
            Text(
                text = "${element.atomicNumber}",
                style = MaterialTheme.typography.labelSmall,
                fontSize = 9.sp,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.85f),
                modifier = Modifier.align(Alignment.TopStart)
            )
            if (element.isConfigException) {
                Box(
                    modifier = Modifier
                        .size(6.dp)
                        .clip(CircleShape)
                        .background(LocalPeriodicColors.current.xpGold)
                        .align(Alignment.TopEnd)
                )
            }
            Column(
                modifier = Modifier.align(Alignment.Center),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Spacer(Modifier.height(4.dp))
                Text(
                    text = element.symbol,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = tileColor
                )
                Text(
                    text = element.name,
                    style = MaterialTheme.typography.labelSmall,
                    fontSize = 8.sp,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.8f)
                )
            }
        }
    }
}

@Composable
private fun FBlockMarkerTile(range: String, label: String, accent: Color) {
    Surface(
        modifier = Modifier.size(width = 58.dp, height = 64.dp),
        shape = RoundedCornerShape(10.dp),
        color = accent.copy(alpha = 0.08f),
        border = BorderStroke(1.dp, accent.copy(alpha = 0.35f))
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(range, style = MaterialTheme.typography.labelSmall, fontSize = 9.sp, color = accent)
            Text(label, style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold, color = accent)
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ElementDetailScreen(
    atomicNumber: Int,
    currentLevel: LearningLevel,
    progress: ElementProgressEntity?,
    onBack: () -> Unit,
    onToggleMastered: () -> Unit,
    onCompareWithElement: (Int) -> Unit,
    onStartElementQuiz: (QuizConfig) -> Unit
) {
    BackHandler(onBack = onBack)
    val element = ElementDatabase.getByZ(atomicNumber) ?: return
    val accent = element.category.color
    val blockAccent = blockAccentColor(element.block)
    var selectedExplanationLevel by remember(currentLevel) { mutableStateOf(currentLevel) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("${element.name} (${element.symbol})") },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("element_detail_back")) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    IconButton(onClick = { onCompareWithElement(element.atomicNumber) }) {
                        Icon(Icons.Filled.CompareArrows, contentDescription = "Compare element")
                    }
                    IconButton(onClick = onToggleMastered, modifier = Modifier.testTag("toggle_mastered_btn")) {
                        Icon(
                            imageVector = if (progress?.mastered == true) Icons.Filled.Verified else Icons.Filled.CheckCircleOutline,
                            contentDescription = "Mark mastered",
                            tint = if (progress?.mastered == true) LocalPeriodicColors.current.success else MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Hero Card with Bohr Visualizer + Key Identity
            Surface(
                shape = MaterialTheme.shapes.large,
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.5.dp, accent.copy(alpha = 0.5f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    BohrAtomVisualizer(
                        atomicNumber = element.atomicNumber,
                        symbol = element.symbol,
                        accentColor = accent,
                        size = 132.dp
                    )
                    Column(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Text(
                            text = "Z = ${element.atomicNumber}",
                            style = MaterialTheme.typography.labelLarge,
                            fontFamily = JetBrainsMonoFontFamily,
                            color = accent
                        )
                        Text(
                            text = element.name,
                            style = MaterialTheme.typography.headlineMedium
                        )
                        Text(
                            text = element.massWithUnit,
                            style = MaterialTheme.typography.titleMedium,
                            fontFamily = JetBrainsMonoFontFamily
                        )
                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            TagPill(element.block.title, blockAccent)
                            TagPill("P${element.period} • ${element.group?.let { "G$it" } ?: "f-series"}", accent)
                        }
                        Text(
                            text = element.category.displayName,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            // Electronic Configuration & Exception Highlight
            Surface(
                shape = MaterialTheme.shapes.medium,
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.4f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("Electronic Configuration", style = MaterialTheme.typography.titleMedium)
                        if (element.isConfigException) {
                            TagPill("Aufbau Exception", LocalPeriodicColors.current.xpGold)
                        }
                    }
                    Text(
                        text = element.electronicConfiguration,
                        style = MaterialTheme.typography.headlineSmall,
                        fontFamily = JetBrainsMonoFontFamily,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = "Shells (K, L, M...): ${ElementDatabase.getShellDistribution(element.atomicNumber).joinToString(" • ")}",
                        style = MaterialTheme.typography.bodySmall,
                        fontFamily = JetBrainsMonoFontFamily,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    if (element.exceptionNote.isNotBlank()) {
                        Surface(
                            shape = MaterialTheme.shapes.small,
                            color = LocalPeriodicColors.current.xpGoldContainer
                        ) {
                            Text(
                                text = "Exam Exception Note: ${element.exceptionNote}",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onTertiaryContainer,
                                modifier = Modifier.padding(10.dp)
                            )
                        }
                    }
                }
            }

            // Quantitative Properties Grid
            Surface(
                shape = MaterialTheme.shapes.medium,
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.4f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Verified Scientific Data", style = MaterialTheme.typography.titleMedium)
                    PropertyRow("Oxidation States", element.oxidationStates)
                    PropertyRow("Standard State (298 K)", element.standardState)
                    PropertyRow("Atomic Radius", element.atomicRadiusPm?.let { "$it pm" } ?: "Not empirically established")
                    PropertyRow("1st Ionisation Enthalpy", element.firstIonizationKjMol?.let { "$it kJ/mol" } ?: "N/A")
                    PropertyRow("Electronegativity (Pauling)", element.electronegativityPauling?.toString() ?: "Not assigned")
                    PropertyRow("Melting / Boiling Point", "${element.meltingPointK?.let { "$it K" } ?: "—"} / ${element.boilingPointK?.let { "$it K" } ?: "—"}")
                    PropertyRow("Weight Classification", if (element.isStandardAtomicWeight) "IUPAC Standard Atomic Weight" else "Mass number of longest-lived isotope")
                    PropertyRow("Source Provenance", element.provenance)
                }
            }

            // Level-Specific Explanation Switcher
            Surface(
                shape = MaterialTheme.shapes.medium,
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.4f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text("Level-Adapted Explanation", style = MaterialTheme.typography.titleMedium)
                    Row(
                        modifier = Modifier.horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        LearningLevel.entries.forEach { lvl ->
                            FilterChip(
                                selected = selectedExplanationLevel == lvl,
                                onClick = { selectedExplanationLevel = lvl },
                                label = { Text(lvl.shortTitle) }
                            )
                        }
                    }
                    Text(
                        text = ElementDatabase.getLevelSpecificExplanation(element, selectedExplanationLevel),
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }

            // Properties, Reactions & JEE/NEET Facts
            InfoDetailCard("Physical Properties", element.physicalProperties)
            InfoDetailCard("Chemical Properties", element.chemicalProperties)
            InfoDetailCard("High-Yield JEE / NEET Facts", element.jeeRelevantFacts)
            if (element.keyReactions.isNotBlank()) {
                InfoDetailCard("Important Reactions", element.keyReactions)
            }

            // Actions
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Button(
                    onClick = {
                        onStartElementQuiz(
                            QuizConfig(
                                title = "${element.name} Focus Quiz",
                                level = currentLevel,
                                selectedElementZs = setOf(element.atomicNumber),
                                questionCount = 6,
                                comboType = QuizComboType.MIXED_ALL
                            )
                        )
                    },
                    modifier = Modifier.weight(1f).testTag("element_mini_quiz_btn")
                ) {
                    Icon(Icons.Filled.Quiz, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(6.dp))
                    Text("Quiz on ${element.symbol}")
                }
                OutlinedButton(
                    onClick = onToggleMastered,
                    modifier = Modifier.weight(1f)
                ) {
                    Text(if (progress?.mastered == true) "Mastered ✓" else "Mark Mastered")
                }
            }
            Spacer(Modifier.height(16.dp))
        }
    }
}

@Composable
private fun PropertyRow(label: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.weight(1f)
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodySmall,
            fontWeight = FontWeight.SemiBold,
            fontFamily = JetBrainsMonoFontFamily,
            textAlign = TextAlign.End,
            modifier = Modifier.weight(1.1f)
        )
    }
}

@Composable
private fun InfoDetailCard(title: String, body: String) {
    Surface(
        shape = MaterialTheme.shapes.medium,
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.4f)),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Text(title, style = MaterialTheme.typography.titleMedium)
            Text(body, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ElementComparisonSheet(
    selectedZs: List<Int>,
    onToggleElement: (Int) -> Unit,
    onDismiss: () -> Unit
) {
    BackHandler(onBack = onDismiss)
    val elements = selectedZs.mapNotNull { ElementDatabase.getByZ(it) }
    var quickPickQuery by remember { mutableStateOf("") }
    val suggestions = remember(quickPickQuery) {
        val q = quickPickQuery.trim().lowercase()
        if (q.isEmpty()) ElementDatabase.allElements.take(12)
        else ElementDatabase.allElements.filter {
            it.name.lowercase().contains(q) || it.symbol.lowercase().contains(q) || it.atomicNumber.toString() == q
        }.take(8)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Compare Elements (${elements.size}/4)") },
                navigationIcon = {
                    IconButton(onClick = onDismiss) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Close comparison")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            OutlinedTextField(
                value = quickPickQuery,
                onValueChange = { quickPickQuery = it },
                placeholder = { Text("Add or remove element (e.g., Ga, Al, F, Cl, Zr, Hf)...") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )
            Row(
                modifier = Modifier.horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                suggestions.forEach { el ->
                    val chosen = el.atomicNumber in selectedZs
                    FilterChip(
                        selected = chosen,
                        onClick = { onToggleElement(el.atomicNumber) },
                        label = { Text("${el.atomicNumber} ${el.symbol}") }
                    )
                }
            }

            if (elements.size < 2) {
                Text(
                    "Select at least 2 elements above to compare properties side-by-side.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            } else {
                val rows = listOf(
                    "Atomic Number" to elements.map { "${it.atomicNumber}" },
                    "Atomic Mass" to elements.map { it.massWithUnit },
                    "Block / Group" to elements.map { "${it.block.code} / ${it.group?.toString() ?: "f"}" },
                    "Period" to elements.map { "P${it.period}" },
                    "Electronic Config" to elements.map { it.electronicConfiguration },
                    "Oxidation States" to elements.map { it.oxidationStates },
                    "Atomic Radius" to elements.map { it.atomicRadiusPm?.let { r -> "$r pm" } ?: "—" },
                    "1st IE (kJ/mol)" to elements.map { it.firstIonizationKjMol?.toString() ?: "—" },
                    "Electronegativity" to elements.map { it.electronegativityPauling?.toString() ?: "—" },
                    "Standard State" to elements.map { it.standardState }
                )

                Surface(
                    shape = MaterialTheme.shapes.medium,
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.45f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Row(modifier = Modifier.fillMaxWidth()) {
                            Text("Property", style = MaterialTheme.typography.labelLarge, modifier = Modifier.weight(1.1f))
                            elements.forEach { el ->
                                Text(
                                    text = "${el.symbol}\n${el.name}",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = el.category.color,
                                    textAlign = TextAlign.Center,
                                    modifier = Modifier.weight(1f)
                                )
                            }
                        }
                        HorizontalDivider()
                        rows.forEach { (label, values) ->
                            Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                                Text(
                                    label,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.weight(1.1f)
                                )
                                values.forEach { v ->
                                    Text(
                                        text = v,
                                        style = MaterialTheme.typography.bodySmall,
                                        fontFamily = JetBrainsMonoFontFamily,
                                        textAlign = TextAlign.Center,
                                        modifier = Modifier.weight(1f)
                                    )
                                }
                            }
                            HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.2f))
                        }
                    }
                }
            }
        }
    }
}
