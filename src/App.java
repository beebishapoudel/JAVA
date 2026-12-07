import period1.OS;
import period2.DBMS;
public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Hello, World!");
        System.out.println("Hello,World!");
        OS os = new OS();
        DBMS dbms = new DBMS();

        System.out.println("OS teacher name" + os.teacherName);
        System.out.println("DBMS teachername " +dbms.teacherName);
    }
}
