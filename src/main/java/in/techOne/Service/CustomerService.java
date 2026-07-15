package in.techOne.Service;

import java.util.Collection;
import java.util.Collections;

import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import in.techOne.Entity.Customer;
import in.techOne.Repo.CustomerRepository;
import in.techOne.config.AppSecurityConfig;

@Service
public class CustomerService implements UserDetailsService {

	@Autowired
	private CustomerRepository customerRepository;

	@Autowired
	private BCryptPasswordEncoder bCryptPasswordEncoder;

	public boolean saveCustomer(Customer c) {
		String encode = bCryptPasswordEncoder.encode(c.getPwd());

		c.setPwd(encode);

		Customer save = customerRepository.save(c);

		return save.getCid() != null;

	}

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

		Customer c = customerRepository.findByEmail(username);

		return new User(c.getEmail(), c.getPwd(), Collections.EMPTY_LIST);
	}

}
