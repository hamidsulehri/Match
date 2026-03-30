package com.example.matchapplicatoin.domain

data class Player(
    override val id: String,
    val name: String,
    val position: String,
    val teamId: String,
    val jerseyNumber: Int
) : SoccerEntity {
    init {
        require(name.isNotBlank()) { "Player name cannot be blank" }
        require(position.isNotBlank()) { "Position cannot be blank" }
        require(jerseyNumber > 0) { "Jersey number must be positive" }
    }
}
