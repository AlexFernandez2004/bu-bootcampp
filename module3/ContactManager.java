import java.util.*;

public class ContactManager {

    public static void main(String[] args) {

        HashMap<String, Contact> contacts = new HashMap<>();

        // Step 4: add contacts here
        contacts.put("Ada Lovelace", new Contact("Ada Lovelace", "+1 617 555 0101"));
        contacts.put("Grace Hopper", new Contact("Grace Hopper", "+1 212 555 0142"));
        contacts.put("Alan Turing", new Contact("Alan Turing", "+44 20 7946 0958"));
        contacts.put("Linus Torvalds", new Contact("Linus Torvalds", "+1 503 555 0177"));
        contacts.put("Katherine Johnson", new Contact("Katherine Johnson", "+1 757 555 0123"));
        contacts.put("Dennis Ritchie", new Contact("Dennis Ritchie", "+1 908 555 0166"));

        // Step 5: look up a contact
        System.out.println("=== Lookup ===");
        lookup(contacts, "Ada Lovelace");
        lookup(contacts, "Charles Babbage");
        System.out.println();

        // Step 6: print sorted list
        ArrayList<Contact> sorted = new ArrayList<>(contacts.values());
        sorted.sort((a, b) -> a.getName().compareTo(b.getName()));

        System.out.println("=== All Contacts ===");
        for (Contact c : sorted) {
            System.out.println(c);
        }
    }

    private static void lookup(HashMap<String, Contact> contacts, String name) {
        Contact found = contacts.get(name);
        System.out.print("Searching for \"" + name + "\": ");
        if (found == null) {
            System.out.println("Contact not found.");
        } else {
            System.out.println(found);
        }
    }
}
