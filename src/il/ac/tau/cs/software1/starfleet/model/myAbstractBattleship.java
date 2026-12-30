package il.ac.tau.cs.software1.starfleet.model;
import java.util.Set;
import java.util.List; 

public abstract class myAbstractBattleship extends myAbstractSpaceship{
    private List<Weapon> weapons;

    public myAbstractBattleship(String name, int commissionYear, float maximalSpeed, Set<? extends CrewMember> crewMembers, List<Weapon> weapons) {
        super(name, commissionYear, maximalSpeed, crewMembers);
        this.weapons = weapons;
    
    }
    public List<Weapon> getWeapon() {
        return weapons;
    }
    @Override
    public int getFirePower() {
        int totalFirePower = super.getFirePower();
        for (Weapon weapon : weapons) {
            totalFirePower += weapon.getFirePower();
        }
        return totalFirePower;
    }
    protected int getWeaponsMaintenanceCost() {
        int totalCost = 0;
        for (Weapon w : weapons) {
            totalCost += w.getAnnualMaintenanceCost();
        }
        return totalCost;
    }
    @Override
    public String toString() {
        return super.toString() + "\n"
			+ "\tWeaponArray=" + getWeapon();
    }
}
