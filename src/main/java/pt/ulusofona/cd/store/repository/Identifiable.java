package pt.ulusofona.cd.store.repository;

import java.util.UUID;

public interface Identifiable {
    UUID getId();

    void setId(UUID id);
}
