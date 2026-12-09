package pirate.config;

public record GameConfig(
        int gameDays,
        StartingResources startingResources,
        ResourceLimits resourceLimits,
        MarketSettings market,
        ActionSettings actions,
        RaidSettings raid,
        NavySettings navy,
        UpkeepSettings upkeep,
        EventSettings events,
        WinConditions winConditions
) 
{
    public GameConfig {
        if (gameDays < 1) {
            throw new IllegalArgumentException("gameDays must be positive");
        }
        if (startingResources == null || resourceLimits == null || market == null
                || actions == null || raid == null || navy == null || upkeep == null
                || events == null || winConditions == null) {
            throw new IllegalArgumentException("Game configuration sections cannot be null");
        }
    }

    public static GameConfig standard() {
        return new GameConfig(
                30,
                new StartingResources(200.0, 0, 40, 10, 100, 0),
                new ResourceLimits(60, 100, 20, 100, 100),
                new MarketSettings(8, 1.2, 0.01, 3, 2, 0.5),
                new ActionSettings(80, 5, 50, 40, 25, 50, 2, 50, 15),
                new RaidSettings(5, 0.50, 0.02, 20, 30, 5, 20, 2, 15, 10),
                new NavySettings(30, 60, 1, 2, 3, 15, 30, 0.20, 15, 1, 5),
                new UpkeepSettings(0.20, 0.50, 2, 1),
                new EventSettings(0.40, 3, 2, 2, 2, 2, 15, 1, 50, 0.5, 0.15),
                new WinConditions(1000.0, 500.0)
        );
    }

    public record StartingResources(double gold, int cargo, int provisions,
                                    int crew, int hull, int notoriety) { }

    public record ResourceLimits(int maxCargo, int maxProvisions, int maxCrew,
                                 int maxHull, int maxNotoriety) { }

    public record MarketSettings(int baseCargoPrice, double baseCargoMultiplier,
                                 double cargoSalePenalty, int cargoLookbackDays,
                                 int provisionsPrice, double fairDiscount) { }

    public record ActionSettings(int sellNotorietyLimit, int sellNotorietyReduction,
                                 int buyNotorietyLimit, int repairCost,
                                 int repairHullRestore, int hireCost, int hireCrewIncrease,
                                 int hireNotorietyLimit, int hideNotorietyReduction) { }

    public record RaidSettings(int minimumCrew, double baseSuccessChance,
                               double crewSuccessBonus, int minimumLoot, int maximumLoot,
                               int successHullDamage, int failureHullDamage,
                               int failureCrewLoss, int successNotorietyIncrease,
                               int failureNotorietyIncrease) { }

    public record NavySettings(int patrolNotorietyThreshold,
                               int pursuitNotorietyThreshold,
                               int calmMaximumRaids, int patrolMinimumRaids,
                               int pursuitMinimumRaids, int patrolRaidPenalty,
                               int pursuitRaidPenalty, double pursuitAttackChance,
                               int fleetHullDamage, int fleetCrewLoss,
                               int historyDays) { }

    public record UpkeepSettings(double provisionsPerCrew,
                                 double wagePerCrew,
                                 int starvationCrewLoss,
                                 int desertionCrewLoss) { }

    public record EventSettings(double dailyEventChance,
                                int stormWeight, int diseaseWeight,
                                int treasureWeight, int fairWeight,
                                int largeConvoyWeight, int stormHullDamage,
                                int diseaseCrewLoss, int treasureGold,
                                double fairDiscount, double largeConvoyRaidBonus) { }

    public record WinConditions(double victoryGold, double drawGold) { }
}
