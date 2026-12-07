package form;

/**  */
public class Session {
    private static String username;
    private static String namaLengkap;

    public static void set(String user, String nama) {
        username = user;
        namaLengkap = nama;
    }

    public static void clear() {
        username = null;
        namaLengkap = null;
    }

    public static String getUsername()    { return username; }
    public static String getNamaLengkap() { return namaLengkap; }
}
