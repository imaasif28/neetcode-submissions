class Solution {
    fun groupAnagrams(strs: Array<String>): List<List<String>> {
    // val resultList = mutableListOf(listOf<String>())

    val hashMap = hashMapOf<String, MutableList<String>>()
    when (strs.size) {
        0 -> return listOf(listOf(""))
        1 -> return  listOf(listOf(strs[0])) 
    }

    strs.forEach { str->
        val count = IntArray(26)
        for(s in str) {
            count[s - 'a']++
        }

        val sb = StringBuilder("")
        for (i in 0 until 26){
            sb.append("#")
            sb.append(count[i])
        }
        val key = sb.toString()
        if (!hashMap.containsKey(key)) {
                hashMap[key] = mutableListOf()
            }
        hashMap[key]?.add(str)
    }
    return hashMap.values.map { it.toList() }
    }
}
