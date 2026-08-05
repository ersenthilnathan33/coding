class MinStack {
    // Custom Node structure to hold value and running minimum
    private class Node {
        int val;
        int min;
        Node next;

        Node(int val, int min, Node next) {
            this.val = val;
            this.min = min;
            this.next = next;
        }
    }

    private Node head; // Acts as the top of the stack

    public MinStack() {
        head = null;
    }
    
    public void push(int val) {
        if (head == null) {
            // First node: it is naturally its own minimum
            head = new Node(val, val, null);
        } else {
            // Calculate the minimum between the new value and the previous head's minimum
            int currentMin = Math.min(val, head.min);
            // Insert the new node at the front (top of the stack)
            head = new Node(val, currentMin, head);
        }
    }
    
    public void pop() {
        if (head != null) {
            head = head.next; // Move head pointer down to the next node
        }
    }
    
    public int top() {
        return head.val;
    }
    
    public int getMin() {
        return head.min;
    }
}