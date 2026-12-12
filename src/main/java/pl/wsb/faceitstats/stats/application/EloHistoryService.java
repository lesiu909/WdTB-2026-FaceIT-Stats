package pl.wsb.faceitstats.stats.application;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.wsb.faceitstats.stats.dto.EloHistoryResponseDTO;
import pl.wsb.faceitstats.stats.entity.EloHistory;
import pl.wsb.faceitstats.stats.repository.EloHistoryRepository;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class EloHistoryService {

    private final EloHistoryRepository eloHistoryRepository;

    public EloHistoryService(EloHistoryRepository eloHistoryRepository){
        this.eloHistoryRepository = eloHistoryRepository;
    }

    public List<EloHistoryResponseDTO> all(){
        return eloHistoryRepository.findAll().stream()
                .map(EloHistoryResponseDTO::from).toList();
    }

    public EloHistoryResponseDTO byId(Long id) {
        return EloHistoryResponseDTO.from(find(id));
    }

    private EloHistory find(Long id) {
        return eloHistoryRepository.findById(id)
                .orElseThrow(() -> new EloHistoryNotFoundException(id));
    }

}
