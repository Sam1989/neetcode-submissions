class Solution {
    fun isPalindrome(s: String): Boolean {
        var left = 0
        var right = s.length - 1
        while(left < right) {
            while (!s[left].isLetterOrDigit()) left++
            while (!s[right].isLetterOrDigit()) right--

            if(s[left].lowercaseChar() != s[right].lowercaseChar()) return false

            left++
            right--
        }
        return true
    }
}
