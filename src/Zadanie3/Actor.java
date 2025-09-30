package Zadanie3;
import java.util.Objects;

public class Actor {
    String firstName;
    String lastName;

    public Actor(String firstName,String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
    }
    @Override
    public boolean equals(Object object) {
        if (object == this){
            return true;
        }
        if (object == null || getClass() != object.getClass()){
            return false;
        }
        Actor actor = (Actor) object;
        return Objects.equals(firstName, actor.firstName) && Objects.equals(lastName, actor.lastName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(firstName, lastName);
    }
}
