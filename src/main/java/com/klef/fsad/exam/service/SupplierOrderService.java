package com.klef.fsad.exam.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klef.fsad.exam.model.SupplierOrder;
import com.klef.fsad.exam.repository.SupplierOrderRepository;

@Service
public class SupplierOrderService {

    @Autowired
    private SupplierOrderRepository supplierOrderRepository;

    public SupplierOrder saveOrder(SupplierOrder order) {
        return supplierOrderRepository.save(order);
    }

    public List<SupplierOrder> getAllOrders() {
        return supplierOrderRepository.findAll();
    }
}
