package ua.edu.ucu.apps.flowerstore.store;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import ua.edu.ucu.apps.flowerstore.flower.Flower;

public class Store {
    private final List<Flower> flowers = new ArrayList<>();

    public void add(Flower flower) {
        flowers.add(Objects.requireNonNull(flower, "Flower must not be null"));
    }

    public List<Flower> search(FlowerSpec spec) {
        return flowers.stream().filter(spec::matches).toList();
    }
}
