class Trie {
    private class Node {
        val children = HashMap<Char,Node>()
        var word = false
    }
    private val root = Node()
    fun insert(text: String) {
        var node = root
        for (c in text) node = node.children.getOrPut(c) { Node() }
        node.word = true
    }
    private fun follow(text: String): Node? {
        var node = root
        for (c in text) node = node.children[c] ?: return null
        return node
    }
    fun contains(text: String) = follow(text)?.word == true
    fun startsWith(text: String) = follow(text)?.let { it.word || it.children.isNotEmpty() } == true
}

fun main() {
    val trie = Trie()
    trie.insert("apple")
    println(trie.startsWith("app"))
}
