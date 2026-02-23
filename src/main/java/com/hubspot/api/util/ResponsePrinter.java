package com.hubspot.api.util;

import com.hubspot.api.model.Contact;
import com.hubspot.api.model.ContactProperties;

import java.util.List;

public class ResponsePrinter {

    private static final String LINE = "─".repeat(55);

    public static void printContactList(List<Contact> contacts) {
        System.out.println(LINE);
        System.out.printf("%-8s %-20s %-25s%n", "ID", "NAME", "EMAIL");
        System.out.println(LINE);

        if (contacts == null || contacts.isEmpty()) {
            System.out.println("  No contacts found.");
        } else {
            for (Contact c : contacts) {
                ContactProperties p = c.getProperties();
                String name  = p != null ? trim(p.getFirstname()) + " " + trim(p.getLastname()) : "";
                String email = p != null ? trim(p.getEmail()) : "";
                System.out.printf("%-8s %-20s %-25s%n",
                        trim(c.getId()), trim(name), trim(email));
            }
        }
        System.out.println(LINE);
    }

    public static void printContact(Contact c) {
        if (c == null) {
            System.out.println("  Contact not found.");
            return;
        }
        ContactProperties p = c.getProperties();
        System.out.println(LINE);
        System.out.println("  ID        : " + trim(c.getId()));
        if (p != null) {
            System.out.println("  First Name: " + trim(p.getFirstname()));
            System.out.println("  Last Name : " + trim(p.getLastname()));
            System.out.println("  Email     : " + trim(p.getEmail()));
            System.out.println("  Phone     : " + trim(p.getPhone()));
            System.out.println("  Company   : " + trim(p.getCompany()));
            System.out.println("  Job Title : " + trim(p.getJobtitle()));
        }
        System.out.println("  Created   : " + trim(c.getCreatedAt()));
        System.out.println("  Updated   : " + trim(c.getUpdatedAt()));
        System.out.println(LINE);
    }

    private static String trim(String s) {
        return s != null ? s : "";
    }
}
