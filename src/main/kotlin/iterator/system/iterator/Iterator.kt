package iterator.system.iterator

interface Iterator<T> {
    fun hasNext(): Boolean
    fun next(): T
}