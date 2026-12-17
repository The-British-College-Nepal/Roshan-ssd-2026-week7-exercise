
package furthercollections;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/**
 * An email storage class using a Set to guarantee uniqueness.
 *
 * @author mdixon
 */
public class EmailStore {

    /**
     * A Set of unique email addresses.
     */
    private final Set<String> emailAddresses = new HashSet<>();

    /**
     * Adds an email address to the store.
     *
     * @param email the email address to add
     * @return true if added successfully, false if null, blank,
     *         or already exists
     */
    public boolean addEmail(String email) {

        // Reject null or blank email addresses
        if (email == null || email.trim().isEmpty()) {
            return false;
        }

        // HashSet prevents duplicate email addresses
        return emailAddresses.add(email);
    }

    /**
     * Checks whether an email address exists in the store.
     *
     * @param email the email address to check
     * @return true if the email exists, otherwise false
     */
    public boolean hasEmail(String email) {
        return emailAddresses.contains(email);
    }

    /**
     * Returns an unmodifiable view of the stored email addresses.
     *
     * @return an unmodifiable Set of email addresses
     */
    public Set<String> getEmailAddresses() {
        return Collections.unmodifiableSet(emailAddresses);
    }

    /**
     * Displays all stored email addresses.
     */
    public void displayEmails() {

        System.out.println(
                "\nStored email addresses :\n----------------------\n"
        );

        for (String email : emailAddresses) {
            System.out.println(email);
        }
    }
}
