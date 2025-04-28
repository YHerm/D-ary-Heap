public class DHeap {

    private static final int MAX_SIZE = 1000;

    private final int[] heap;
    private int d;
    private int heapSize;

    public DHeap() {
        this.heap = new int[MAX_SIZE];
        buildDHeap();
    }

    private void buildDHeap() {
        System.out.println("enter d...");
        this.d = Util.scanInt();

        System.out.println("enter values: 1 2 3 ... 23");
        String input = Util.SCANNER.nextLine();

        String[] parts = input.split(" ");
        heapSize = parts.length;

        for (int i = 0; i < heapSize; i++) {
            heap[i] = Integer.parseInt(parts[i]);
        }

        int lastNonLeaf = (heapSize - 2) / d;
        for (int i = lastNonLeaf; i >= 0; i--) {
            heapifyDown(heap, i, d, heapSize);
        }
    }

    public void changeD() {
        System.out.println("Enter the new d...");
        d = Util.scanInt();

        int lastNonLeaf = (heapSize - 2) / d;
        for (int i = lastNonLeaf; i >= 0; i--) {
            heapifyDown(heap, i, d, heapSize);
        }
    }


    public void insert() {
        System.out.println("Enter number to insert...");
        int x = Util.scanInt();

        heap[heapSize] = x;
        heapifyUp(heap, heapSize, d);
        heapSize++;
    }

    public void extractMax() {
        heap[0] = heap[heapSize - 1];
        heapSize--;
        heapifyDown(heap, 0, d, heapSize);
    }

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


    private static void heapifyUp(int[] heap, int i, int d) {
        int fatherIndex = getFatherIndex(i, d);
        while (i > 0 && heap[i] > heap[fatherIndex]) {
            swap(heap, i, fatherIndex);
            i = fatherIndex;

            fatherIndex = getFatherIndex(i, d);
        }
    }

    private static void heapifyDown(int[] heap, int i, int d, int length) {
        int biggestSonIndex = getBiggestSonIndex(heap, getFirstSonIndex(i, d), d, length);
        while (biggestSonIndex != length && heap[i] < heap[biggestSonIndex]) {
            swap(heap, i, biggestSonIndex);
            i = biggestSonIndex;

            biggestSonIndex = getBiggestSonIndex(heap, getFirstSonIndex(i, d), d, length);
        }
    }

    private static void swap(int[] heap, int index1, int index2) {
        int value = heap[index1];
        heap[index1] = heap[index2];
        heap[index2] = value;
    }

    private static int getBiggestSonIndex(int[] heap, int firstSon, int d, int heapSize) {
        int maxI = firstSon;
        for (int i = firstSon + 1; i - firstSon < d && i < heapSize; i++) {
            if (heap[i] > heap[maxI]) {
                maxI = i;
            }
        }
        return maxI;
    }

    private static int getFatherIndex(int i, int d) {
        return i / d;
    }

    private static int getFirstSonIndex(int i, int d) {
        return d * i + 1;
    }

}
