package dao;


public class ProfileDao {
    private static ProfileDao instance;

    private ProfileDao() {}

    public static ProfileDao getInstance() {
        if (instance == null) {
            instance = new ProfileDao();
        }
        return instance;
    }
}
