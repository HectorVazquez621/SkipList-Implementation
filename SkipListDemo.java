public class SkipListDemo {
    public static void main(String[] args) {
        SkipList skipList = new SkipList();

        // Test data for insertions
        int[][] intArray1 = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        double[][] doubleArray1 = {{1.0, 2.0, 3.0}, {4.0, 5.0, 6.0}, {7.0, 8.0, 9.0}};
        skipList.insert(1, 0.1, 0.2, intArray1, doubleArray1);

        int[][] intArray2 = {{10, 11, 12}, {13, 14, 15}, {16, 17, 18}};
        double[][] doubleArray2 = {{0.9, 1.8, 2.7}, {3.6, 4.5, 5.4}, {6.3, 7.2, 8.1}};
        skipList.insert(2, 0.3, 0.4, intArray2, doubleArray2);

        // Print the Skip List
        skipList.print();

        // Test search functionality
        System.out.println("Searching for key 1: " + (skipList.search(1) ? "Found" : "Not Found"));
        System.out.println("Searching for key 2: " + (skipList.search(2) ? "Found" : "Not Found"));
        System.out.println("Searching for key 3: " + (skipList.search(3) ? "Found" : "Not Found"));
    }
}
