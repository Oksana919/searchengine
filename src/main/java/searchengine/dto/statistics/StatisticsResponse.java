package searchengine.dto.statistics;

public class StatisticsResponse {
    private boolean result;
    private StatisticsData statistics;

    public StatisticsResponse() {
        // пустой конструктор для сериализации
    }

    public StatisticsResponse(boolean result, StatisticsData statistics) {
        this.result = result;
        this.statistics = statistics;
    }

    public boolean isResult() {
        return result;
    }

    public void setResult(boolean result) {
        this.result = result;
    }

    public StatisticsData getStatistics() {
        return statistics;
    }

    public void setStatistics(StatisticsData statistics) {
        this.statistics = statistics;
    }
}