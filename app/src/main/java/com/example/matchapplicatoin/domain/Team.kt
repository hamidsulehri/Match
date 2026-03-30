package com.example.matchapplicatoin.domain

data class Team(
    override val id: String,
    val name: String,
    val city: String
) : SoccerEntity {
    init {
        require(name.isNotBlank()) { "Team name cannot be blank" }
        require(city.isNotBlank()) { "City cannot be blank" }
    }
}
