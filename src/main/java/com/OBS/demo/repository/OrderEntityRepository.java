package com.OBS.demo.repository;

import com.OBS.demo.entity.OrderEntity;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderEntityRepository extends JpaRepository<OrderEntity,Long> {

    @Query("SELECT o.orderNo FROM OrderEntity o ORDER BY o.id DESC")
    List<String> findLastOrderNo(Pageable pageable);

    default String getLastOrderNo() {
        List<String> list = findLastOrderNo(PageRequest.of(0, 1));
        return list.isEmpty() ? null : list.get(0);
    }
}
