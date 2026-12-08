// Do not modify this file!

class Task02Test02 {
    public static void main(String[] args) {
        ClassTestUtils.checkSuperclass(SmallKiosk.class, Kiosk.class);
        ClassTestUtils.checkConstructorImplPublic(SmallKiosk.class, new Class[] {String.class, String.class});
        ClassTestUtils.checkMethodInherited(SmallKiosk.class, "getLocation", new Class[] {});;
        ClassTestUtils.checkMethodInherited(SmallKiosk.class, "getManager", new Class[] {});;
        ClassTestUtils.checkMethodInherited(SmallKiosk.class, "getCashier", new Class[] {});;
        ClassTestUtils.checkFieldsPrivate(SmallKiosk.class);

        System.out.println("");

        ClassTestUtils.checkSuperclass(LargeKiosk.class, Kiosk.class);
        ClassTestUtils.checkConstructorImplPublic(LargeKiosk.class, new Class[] {String.class, String.class, String.class});
        ClassTestUtils.checkMethodInherited(LargeKiosk.class, "getLocation", new Class[] {});;
        ClassTestUtils.checkMethodInherited(LargeKiosk.class, "getManager", new Class[] {});;
        ClassTestUtils.checkMethodInherited(LargeKiosk.class, "getCashier", new Class[] {});;
        ClassTestUtils.checkFieldsPrivate(LargeKiosk.class);
    }
}
