import java.util.Scanner;

public class Main {

    public enum Action {

        BUILD_HEAP,
        CHANGE_D,
        EXTRACT_MAX,
        INSERT,
        PRINT,
        QUIT;

        public static final String ACTIONS_MENU = generateActionsMenu();

        private static String generateActionsMenu() {
            String actionsMenu = "";
            for (int i = 0; i < Action.values().length; i++) {
                actionsMenu += (i + 1) + ". " + Action.values()[i] + "\n";
            }
            return actionsMenu;
        }
    }


    public static void main(String... args) {
        startActionRequest();
    }

    /**
     * Starts the action request loop. This method handles the main flow
     * for checking if the heap is built or not, and processes the actions accordingly.
     */
    private static void startActionRequest() {
        DHeap heap = null;
        Action currentAction = getAction();

        while (currentAction != Action.QUIT) {
            if (heap == null) {
                heap = handleNullHeap(currentAction);
            }
            else {
                handleValidHeap(heap, currentAction);
            }
            currentAction = getAction();
        }
    }

    /**
     * Handles the case when the heap is not yet built.
     * If the action is to build a heap, it creates a new heap and prints it.
     * Otherwise, it prompts the user that a heap must be built first.
     */
    private static DHeap handleNullHeap(Action currentAction) {
        if (currentAction == Action.BUILD_HEAP) {
            DHeap heap = new DHeap();
            heap.print();
            return heap;
        }
        else {
            System.out.println("You must '" + Action.BUILD_HEAP + "' first!!!");
            return null;
        }
    }

    /**
     * Handles the case when the heap is already built.
     * This method processes the requested action, and calling the relevant action from the heap.
     * If the wanted action is to build a heap, this function won't let the user build a heap again and will print a message.
     */
    private static void handleValidHeap(DHeap heap, Action currentAction) {
        switch (currentAction) {
            case BUILD_HEAP -> System.out.println("You already built a heap...");
            case CHANGE_D -> heap.changeD();
            case EXTRACT_MAX -> heap.extractMax();
            case INSERT -> heap.insert();
            case PRINT -> heap.print();
        }
        heap.print();
    }

    /**
     * Handle the action request from the user, The function is making sure the given key is valid, else asking for a new key.
     */
    private static Action getAction() {
        int key = Util.scanIntWithMessage("Enter action number: \n" + Action.ACTIONS_MENU);

        while (key < 1 || key > Action.values().length) {
            key = Util.scanIntWithMessage("Didn't recognize the give key!!! Please enter a new key...");
        }

        return Action.values()[key - 1];
    }


    public static class DHeap {

        private static final int MAX_SIZE = 1000;
        private static final int MAX_VALUE = 9999;

        private final int[] heap;
        private int d;
        private int heapSize;

        public DHeap() {
            this.heap = new int[MAX_SIZE];
            buildDHeap();
        }

        /**
         * Builds the D-ary heap by scanning an array of values and setting up the heap.
         * This method first calls the `scanValidArray()` function to get the values from the user
         * and then invokes the `changeD()` method to adjust the heap's branching factor ('d').
         */
        private void buildDHeap() {
            boolean validInput = false;

            while (!validInput) {
                try {
                    scanValidArray();
                    validInput = true;
                }
                catch (Exception e) {
                    System.out.println("Invalid input! (please check for double spaces or non-int numbers).");
                }
            }
            changeD();
        }

        /**
         * Prompts the user to enter an array of values, validates the input, and stores
         * the valid values in the heap. It ensures that no more than 1000 values are accepted,
         * and that each value has at most 4 digits. Invalid values are ignored, and a counter
         * keeps track of how many values were ignored.
         * <p>
         * The heap size is adjusted based on the number of valid values entered.
         */
        private void scanValidArray() throws Exception {
            System.out.println(
                "Enter values with space inbetween: 1 2 3 ... 23. " +
                    "You can enter at most 1000 values (more values will be ignored). " +
                    "Each value should be at most 4 digits (values with more digits will be ignored). "
            );
            String input = Util.SCANNER.nextLine(); // String line contains all numbers with spaces in between.

            String[] parts = input.split(" "); // Array of the numbers as strings.
            // Set the heapSize the min value between the number of scanned numbers and max value allowed to enter.
            heapSize = Math.min(parts.length, MAX_SIZE);

            int ignoredValuesCounter = 0; // counter of non-valid values enter
            for (int i = 0; i < heapSize; i++) {
                int currentValue = Integer.parseInt(parts[i]);
                if (!isValid(currentValue)) {
                    ignoredValuesCounter++;
                }
                else {
                    heap[i - ignoredValuesCounter] = currentValue;
                }
            }
            heapSize -= ignoredValuesCounter; // adjust heapSize to ignore non-valid values.
        }

        /**
         * Prompts the user to enter a positive integer value for 'd'.
         * The method ensures that 'd' is a valid, positive integer before proceeding.
         * After getting a valid value for 'd', the heap is reconstructed with the new 'd' value
         * by calling `buildDHeapFromArray`.
         */
        public void changeD() {
            do {
                d = Util.scanIntWithMessage("Enter d... 'd' must be positive integer.");
            }
            while (d <= 0);

            buildDHeapFromArray(heap, d, heapSize);
        }

