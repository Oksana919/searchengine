package searchengine.controllers;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import searchengine.dto.statistics.StatisticsResponse;
import searchengine.search.SearchResponse;
import searchengine.service.SearchService;

@RestController
@RequestMapping("/api")
public class SearchController {

    private final SearchService searchService;

    public SearchController(SearchService searchService) {
        this.searchService = searchService;
    }

    @GetMapping("/search")
    public ResponseEntity<StatisticsResponse> search(@RequestParam String query,
                                                 @RequestParam(required = false) String site) {
        StatisticsResponse response = searchService.search(query, site);
        return ResponseEntity.ok(response);
    }
}