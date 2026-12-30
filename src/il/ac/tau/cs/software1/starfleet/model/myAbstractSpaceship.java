package il.ac.tau.cs.software1.starfleet.model;
import java.util.Set;
import java.util.Objects;

public abstract class myAbstractSpaceship implements Spaceship {
    private String name;
    private int commissionYear;
    private float maximalSpeed;
    private Set<? extends CrewMember> crewMembers;

    public myAbstractSpaceship(String name, int commissionYear, float maximalSpeed, Set<? extends CrewMember> crewMembers) {
        this.name = name;
        this.commissionYear = commissionYear;
        this.maximalSpeed = maximalSpeed;
        this.crewMembers = crewMembers;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public int getCommissionYear() {
        return commissionYear;
    }

    @Override
    public float getMaximalSpeed() {
        return maximalSpeed;
    }

    @Override
    public int getFirePower() {
        return 10;
    }

    @Override
    public Set<? extends CrewMember> getCrewMembers() {
        return crewMembers;
    }
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj instanceof Spaceship) {
            Spaceship other = (Spaceship) obj;
            return Objects.equals(this.name, other.getName());
        }
        return false;
    }
    @Override
    public int hashCode() {
        return Objects.hash(this.name);
}
@Override
    public String toString() {
        return getClass().getSimpleName() + "\n" + "\tName=" + getName() + "\n"
            + "\tCommissionYear=" + getCommissionYear() + "\n"
            + "\tMaximalSpeed=" + getMaximalSpeed() + "\n"
            + "\tFirePower=" + getFirePower() + "\n"
            + "\tCrewMembers=" + getCrewMembers().size() + "\n"
            + "\tAnnualMaintenanceCost=" + getAnnualMaintenanceCost();
    }
}
