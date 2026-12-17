package edu.course.lab04;

import java.util.Objects;

public final class CollidingSampleId {
    private final String datasetName;
    private final int observationNumber;

    public CollidingSampleId(String datasetName, int observationNumber) {
        this.datasetName = datasetName;
        this.observationNumber = observationNumber;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        CollidingSampleId that = (CollidingSampleId) o;
        return observationNumber == that.observationNumber
                && Objects.equals(datasetName, that.datasetName);
    }

    @Override
    public int hashCode() {
        // Намеренно возвращаем константу — все объекты попадают в одну корзину
        return 42;
    }
}
