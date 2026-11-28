package pl.wsb.faceitstats.stats.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class P3PlayerStatsRepositoryTest {

    @Autowired
    private PlayerStatsRepository playerStatsRepository;

    @Test
    @DisplayName("P3-A Ranking efektywności graczy (ADR, crosshair placement, TTK, zabójstwa)")
    void shouldSummarizePerformanceByPlayer() {
        List<PlayerStatsRepository.PlayerPerformanceSummary> summary =
                playerStatsRepository.summarizePerformanceByPlayer();

        assertThat(summary).isNotEmpty();
        assertThat(summary.get(0).getMatchesCount()).isPositive();
        assertThat(summary.get(0).getAvgAdr()).isPositive();
        assertThat(summary.get(0).getTotalKills()).isNotNegative();
    }

    @Test
    @DisplayName("P3-C Statystyki globalne per mapa (liczba występów, średnie ADR, clutche)")
    void shouldSummarizeStatsByMap() {
        List<PlayerStatsRepository.MapStatsSummary> summary =
                playerStatsRepository.summarizeByMap();

        assertThat(summary).isNotEmpty();
        assertThat(summary.get(0).getGameMap()).isNotNull();
        assertThat(summary.get(0).getAppearances()).isPositive();
    }
}