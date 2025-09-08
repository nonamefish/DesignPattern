package iterator.system.iterator


class NameIterator(private val names: List<String>) : Iterator<String> {
    private var index = 0

    override fun hasNext(): Boolean = index < names.size

    override fun next(): String {
        if (!hasNext()) throw NoSuchElementException()
        return names[index++]
    }
}