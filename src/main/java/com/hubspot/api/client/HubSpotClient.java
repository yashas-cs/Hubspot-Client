package com.hubspot.api.client;

import com.google.api.client.http.GenericUrl;
import com.google.api.client.http.HttpRequest;
import com.google.api.client.http.HttpRequestFactory;
import com.google.api.client.http.HttpResponse;
import com.google.api.client.http.HttpResponseException;
import com.google.api.client.http.HttpTransport;
import com.google.api.client.http.json.JsonHttpContent;
import com.google.api.client.http.javanet.NetHttpTransport;
import com.google.api.client.json.JsonFactory;
import com.google.api.client.json.JsonObjectParser;
import com.google.api.client.json.jackson2.JacksonFactory;
import com.hubspot.api.model.Contact;
import com.hubspot.api.model.ContactListResponse;
import com.hubspot.api.model.ContactProperties;
import com.hubspot.api.util.ConfigLoader;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class HubSpotClient {

    private static final HttpTransport HTTP_TRANSPORT = new NetHttpTransport();
    private static final JsonFactory   JSON_FACTORY   = JacksonFactory.getDefaultInstance();

    private final HttpRequestFactory requestFactory;
    private final String             baseUrl;

    public HubSpotClient() {
        String apiToken = ConfigLoader.getApiToken();
        this.baseUrl = ConfigLoader.getBaseUrl();

        this.requestFactory = HTTP_TRANSPORT.createRequestFactory(request -> {
            request.getHeaders().setAuthorization("Bearer " + apiToken);
            request.setParser(new JsonObjectParser(JSON_FACTORY));
        });
    }

    public List<Contact> getContacts(int limit) throws IOException {
        HubSpotUrl url = new HubSpotUrl(baseUrl + "/crm/v3/objects/contacts")
                .limit(limit)
                .properties("phone,company,jobtitle")
                .archived(false);

        HttpRequest request = requestFactory.buildGetRequest(url);

        System.out.println("[GET] " + url.build());

        HttpResponse response = executeRequest(request);

        ContactListResponse listResponse = response.parseAs(ContactListResponse.class);

        List<Contact> contacts = listResponse.getResults();
        return contacts != null ? contacts : new ArrayList<>();
    }

    public Contact getContactById(String contactId) throws IOException {
        HubSpotUrl url = new HubSpotUrl(baseUrl + "/crm/v3/objects/contacts/" + contactId)
                .properties("phone,company,jobtitle");

        HttpRequest request = requestFactory.buildGetRequest(url);

        System.out.println("[GET] " + url.build());

        HttpResponse response = executeRequest(request);

        return response.parseAs(Contact.class);
    }

    public Contact createContact(String firstname, String lastname, String email,
                                 String phone, String company, String jobTitle) throws IOException {

        ContactProperties props = new ContactProperties(firstname, lastname, email);
        if (phone    != null) props.setPhone(phone);
        if (company  != null) props.setCompany(company);
        if (jobTitle != null) props.setJobtitle(jobTitle);

        Contact newContact = new Contact(props);

        GenericUrl url = new GenericUrl(baseUrl + "/crm/v3/objects/contacts");

        JsonHttpContent body = new JsonHttpContent(JSON_FACTORY, newContact);

        HttpRequest request = requestFactory.buildPostRequest(url, body);

        System.out.println("[POST] " + url.build());

        HttpResponse response = executeRequest(request);

        return response.parseAs(Contact.class);
    }

    private HttpResponse executeRequest(HttpRequest request) throws IOException {
        try {
            return request.execute();
        } catch (HttpResponseException e) {
            System.err.println("HubSpot API error [" + e.getStatusCode() + "]: " + e.getContent());
            throw e;
        }
    }
}
