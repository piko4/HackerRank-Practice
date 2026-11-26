package javaDataStructures.Q1Stack;

//Implement a Stack class using an integer array and an integer top index.
//         Provide push(int), pop(), peek(), isEmpty(), isFull() and display() operations.

// Handle stack overflow and stack underflow conditions with suitable messages.
//         Demonstrate the implementation through a menu-driven main program.

// State the time complexity of push(), pop() and peek().

import java.util.Scanner;

public class StackDemo
{
    int[] stackarr;
    int topIdx = -1;

    StackDemo(int size)
    {
        stackarr = new int[size];
    }

    private void peek()
    {
        System.out.println("stack top is " + stackarr[topIdx]);
    }

    private void push(int n)
    {
        if (isFull()) {
            System.out.println("stack is full can't insert " + n);
            return;
        }

        if (isEmpty()) {
            stackarr[0] = n;
            topIdx++;
            System.out.println(n + " inserted");

        } else {
            stackarr[topIdx + 1] = n;
            System.out.println(n + " inserted");
            topIdx++;
        }

    }

    private void pop()
    {
        if (isEmpty()) {
            System.out.println("stack is already empty can't remove more");
            return;
        } else {
            System.out.println(stackarr[topIdx] + " popped");
            topIdx--;
        }
    }

    private boolean isEmpty()
    {
        return topIdx == -1;
    }

    private boolean isFull()
    {
        return topIdx == stackarr.length - 1;
    }

    private void display()
    {
        for (int i = 0; i <= topIdx; i++) {
            System.out.print(" " + stackarr[i]);
        }
        System.out.println(" <- top");
    }

    private void menu()
    {
        boolean exit = false;
        while (!exit) {
            System.out.println("1.push\n2.pop\n3.peek\n4.display\n5.exit");
            Scanner sc = new Scanner(System.in);
            int option = sc.nextInt();
            switch (option) {
                case 1:
                    int n = sc.nextInt();
                    this.push(n);
                    break;
                case 2:
                    this.pop();
                    break;
                case 3:
                    this.peek();
                    break;
                case 4:
                    this.display();
                    break;
                case 5:
                    exit = true;
                    break;

                default:
                    System.out.println("invalid output..");
                    break;
            }

        }
    }

    //    -------------------------main
    public static void main(String[] args)
    {
        StackDemo stack = new StackDemo(10);
        stack.menu();
    }


}
