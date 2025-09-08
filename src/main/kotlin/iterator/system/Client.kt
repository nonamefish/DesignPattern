package iterator.system

import iterator.system.iterable.NameCollection
import iterator.system.iterable.myForEach
import logger

fun main() {
    val names = listOf("Alice", "Bob", "Charlie")
    val collection = NameCollection(names)

    logger.debug("=== 使用 Iterator ===")
    val iterator = collection.iterator()
    while (iterator.hasNext()) {
        logger.debug(iterator.next())
    }

    logger.debug("\n=== 使用自訂 forEach ===")
    collection.myForEach { name ->
        logger.debug(name.uppercase())
    }

    logger.debug("=== kotlin collections forEach ===")
    names.forEach { name ->
        logger.debug(name.uppercase())
    }
}