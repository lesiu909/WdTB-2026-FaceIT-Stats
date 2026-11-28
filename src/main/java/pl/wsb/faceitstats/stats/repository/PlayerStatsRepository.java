package pl.wsb.faceitstats.stats.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import pl.wsb.faceitstats.stats.entity.GameMap;
import pl.wsb.faceitstats.stats.entity.PlayerStats;

import java.util.List;

public interface PlayerStatsRepository extends JpaRepository<PlayerStats, Long> {

    List<PlayerStats> findByPlayerProfileNickname(String nickname);

    List<PlayerStats> findByMatchHistoryMatchId(String matchId);

    // P1-A: zapytanie pochodne przez relację playerProfile -> nickname i embedded score -> adr
    List<PlayerStats> findByPlayerProfile_NicknameOrderByScore_AdrDesc(String nickname);

    // P1-C: zapytanie pochodne przez relację playerProfile -> nickname oraz mapę
    List<PlayerStats> findByPlayerProfile_NicknameAndGameMap(String nickname, GameMap gameMap);

    // P2-D: JPQL z JOIN (bez GROUP BY) — statystyki z wygranych meczów w danym regionie
    @Query("""
            select ps
            from PlayerStats ps join ps.matchHistory m
            where m.won = true and m.serverRegion = :region
            """)
    List<PlayerStats> findStatsFromWonMatchesInRegion(@Param("region") String region);

    // P3-A: zestawienie GROUP BY z projekcją — ranking efektywności graczy
    @Query("""
            select p.nickname as nickname,
                   count(ps) as matchesCount,
                   avg(ps.score.adr) as avgAdr,
                   avg(ps.score.crosshairPlacement) as avgCrosshairPlacement,
                   avg(ps.score.timeToKillMs) as avgTimeToKillMs,
                   sum(ps.kills) as totalKills
            from PlayerStats ps join ps.playerProfile p
            group by p.nickname
            order by avg(ps.score.adr) desc
            """)
    List<PlayerPerformanceSummary> summarizePerformanceByPlayer();

    // P3-C: zestawienie GROUP BY z projekcją — statystyki globalne per mapa
    @Query("""
            select ps.gameMap as gameMap,
                   count(ps) as appearances,
                   avg(ps.score.adr) as avgAdr,
                   sum(ps.clutchWins) as totalClutches
            from PlayerStats ps
            group by ps.gameMap
            order by avg(ps.score.adr) desc
            """)
    List<MapStatsSummary> summarizeByMap();

    interface PlayerPerformanceSummary {
        String getNickname();
        long getMatchesCount();
        Double getAvgAdr();
        Double getAvgCrosshairPlacement();
        Double getAvgTimeToKillMs();
        Long getTotalKills();
    }

    interface MapStatsSummary {
        GameMap getGameMap();
        long getAppearances();
        Double getAvgAdr();
        Long getTotalClutches();
    }
}