package com.example.matchapplicatoin.data

import com.example.matchapplicatoin.domain.SoccerEntity
import java.util.Comparator

class Repository<T : SoccerEntity>(private val items: MutableList<T> = mutableListOf()) : Iterable<T> {

    fun add(item: T) {
        items.add(item)
    }

    fun getAll(): List<T> = items.toList()

    fun getById(id: String): T? = items.find { it.id == id }

    fun filter(predicate: (T) -> Boolean): List<T> {
        return items.filter(predicate)
    }

    fun sort(comparator: Comparator<T>): List<T> {
        return items.sortedWith(comparator)
    }

    override fun iterator(): Iterator<T> {
        return items.iterator()
    }
}
