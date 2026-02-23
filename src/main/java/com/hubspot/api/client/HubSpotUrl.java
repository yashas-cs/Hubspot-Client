package com.hubspot.api.client;

import com.google.api.client.http.GenericUrl;
import com.google.api.client.util.Key;

public class HubSpotUrl extends GenericUrl {

    @Key
    private Integer limit;

    @Key
    private String after;

    @Key
    private Boolean archived;

    @Key
    private String properties;

    public HubSpotUrl(String encodedUrl) {
        super(encodedUrl);
    }

    public HubSpotUrl limit(int limit) {
        this.limit = limit;
        return this;
    }

    public HubSpotUrl after(String after) {
        this.after = after;
        return this;
    }

    public HubSpotUrl archived(boolean archived) {
        this.archived = archived;
        return this;
    }

    public HubSpotUrl properties(String properties) {
        this.properties = properties;
        return this;
    }

    public Integer getLimit()       { return limit; }
    public String  getAfter()       { return after; }
    public Boolean getArchived()    { return archived; }
    public String  getProperties()  { return properties; }
}
