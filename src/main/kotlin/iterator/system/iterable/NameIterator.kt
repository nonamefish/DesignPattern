package iterator.system.iterable

import iterator.system.iterator.NameIterator


class NameCollection(private val names: List<String>) : MyIterable<String> {
    override fun iterator() = NameIterator(names)
}


// 可以放在 class 裡，目前是使用 extension func 模擬 kotlin collections
fun <T> MyIterable<T>.myForEach(action: (T) -> Unit) {
    val it = iterator()
    while (it.hasNext()) {
        action(it.next())
    }
}