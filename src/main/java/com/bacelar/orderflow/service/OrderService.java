package com.bacelar.orderflow.service;

import com.bacelar.orderflow.domain.Order;
import com.bacelar.orderflow.domain.OrderItem;
import com.bacelar.orderflow.domain.OrderStatus;
import com.bacelar.orderflow.dto.CreateOrderRequest;
import com.bacelar.orderflow.dto.OrderResponse;
import com.bacelar.orderflow.exception.BusinessException;
import com.bacelar.orderflow.exception.ResourceNotFoundException;
import com.bacelar.orderflow.mapper.OrderMapper;
import com.bacelar.orderflow.payment.PaymentStrategyResolver;
import com.bacelar.orderflow.repository.OrderRepository;
import com.bacelar.orderflow.validation.OrderValidationHandler;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final OrderValidationHandler validationChain;
    private final PaymentStrategyResolver paymentStrategyResolver;
    private final OrderMapper orderMapper;

    public OrderService(
            OrderRepository orderRepository,
            @Qualifier("orderValidationChain") OrderValidationHandler validationChain,
            PaymentStrategyResolver paymentStrategyResolver,
            OrderMapper orderMapper
    ) {
        this.orderRepository = orderRepository;
        this.validationChain = validationChain;
        this.paymentStrategyResolver = paymentStrategyResolver;
        this.orderMapper = orderMapper;
    }

    @Transactional
    public OrderResponse create(CreateOrderRequest request) {
        validationChain.validate(request);

        var order = new Order(request.customerName().trim(), request.paymentMethod());

        request.items().forEach(item -> order.addItem(
                new OrderItem(
                        item.productName().trim(),
                        item.quantity(),
                        item.unitPrice()
                )
        ));

        orderRepository.saveAndFlush(order);

        var strategy = paymentStrategyResolver.resolve(order.getPaymentMethod());
        var paymentResult = strategy.process(order);

        if (!paymentResult.approved()) {
            throw new BusinessException("Pagamento recusado: " + paymentResult.message());
        }

        order.approve(paymentResult.message());
        return orderMapper.toResponse(order);
    }

    @Transactional(readOnly = true)
    public List<OrderResponse> findAll() {
        return orderRepository.findAll().stream()
                .map(orderMapper::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public OrderResponse findById(Long id) {
        return orderMapper.toResponse(findEntity(id));
    }

    @Transactional
    public OrderResponse cancel(Long id) {
        Order order = findEntity(id);

        if (order.getStatus() == OrderStatus.CANCELED) {
            throw new BusinessException("O pedido já está cancelado.");
        }

        order.cancel();
        return orderMapper.toResponse(order);
    }

    private Order findEntity(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Pedido não encontrado: " + id));
    }
}
