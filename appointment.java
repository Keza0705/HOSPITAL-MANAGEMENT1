public class appointment implements Schedulable ,Payable{
    private Patient patient;
    private  Doctor doctor ;
    public appointment (Patient patient , Doctor doctor ){
        this.patient=patient;
        this.doctor=doctor;
    }
    public void schedule(String date ){
        System.out.println(patient.getName()+"-"+doctor.getName()+"on"+date);
    }
    public double calculateAmount(){
        return 75.0;
    }
}
