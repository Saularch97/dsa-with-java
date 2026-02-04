public class User {
    private AccessLevel accessLevel;
    public boolean canEdit() { return accessLevel.canEdit(); }
}


enum AccessLevel {
    ADMIN {
        @Override public boolean canEdit() {
            return  true;
        }
    },
    GUEST {
        @Override public boolean canEdit() {
            return  false;
        }
    };

    public abstract boolean canEdit();
}