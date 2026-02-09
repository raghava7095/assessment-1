import test.PackageTest;
import com.company.hr.Employee;
public class TestPackage{
    public static void main(){
        PackageTest pt = new PackageTest();
        System.out.println(pt.a + " " + pt.b);
        pt.hi();
        pt.hello();
        Employee e = new Employee();
        e.work();
    }
}