package com.hegde.SpringEcom.Controller;

import com.hegde.SpringEcom.Model.DTO.OrderRequest;
import com.hegde.SpringEcom.Model.DTO.OrderResponse;
import com.hegde.SpringEcom.Service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin
public class OrderController {


    @Autowired
    private OrderService orderService;

    @PostMapping("/orders/place")
    public ResponseEntity<OrderResponse>placeOrder(@RequestBody OrderRequest orderRequest)
    {

       OrderResponse OrderResponse=orderService.placeOrder(orderRequest);
       return new ResponseEntity<>(OrderResponse, HttpStatus.CREATED);

    }

    @GetMapping("/orders")
    public ResponseEntity<List<OrderResponse>>getAllOrders()
    {
        List<OrderResponse>orderResponses=orderService.getAllOrders();
        return new ResponseEntity<>(orderResponses,HttpStatus.OK);
    }



}
