public class SkipListNode {
    int key;
    double value1;
    double value2;
    int[][] intArray;
    double[][] doubleArray;
    SkipListNode[] forward;

    // Constructor for SkipListNode
    public SkipListNode(int key, double value1, double value2, int[][] intArray, double[][] doubleArray, int level) {
        this.key = key;
        this.value1 = value1;
        this.value2 = value2;
        this.intArray = intArray;
        this.doubleArray = doubleArray;
        this.forward = new SkipListNode[level + 1]; // Plus one for the 0th level
    }
}
