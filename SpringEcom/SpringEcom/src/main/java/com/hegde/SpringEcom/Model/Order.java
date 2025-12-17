package com.hegde.SpringEcom.Model;

import com.hegde.SpringEcom.Model.DTO.OrderitemRequest;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@Entity(name = "Orders")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Order {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(unique = true)
    private String orderId;
    private String CustomerName;
    private String email;
    private String status;
    private LocalDate orderDate;
    @OneToMany(mappedBy = "order"
           , cascade = CascadeType.ALL)
    private List<OrderItem>orderItems;

    public String getOrderId() {
        return orderId;

    }

//    public void setOrderId(String orderId) {
//    }
//
//    public void setCustomerName(String s) {
//    }
//
//    public void setEmail(String email) {
//    }
//
//    public void setStatus(String placed) {
//    }
//
//    public void setOrderDate(LocalDate now) {
//    }
//
//    public void setorderItems(List<OrderItem> orderItems) {
//    }
//
//    public  List<OrderItem> getOrderItems() {
//
//        return orderItems;
//    }
//
//    public String getCustomerName() {
//        return getCustomerName();
//    }
//
//    public String getEmail() {
//        return email;
//    }
//
//    public String Status() {
//        return status;
//    }
//
//    public LocalDate getOrderDate() {
//        return orderDate;
//    }
}
