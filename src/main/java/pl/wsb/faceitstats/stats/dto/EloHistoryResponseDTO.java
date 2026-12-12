package pl.wsb.faceitstats.stats.dto;

import pl.wsb.faceitstats.stats.entity.EloHistory;

import java.time.LocalDateTime;

public class EloHistoryResponseDTO {
    private final Long id;
    private final Long playerProfileId;
    private final String playerNickname;
    private final Long matchHistoryId;
    private final String matchId;
    private final Integer eloBefore;
    private final Integer eloAfter;
    private final Integer eloDiff;
    private final Integer levelAfter;
    private final LocalDateTime recordedAt;

    public EloHistoryResponseDTO(Long id,
                                 Long playerProfileId,
                                 String playerNickname,
                                 Long matchHistoryId,
                                 String matchId,
                                 Integer eloBefore,
                                 Integer eloAfter,
                                 Integer eloDiff,
                                 Integer levelAfter,
                                 LocalDateTime recordedAt){

        this.id = id;
        this.playerProfileId = playerProfileId;
        this.playerNickname = playerNickname;
        this.matchHistoryId = matchHistoryId;
        this.matchId = matchId;
        this.eloBefore = eloBefore;
        this.eloAfter = eloAfter;
        this.eloDiff = eloDiff;
        this.levelAfter = levelAfter;
        this.recordedAt = recordedAt;
    }

    public static EloHistoryResponseDTO from(EloHistory entry){
        return new EloHistoryResponseDTO(
                entry.getId(),
                entry.getPlayerProfile().getId(),
                entry.getPlayerProfile().getNickname(),
                entry.getMatchHistory().getId(),
                entry.getMatchHistory().getMatchId(),
                entry.getEloBefore(),
                entry.getEloAfter(),
                entry.getEloDiff(),
                entry.getLevelAfter(),
                entry.getRecordedAt()
        );
    }
    public Long getId() { return id; }
    public Long getPlayerProfileId() { return playerProfileId; }
    public String getPlayerNickname() { return playerNickname; }
    public Long getMatchHistoryId() { return matchHistoryId; }
    public String getMatchId() { return matchId; }
    public Integer getEloBefore() { return eloBefore; }
    public Integer getEloAfter() { return eloAfter; }
    public Integer getEloDiff() { return eloDiff; }
    public Integer getLevelAfter() { return levelAfter; }
    public LocalDateTime getRecordedAt() { return recordedAt; }



}
