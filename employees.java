public abstract class employees extends Person{
    private String id;
    public employees (String name,int age, String id ){
        super(name,age);
        this.id=id;
    }
    public String getId(){return id;}

    public abstract double salary();
}
