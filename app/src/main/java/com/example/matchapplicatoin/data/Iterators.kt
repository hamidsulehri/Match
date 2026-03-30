package com.example.matchapplicatoin.data

import com.example.matchapplicatoin.domain.Player
import com.example.matchapplicatoin.domain.Team

class TeamIterator(private val teams: List<Team>) : Iterator<Team> {
    private var index = 0
    override fun hasNext(): Boolean = index < teams.size
    override fun next(): Team = teams[index++]
}

class PlayerIterator(private val players: List<Player>) : Iterator<Player> {
    private var index = 0
    override fun hasNext(): Boolean = index < players.size
    override fun next(): Player = players[index++]
}
