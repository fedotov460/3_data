package ru.fedotov.data_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.fedotov.data_service.entity.UserEventEntity;

public interface UserEventRepository extends JpaRepository<UserEventEntity, Long> {
}
