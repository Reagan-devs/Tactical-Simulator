/**
 * PROBLEM STATEMENT:
 * 
 * An advanced tactical game studio is developing an autonomous simulation
 * engine
 * to model high-stakes combat mechanics driven by a strict resource-management
 * economy.
 * 
 * Each entity within the simulation possesses a designated character ID, a
 * current
 * elemental affinity state, and a critical, non-renewable lifespan attribute
 * (tracked
 * in precise temporal units) that must be securely encapsulated. While all
 * entities
 * experience a constant, real-time background temporal decay, the specific
 * payload
 * execution, damage multipliers, and lifespan penalties differ depending on the
 * active
 * elemental state of the entity.
 * 
 * 1. Create an abstract class named CombatEntity that encapsulates entity
 * details,
 * tracks remaining lifespan, and provides a method for executing standard time
 * decay updates.
 * 2. Include an abstract method for executing an elemental overdrive state.
 * 3. Create a concrete subclass named VanguardEntity that inherits from
 * CombatEntity
 * and implements the abstract overdrive execution method, applying a high
 * damage
 * multiplier while exponentially accelerating the passive lifespan decay rate.
 * 4. Create an executable main class to instantiate an entity object,
 * demonstrate a
 * standard temporal tick, and trigger an elemental overdrive state to calculate
 * the
 * resulting lifespan risk.
 */

abstract class CombatEntity {
    private String characterID;
    private String AffinityState;
    private double lifespan;

    public CombatEntity(String characterID, String affinityState, double lifespan) {
        this.characterID = characterID;
        this.AffinityState = affinityState;
        this.lifespan = Math.max(0.0, lifespan); // Fixed duplicate assignment
    }

    public void timeDecay() {
        reduceLifespan(1.0);
    }

    protected void reduceLifespan(double units) {
        if (units > 0) {
            this.lifespan = Math.max(0.0, this.lifespan - units);
            System.out.printf("[SYSTEM] Lifespan reduced by %.2f units. Remaining lifespan: %.2f%n", units,
                    this.lifespan);
        }
    }

    public abstract void overdriveState();

    public String getCharacterID() {
        return characterID;
    }

    public String getAffinityState() {
        return AffinityState;
    }

    public double getLifespan() {
        return lifespan;
    }
}

class VanguardEntity extends CombatEntity {
    public VanguardEntity(String characterID, String affinityState, double lifespan) {
        super(characterID, affinityState, lifespan);
    }

    @Override
    public void overdriveState() {
        System.out.println("\n>>> Activating overdrive state for VanguardEntity. <<<");

        double damageMultiplier = 2.0;
        double decayRate = 2.0;
        double decayPenalty = Math.pow(decayRate, 3);

        System.out.println("Damage multiplier applied: " + damageMultiplier + "x");
        System.out.println("Lifespan Decay Rate Exponentially Accelerated!");

        reduceLifespan(decayPenalty);
    }
}

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Tactical Simulation: Combat Entity Lifecycle ===\n");

        VanguardEntity vanguard = new VanguardEntity("Vanguard001", "Fire", 146);
        System.out.println("Initial lifespan: " + vanguard.getLifespan());

        System.out.println("\n--- Testing Standard Temporal Tick ---");
        vanguard.timeDecay();

        System.out.println("\n--- Testing High-Stakes Overdrive Execution ---");
        vanguard.overdriveState();

        System.out.println("\nFinal Verified Entity Lifespan: " + vanguard.getLifespan());
        System.out.println("\n=== Simulation Complete ===");
    }
}