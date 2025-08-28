package br.com.zanelato.blacklist.strategy;

public interface BlacklistChecker {

    boolean isBlocked(String cpf);

}
