package searchengine.model;

import javax.persistence.*;

@Entity
@Table(name = "page")
public class Page {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "site_id", nullable = false)
    private Site site;

    @Column(nullable = false, length = 255)
    private String path;

    @Column(nullable = false)
    private int code;

    @Column(columnDefinition = "TEXT", nullable = false)
    private String content;

    public String getContent() {
        return content;
    }

    public String getUrl() {
        // Если в базе `path` хранится относительный путь, можно собрать полный URL:
        return site != null ? site.getUrl() + path : path;
    }

    // Стандартные сеттеры
    public void setContent(String content) {
        this.content = content;
    }

    public void setPath(String path) {
        this.path = path;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public void setSite(Site site) {
        this.site = site;
    }

    public int getId() {
        return id;
    }

    public Site getSite() {
        return site;
    }

    public String getPath() {
        return path;
    }

    public int getCode() {
        return code;
    }
}