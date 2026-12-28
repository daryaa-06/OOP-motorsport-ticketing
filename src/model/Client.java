package model;

public class Client {
    private String nume;
    private boolean student;

    public Client(String nume, boolean student){
        this.nume=nume;
        this.student=student;
    }

    public void setStudent(boolean student) {
        this.student = student;
    }
    public String getNume(){
        return nume;
    }

    public boolean isStudent() {
        return student;
    }
}
