package edu.course.lab03;

public class DataSample {
    private final String id;
    private final double[] features;

    public DataSample(String id, double[] features) {
        if (id == null || features == null) {
            throw new IllegalArgumentException("id и features не могут быть null");
        }
        this.id = id;
        this.features = features.clone();
    }

    public String getId() {
        return id;
    }

    public double[] getFeatures() {
        return features.clone();
    }
}