class Solution {
    fun isValidSudoku(board: Array<CharArray>): Boolean {
    // Validate Row
        for (i in board.indices){
            var s = HashSet<Char>()
            for (j in 0 until 9) {
                var item = board[i][j]
                if (item == '.') {
                    continue
                }
                else if (s.contains(item)){
                    return false
                } else {
                    s.add(item)
                }
            }
        }
    // Validate Column
    for (i in board.indices){
        val s = HashSet<Char>()
        for (j in 0 until 9){
            val item  = board[j][i]
            if (item == '.') {
                continue
            }
            else if (s.contains(item)){
                return false
            } else {
                s.add(item)
            }
        }
    }

    // Validate Box
    for (box in 0 until 9){
        var s  = HashSet<Char>()
        var startRow = (box / 3) * 3
        val startCol = (box % 3) * 3
        for(i in startRow until startRow + 3){
            for (j in startCol until startCol + 3) {
                val item = board[i][j]
                if (item == '.') {
                    continue
                }
                else if (s.contains(item)){
                    return false
                } else {
                    s.add(item)
                }
            }
        }
    }

    return true
}
    fun isValidSudoku1(board: Array<CharArray>): Boolean {
        val row = HashMap<Int, MutableSet<Char>>()
        val col = HashMap<Int, MutableSet<Char>>()
        val squre = HashMap<Pair<Int, Int>, MutableSet<Char>>()
        for(r in 0 until 9){
            for(c in 0 until 9){
                var ch = board[r][c]
                if(ch == '.') continue

                val key = r/3 to c/3
                if (ch in row.getOrPut(r) { mutableSetOf() } || 
                    ch in col.getOrPut(c) { mutableSetOf() } ||
                    ch in squre.getOrPut(key) { mutableSetOf() }
                ) return false

                row.getValue(r).add(ch)
                col.getValue(c).add(ch)
                squre.getValue(key).add(ch)
            }
        }
        return true
    }
}
