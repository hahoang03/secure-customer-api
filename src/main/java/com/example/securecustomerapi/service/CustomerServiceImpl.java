package com.example.securecustomerapi.service;

import com.example.securecustomerapi.dto.CustomerRequestDTO;
import com.example.securecustomerapi.dto.CustomerResponseDTO;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CustomerServiceImpl implements CustomerService {

    @Override
    public List<CustomerResponseDTO> getAllCustomers() {
        return new ArrayList<>();
    }

    @Override
    public CustomerResponseDTO getCustomerById(Long id) {
        return null;
    }

    @Override
    public CustomerResponseDTO createCustomer(CustomerRequestDTO requestDTO) {
        return null;
    }

    @Override
    public CustomerResponseDTO updateCustomer(Long id, CustomerRequestDTO requestDTO) {
        return null;
    }

    @Override
    public void deleteCustomer(Long id) {
        // nothing
    }

    @Override
    public List<CustomerResponseDTO> searchCustomers(String keyword) {
        return new ArrayList<>();
    }

    @Override
    public List<CustomerResponseDTO> getCustomersByStatus(String status) {
        return new ArrayList<>();
    }

    @Override
    public List<CustomerResponseDTO> advancedSearch(String name, String email, String status) {
        return new ArrayList<>();
    }

    @Override
    public org.springframework.data.domain.Page<CustomerResponseDTO> getAllCustomers(int page, int size) {
        return org.springframework.data.domain.Page.empty();
    }
}

