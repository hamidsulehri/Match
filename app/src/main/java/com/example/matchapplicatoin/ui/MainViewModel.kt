package com.example.matchapplicatoin.ui

import androidx.lifecycle.ViewModel
import com.example.matchapplicatoin.data.DataProvider
import com.example.matchapplicatoin.data.Repository
import com.example.matchapplicatoin.domain.Match
import com.example.matchapplicatoin.domain.Player
import com.example.matchapplicatoin.domain.Team
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine

class MainViewModel : ViewModel() {
    private val teamRepository = Repository<Team>().apply {
        DataProvider.teams.forEach { add(it) }
    }
    private val playerRepository = Repository<Player>().apply {
        DataProvider.players.forEach { add(it) }
    }
    private val matchRepository = Repository<Match>().apply {
        DataProvider.matches.forEach { add(it) }
    }

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val _teamSortOrder = MutableStateFlow(TeamSortOrder.NAME)
    private val _playerSortOrder = MutableStateFlow(PlayerSortOrder.NAME)
    private val _matchSortOrder = MutableStateFlow(MatchSortOrder.DATE)

    val teams = combine(_searchQuery, _teamSortOrder) { query, sortOrder ->
        val filtered = teamRepository.filter { 
            it.name.contains(query, ignoreCase = true) || it.city.contains(query, ignoreCase = true)
        }
        when (sortOrder) {
            TeamSortOrder.NAME -> filtered.sortedBy { it.name }
            TeamSortOrder.CITY -> filtered.sortedBy { it.city }
        }
    }

    val players = combine(_searchQuery, _playerSortOrder) { query, sortOrder ->
        val filtered = playerRepository.filter { 
            it.name.contains(query, ignoreCase = true) || it.position.contains(query, ignoreCase = true)
        }
        when (sortOrder) {
            PlayerSortOrder.NAME -> filtered.sortedBy { it.name }
            PlayerSortOrder.POSITION -> filtered.sortedBy { it.position }
            PlayerSortOrder.JERSEY -> filtered.sortedBy { it.jerseyNumber }
        }
    }

    val matches = combine(_searchQuery, _matchSortOrder) { query, sortOrder ->
        // For matches, we search team names (requires joining or passing team info)
        // Simplified: search by ID or handle logic in repository if needed.
        // Here we just use IDs for simplicity in basic search.
        val filtered = matchRepository.getAll() // Match search logic can be more complex
        when (sortOrder) {
            MatchSortOrder.DATE -> filtered.sortedByDescending { it.date }
            MatchSortOrder.SCORE -> filtered.sortedByDescending { it.homeScore + it.awayScore }
        }
    }

    fun onSearchQueryChange(newQuery: String) {
        _searchQuery.value = newQuery
    }

    fun onTeamSortOrderChange(order: TeamSortOrder) { _teamSortOrder.value = order }
    fun onPlayerSortOrderChange(order: PlayerSortOrder) { _playerSortOrder.value = order }
    fun onMatchSortOrderChange(order: MatchSortOrder) { _matchSortOrder.value = order }

    fun getTeamName(teamId: String): String {
        return teamRepository.getById(teamId)?.name ?: "Unknown"
    }
}

enum class TeamSortOrder { NAME, CITY }
enum class PlayerSortOrder { NAME, POSITION, JERSEY }
enum class MatchSortOrder { DATE, SCORE }
