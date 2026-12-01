package com.example.mojadieta.ui.planner

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ChevronLeft
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.outlined.Add
import androidx.compose.material.icons.outlined.Close
import androidx.compose.material.icons.outlined.ContentCopy
import androidx.compose.material.icons.outlined.CalendarMonth
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.automirrored.outlined.DirectionsRun
import androidx.compose.material.icons.outlined.Check
import androidx.compose.material.icons.outlined.ShoppingCart
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.FilterChip
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import com.example.mojadieta.domain.model.ActivityType
import com.example.mojadieta.domain.model.Intensity
import com.example.mojadieta.domain.model.PlannedActivity
import com.example.mojadieta.ui.activity.icon
import com.example.mojadieta.ui.theme.AppColors
import com.example.mojadieta.ui.theme.LocalBottomBarPadding
import com.example.mojadieta.ui.util.formatMinutes
import com.example.mojadieta.domain.model.MealType
import com.example.mojadieta.domain.model.PlannedMeal
import com.example.mojadieta.domain.model.Recipe
import com.example.mojadieta.ui.AppViewModelProvider
import com.example.mojadieta.ui.components.AuroraBackdrop
import com.example.mojadieta.ui.components.AuroraPalette
import com.example.mojadieta.ui.components.DateJumpDialog
import com.example.mojadieta.ui.components.GlassCard
import com.example.mojadieta.ui.components.GlassIconButton
import com.example.mojadieta.ui.components.GlassModalBottomSheet
import com.example.mojadieta.ui.components.MealTypeChips
import com.example.mojadieta.ui.components.RecipePickerList
import com.example.mojadieta.ui.components.icon
import com.example.mojadieta.ui.util.dayMonth
import com.example.mojadieta.ui.util.fullDayName
import com.example.mojadieta.ui.util.shortDayName
import com.example.mojadieta.ui.util.startOfWeek
import com.example.mojadieta.ui.util.weekRangeLabel
import java.time.LocalDate
import java.time.format.TextStyle
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PlannerScreen(
    onOpenShopping: () -> Unit = {},
    viewModel: PlannerViewModel = viewModel(factory = AppViewModelProvider.Factory)
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val snackbarHostState = remember { SnackbarHostState() }
    // Dzień (epochDay), dla którego otwarto arkusz planowania; null = zamknięty.
    var planForEpochDay by rememberSaveable { mutableStateOf<Long?>(null) }
    var showDatePicker by rememberSaveable { mutableStateOf(false) }
    var planActivityForEpochDay by rememberSaveable { mutableStateOf<Long?>(null) }

    if (showDatePicker) {
        DateJumpDialog(
            initialDate = state.weekStart,
            onDismiss = { showDatePicker = false },
            onDateSelected = {
                viewModel.goToWeekOf(it)
                showDatePicker = false
            }
        )
    }

    LaunchedEffect(viewModel) {
        viewModel.messages.collect { snackbarHostState.showSnackbar(it) }
    }

    val bottomBarPad = LocalBottomBarPadding.current

    Box(modifier = Modifier.fillMaxSize()) {
        AuroraBackdrop(palette = AuroraPalette.PLANNER)
        Scaffold(
            containerColor = Color.Transparent,
            snackbarHost = {
                SnackbarHost(
                    snackbarHostState,
                    modifier = Modifier.padding(bottom = bottomBarPad)
                )
            },
            topBar = {
                TopAppBar(
                    title = {
                        Column {
                            Text(
                                "Planer",
                                style = MaterialTheme.typography.headlineSmall,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                "Plan posiłków i treningów",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    },
                    actions = {
                        if (state.weekStart != LocalDate.now().startOfWeek()) {
                            FilledTonalButton(
                                onClick = viewModel::currentWeek,
                                shape = RoundedCornerShape(14.dp),
                                contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp),
                                modifier = Modifier.height(34.dp).padding(end = 6.dp)
                            ) { Text("Ten tydzień", style = MaterialTheme.typography.labelMedium) }
                        }
                        GlassIconButton(onClick = onOpenShopping) {
                            Icon(
                                Icons.Outlined.ShoppingCart,
                                contentDescription = "Lista zakupów",
                                modifier = Modifier.size(20.dp)
                            )
                        }
                        Spacer(Modifier.width(8.dp))
                        GlassIconButton(onClick = { showDatePicker = true }) {
                            Icon(
                                Icons.Outlined.CalendarMonth,
                                contentDescription = "Wybierz tydzień z kalendarza",
                                modifier = Modifier.size(20.dp)
                            )
                        }
                        Spacer(Modifier.width(8.dp))
                    },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = MaterialTheme.colorScheme.background.copy(alpha = 0.40f)
                    )
                )
            }
        ) { padding ->
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(
                    start = 16.dp,
                    end = 16.dp,
                    top = padding.calculateTopPadding() + 6.dp,
                    bottom = padding.calculateBottomPadding() + bottomBarPad + 24.dp
                ),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                item(key = "header") {
                    WeekHeader(
                        weekStart = state.weekStart,
                        days = state.days,
                        canCopy = state.hasAnyPlanned,
                        onPrevious = viewModel::previousWeek,
                        onNext = viewModel::nextWeek,
                        onCopyWeek = viewModel::copyWeekToDiary
                    )
                }
                items(state.days, key = { it.date.toEpochDay() }) { day ->
                    DayPlanCard(
                        day = day,
                        onAddClick = { planForEpochDay = day.date.toEpochDay() },
                        onAddActivity = { planActivityForEpochDay = day.date.toEpochDay() },
                        onRemove = viewModel::removePlannedMeal,
                        onRemoveActivity = viewModel::removePlannedActivity,
                        onCompleteActivity = viewModel::completePlannedActivity,
                        onCopyToDiary = { viewModel.copyDayToDiary(day.date) }
                    )
                }
            }
        }
    }

    planActivityForEpochDay?.let { epochDay ->
        PlanActivityDialog(
            date = LocalDate.ofEpochDay(epochDay),
            onDismiss = { planActivityForEpochDay = null },
            onSave = {
                viewModel.addPlannedActivity(it)
                planActivityForEpochDay = null
            }
        )
    }

    planForEpochDay?.let { epochDay ->
        PlanMealSheet(
            date = LocalDate.ofEpochDay(epochDay),
            recipes = state.recipes,
            onDismiss = { planForEpochDay = null },
            onRecipeSelected = { recipe, mealType ->
                viewModel.addPlannedMeal(LocalDate.ofEpochDay(epochDay), mealType, recipe)
                planForEpochDay = null
            }
        )
    }
}

