public class Main {

    public static void main(String... args) {
        DHeap heap = null;
        Action action = getAction();

        while (action != Action.QUIT) {
            switch (action) {
                case BUILD_HEAP -> heap = new DHeap();
                case CHANGE_D -> System.out.println("none");
                case EXTRACT_MAX -> heap.extractMax();
                case INSERT -> heap.insert();
                case PRINT -> heap.print();
            }
            if (heap != null) {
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
