
import java.util.List;
import java.util.Map;

public class WineResult {

    private boolean possible;

    // Testers -> Days -> Barrel IDs
    private List<List<List<Integer>>> schedule;

    // Combination -> Barrel ID
    private Map<String, Integer> decoder;

    public WineResult(
            boolean possible,
            List<List<List<Integer>>> schedule,
            Map<String, Integer> decoder) {

        this.possible = possible;
        this.schedule = schedule;
        this.decoder = decoder;
    }

    public boolean isPossible() {
        return possible;
    }

    public List<List<List<Integer>>> getSchedule() {
        return schedule;
    }

    public Map<String, Integer> getDecoder() {
        return decoder;
    }
}
