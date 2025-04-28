import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class DHeap {

    private static final int MAX_SIZE = 1000;
    private static final Scanner scanner = new Scanner(System.in);

    private final int[] heap;
    private int d;
    private int heapSize;

    public DHeap() {
        this.heap = new int[MAX_SIZE];

        System.out.println("enter d...");
        this.d = scanner.nextInt();
        scanner.nextLine();

        System.out.println("enter values: 1 2 3 ... 23");
        String input = scanner.nextLine();

        String[] parts = input.split(" ");

        heapSize = parts.length;
        for (int i = 0; i < heapSize; i++) {
            heap[i] = Integer.parseInt(parts[i]);
            minHeapify(heap, i, d);
        }

        printDHeap();
    }

    private void minHeapify(int[] heap, int i, int d) {
        while (i != 0) {
            if (heap[i] > heap[i / d]) {
                int value = heap[i];
                heap[i] = heap[i / d];
                heap[i / d] = value;
                i /= d;
            } else {
                return;
            }
        }
    }

    public void printDHeap() {
        int pointer = 0;
        int pow = 0;
        while(pointer < heapSize) {
            for (int i = 0; i < Math.pow(d, pow); i++) {
                System.out.print(heap[pointer] + " ");
                pointer++;
                if (pointer == heapSize) {
                    return;
                }
            }
            System.out.print("      ");
            pow++;
        }
    }

    public static void main(String... rgs) {
        new DHeap();
    }

}
