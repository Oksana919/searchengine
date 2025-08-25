package searchengine.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import searchengine.model.Page;
import searchengine.model.SiteEntity;

import java.util.List;

public interface PageRepository extends JpaRepository<Page, Long> {
    List<Page> findBySite(SiteEntity site);
}