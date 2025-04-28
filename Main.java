public class Main {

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

}
