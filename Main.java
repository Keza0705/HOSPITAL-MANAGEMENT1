import java.util.concurrent.SynchronousQueue;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main (String[]args) {
        System.out.println("===HOSPITAL SYSTEM===");
        Patient john = new Patient("john", 35, "poo1");
        Doctor martin = new Doctor("martin", 45, "DOO1", "pneumology");
    Person[]everyone={john,martin};
    for (Person p:everyone){
        p.display();
    }
    martin.schedule("07/04/2026");
    appointment appt = new appointment(john,martin);
    appt.schedule("07/04/2026");
        System.out.println("patient cost:"+john.calculateAmount()+"ksh");
        System.out.println("doctor salary:"+martin.salary()+"ksh");
    }


}