package searchengine.service.impl;

import org.jsoup.Jsoup;
import org.springframework.stereotype.Service;
import searchengine.service.LemmaService;

import java.util.*;

@Service
public class LemmaServiceImpl implements LemmaService {

    @Override
    public Map<String, Integer> getLemmaMap(String html) {
        if (html == null || html.isBlank()) return Collections.emptyMap();

        String cleanText = Jsoup.parse(html).text();
        String[] words = cleanText.toLowerCase()
                .replaceAll("[^а-яё\\s]", " ")
                .split("\\s+");

        Map<String, Integer> lemmaMap = new HashMap<>();
        for (String word : words) {
            if (word.isBlank()) continue;
            lemmaMap.put(word, lemmaMap.getOrDefault(word, 0) + 1);
        }

        return lemmaMap;
    }

    @Override
    public List<String> extractLemmas(String text) {
        return new ArrayList<>(getLemmaMap(text).keySet());
    }

    @Override
    public int getFrequency(String lemma, String siteUrl) {
        // Заглушка: можно подключить IndexRepository и считать реальную частоту
        return 1;
    }
}