public class Main {

    public static void main(String... args) {
        DHeap heap = null;
        Action action = getAction();

        while (action != Action.QUIT) {
            if (heap == null) {
                if (action == Action.BUILD_HEAP) {
                    heap = new DHeap();
                    heap.print();
                } else {
                    System.out.println("You must '" + Action.BUILD_HEAP + "' first!!!");
                }
            }
            else {
                switch (action) {
                    case CHANGE_D -> heap.changeD();
                    case EXTRACT_MAX -> heap.extractMax();
                    case INSERT -> heap.insert();
                    case PRINT -> heap.print();
                }
                heap.print();
            }

            action = getAction();
        }
    }

    private static Action getAction() {
        System.out.println("Enter action number: \n" + Action.ACTIONS_MENU);
        int key = Util.scanInt();

        while (key < 1 || key > Action.values().length) {
            System.out.println("Didn't recognize the give key!!! Please enter a new key...");
            key = Util.scanInt();
        }

        return Action.values()[key - 1];
    }

}
