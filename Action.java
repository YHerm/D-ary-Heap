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
