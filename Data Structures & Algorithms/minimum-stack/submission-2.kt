class MinStack() {

    var stack = Stack<Int>()
    var minStack = Stack<Int>()

    fun push(x: Int) {
        stack.push(x)
        if (minStack.isEmpty() || x <= minStack.peek()){
            minStack.push(x)
        }
    }
    fun pop() {
        var popped = minStack.pop()
        if (popped == minStack.peek()) {
            minStack.pop()
        }
    }

    fun top(): Int {
        return stack.peek()
    }
    fun getMin(): Int {
        return minStack.peek()
    }
}