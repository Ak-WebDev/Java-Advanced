class AgeNotWithinRangeException extends Exception {
    public AgeNotWithinRangeException(String msg) {
        super(msg);
    }
}
    class NameNotValidException extends Exception {
        public NameNotValidException(String msg) {
            super(msg);
        }
    }

public class Student{
    int rollNo,age;
    String name, course;

    //Initialising through constructor
    Student(String name, int age, int rollNo, String course) throws AgeNotWithinRangeException,
            NameNotValidException {
        validateName(name);
        this.name=name;
        validateAge(age);
        this.age=age;
        this.rollNo=rollNo;
        this.course=course;
    }

    private void validateAge(int age) throws AgeNotWithinRangeException{
        if(age<15 || age>21){
            throw new AgeNotWithinRangeException("Age"+" "+age+" not within range");
        }
    }

    private void validateName(String name) throws NameNotValidException {
        if(name == null || name.trim().isEmpty()){
            throw new NameNotValidException("Name cannot be empty");
        }
        if (!name.matches("[A-Za-z ]+")){
            throw new NameNotValidException("Invalid characters in name "+name);
        }
    }

    public static void main(String[] args){
        try {
            Student validName= new Student("Akhilesh", 21, 153,"BCA");
            System.out.println("Valid name"+ validName);

            Student invalidName= new Student("Akhilesh#12", 21, 111, "CSE");
        }catch (AgeNotWithinRangeException|NameNotValidException exception){
            System.err.println("Student creation error: "+exception.getMessage());
        }

        try {
            Student invalidAge= new Student("asd", 23,121,"EEE");
        } catch (AgeNotWithinRangeException|NameNotValidException exception) {
            System.err.println("Invalid age: "+exception.getMessage());
        }
    }
}