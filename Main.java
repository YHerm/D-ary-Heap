public class Main {

    public static void main(String... args) {
        startActionRequest();
    }

    private static void startActionRequest() {
        DHeap heap = null;
        Action currentAction = getAction();

        while (currentAction != Action.QUIT) {
            if (heap == null) {
                heap = handleNullHeap(currentAction);
            } else {
                handleValidHeap(heap, currentAction);
            }
            currentAction = getAction();
        }
    }

    private static DHeap handleNullHeap(Action currentAction) {
        if (currentAction == Action.BUILD_HEAP) {
            DHeap heap = new DHeap();
            heap.print();
            return heap;
        } else {
            System.out.println("You must '" + Action.BUILD_HEAP + "' first!!!");
            return null;
        }
    }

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

    private static Action getAction() {
        int key = Util.scanIntWithMessage("Enter action number: \n" + Action.ACTIONS_MENU);

        while (key < 1 || key > Action.values().length) {
            key = Util.scanIntWithMessage("Didn't recognize the give key!!! Please enter a new key...");
        }

        return Action.values()[key - 1];
    }

}
