package com.example.ui.screens

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Shuffle
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.data.dataset.BlockCurriculumData
import com.example.data.dataset.ElementDatabase
import com.example.data.local.ElementProgressEntity
import com.example.data.model.ElementBlock
import com.example.data.model.FlashcardStatus
import com.example.ui.components.SectionHeader
import com.example.ui.components.TagPill
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.theme.LocalPeriodicColors

private enum class FlashcardDeckMode(val label: String) {
    NAME("Element Names"),
    SYMBOL("Symbols"),
    ATOMIC_NUMBER("Atomic Numbers"),
    ATOMIC_MASS("Atomic Masses"),
    CONFIG("Electronic Configs"),
    BLOCK_WISE("Block-Wise"),
    GROUP_WISE("Group-Wise"),
    PERIOD_WISE("Period-Wise"),
    MNEMONICS("Mnemonics"),
    QUICK_REVISION("Quick Revision"),
    RANDOM("Random Challenge")
}

private data class StudyCardItem(
    val elementZ: Int?,
    val categoryTag: String,
    val frontTitle: String,
    val frontPrompt: String,
    val backTitle: String,
    val backDetail: String
)

@Composable
fun FlashcardsScreen(
    elementProgress: Map<Int, ElementProgressEntity>,
    onMarkStatus: (Int, FlashcardStatus) -> Unit,
    modifier: Modifier = Modifier
) {
    var selectedMode by remember { mutableStateOf(FlashcardDeckMode.SYMBOL) }
    var filterBlock by remember { mutableStateOf<ElementBlock?>(null) }
    var shuffleSeed by remember { mutableIntStateOf(0) }
    var currentIndex by remember { mutableIntStateOf(0) }
    var isFlipped by remember { mutableStateOf(false) }

    val deck = remember(selectedMode, filterBlock, shuffleSeed) {
        val baseElements = (filterBlock?.let { ElementDatabase.getByBlock(it) } ?: ElementDatabase.allElements)
            .let { list -> if (selectedMode == FlashcardDeckMode.RANDOM || shuffleSeed > 0) list.shuffled() else list }

        when (selectedMode) {
            FlashcardDeckMode.MNEMONICS -> BlockCurriculumData.allModules.flatMap { m ->
                m.mnemonics.map { (title, phrase) ->
                    StudyCardItem(null, m.title, "Mnemonic", title, phrase, "Memory trick for rapid recall")
                }
            }
            FlashcardDeckMode.QUICK_REVISION -> BlockCurriculumData.allModules.flatMap { m ->
                m.revisionCards.map { rc ->
                    StudyCardItem(null, m.title, rc.title, rc.front, rc.back, rc.examTip)
                }
            }
            else -> baseElements.map { el ->
                when (selectedMode) {
                    FlashcardDeckMode.NAME -> StudyCardItem(
                        el.atomicNumber, el.category.displayName, "Identify Element Name",
                        "Symbol: ${el.symbol}  •  Z = ${el.atomicNumber}",
                        el.name, "${el.electronicConfiguration} | ${el.massWithUnit}"
                    )
                    FlashcardDeckMode.SYMBOL -> StudyCardItem(
                        el.atomicNumber, el.category.displayName, "Recall Chemical Symbol",
                        "${el.name} (Z = ${el.atomicNumber})",
                        el.symbol, "Period ${el.period} • ${el.block.title} • ${el.massWithUnit}"
                    )
                    FlashcardDeckMode.ATOMIC_NUMBER -> StudyCardItem(
                        el.atomicNumber, el.category.displayName, "Recall Atomic Number (Z)",
                        "${el.name} (${el.symbol})",
                        "Z = ${el.atomicNumber}", "${el.electronicConfiguration}"
                    )
                    FlashcardDeckMode.ATOMIC_MASS -> StudyCardItem(
                        el.atomicNumber, el.category.displayName, "Recall IUPAC Atomic Mass",
                        "${el.name} (${el.symbol}, Z = ${el.atomicNumber})",
                        el.massWithUnit, if (el.isStandardAtomicWeight) "Standard Atomic Weight" else "Longest-lived isotope mass number"
                    )
                    FlashcardDeckMode.CONFIG -> StudyCardItem(
                        el.atomicNumber, if (el.isConfigException) "Aufbau Exception!" else el.block.title,
                        "Recall Ground-State Configuration",
                        "${el.name} (${el.symbol}, Z = ${el.atomicNumber})",
                        el.electronicConfiguration, el.exceptionNote.ifBlank { "Oxidation states: ${el.oxidationStates}" }
                    )
                    FlashcardDeckMode.BLOCK_WISE -> StudyCardItem(
                        el.atomicNumber, "Block Classification", "Identify Block",
                        "${el.name} (${el.symbol}, Z = ${el.atomicNumber})",
                        el.block.title, el.electronicConfiguration
                    )
                    FlashcardDeckMode.GROUP_WISE -> StudyCardItem(
                        el.atomicNumber, "Group Placement", "Identify Group & Category",
                        "${el.name} (${el.symbol}, Z = ${el.atomicNumber})",
                        el.group?.let { "Group $it" } ?: "f-Block Series", el.category.displayName
                    )
                    FlashcardDeckMode.PERIOD_WISE -> StudyCardItem(
                        el.atomicNumber, "Period Placement", "Identify Period",
                        "${el.name} (${el.symbol}, Z = ${el.atomicNumber})",
                        "Period ${el.period}", "Highest shell n = ${el.period} • ${el.electronicConfiguration}"
                    )
                    else -> StudyCardItem(
                        el.atomicNumber, el.category.displayName, "Random Recall",
                        "${el.symbol} (Z = ${el.atomicNumber})",
                        "${el.name} • ${el.massWithUnit}", "${el.electronicConfiguration}\n${el.jeeRelevantFacts}"
                    )
                }
            }
        }
    }

    LaunchedEffect(deck) {
        currentIndex = 0
        isFlipped = false
    }

    val card = deck.getOrNull(currentIndex)
    val rotation by animateFloatAsState(
        targetValue = if (isFlipped) 180f else 0f,
        animationSpec = tween(durationMillis = 360),
        label = "flashcard_flip"
    )
    val sem = LocalPeriodicColors.current

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        SectionHeader(
            title = "Flashcards & Memory Tools",
            subtitle = "11 study decks with persistent mastery tagging"
        )

        // Deck Mode Chips
        Row(
            modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            FlashcardDeckMode.entries.forEach { mode ->
                FilterChip(
                    selected = selectedMode == mode,
                    onClick = { selectedMode = mode },
                    label = { Text(mode.label) }
                )
            }
        }

        // Optional Block Scope for Element Decks
        if (selectedMode != FlashcardDeckMode.MNEMONICS && selectedMode != FlashcardDeckMode.QUICK_REVISION) {
            Row(
                modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                FilterChip(selected = filterBlock == null, onClick = { filterBlock = null }, label = { Text("All 118") })
                ElementBlock.entries.forEach { b ->
                    FilterChip(selected = filterBlock == b, onClick = { filterBlock = b }, label = { Text(b.title) })
                }
                AssistChip(
                    onClick = { shuffleSeed++ },
                    label = { Text("Shuffle") },
                    leadingIcon = { Icon(Icons.Filled.Shuffle, contentDescription = null, modifier = Modifier.size(16.dp)) }
                )
            }
        }

        // Known / Needs Revision / Difficult counters
        val knownCount = elementProgress.values.count { it.flashcardStatus == FlashcardStatus.KNOWN.name }
        val reviseCount = elementProgress.values.count { it.flashcardStatus == FlashcardStatus.NEEDS_REVISION.name }
        val hardCount = elementProgress.values.count { it.flashcardStatus == FlashcardStatus.DIFFICULT.name }
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            TagPill("Known: $knownCount", sem.success)
            TagPill("Revise: $reviseCount", sem.xpGold)
            TagPill("Difficult: $hardCount", MaterialTheme.colorScheme.error)
        }

        if (card != null) {
            Text(
                "Card ${currentIndex + 1} of ${deck.size} • Tap card to flip",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            // 3D Flipping Flashcard
            Surface(
                shape = MaterialTheme.shapes.extraLarge,
                color = if (rotation <= 90f) MaterialTheme.colorScheme.surface else MaterialTheme.colorScheme.primaryContainer,
                border = BorderStroke(1.8.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.6f)),
                tonalElevation = 4.dp,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(250.dp)
                    .graphicsLayer {
                        rotationY = rotation
                        cameraDistance = 12f * density
                    }
                    .clickable { isFlipped = !isFlipped }
                    .testTag("flashcard_surface")
            ) {
                if (rotation <= 90f) {
                    Column(
                        modifier = Modifier.fillMaxSize().padding(24.dp),
                        verticalArrangement = Arrangement.Center,
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        TagPill(card.categoryTag, MaterialTheme.colorScheme.primary)
                        Spacer(Modifier.height(14.dp))
                        Text(card.frontTitle, style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        Spacer(Modifier.height(8.dp))
                        Text(
                            card.frontPrompt,
                            style = MaterialTheme.typography.headlineMedium,
                            textAlign = TextAlign.Center
                        )
                        Spacer(Modifier.height(16.dp))
                        Text("Tap anywhere to reveal answer", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                } else {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .graphicsLayer { rotationY = 180f }
                            .padding(24.dp),
                        verticalArrangement = Arrangement.Center,
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text("ANSWER", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.primary)
                        Spacer(Modifier.height(10.dp))
                        Text(
                            card.backTitle,
                            style = MaterialTheme.typography.headlineMedium,
                            fontFamily = JetBrainsMonoFontFamily,
                            fontWeight = FontWeight.Bold,
                            textAlign = TextAlign.Center
                        )
                        Spacer(Modifier.height(10.dp))
                        Text(
                            card.backDetail,
                            style = MaterialTheme.typography.bodyMedium,
                            textAlign = TextAlign.Center
                        )
                    }
                }
            }

            // Mastery Tagging Controls (for element cards)
            card.elementZ?.let { z ->
                val curStatus = elementProgress[z]?.flashcardStatus
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    FilledTonalButton(
                        onClick = {
                            onMarkStatus(z, FlashcardStatus.DIFFICULT)
                            if (currentIndex + 1 < deck.size) { currentIndex++; isFlipped = false }
                        },
                        colors = ButtonDefaults.filledTonalButtonColors(
                            containerColor = MaterialTheme.colorScheme.errorContainer
                        ),
                        modifier = Modifier.weight(1f).testTag("flashcard_difficult_btn")
                    ) { Text(if (curStatus == "DIFFICULT") "Difficult ✓" else "Difficult", maxLines = 1) }

                    FilledTonalButton(
                        onClick = {
                            onMarkStatus(z, FlashcardStatus.NEEDS_REVISION)
                            if (currentIndex + 1 < deck.size) { currentIndex++; isFlipped = false }
                        },
                        colors = ButtonDefaults.filledTonalButtonColors(
                            containerColor = sem.xpGoldContainer
                        ),
                        modifier = Modifier.weight(1f).testTag("flashcard_revise_btn")
                    ) { Text("Revise", maxLines = 1) }

                    Button(
                        onClick = {
                            onMarkStatus(z, FlashcardStatus.KNOWN)
                            if (currentIndex + 1 < deck.size) { currentIndex++; isFlipped = false }
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = sem.success),
                        modifier = Modifier.weight(1f).testTag("flashcard_known_btn")
                    ) { Text("Known", maxLines = 1) }
                }
            }

            // Prev / Flip / Next Row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                OutlinedButton(
                    onClick = { if (currentIndex > 0) { currentIndex--; isFlipped = false } },
                    enabled = currentIndex > 0
                ) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Previous")
                    Spacer(Modifier.width(4.dp))
                    Text("Prev")
                }
                IconButton(onClick = { isFlipped = !isFlipped }) {
                    Icon(Icons.Filled.Refresh, contentDescription = "Flip Card")
                }
                OutlinedButton(
                    onClick = { if (currentIndex + 1 < deck.size) { currentIndex++; isFlipped = false } },
                    enabled = currentIndex + 1 < deck.size
                ) {
                    Text("Next")
                    Spacer(Modifier.width(4.dp))
                    Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = "Next")
                }
            }
        }
        Spacer(Modifier.height(16.dp))
    }
}
