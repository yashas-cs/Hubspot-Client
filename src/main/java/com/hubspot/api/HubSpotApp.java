package com.hubspot.api;

import com.hubspot.api.client.HubSpotClient;
import com.hubspot.api.model.Contact;
import com.hubspot.api.util.ResponsePrinter;

import java.io.IOException;
import java.util.List;

public class HubSpotApp {

    public static void main(String[] args) {
        HubSpotClient client = new HubSpotClient();

        try {
            System.out.println("\n=== 1. GET Contacts (limit: 5) ===\n");
            List<Contact> contacts = client.getContacts(5);
            ResponsePrinter.printContactList(contacts);
            System.out.println("Total returned: " + contacts.size());

            if (!contacts.isEmpty()) {
                String firstId = contacts.get(0).getId();
                System.out.println("\n=== 2. GET Contact by ID: " + firstId + " ===\n");
                Contact single = client.getContactById(firstId);
                ResponsePrinter.printContact(single);
            }

            System.out.println("\n=== 3. POST Create Contact ===\n");

            Contact created = client.createContact(
                    "Yashas",
                    "Yadav",
                    "yashas.yadav." + System.currentTimeMillis() + "@example.com",
                    "1234567890",
                    "CS",
                    "SE Intern"
            );

            System.out.println("Contact created successfully:");
            ResponsePrinter.printContact(created);

            System.out.println("\n=== Done ===\n");

        } catch (IOException e) {
            System.err.println("Request failed: " + e.getMessage());
            System.exit(1);
        }
    }
}