@Composable
private fun WeekHeader(
    weekStart: LocalDate,
    days: List<PlannerDay>,
    canCopy: Boolean,
    onPrevious: () -> Unit,
    onNext: () -> Unit,
    onCopyWeek: () -> Unit
) {
    val today = LocalDate.now()
    val plannedDaysCount = days.count { !it.isEmpty || it.activities.isNotEmpty() }
    GlassCard(
        shape = RoundedCornerShape(26.dp),
        topAlpha = 0.56f,
        bottomAlpha = 0.34f
    ) {
        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                GlassIconButton(onClick = onPrevious, size = 36.dp) {
                    Icon(Icons.Filled.ChevronLeft, contentDescription = "Poprzedni tydzień", modifier = Modifier.size(20.dp))
                }
                Column(modifier = Modifier.weight(1f), horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        weekRangeLabel(weekStart),
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center
                    )
                    Text(
                        if (plannedDaysCount == 0) "Brak zaplanowanych dni" else "Zaplanowano $plannedDaysCount z 7 dni",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                GlassIconButton(onClick = onNext, size = 36.dp) {
                    Icon(Icons.Filled.ChevronRight, contentDescription = "Następny tydzień", modifier = Modifier.size(20.dp))
                }
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                days.forEach { day ->
                    val isToday = day.date == today
                    val hasPlan = !day.isEmpty || day.activities.isNotEmpty()
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        shadowElevation = 0.dp,
                        color = when {
                            isToday -> MaterialTheme.colorScheme.primary
                            hasPlan -> MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.80f)
                            else -> Color.White.copy(alpha = 0.38f)
                        },
                        modifier = Modifier.weight(1f)
                    ) {
                        Column(
                            modifier = Modifier.padding(vertical = 6.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                day.date.shortDayName(),
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = if (isToday) FontWeight.Bold else FontWeight.Medium,
                                color = when {
                                    isToday -> MaterialTheme.colorScheme.onPrimary
                                    hasPlan -> MaterialTheme.colorScheme.onPrimaryContainer
                                    else -> MaterialTheme.colorScheme.onSurfaceVariant
                                }
                            )
                            Spacer(Modifier.height(3.dp))
                            Box(
                                modifier = Modifier
                                    .size(5.dp)
                                    .clip(CircleShape)
                                    .background(
                                        when {
                                            hasPlan && isToday -> MaterialTheme.colorScheme.onPrimary
                                            hasPlan -> MaterialTheme.colorScheme.primary
                                            else -> MaterialTheme.colorScheme.outline.copy(alpha = 0.35f)
                                        }
                                    )
                            )
                        }
                    }
                }
            }
            if (canCopy) {
                FilledTonalButton(
                    onClick = onCopyWeek,
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Icon(Icons.Outlined.ContentCopy, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(8.dp))
                    Text("Skopiuj cały tydzień do dziennika")
                }
            }
        }
    }
}

