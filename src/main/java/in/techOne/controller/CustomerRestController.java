package in.techOne.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import in.techOne.Entity.Customer;
import in.techOne.Service.CustomerService;

@RestController
public class CustomerRestController {

	@Autowired
	private CustomerService customerService;

	@Autowired
	private AuthenticationManager aManager;

	@PostMapping("/login")
	public ResponseEntity<String> login(@RequestBody Customer c) {
		UsernamePasswordAuthenticationToken uToken = new UsernamePasswordAuthenticationToken(c.getEmail(), c.getPwd());

		// verify login details valid or not
		Authentication authenticate = aManager.authenticate(uToken);

		boolean authenticated = authenticate.isAuthenticated();

		if (authenticated) {
			return new ResponseEntity<String>("Welcome", HttpStatus.OK);
		} else {
			return new ResponseEntity<String>("Failed", HttpStatus.BAD_REQUEST);
		}
	}

	@PostMapping("/register")
	public ResponseEntity<String> registerCustomer(@RequestBody Customer c) {
		boolean saveCustomer = customerService.saveCustomer(c);

		if (saveCustomer) {
			return new ResponseEntity<>("Success", HttpStatus.CREATED);
		} else {
			return new ResponseEntity<String>("Failed", HttpStatus.INTERNAL_SERVER_ERROR);
		}

	}
}
