package searchengine.controllers;

import org.jsoup.Jsoup;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class IndexingController {

    @PostMapping("/lemmas")
    public ResponseEntity<String> getWords(@RequestParam String html) {
        String cleanText = Jsoup.parse(html).text();

        String result = cleanText.toLowerCase()
                .replaceAll("[^а-яё\\s]", " ")
                .replaceAll("\\s+", " ")
                .trim();

        return ResponseEntity.ok(result);
    }
}