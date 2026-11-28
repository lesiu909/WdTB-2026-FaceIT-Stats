package pl.wsb.faceitstats.stats.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import pl.wsb.faceitstats.stats.entity.GameMap;
import pl.wsb.faceitstats.stats.entity.MatchHistory;

import java.math.BigDecimal;
import java.util.List;

public interface MatchHistoryRepository extends JpaRepository<MatchHistory, Long> {

    // Opcjonalnie jako dodatkowe P1 (przejście przez relację @ManyToMany participants -> nickname):
    List<MatchHistory> findByParticipants_NicknameOrderByPlayedAtDesc(String nickname);

    // Opcjonalnie jako dodatkowe P2 (mecze na danej mapie z ADR gracza powyżej progu):
    @Query("""
            select distinct m
            from PlayerStats ps join ps.matchHistory m
            where ps.gameMap = :gameMap and ps.score.adr >= :minAdr
            """)
    List<MatchHistory> findMatchesByMapAndMinAdr(@Param("gameMap") GameMap gameMap,
                                                 @Param("minAdr") BigDecimal minAdr);
}