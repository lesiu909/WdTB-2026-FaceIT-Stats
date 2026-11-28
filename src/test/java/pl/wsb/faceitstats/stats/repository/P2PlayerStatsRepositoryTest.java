package pl.wsb.faceitstats.stats.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import pl.wsb.faceitstats.stats.entity.PlayerStats;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class P2PlayerStatsRepositoryTest {

    @Autowired
    private PlayerStatsRepository playerStatsRepository;

    @Test
    @DisplayName("P2-D Statystyki graczy z wygranych meczów w danym regionie serwera")
    void shouldFindStatsFromWonMatchesInRegion() {
        List<PlayerStats> stats = playerStatsRepository.findStatsFromWonMatchesInRegion("PL");

        assertThat(stats).isNotEmpty();
        assertThat(stats).allMatch(ps -> Boolean.TRUE.equals(ps.getMatchHistory().getWon()));
    }
}