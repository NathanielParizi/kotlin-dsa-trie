object Tests {
    @JvmStatic
    fun main(args: Array<String>) {
        val t = Trie()
        check(!t.startsWith(""))
        t.insert("apple")
        check(t.startsWith("app") && !t.contains("app"))
        t.insert("app"); t.insert("")
        check(t.contains("app") && t.contains(""))
        println("Tests passed")
    }
}
