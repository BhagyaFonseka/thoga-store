package repository.custom.impl;

import model.Customer;
import repository.custom.CustomerRepository;

import java.util.List;

public class CustomerRepositoryImpl implements CustomerRepository {
    @Override
    public boolean save(Customer customer) {
        return false;
    }

    @Override
    public boolean update(Customer customer) {
        return false;
    }

    @Override
    public boolean delete(String s) {
        return false;
    }

    @Override
    public Customer searchBy(String s) {
        return null;
    }

    @Override
    public List<Customer> getAll() {
        return List.of();
    }
}
