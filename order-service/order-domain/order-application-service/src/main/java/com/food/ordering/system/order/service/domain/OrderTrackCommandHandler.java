package com.food.ordering.system.order.service.domain;

import com.food.ordering.system.order.service.domain.dto.track.TrackOrderQuery;
import com.food.ordering.system.order.service.domain.dto.track.TrackOrderResponse;
import com.food.ordering.system.order.service.domain.entity.Order;
import com.food.ordering.system.order.service.domain.exception.OrderNotFoundException;
import com.food.ordering.system.order.service.domain.mapper.OrderDataMember;
import com.food.ordering.system.order.service.domain.ports.output.repository.OrderRepository;
import com.food.ordering.system.order.service.domain.valueobject.TrackingId;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Slf4j
@Component
public class OrderTrackCommandHandler {

    private final OrderDataMember orderDataMember;

    private final OrderRepository orderRepository;

    public OrderTrackCommandHandler(OrderDataMember orderDataMember, OrderRepository orderRepository) {
        this.orderDataMember = orderDataMember;
        this.orderRepository = orderRepository;
    }


    @Transactional(readOnly = true)
    public TrackOrderResponse trackOrder(TrackOrderQuery trackOrderQuery) {

        Optional<Order> orderResult = orderRepository.findByTrackingId(new TrackingId(trackOrderQuery.getOrderTrackingId()));

        if (orderResult.isEmpty()) {
            log.error("Order not found with trackingId {}", trackOrderQuery.getOrderTrackingId());
            throw new OrderNotFoundException("Could not find order with trackingId " + trackOrderQuery.getOrderTrackingId());
        }

        return orderDataMember.orderToTrackOrderResponse(orderResult.get());
    }
}
