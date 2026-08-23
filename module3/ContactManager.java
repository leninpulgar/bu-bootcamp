import java.util.*;

public class ContactManager {
    
    public static void main(String[] args) {

        HashMap<String, Contact> contacts = new HashMap<>();

        // Step 4: add contact here
        contacts.put("Ada Lovelace", new Contact("Ada Lovelace", "123-456-7890"));
        contacts.put("Bob", new Contact("Bob", "987-654-3210"));
        contacts.put("Charlie", new Contact("Charlie", "555-555-5555"));
        contacts.put("David", new Contact("David", "111-222-3333"));
        contacts.put("Eve", new Contact("Eve", "444-555-6666"));

        // Extra Optional: Takes a name and remove the contact from the HashMap
        String nameToRemove = "Bob";
        Contact removedContact = contacts.remove(nameToRemove);
        if (removedContact != null) {
            System.out.println("Removed contact: " + removedContact);
        } else {
            System.out.println("Contact not found for removal.");
        }

        // Step 5: look up a contact
        Contact foundContact = contacts.get("Ada Lovelace");
        // Contact foundContact = contacts.get("Bill Murphy"); //Not found example
        if (foundContact != null) {
            System.out.println("Found contact: " + foundContact);
        } else {
            System.out.println("Contact not found.");
        }

        // Step 6: print sorted list
        List<Contact> sorted = new ArrayList<>(contacts.values());
        sorted.sort( (a, b) -> a.getName().compareTo(b.getName()) );
        System.out.println("=== All Contacts ===");
        for (Contact c : sorted) {
            System.out.println(c);
        }

    }
}
