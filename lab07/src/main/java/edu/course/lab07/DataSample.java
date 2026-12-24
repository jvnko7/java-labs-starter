package edu.course.lab07;

public final class DataSample {
    private final String id;
    private final String label;
    private final String source;
    private final int featureCount;
    private final String status;

    public DataSample(String id, String label, String source, int featureCount, String status) {
        this.id = id;
        this.label = label;
        this.source = source;
        this.featureCount = featureCount;
        this.status = status;
    }

    public String getId() { return id; }
    public String getLabel() { return label; }
    public String getSource() { return source; }
    public int getFeatureCount() { return featureCount; }
    public String getStatus() { return status; }

    @Override
    public String toString() {
        return "DataSample{id='" + id + "', label='" + label + "', source='" + source
                + "', featureCount=" + featureCount + ", status='" + status + "'}";
    }
}
