package pl.wsb.faceitstats.stats.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import pl.wsb.faceitstats.stats.entity.GameMap;
import pl.wsb.faceitstats.stats.entity.PlayerStats;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class P1PlayerStatsRepositoryTest {

    @Autowired
    private PlayerStatsRepository playerStatsRepository;

    @Test
    @DisplayName("P1-A Występy gracza o podanym nicku posortowane malejąco po ADR")
    void shouldFindPlayerStatsOrderedByAdr() {
        List<PlayerStats> stats = playerStatsRepository.findByPlayerProfile_NicknameOrderByScore_AdrDesc("test1");

        assertThat(stats).isNotEmpty();
        assertThat(stats).isSortedAccordingTo(
                (a, b) -> b.getScore().getAdr().compareTo(a.getScore().getAdr())
        );
    }

    @Test
    @DisplayName("P1-C Występy konkretnego gracza na wskazanej mapie")
    void shouldFindPlayerStatsByNicknameAndMap() {
        List<PlayerStats> stats = playerStatsRepository.findByPlayerProfile_NicknameAndGameMap("test1", GameMap.MIRAGE);

        assertThat(stats).isNotEmpty();
        assertThat(stats).allMatch(s -> s.getGameMap() == GameMap.MIRAGE);
    }
}