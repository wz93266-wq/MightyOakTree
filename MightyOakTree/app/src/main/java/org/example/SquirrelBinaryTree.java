package org.example;
class Node {
    Squirrel data;
    Node left;
    Node right;

    public Node(Squirrel data, Node left, Node right) {
        this.data = data;
        this.left = left;
        this.right = right;
    }

    public Node(Squirrel data) {
        this.data = data;
        this.left = null;
        this.right = null;
    }

    public void set_left(Node left_node) {
        this.left = left_node;
    }

    public void set_right(Node right_node) {
        this.right = right_node;
    }

    public Node left() {
        return this.left;
    }

    public Node right() {
        return this.right;
    }
}