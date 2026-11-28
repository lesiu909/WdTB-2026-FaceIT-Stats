package pl.wsb.faceitstats.stats.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import pl.wsb.faceitstats.stats.entity.EloHistory;

import java.util.List;

public interface EloHistoryRepository extends JpaRepository<EloHistory, Long> {

    // P1-B: zapytanie pochodne przez relację playerProfile -> nickname od najnowszego wpisu
    List<EloHistory> findByPlayerProfile_NicknameOrderByRecordedAtDesc(String nickname);

    // P3-B: zestawienie GROUP BY z projekcją — bilans punktów ELO per gracz
    @Query("""
            select p.nickname as nickname,
                   count(eh) as matchesCount,
                   sum(eh.eloDiff) as totalEloChange,
                   max(eh.eloAfter) as peakElo
            from EloHistory eh join eh.playerProfile p
            group by p.nickname
            order by sum(eh.eloDiff) desc
            """)
    List<PlayerEloSummary> summarizeEloByPlayer();

    interface PlayerEloSummary {
        String getNickname();
        long getMatchesCount();
        Long getTotalEloChange();
        Integer getPeakElo();
    }
}