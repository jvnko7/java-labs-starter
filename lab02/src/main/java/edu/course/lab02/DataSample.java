package edu.course.lab02;

public class DataSample {
    private final String id;
    private final String label;
    private SampleStatus status;
    private final double[] features;

    public DataSample(String id, String label, double[] features) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("ID не может быть пустым");
        }
        if (label == null || label.isBlank()) {
            throw new IllegalArgumentException("Label не может быть пустым");
        }
        if (features == null || features.length == 0) {
            throw new IllegalArgumentException("Массив признаков не может быть пустым");
        }

        this.id = id;
        this.label = label;
        this.features = features.clone();
        this.status = SampleStatus.NEW;
    }

    public void changeStatus(SampleStatus newStatus) {
        if (newStatus == null) {
            throw new IllegalArgumentException("Статус не может быть null");
        }
        this.status = newStatus;
    }

    public boolean isReady() {
        return this.status == SampleStatus.READY;
    }

    public double getAverageFeatureValue() {
        double sum = 0;
        for (double feature : features) {
            sum += feature;
        }
        return sum / features.length;
    }

    public String getId() { return id; }
    public String getLabel() { return label; }
    public SampleStatus getStatus() { return status; }

    public double[] getFeatures() {
        return features.clone();
    }
}