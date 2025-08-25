package searchengine.service;

import java.util.List;
import java.util.Map;

public interface LemmaService {
    Map<String, Integer> getLemmaMap(String html);
    List<String> extractLemmas(String text);
    int getFrequency(String lemma, String siteUrl);
}