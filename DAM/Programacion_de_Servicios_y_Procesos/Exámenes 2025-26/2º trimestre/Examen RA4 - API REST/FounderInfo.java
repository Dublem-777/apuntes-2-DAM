public class FounderInfo {
    String houseName;
    String founder;

    public FounderInfo(String houseName, String founder) {
        this.houseName = houseName;
        this.founder = (founder == null || founder.isEmpty()) ? "Unknown" : founder;
    }

    @Override
    public String toString() {
        return String.format("Casa: %s | Fundador: %s", houseName, founder);
    }

}