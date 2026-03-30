package com.example.matchapplicatoin

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.Sort
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.matchapplicatoin.domain.Match
import com.example.matchapplicatoin.domain.Player
import com.example.matchapplicatoin.domain.Team
import com.example.matchapplicatoin.ui.*
import com.example.matchapplicatoin.ui.theme.MatchApplicatoinTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MatchApplicatoinTheme {
                MatchApp()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MatchApp(viewModel: MainViewModel = viewModel()) {
    val searchQuery by viewModel.searchQuery.collectAsStateWithLifecycle()
    val teams by viewModel.teams.collectAsStateWithLifecycle(initialValue = emptyList())
    val players by viewModel.players.collectAsStateWithLifecycle(initialValue = emptyList())
    val matches by viewModel.matches.collectAsStateWithLifecycle(initialValue = emptyList())

    var selectedTabIndex by remember { mutableIntStateOf(0) }
    val tabs = listOf("Teams", "Players", "Matches")

    Scaffold(
        topBar = {
            Column(modifier = Modifier.statusBarsPadding()) {
                TopAppBar(
                    title = { Text("Match Application", fontWeight = FontWeight.Bold) },
                    actions = {
                        SortAction(selectedTabIndex, viewModel)
                    },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = MaterialTheme.colorScheme.surface,
                        titleContentColor = MaterialTheme.colorScheme.onSurface
                    )
                )
                CustomSearchBar(
                    query = searchQuery,
                    onQueryChange = { viewModel.onSearchQueryChange(it) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 8.dp)
                )
                SecondaryTabRow(
                    selectedTabIndex = selectedTabIndex,
                    containerColor = MaterialTheme.colorScheme.surface,
                    contentColor = MaterialTheme.colorScheme.primary
                ) {
                    tabs.forEachIndexed { index, title ->
                        Tab(
                            selected = selectedTabIndex == index,
                            onClick = { selectedTabIndex = index },
                            text = { Text(title, style = MaterialTheme.typography.labelLarge) }
                        )
                    }
                }
            }
        },
        modifier = Modifier.fillMaxSize()
    ) { innerPadding ->
        Surface(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            color = MaterialTheme.colorScheme.background
        ) {
            when (selectedTabIndex) {
                0 -> TeamList(teams)
                1 -> PlayerList(players, viewModel)
                2 -> MatchList(matches, viewModel)
            }
        }
    }
}

@Composable
fun SortAction(tabIndex: Int, viewModel: MainViewModel) {
    var expanded by remember { mutableStateOf(false) }
    IconButton(onClick = { expanded = true }) {
        Icon(Icons.AutoMirrored.Rounded.Sort, contentDescription = "Sort")
    }
    DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
        when (tabIndex) {
            0 -> {
                DropdownMenuItem(
                    text = { Text("Sort by Name") },
                    onClick = { viewModel.onTeamSortOrderChange(TeamSortOrder.NAME); expanded = false }
                )
                DropdownMenuItem(
                    text = { Text("Sort by City") },
                    onClick = { viewModel.onTeamSortOrderChange(TeamSortOrder.CITY); expanded = false }
                )
            }
            1 -> {
                DropdownMenuItem(
                    text = { Text("Sort by Name") },
                    onClick = { viewModel.onPlayerSortOrderChange(PlayerSortOrder.NAME); expanded = false }
                )
                DropdownMenuItem(
                    text = { Text("Sort by Position") },
                    onClick = { viewModel.onPlayerSortOrderChange(PlayerSortOrder.POSITION); expanded = false }
                )
                DropdownMenuItem(
                    text = { Text("Sort by Jersey Number") },
                    onClick = { viewModel.onPlayerSortOrderChange(PlayerSortOrder.JERSEY); expanded = false }
                )
            }
            2 -> {
                DropdownMenuItem(
                    text = { Text("Sort by Date") },
                    onClick = { viewModel.onMatchSortOrderChange(MatchSortOrder.DATE); expanded = false }
                )
                DropdownMenuItem(
                    text = { Text("Sort by Total Score") },
                    onClick = { viewModel.onMatchSortOrderChange(MatchSortOrder.SCORE); expanded = false }
                )
            }
        }
    }
}

