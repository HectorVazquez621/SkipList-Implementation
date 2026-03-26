import java.util.*;
import java.math.*;
import java.io.*;
import java.lang.*;
import java.util.Random;


public class SkipList {
    private static final int MAX_LEVEL = 5; // maximum number of layers
    private static final int MIN_SIZE = 250; // minimum size of the base layer

    private SkipListNode head;
    private int level;

    // Constructor for SkipList
    public SkipList() {
        this.head = new SkipListNode(-1, 0.0, 0.0, new int[3][3], new double[3][3], MAX_LEVEL); // Sentinel node
        this.level = 0;
    }

    // Randomly generate level for each node
    private int randomLevel() {
        int level = 0;
        Random rand = new Random();
        while (rand.nextInt(2) == 1 && level < MAX_LEVEL) {
            level++;
        }
        return level;
    }

    // Insert a new node with key, two double values, and 3x3 arrays
    public void insert(int key, double value1, double value2, int[][] intArray, double[][] doubleArray) {
        SkipListNode[] update = new SkipListNode[MAX_LEVEL + 1];
        SkipListNode current = head;

        // Find the position where the new value should be inserted
        for (int i = level; i >= 0; i--) {
            while (current.forward[i] != null && current.forward[i].key < key) {
                current = current.forward[i];
            }
            update[i] = current;
        }

        // Randomly decide the level of the new node
        int newLevel = randomLevel();

        if (newLevel > level) {
            for (int i = level + 1; i <= newLevel; i++) {
                update[i] = head;
            }
            level = newLevel;
        }

        // Create the new node with the given key and data
        SkipListNode newNode = new SkipListNode(key, value1, value2, intArray, doubleArray, newLevel);

        // Insert the new node into the skip list
        for (int i = 0; i <= newLevel; i++) {
            newNode.forward[i] = update[i].forward[i];
            update[i].forward[i] = newNode;
        }
    }

    // Search for a node by key
    public boolean search(int key) {
        SkipListNode current = head;
        for (int i = level; i >= 0; i--) {
            while (current.forward[i] != null && current.forward[i].key < key) {
                current = current.forward[i];
            }
        }
        current = current.forward[0];
        return current != null && current.key == key;
    }

    // Print the Skip List (Simplified version)
    public void print() {
        System.out.println("Skip List:");
        for (int i = level; i >= 0; i--) {
            SkipListNode current = head.forward[i];
            System.out.print("Level " + i + ": ");
            while (current != null) {
                // Print only the key, value1, value2, and a concise representation of arrays
                System.out.print("Key: " + current.key + " ");
                System.out.print("Value1: " + current.value1 + " ");
                System.out.print("Value2: " + current.value2 + " ");
                System.out.print("IntArray: " + conciseArrayString(current.intArray) + " ");
                System.out.print("DoubleArray: " + conciseArrayString(current.doubleArray) + " | ");
                current = current.forward[i];
            }
            System.out.println();
        }
    }

    // Helper method to convert 3x3 integer array to a concise string
    private String conciseArrayString(int[][] array) {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < 3; i++) {
            sb.append("[");
            for (int j = 0; j < 3; j++) {
                sb.append(array[i][j]);
                if (j < 2) sb.append(", ");
            }
            sb.append("]");
            if (i < 2) sb.append(", ");
        }
        sb.append("]");
        return sb.toString();
    }

    // Helper method to convert 3x3 double array to a concise string
    private String conciseArrayString(double[][] array) {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < 3; i++) {
            sb.append("[");
            for (int j = 0; j < 3; j++) {
                sb.append(String.format("%.1f", array[i][j])); // Rounded to 1 decimal place for simplicity
                if (j < 2) sb.append(", ");
            }
            sb.append("]");
            if (i < 2) sb.append(", ");
        }
        sb.append("]");
        return sb.toString();
    }
}

