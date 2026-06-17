package org.java.jdbc.security.apporders.repositories;

import org.java.jdbc.security.apporders.entities.PizzaOrder;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface PizzaOrderRepository extends JpaRepository<PizzaOrder, UUID> {
}
