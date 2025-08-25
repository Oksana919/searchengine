package searchengine.service.impl;

import org.springframework.stereotype.Service;
import searchengine.dto.statistics.StatisticsResponse;
import searchengine.model.Page;
import searchengine.model.SiteEntity;
import searchengine.repository.SiteRepository;
import searchengine.repository.PageRepository;
import searchengine.service.SearchService;
import searchengine.util.SearchEngine;

import java.util.ArrayList;
import java.util.List;

@Service
public class SearchServiceImpl implements SearchService {

    private final SiteRepository siteRepository;
    private final PageRepository pageRepository;
    private final SearchEngine searchEngine;

    public SearchServiceImpl(SiteRepository siteRepository,
                             PageRepository pageRepository,
                             SearchEngine searchEngine) {
        this.siteRepository = siteRepository;
        this.pageRepository = pageRepository;
        this.searchEngine = searchEngine;
    }

    @Override
    public StatisticsResponse search(String query, String siteUrl) {
        if (isBlank(query)) {
            return new StatisticsResponse();
        }

        if (isBlank(siteUrl)) {
            return searchAcrossAllSites(query);
        }

        SiteEntity siteEntity = siteRepository.findByUrl(siteUrl);
        if (siteEntity == null) {
            return new StatisticsResponse();
        }

        List<Page> pages = pageRepository.findBySite(siteEntity);
        if (pages == null || pages.isEmpty()) {
            return new StatisticsResponse();
        }

        var results = searchEngine.search(query, pages);
        return new StatisticsResponse();
    }

    private StatisticsResponse searchAcrossAllSites(String query) {
        List<SiteEntity> allSites = siteRepository.findAll();
        if (allSites == null || allSites.isEmpty()) {
            return new StatisticsResponse();
        }

        List<Page> allPages = new ArrayList<>();
        for (SiteEntity site : allSites) {
            List<Page> pages = pageRepository.findBySite(site);
            if (pages != null && !pages.isEmpty()) {
                allPages.addAll(pages);
            }
        }

        if (allPages.isEmpty()) {
            return new StatisticsResponse();
        }

        var results = searchEngine.search(query, allPages);
        return new StatisticsResponse();
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }
}