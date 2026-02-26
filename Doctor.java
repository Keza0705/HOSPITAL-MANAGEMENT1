public class Doctor extends employees implements Schedulable{
    private final String specialty;
    public Doctor(String name,int age,String id, String specialty){
        super (name,age,id);
        this.specialty=specialty;
    }
    public void display (){
        System.out.println("DOCTOR :"+getName()+"("+specialty+")");
    }

    @Override
    public double salary() {
        return 5000;
    }
    public void schedule (String date){
        System.out.println(getName()+"available on "+date);
    }
}
