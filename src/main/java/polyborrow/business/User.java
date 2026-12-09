package polyborrow.business;

/** Compte enregistré et information de vérification du mot de passe. */
public record User(String identifier, String passwordHash) {}
