package javaWeb.ss15.repository;

import javaWeb.ss15.entity.Order;
import javaWeb.ss15.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {

    List<Order> findByUser(User user);
}