        /**
         * Inserts a new value into the heap after validating that the value has at most
         * 4 digits. The value is added to the heap array, and the heap property is restored
         * by calling `heapifyUp`, which ensures that the heap structure remains valid
         * after the insertion.
         * <p>
         * The heap size is incremented after the insertion.
         */
        public void insert() {
            int x;
            do {
                x = Util.scanIntWithMessage("Enter number to insert... The number must have at most 4 digits!");
            }
            while (!isValid(x));

            heap[heapSize] = x;
            heapifyUp(heap, heapSize, d);
            heapSize++;
        }

        /**
         * Removing the max value from the heap, then fixing the heap to keep its validity.
         * If the heap is empty, showing a message to the user and canceling.
         */
        public void extractMax() {
            if (heapSize < 1) {
                System.out.println("No elements to extract!!!");
                return;
            }
            heap[0] = heap[heapSize - 1];
            heapSize--;
            heapifyDown(heap, 0, d, heapSize);
        }

        /**
         * Prints the heap with separation between levels.
         * Example of d=2 heap: "9   8 7     4 5 2 1"
         */
        public void print() {
            int pointer = 0;
            int valuesOnCurrentLevel = 1;

            while (pointer < heapSize) {
                for (int i = 0; i < valuesOnCurrentLevel && pointer < heapSize; i++) {
                    System.out.print(heap[pointer] + " ");
                    pointer++;
                }

                System.out.print("      ");
                valuesOnCurrentLevel *= d;
            }

            System.out.println();
        }

        /**
         * Rebuilds a D-ary heap from an array of values, ensuring that the heap property
         * is maintained. The method performs a bottom-up heapification process, starting from
         * the last non-leaf node and applying the `heapifyDown` operation to each node to
         * restore the heap structure.
         */
        private static void buildDHeapFromArray(int[] heap, int d, int heapSize) {
            int lastNonLeaf = (heapSize - 2) / d;
            for (int i = lastNonLeaf; i >= 0; i--) {
                heapifyDown(heap, i, d, heapSize);
            }
        }

        /**
         * Gets an element in the heap, and moving it upwards until it's bigger than all of his sons.
         */
        private static void heapifyUp(int[] heap, int i, int d) {
            int fatherIndex = getFatherIndex(i, d);
            while (i > 0 && heap[i] > heap[fatherIndex]) {
                swap(heap, i, fatherIndex);
                i = fatherIndex;

                fatherIndex = getFatherIndex(i, d);
            }
        }

        /**
         * Gets an element in the heap, and moving it downwards until it's smaller than his father.
         */
        private static void heapifyDown(int[] heap, int i, int d, int length) {
            int biggestSonIndex = getBiggestSonIndex(heap, i, d, length);
            while (biggestSonIndex < length && heap[i] < heap[biggestSonIndex]) {
                swap(heap, i, biggestSonIndex);
                i = biggestSonIndex;

                biggestSonIndex = getBiggestSonIndex(heap, i, d, length);
            }
        }

        private static void swap(int[] heap, int index1, int index2) {
            int value = heap[index1];
            heap[index1] = heap[index2];
            heap[index2] = value;
        }

        /**
         * Gets a father index in the heap and returns the index of the son with the biggest value.
         */
        private static int getBiggestSonIndex(int[] heap, int fatherIndex, int d, int heapSize) {
            int firstSonIndex = getFirstSonIndex(fatherIndex, d);
            int maxI = firstSonIndex;
            for (int i = firstSonIndex + 1; i - firstSonIndex < d && i < heapSize; i++) {
                if (heap[i] > heap[maxI]) {
                    maxI = i;
                }
            }
            return maxI;
        }

        private static int getFatherIndex(int sonIndex, int d) {
            return sonIndex / d;
        }

        private static int getFirstSonIndex(int fatherIndex, int d) {
            return d * fatherIndex + 1;
        }

        /**
         * Returns if the given value is valid (in the permitted range).
         */
        private static boolean isValid(int value) {
            return value < MAX_VALUE && value > -MAX_VALUE;
        }

    }

    public static class Util {

        public static final Scanner SCANNER = new Scanner(System.in);

        /**
         * Scans an int and returns it. Makes sure the user entered an int, if not asking again for input.
         */
        public static int scanInt() {
            while (true) {
                try {
                    int num = Util.SCANNER.nextInt();
                    Util.SCANNER.nextLine(); // Clean the line for next scans
                    return num;
                }
                catch (Exception e) {
                    System.out.println("Please enter an int!!!");
                    Util.SCANNER.nextLine(); // Clear the bad input!
                }
            }
        }

        /**
         * Prints a given message, then scans an int and returns it.
         */
        public static int scanIntWithMessage(String msg) {
            System.out.println(msg);
            return scanInt();
        }

    }

}