@Composable
fun CustomSearchBar(query: String, onQueryChange: (String) -> Unit, modifier: Modifier = Modifier) {
    OutlinedTextField(
        value = query,
        onValueChange = onQueryChange,
        modifier = modifier,
        placeholder = { Text("Search teams or players...") },
        leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null) },
        singleLine = true,
        shape = MaterialTheme.shapes.extraLarge,
        colors = OutlinedTextFieldDefaults.colors(
            focusedContainerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.3f),
            unfocusedContainerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.3f),
            focusedBorderColor = MaterialTheme.colorScheme.primary,
            unfocusedBorderColor = MaterialTheme.colorScheme.outlineVariant
        )
    )
}

@Composable
fun TeamList(teams: List<Team>) {
    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(teams, key = { it.id }) { team ->
            TeamCard(team)
        }
    }
}

@Composable
fun TeamCard(team: Team) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow)
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Text(
                text = team.name,
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = team.city,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
fun PlayerList(players: List<Player>, viewModel: MainViewModel) {
    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(players, key = { it.id }) { player ->
            PlayerCard(player, viewModel.getTeamName(player.teamId))
        }
    }
}

@Composable
fun PlayerCard(player: Player, teamName: String) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = player.name,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "$teamName • ${player.position}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Surface(
                color = MaterialTheme.colorScheme.primaryContainer,
                shape = MaterialTheme.shapes.medium
            ) {
                Text(
                    text = "#${player.jerseyNumber}",
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                    fontWeight = FontWeight.ExtraBold
                )
            }
        }
    }
}

@Composable
fun MatchList(matches: List<Match>, viewModel: MainViewModel) {
    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        items(matches, key = { it.id }) { match ->
            MatchCard(match, viewModel)
        }
    }
}

@Composable
fun MatchCard(match: Match, viewModel: MainViewModel) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.extraLarge,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.2f)),
        border = CardDefaults.outlinedCardBorder()
    ) {
        Column(modifier = Modifier.padding(20.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Surface(
                color = MaterialTheme.colorScheme.tertiary,
                shape = MaterialTheme.shapes.extraSmall
            ) {
                Text(
                    text = match.date,
                    style = MaterialTheme.typography.labelSmall,
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp),
                    color = MaterialTheme.colorScheme.onTertiary
                )
            }
            Spacer(modifier = Modifier.height(16.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                TeamScore(name = viewModel.getTeamName(match.homeTeamId), score = match.homeScore, modifier = Modifier.weight(1f))
                Text(
                    text = ":",
                    style = MaterialTheme.typography.displaySmall,
                    modifier = Modifier.padding(horizontal = 12.dp),
                    color = MaterialTheme.colorScheme.outline
                )
                TeamScore(name = viewModel.getTeamName(match.awayTeamId), score = match.awayScore, modifier = Modifier.weight(1f), isEnd = true)
            }
        }
    }
}

@Composable
fun TeamScore(name: String, score: Int, modifier: Modifier = Modifier, isEnd: Boolean = false) {
    Column(modifier = modifier, horizontalAlignment = if (isEnd) Alignment.End else Alignment.Start) {
        Text(
            text = name,
            style = MaterialTheme.typography.bodyLarge,
            fontWeight = FontWeight.Bold,
            maxLines = 1
        )
        Text(
            text = score.toString(),
            style = MaterialTheme.typography.displayMedium,
            color = MaterialTheme.colorScheme.primary,
            fontWeight = FontWeight.Black
        )
    }
}

@Preview(showBackground = true)
@Composable
fun TeamCardPreview() {
    MatchApplicatoinTheme {
        TeamCard(Team("1", "Manchester City", "Manchester"))
    }
}

@Preview(showBackground = true)
@Composable
fun PlayerCardPreview() {
    MatchApplicatoinTheme {
        PlayerCard(Player("1", "Erling Haaland", "Forward", "t1", 9), "Manchester City")
    }
}

@Preview(showBackground = true)
@Composable
fun MatchCardPreview() {
    // Mocking MainViewModel or passing a mock name getter would be better, 
    // but for preview we can just use a simplified version.
    MatchApplicatoinTheme {
        Card(modifier = Modifier.fillMaxWidth().padding(16.dp)) {
            Column(modifier = Modifier.padding(16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                Text("2024-09-22")
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
                    TeamScore("Arsenal", 2)
                    Text(":")
                    TeamScore("Man City", 2, isEnd = true)
                }
            }
        }
    }
}
