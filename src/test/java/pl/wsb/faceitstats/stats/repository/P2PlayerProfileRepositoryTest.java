package pl.wsb.faceitstats.stats.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import pl.wsb.faceitstats.stats.entity.GameMap;
import pl.wsb.faceitstats.stats.entity.PlayerProfile;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class P2PlayerProfileRepositoryTest {

    @Autowired
    private PlayerProfileRepository playerProfileRepository;

    @Test
    @DisplayName("P2-B Gracze, którzy brali udział w wygranym meczu na wskazanej mapie")
    void shouldFindWinnersOnMap() {
        List<PlayerProfile> winners = playerProfileRepository.findWinnersOnMap(GameMap.MIRAGE);

        assertThat(winners).isNotEmpty();
        assertThat(winners).doesNotHaveDuplicates();
    }
}