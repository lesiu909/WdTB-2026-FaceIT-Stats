package pl.wsb.faceitstats.stats.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import pl.wsb.faceitstats.stats.entity.GameMap;
import pl.wsb.faceitstats.stats.entity.PlayerProfile;

import java.util.List;

public interface PlayerProfileRepository extends JpaRepository<PlayerProfile, Long> {

    // P2-B: JPQL z JOIN przez relację @ManyToMany participants (bez GROUP BY)
    @Query("""
            select distinct p
            from MatchHistory m join m.participants p
            where m.gameMap = :gameMap and m.won = true
            """)
    List<PlayerProfile> findWinnersOnMap(@Param("gameMap") GameMap gameMap);
}