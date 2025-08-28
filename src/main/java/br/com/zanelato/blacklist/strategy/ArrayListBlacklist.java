package br.com.zanelato.blacklist.strategy;

import java.util.ArrayList;
import java.util.List;

public class ArrayListBlacklist implements BlacklistChecker {

    private final List<String> blacklist = new ArrayList<>();

    public ArrayListBlacklist() {
        for (int i = 0; i < 6000; i++) {
            blacklist.add(String.format("%011d", i));
        }
    }

    @Override
    public boolean isBlocked(final String cpf) {
        return blacklist.contains(cpf);
    }
}
