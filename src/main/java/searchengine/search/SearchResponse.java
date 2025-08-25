package searchengine.search;

import java.util.List;

public class SearchResponse {
    private boolean result;
    private List<SearchResult> data;

    public SearchResponse(List<SearchResult> data) {
        this.result = true;
        this.data = data;
    }

    // Геттеры
}
