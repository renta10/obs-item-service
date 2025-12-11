package com.OBS.demo.service;

import com.OBS.demo.dto.OrderDto;
import com.OBS.demo.dto.OrderUpsertDto;
import com.OBS.demo.entity.OrderEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface OrderEntityService {

    OrderUpsertDto createOrder(OrderDto orderDto);

     Page<OrderUpsertDto> list(Pageable pageable);

     void delete(Long id) ;
}
