package org.university.service;

import java.util.Optional;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.university.dto.UserCreateRequest;
import org.university.entity.User;
import org.university.exception.DuplicateResourceException;
import org.university.repository.UserRepository;

@Service
public class UserServiceImpl  implements UserService{

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
 
    public UserServiceImpl(UserRepository userRepository,
                           PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }
 
   

	@Override
	public User registetr(UserCreateRequest request) {
		// TODO Auto-generated method stub
		System.out.println("yes");
		Optional<User> user2=userRepository.findByUsername(request.getUserName());
		if (!user2.isEmpty()) {
            throw new DuplicateResourceException(
                    "Username already exists: " + request.getUserName()
            );
            
        }
		
 
     
        User user = new User();
        user.setUsername(request.getUserName());
        user.setPassword(passwordEncoder.encode(request.getPassword())); 
        user.setEmail(request.getEmail());
        user.setRole(request.getRole());     
        user.setStatus("ACTIVE");                
        	System.out.println(user);
       
       User result= userRepository.save(user);
       return result;
        
		
	}
}