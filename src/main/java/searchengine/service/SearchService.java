package searchengine.service;

import searchengine.dto.statistics.StatisticsResponse;

public interface SearchService {
    StatisticsResponse search(String query, String site);
}