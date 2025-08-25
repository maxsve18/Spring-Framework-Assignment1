package se.yrgo.services.customers;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import se.yrgo.domain.Call;
import se.yrgo.domain.Customer;

public class CustomerManagementMockImpl implements CustomerManagementService {
	private HashMap<String,Customer> customerMap;



	public CustomerManagementMockImpl() {
		customerMap = new HashMap<String,Customer>();
		customerMap.put("OB74", new Customer("OB74" ,"Fargo Ltd", "some notes"));
		customerMap.put("NV10", new Customer("NV10" ,"North Ltd", "some other notes"));
		customerMap.put("RM210", new Customer("RM210" ,"River Ltd", "some more notes"));
	}


	@Override
	public void newCustomer(Customer newCustomer) {
        if (newCustomer != null && !customerMap.containsKey(newCustomer.getCustomerId())) {
            customerMap.put(newCustomer.getCustomerId(), newCustomer);
        }

	}

	@Override
	public void updateCustomer(Customer changedCustomer) {
        if (changedCustomer != null && customerMap.containsKey(changedCustomer.getCustomerId())) {
            customerMap.put(changedCustomer.getCustomerId(), changedCustomer);
        }

	}

	@Override
	public void deleteCustomer(Customer oldCustomer) {
		if (oldCustomer != null) {
			customerMap.remove(oldCustomer.getCustomerId());
		}

	}

	@Override
	public Customer findCustomerById(String customerId) throws CustomerNotFoundException {
		Customer customer = customerMap.get(customerId);
        if (customer == null) {
            throw new CustomerNotFoundException();
        }
		return customer;
	}

	@Override
	public List<Customer> findCustomersByName(String name) {
		List<Customer>  correspondingCustomer = new ArrayList<>();
        for (Customer customer : customerMap.values()) {
            if (customer.getCompanyName().equalsIgnoreCase(name)) {
                correspondingCustomer.add(customer);
            }
        }
		return correspondingCustomer;
	}

	@Override
	public List<Customer> getAllCustomers() {
		return new ArrayList<>(customerMap.values());
	}

	@Override
	public Customer getFullCustomerDetail(String customerId) throws CustomerNotFoundException {
		return findCustomerById(customerId);
	}


	@Override
	public void recordCall(List<String> customerIds, List<Call> callDetails ) throws CustomerNotFoundException {
        if (customerIds.size() != callDetails.size()) {
            throw new IllegalArgumentException("Both lists need to have the same size");
        }

        for (String customerId : customerIds) {
            if (!customerMap.containsKey(customerId)) {
                throw new CustomerNotFoundException();
            }
        }

        for (int i = 0; i < customerIds.size(); i++) {
            String customerId = customerIds.get(i);
            Call callDetail = callDetails.get(i);
            Customer customer = customerMap.get(customerId);

            customer.addCall(callDetail);
            System.out.println("Registered call for customer: " + customerId);
            System.out.println("Time and Date: " + callDetail.getTimeAndDate());
            System.out.println("Notes: " + callDetail.getNotes());

        }
	}
}
