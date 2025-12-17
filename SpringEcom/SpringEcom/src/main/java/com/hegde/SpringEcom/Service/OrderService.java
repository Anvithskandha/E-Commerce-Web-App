package com.hegde.SpringEcom.Service;

import com.hegde.SpringEcom.Model.DTO.OrderRequest;
import com.hegde.SpringEcom.Model.DTO.OrderResponse;
import com.hegde.SpringEcom.Model.DTO.OrderitemRequest;
import com.hegde.SpringEcom.Model.DTO.OrderitemResponse;
import com.hegde.SpringEcom.Model.Order;
import com.hegde.SpringEcom.Model.OrderItem;
import com.hegde.SpringEcom.Model.Product;
import com.hegde.SpringEcom.Repo.OrderRepo;
import com.hegde.SpringEcom.Repo.ProductRepo;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;


@Service

public class OrderService {

    @Autowired
    private  ProductRepo productRepo;

    @Autowired
    private OrderRepo orderRepo;


    public OrderResponse placeOrder(OrderRequest orderRequest) {



        Order order=new Order();
        String orderId= "ORD"+UUID.randomUUID().toString().substring(0,8).toUpperCase();
        order.setOrderId(orderId);
        order.setCustomerName(orderRequest.customerName());
        order.setEmail(orderRequest.email());
        order.setStatus("Placed");
        order.setOrderDate(LocalDate.now());

        List<OrderItem>orderItems=new ArrayList<>();
        for(OrderitemRequest itemReq:orderRequest.items()) {
            Product product = productRepo.findById(itemReq.productId()).orElseThrow(() -> new RuntimeException("product not found"));
            product.setStockQuantity(product.getStockQuantity() - itemReq.quantity());
            productRepo.save(product);

            OrderItem orderItem = OrderItem.builder()
                    .product(product)
                    .quantity(itemReq.quantity())
                    .totalPrice(product.getPrice().multiply(BigDecimal.valueOf(itemReq.quantity())))
                    .order(order)
                    .build();
            orderItems.add(orderItem);


        }
        order.setOrderItems(orderItems);
        Order ordersaved = orderRepo.save(order);

          List<OrderitemResponse>orderitemResponse=new ArrayList<>();
          for (OrderItem item:order.getOrderItems())
          {
             OrderitemResponse orderitemresponse=new OrderitemResponse(item.getProduct().getName(),
                     item.getQuantity(),
                     item.getTotalPrice());
              orderitemResponse.add(orderitemresponse);


          }
          OrderResponse orderResponse=new OrderResponse(ordersaved.getOrderId()
                  ,ordersaved.getCustomerName(),
                  ordersaved.getEmail()
                  ,ordersaved.getStatus(),
                  ordersaved.getOrderDate(),
                  orderitemResponse);



          return orderResponse;

    }

    @Transactional
    public List<OrderResponse> getAllOrders() {

        List<Order>orders=orderRepo.findAll();
        List<OrderResponse>orderResponses=new ArrayList<>();







        for(Order order:orders)
        {

            List<OrderitemResponse> itemResponses=new ArrayList<>();

            for(OrderItem item:order.getOrderItems())
            {
                OrderitemResponse orderitemResponse=new OrderitemResponse(
                        item.getProduct().getName(),
                        item.getQuantity(),
                        item.getTotalPrice()
                );
                itemResponses.add(orderitemResponse);
            }
            OrderResponse orderResponse=new OrderResponse(
                    order.getOrderId(),
                    order.getCustomerName(),
                    order.getEmail(),
                    order.getStatus(),
                    order.getOrderDate(),
                    itemResponses

                    );
            orderResponses.add(orderResponse);
        }
        return  orderResponses;


    }
}
