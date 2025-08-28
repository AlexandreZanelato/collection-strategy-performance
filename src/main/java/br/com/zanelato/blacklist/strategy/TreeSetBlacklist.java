package br.com.zanelato.blacklist.strategy;

import java.util.Set;
import java.util.TreeSet;

public class TreeSetBlacklist implements BlacklistChecker {

    private final Set<String> blacklist = new TreeSet<>();

    public TreeSetBlacklist() {
        for (int i = 0; i < 6000; i++) {
            blacklist.add(String.format("%011d", i));
        }
    }

    @Override
    public boolean isBlocked(final String cpf) {
        return blacklist.contains(cpf);
    }

}
