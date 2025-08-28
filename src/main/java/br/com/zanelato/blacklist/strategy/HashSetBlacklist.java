package br.com.zanelato.blacklist.strategy;

import java.util.HashSet;
import java.util.Set;

public class HashSetBlacklist implements BlacklistChecker {

    private final Set<String> blacklist = new HashSet<>();

    public HashSetBlacklist() {
        for (int i = 0; i < 6000; i++) {
            blacklist.add(String.format("%011d", i));
        }
    }

    @Override
    public boolean isBlocked(final String cpf) {
        return blacklist.contains(cpf);
    }

}
