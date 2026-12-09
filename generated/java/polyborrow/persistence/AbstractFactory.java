// Généré depuis uml/classes-login.puml
package polyborrow.persistence;



public abstract class AbstractFactory {
    private static AbstractFactory INSTANCE;
    public static AbstractFactory getFactory() { throw new UnsupportedOperationException(); }
    public abstract UserDAO createUserDAO();
}
