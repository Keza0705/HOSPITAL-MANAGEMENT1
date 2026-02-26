public class Patient extends Person implements Payable {
    private String PatientNumber;
    public Patient(String name, int age , String PatientNumber){
        super (name,age);
        this.PatientNumber=PatientNumber;
    }
    public void display(){
        System.out.println("PATIENT:"+getName()+"("+PatientNumber+")");
    }
    public double calculateAmount(){
        return 50.0;
    }
}
