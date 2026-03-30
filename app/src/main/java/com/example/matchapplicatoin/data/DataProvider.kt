package com.example.matchapplicatoin.data

import com.example.matchapplicatoin.domain.Match
import com.example.matchapplicatoin.domain.Player
import com.example.matchapplicatoin.domain.Team

object DataProvider {
    val teams = listOf(
        Team("t1", "Manchester City", "Manchester"),
        Team("t2", "Arsenal", "London"),
        Team("t3", "Liverpool", "Liverpool"),
        Team("t4", "Aston Villa", "Birmingham"),
        Team("t5", "Tottenham Hotspur", "London")
    )

    val players = listOf(
        Player("p1", "Erling Haaland", "Forward", "t1", 9),
        Player("p2", "Kevin De Bruyne", "Midfielder", "t1", 17),
        Player("p3", "Bukayo Saka", "Forward", "t2", 7),
        Player("p4", "Martin Ødegaard", "Midfielder", "t2", 8),
        Player("p5", "Mohamed Salah", "Forward", "t3", 11),
        Player("p6", "Virgil van Dijk", "Defender", "t3", 4),
        Player("p7", "Ollie Watkins", "Forward", "t4", 11),
        Player("p8", "Son Heung-min", "Forward", "t5", 7)
    )

    val matches = listOf(
        Match("m1", "t1", "t2", 2, 2, "2024-09-22"),
        Match("m2", "t3", "t1", 1, 1, "2024-03-10"),
        Match("m3", "t2", "t3", 3, 1, "2024-02-04"),
        Match("m4", "t4", "t5", 0, 4, "2024-03-10")
    )
}
