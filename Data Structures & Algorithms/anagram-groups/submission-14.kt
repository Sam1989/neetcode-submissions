class Solution {
    fun groupAnagrams(strs: Array<String>): List<List<String>> {
        var map = HashMap<String, MutableList<String>>()
        for (str in strs) {
            var key = getFrequencyKey(str)
            map.getOrPut(key, {mutableListOf()}).add(str)
        }
        return map.values.toList()
    }

    fun getFrequencyKey(str: String) : String {
        val count = IntArray(26)
        for (ch in str) {
            count[ch - 'a'] ++
        }
        return count.joinToString(",")
    }
}