@Composable
private fun DayPlanCard(
    day: PlannerDay,
    onAddClick: () -> Unit,
    onAddActivity: () -> Unit,
    onRemove: (PlannedMeal) -> Unit,
    onRemoveActivity: (PlannedActivity) -> Unit,
    onCompleteActivity: (PlannedActivity) -> Unit,
    onCopyToDiary: () -> Unit
) {
    val isToday = day.date == LocalDate.now()
    val hasAnyContent = !day.isEmpty || day.activities.isNotEmpty()
    val monthShort = day.date.month.getDisplayName(TextStyle.SHORT, Locale("pl")).replace(".", "").uppercase()
    GlassCard(
        shape = RoundedCornerShape(24.dp),
        tint = if (isToday) AppColors.todayCardContainer else null,
        topAlpha = if (isToday) 0.72f else 0.58f,
        bottomAlpha = if (isToday) 0.52f else 0.38f,
        borderWidth = if (isToday) 1.6.dp else 1.3.dp,
        accentBorderColor = if (isToday) MaterialTheme.colorScheme.primary else null
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = if (isToday) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceContainerHigh,
                    modifier = Modifier.size(46.dp)
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text(
                            "${day.date.dayOfMonth}",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = if (isToday) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            monthShort,
                            style = MaterialTheme.typography.labelSmall,
                            color = if (isToday) MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.85f) else MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
                Spacer(Modifier.width(12.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            day.date.fullDayName(),
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        if (isToday) {
                            Spacer(Modifier.width(8.dp))
                            Surface(
                                shape = RoundedCornerShape(8.dp),
                                color = MaterialTheme.colorScheme.primary
                            ) {
                                Text(
                                    "Dziś",
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onPrimary,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                                )
                            }
                        }
                    }
                    if (!hasAnyContent) {
                        Text(
                            "Dzień wolny od planu",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    } else if (!day.isEmpty) {
                        Text(
                            "${day.totalCalories} kcal zaplanowane",
                            style = MaterialTheme.typography.bodySmall,
                            fontWeight = FontWeight.Medium,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                }
                if (!hasAnyContent) {
                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        Surface(
                            onClick = onAddClick,
                            shape = RoundedCornerShape(12.dp),
                            color = MaterialTheme.colorScheme.primaryContainer
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 7.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    Icons.Outlined.Add,
                                    contentDescription = "Zaplanuj posiłek",
                                    tint = MaterialTheme.colorScheme.onPrimaryContainer,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(Modifier.width(4.dp))
                                Text(
                                    "Posiłek",
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = FontWeight.SemiBold,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer
                                )
                            }
                        }
                        Surface(
                            onClick = onAddActivity,
                            shape = RoundedCornerShape(12.dp),
                            color = MaterialTheme.colorScheme.surfaceContainerHigh
                        ) {
                            Box(
                                modifier = Modifier.padding(8.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    Icons.AutoMirrored.Outlined.DirectionsRun,
                                    contentDescription = "Zaplanuj trening",
                                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                        }
                    }
                } else if (!day.isEmpty) {
                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = MaterialTheme.colorScheme.primaryContainer
                    ) {
                        Text(
                            "${day.totalCalories} kcal",
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onPrimaryContainer,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                        )
                    }
                }
            }

            if (!day.isEmpty) {
                Spacer(Modifier.height(10.dp))
                MealType.entries.forEach { mealType ->
                    val meals = day.mealsByType[mealType].orEmpty()
                    if (meals.isNotEmpty()) {
                        HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.6f))
                        Row(
                            modifier = Modifier.padding(vertical = 6.dp),
                            verticalAlignment = Alignment.Top
                        ) {
                            Icon(
                                mealType.icon(),
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier
                                    .padding(top = 12.dp)
                                    .size(20.dp)
                            )
                            Spacer(Modifier.width(10.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    mealType.label,
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.padding(top = 4.dp)
                                )
                                meals.forEach { planned ->
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Text(
                                            planned.recipe.name,
                                            style = MaterialTheme.typography.bodyLarge,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis,
                                            modifier = Modifier.weight(1f)
                                        )
                                        Text(
                                            "${planned.recipe.calories} kcal",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                        IconButton(onClick = { onRemove(planned) }) {
                                            Icon(
                                                Icons.Outlined.Close,
                                                contentDescription = "Usuń z planu",
                                                modifier = Modifier.size(18.dp)
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }

            if (day.activities.isNotEmpty()) {
                if (!day.isEmpty) {
                    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.6f))
                } else {
                    Spacer(Modifier.height(10.dp))
                    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.6f))
                }
                Text(
                    "Treningi",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(top = 8.dp, start = 30.dp)
                )
                day.activities.forEach { planned ->
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            planned.type.icon(),
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.tertiary,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(Modifier.width(10.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                "${planned.type.label} · ${formatMinutes(planned.durationMin)}",
                                style = MaterialTheme.typography.bodyLarge,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            if (planned.note.isNotBlank()) {
                                Text(planned.note, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                        }
                        IconButton(onClick = { onCompleteActivity(planned) }) {
                            Icon(Icons.Outlined.Check, contentDescription = "Zrobione – zapisz w Aktywności", tint = MaterialTheme.colorScheme.primary)
                        }
                        IconButton(onClick = { onRemoveActivity(planned) }) {
                            Icon(Icons.Outlined.Close, contentDescription = "Usuń z planu", modifier = Modifier.size(18.dp))
                        }
                    }
                }
            }

            if (hasAnyContent) {
                Spacer(Modifier.height(8.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                    FilledTonalButton(
                        onClick = onAddClick,
                        shape = RoundedCornerShape(12.dp),
                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp),
                        modifier = Modifier.height(36.dp)
                    ) {
                        Icon(Icons.Outlined.Add, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(4.dp))
                        Text("Posiłek", style = MaterialTheme.typography.labelMedium)
                    }
                    FilledTonalButton(
                        onClick = onAddActivity,
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.filledTonalButtonColors(
                            containerColor = MaterialTheme.colorScheme.surfaceContainerHigh,
                            contentColor = MaterialTheme.colorScheme.onSurface
                        ),
                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp),
                        modifier = Modifier.height(36.dp)
                    ) {
                        Icon(Icons.AutoMirrored.Outlined.DirectionsRun, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(4.dp))
                        Text("Trening", style = MaterialTheme.typography.labelMedium)
                    }
                    Spacer(Modifier.weight(1f))
                    if (!day.isEmpty) {
                        FilledTonalButton(
                            onClick = onCopyToDiary,
                            shape = RoundedCornerShape(12.dp),
                            contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp),
                            modifier = Modifier.height(36.dp)
                        ) {
                            Icon(Icons.Outlined.ContentCopy, contentDescription = null, modifier = Modifier.size(15.dp))
                            Spacer(Modifier.width(6.dp))
                            Text("Do dziennika", style = MaterialTheme.typography.labelMedium)
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun PlanMealSheet(
    date: LocalDate,
    recipes: List<Recipe>,
    onDismiss: () -> Unit,
    onRecipeSelected: (Recipe, MealType) -> Unit
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    var mealType by rememberSaveable { mutableStateOf(MealType.LUNCH) }
    GlassModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        palette = AuroraPalette.PLANNER
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp)
        ) {
            Text("Zaplanuj posiłek", style = MaterialTheme.typography.titleLarge)
            Text(
                "${date.fullDayName()}, ${date.dayMonth()}",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(Modifier.height(12.dp))
            Text("Pora posiłku", style = MaterialTheme.typography.labelLarge)
            Spacer(Modifier.height(6.dp))
            MealTypeChips(selected = mealType, onSelect = { mealType = it })
            Spacer(Modifier.height(12.dp))
            Text("Wybierz przepis", style = MaterialTheme.typography.labelLarge)
            Spacer(Modifier.height(6.dp))
            RecipePickerList(recipes = recipes, onRecipeClick = { onRecipeSelected(it, mealType) })
            Spacer(Modifier.height(16.dp))
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
private fun PlanActivityDialog(date: LocalDate, onDismiss: () -> Unit, onSave: (PlannedActivity) -> Unit) {
    var type by rememberSaveable { mutableStateOf(ActivityType.CYCLING) }
    var durationText by rememberSaveable { mutableStateOf("45") }
    var intensity by rememberSaveable { mutableStateOf(Intensity.MODERATE) }
    var note by rememberSaveable { mutableStateOf("") }
    val duration = durationText.toIntOrNull()?.takeIf { it in 1..600 }
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Zaplanuj trening – ${date.dayMonth()}") },
        text = {
            Column(
                verticalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier.verticalScrollCompat()
            ) {
                FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    ActivityType.entries.forEach { option ->
                        FilterChip(
                            selected = option == type,
                            onClick = { type = option },
                            label = { Text(option.label) }
                        )
                    }
                }
                OutlinedTextField(
                    value = durationText,
                    onValueChange = { input -> durationText = input.filter { it.isDigit() }.take(3) },
                    label = { Text("Czas") },
                    suffix = { Text("min") },
                    singleLine = true,
                    isError = duration == null,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
                )
                SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
                    Intensity.entries.forEachIndexed { index, option ->
                        SegmentedButton(
                            selected = option == intensity,
                            onClick = { intensity = option },
                            shape = SegmentedButtonDefaults.itemShape(index, Intensity.entries.size)
                        ) { Text(option.label, maxLines = 1) }
                    }
                }
                OutlinedTextField(
                    value = note,
                    onValueChange = { note = it.take(120) },
                    label = { Text("Notatka (opcjonalnie)") },
                    singleLine = true
                )
            }
        },
        confirmButton = {
            TextButton(
                enabled = duration != null,
                onClick = {
                    duration?.let { onSave(PlannedActivity(date = date, type = type, durationMin = it, intensity = intensity, note = note.trim())) }
                }
            ) { Text("Zaplanuj") }
        },
        dismissButton = { TextButton(onClick = onDismiss) { Text("Anuluj") } }
    )
}

@Composable
private fun Modifier.verticalScrollCompat(): Modifier =
    this.verticalScroll(androidx.compose.foundation.rememberScrollState())
