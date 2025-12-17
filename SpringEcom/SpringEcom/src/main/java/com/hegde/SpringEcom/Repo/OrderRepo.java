package com.hegde.SpringEcom.Repo;

import com.hegde.SpringEcom.Model.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepo extends JpaRepository< Order,Integer> {
}
