package br.com.zanelato.blacklist.strategy;

public class BlacklistFactory {

    private BlacklistFactory() {
    }

    public static BlacklistChecker create(String strategy) {
        return switch (strategy.toLowerCase()) {
            case "hashset" -> new HashSetBlacklist();
            case "arraylist" -> new ArrayListBlacklist();
            case "treeset" -> new TreeSetBlacklist();
            default -> throw new IllegalArgumentException("Strategy sem implementacao: " + strategy);
        };
    }

}
