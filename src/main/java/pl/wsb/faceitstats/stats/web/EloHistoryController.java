package pl.wsb.faceitstats.stats.web;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pl.wsb.faceitstats.stats.application.EloHistoryService;
import pl.wsb.faceitstats.stats.dto.EloHistoryResponseDTO;
import pl.wsb.faceitstats.stats.entity.EloHistory;

import java.util.List;

@RestController
@RequestMapping("/api/elo-history")
public class EloHistoryController {

    private final EloHistoryService service;

    public EloHistoryController(EloHistoryService service){
        this.service = service;
    }

    @GetMapping
    public List<EloHistoryResponseDTO> all(){
        return service.all();
    }

    @GetMapping("/{id}")
    public EloHistoryResponseDTO byId(@PathVariable Long id){
        return service.byId(id);
    }
}
