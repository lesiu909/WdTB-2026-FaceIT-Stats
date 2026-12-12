package pl.wsb.faceitstats.stats.application;

public class EloHistoryNotFoundException extends RuntimeException {
        public EloHistoryNotFoundException(Long id){
            super("EloHistory not found: " + id);
        }

}
