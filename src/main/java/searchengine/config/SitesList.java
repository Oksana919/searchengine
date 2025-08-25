package searchengine.config;

import java.util.List;

public class SitesList {

    private List<Site> sites;

    public SitesList() {
    }

    public SitesList(List<Site> sites) {
        this.sites = sites;
    }

    public List<Site> getSites() {
        return sites;
    }

    public void setSites(List<Site> sites) {
        this.sites = sites;
    }
}