package com.developer.shoppingKart.service;

import com.developer.shoppingKart.dto.OrderDto;
import com.developer.shoppingKart.entity.Member;
import com.developer.shoppingKart.entity.Order;
import com.developer.shoppingKart.entity.Product;
import com.developer.shoppingKart.repository.MemberRepository;
import com.developer.shoppingKart.repository.OrderRepository;
import com.developer.shoppingKart.repository.ProductRepository;
import com.developer.shoppingKart.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class OrderServiceImpl implements OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private MemberRepository memberRepository;

    @Autowired
    private ProductRepository productRepository;

    @Override
    public void placeOrder(OrderDto orderDto) {
        Member member = memberRepository.findById(orderDto.getMemberId())
                .orElseThrow(() -> new RuntimeException("Member not found"));

        List<Product> products = productRepository.findAllById(orderDto.getProductIds());
        BigDecimal totalAmount = products.stream()
                .map(Product::getPrice)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        Order order = new Order();
        order.setMember(member);
        order.setProducts(products);
        order.setTotalAmount(totalAmount);
        orderRepository.save(order);
    }
}