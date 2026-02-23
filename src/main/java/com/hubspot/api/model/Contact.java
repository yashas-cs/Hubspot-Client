package com.hubspot.api.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Key;

public class Contact extends GenericJson {

    @Key
    private String id;

    @Key
    private ContactProperties properties;

    @Key
    private String createdAt;

    @Key
    private String updatedAt;

    @Key
    private Boolean archived;

    public Contact() {
    }

    public Contact(ContactProperties properties) {
        this.properties = properties;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public ContactProperties getProperties() { return properties; }
    public void setProperties(ContactProperties properties) { this.properties = properties; }

    public String getCreatedAt() { return createdAt; }
    public void setCreatedAt(String createdAt) { this.createdAt = createdAt; }

    public String getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(String updatedAt) { this.updatedAt = updatedAt; }

    public Boolean getArchived() { return archived; }
    public void setArchived(Boolean archived) { this.archived = archived; }

    @Override
    public String toString() {
        return "Contact{" +
                "id='"        + id        + '\'' +
                ", createdAt='" + createdAt + '\'' +
                ", updatedAt='" + updatedAt + '\'' +
                ", archived="   + archived  +
                ", properties=" + properties +
                '}';
    }
}
