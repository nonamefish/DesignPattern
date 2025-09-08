package iterator.system.iterable

import iterator.system.iterator.Iterator

interface MyIterable<T> {
    fun iterator(): Iterator<T>
}