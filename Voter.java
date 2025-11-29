class InvalidVoterAgeException extends Exception{
    public InvalidVoterAgeException(String msg){
        super(msg);
    }
}
public class Voter {
    String voterId, name;
    int age;

    Voter(String voterId, String name, int age) throws InvalidVoterAgeException{
        if (age<18){
            throw new InvalidVoterAgeException("invalid age for voter");
        }
        this.age=age;
        this.voterId=voterId;
        this.name=name;
    }

    public static void main(String[] args){
        try {
            Voter v1= new Voter("V001","Akhilesh",21);
            System.out.println("Valid Age.");

            Voter v2= new Voter("V002","AK",17);
        }catch (InvalidVoterAgeException e){
            System.err.println("Voter creation error: "+e.getMessage());
        }
    }
}
