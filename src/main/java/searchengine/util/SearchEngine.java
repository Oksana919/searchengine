package searchengine.util;

import searchengine.model.Page;
import searchengine.model.PageEntity;
import searchengine.dto.statistics.SearchResultDto;

import java.util.ArrayList;
import java.util.List;

public class SearchEngine {

    public List<SearchResultDto> search(String query, List<Page> pages) {
        List<SearchResultDto> results = new ArrayList<>();

        if (query == null || query.isBlank() || pages == null || pages.isEmpty()) {
            return results;
        }

        String loweredQuery = query.toLowerCase();

        for (Page page : pages) {
            String content = page.getContent();

            if (content != null && content.toLowerCase().contains(loweredQuery)) {
                SearchResultDto dto = new SearchResultDto();
                dto.getUri(page.getUrl());
                dto.setSnippet(extractSnippet(content, loweredQuery));
                dto.setRelevance(calculateRelevance(content, loweredQuery));
                results.add(dto);
            }
        }

        return results;
    }

    private String extractSnippet(String content, String query) {
        int index = content.toLowerCase().indexOf(query);
        if (index == -1) {
            return "...";
        }

        int start = Math.max(0, index - 30);
        int end = Math.min(content.length(), index + query.length() + 30);
        return content.substring(start, end) + "...";
    }

    private double calculateRelevance(String content, String query) {
        if (content == null || query == null || query.isEmpty()) {
            return 0.0;
        }

        long count = content.toLowerCase().split(query.toLowerCase(), -1).length - 1;
        return (double) count / content.length();
    }
}