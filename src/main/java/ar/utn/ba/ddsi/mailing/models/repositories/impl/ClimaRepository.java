package ar.utn.ba.ddsi.mailing.models.repositories.impl;

import ar.utn.ba.ddsi.mailing.models.entities.Clima;
import ar.utn.ba.ddsi.mailing.models.repositories.IClimaRepository;
import org.springframework.stereotype.Repository;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class ClimaRepository implements IClimaRepository {
    private final Map<Long, Clima> climas = new HashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    @Override
    public Clima save(Clima clima) {
        if (clima.getId() == null) {
            Long id = idGenerator.getAndIncrement();
            clima.setId(id);
        }
        climas.put(clima.getId(), clima);
        return clima;
    }

    @Override
    public List<Clima> findAll() {
        return new ArrayList<>(climas.values());
    }

    @Override
    public Optional<Clima> findById(Long id) {
        return Optional.ofNullable(climas.get(id));
    }

    @Override
    public Optional<Clima> findUltimo() {
        return climas.values().stream()
            .max(Comparator.comparing(Clima::getFechaActualizacion));
    }

    @Override
    public void delete(Clima clima) {
        if (clima.getId() != null) {
            climas.remove(clima.getId());
        }
    }
}