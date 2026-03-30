package com.example.matchapplicatoin.domain

data class Match(
    override val id: String,
    val homeTeamId: String,
    val awayTeamId: String,
    val homeScore: Int,
    val awayScore: Int,
    val date: String
) : SoccerEntity {
    init {
        require(homeTeamId.isNotBlank()) { "Home team ID cannot be blank" }
        require(awayTeamId.isNotBlank()) { "Away team ID cannot be blank" }
        require(homeTeamId != awayTeamId) { "Home and away teams must be different" }
        require(homeScore >= 0) { "Home score cannot be negative" }
        require(awayScore >= 0) { "Away score cannot be negative" }
    }
}
