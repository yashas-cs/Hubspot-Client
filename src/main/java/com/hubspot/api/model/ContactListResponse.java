package com.hubspot.api.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Key;

import java.util.List;

public class ContactListResponse extends GenericJson {

    @Key
    private List<Contact> results;

    @Key
    private Paging paging;

    public List<Contact> getResults() { return results; }
    public void setResults(List<Contact> results) { this.results = results; }

    public Paging getPaging() { return paging; }
    public void setPaging(Paging paging) { this.paging = paging; }

    public static class Paging extends GenericJson {

        @Key
        private Next next;

        public Next getNext() { return next; }
        public void setNext(Next next) { this.next = next; }
    }

    public static class Next extends GenericJson {

        @Key
        private String after;

        @Key
        private String link;

        public String getAfter() { return after; }
        public void setAfter(String after) { this.after = after; }

        public String getLink() { return link; }
        public void setLink(String link) { this.link = link; }
    }
}
