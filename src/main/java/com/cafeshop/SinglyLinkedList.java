package com.cafeshop;
// Có 3 loại LinkedList
// 1. SinglyLinkedList - CSD201
// 2. DoublyLinkedList
// 3. CircularLinkedList


public class SinglyLinkedList {
    ListNode head;
    ListNode tail;
    int size;

    public SinglyLinkedList(){
        head = tail = null;
        size = 0;
    }

    public void addFirst(int data){
        ListNode newNode = new ListNode(data);
        // Th1: LL Null
        if(head == null){
            head = tail = newNode;
        } else { // Th2: LL not null
            newNode.next = head;
            head = newNode;
        }
        size++;
    }
// BTVN
    public void addLast(int data){

    }

}
