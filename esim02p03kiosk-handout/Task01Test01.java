// Do not modify this file!

class Task01Test01 {
    public static void main(String[] args) {
        ClassTestUtils.checkClassAbstract(Kiosk.class);
        ClassTestUtils.checkConstructorImplPublic(Kiosk.class, new Class[] {String.class, String.class, String.class});
        ClassTestUtils.checkMethodImplPublic(Kiosk.class, "getLocation", new Class[] {});
        ClassTestUtils.checkMethodImplPublic(Kiosk.class, "getManager", new Class[] {});
        ClassTestUtils.checkMethodImplPublic(Kiosk.class, "getCashier", new Class[] {});
        ClassTestUtils.checkFieldsPrivate(Kiosk.class);
    }
}
