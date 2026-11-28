package pl.wsb.faceitstats.stats.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import pl.wsb.faceitstats.stats.entity.EloHistory;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class P1EloHistoryRepositoryTest {

    @Autowired
    private EloHistoryRepository eloHistoryRepository;

    @Test
    @DisplayName("P1-B Historia zmian ELO gracza o podanym nicku od najnowszego wpisu")
    void shouldFindEloHistoryOrderedByRecordedAtDesc() {
        List<EloHistory> history = eloHistoryRepository.findByPlayerProfile_NicknameOrderByRecordedAtDesc("test1");

        assertThat(history).isNotEmpty();
        assertThat(history).allMatch(h -> h.getPlayerProfile().getNickname().equals("test1"));
    }
}