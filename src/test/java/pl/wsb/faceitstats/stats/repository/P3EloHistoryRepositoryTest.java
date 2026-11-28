package pl.wsb.faceitstats.stats.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class P3EloHistoryRepositoryTest {

    @Autowired
    private EloHistoryRepository eloHistoryRepository;

    @Test
    @DisplayName("P3-B Bilans punktów ELO per gracz (mecze, łączna zmiana ELO, szczytowe ELO)")
    void shouldSummarizeEloByPlayer() {
        List<EloHistoryRepository.PlayerEloSummary> summary =
                eloHistoryRepository.summarizeEloByPlayer();

        assertThat(summary).isNotEmpty();
        assertThat(summary.get(0).getMatchesCount()).isPositive();
        assertThat(summary.get(0).getPeakElo()).isPositive();
    }
}