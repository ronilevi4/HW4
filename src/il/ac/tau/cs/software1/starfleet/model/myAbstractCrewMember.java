package il.ac.tau.cs.software1.starfleet.model;
import java.util.Objects;

public abstract class myAbstractCrewMember implements CrewMember {

    private String name;
    private int age;
    private int yearsInService;

    public myAbstractCrewMember(String name, int age, int yearsInService) {
        this.name = name;
        this.age = age;
        this.yearsInService = yearsInService;
    }
    @Override
    public String getName() {
        return name;
    }

    @Override
    public int getAge() {
        return age;
    }

    @Override
    public int getYearsInService() {
        return yearsInService;
    }

    @Override
    public boolean equals(Object ogj) {
        if (this == ogj) return true;
        if (!(ogj instanceof CrewMember)) return false;
        CrewMember other = (CrewMember) ogj;
        return Objects.equals(this.name, other.getName());
    }
    @Override
    public int hashCode() {
        return Objects.hash(name);
    }
    
}
