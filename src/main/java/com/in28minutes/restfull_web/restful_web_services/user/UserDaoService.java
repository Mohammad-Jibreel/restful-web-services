package com.in28minutes.restfull_web.restful_web_services.user;

import java.net.URI;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

@Component
public class UserDaoService {
	private static int userCount=0;

	private static List<User> users=new ArrayList<>();
	
	static {
		 users.add(new User(++userCount,"adam",LocalDate.now().plusYears(1)));
		 users.add(new User(++userCount,"Eve",LocalDate.now().minusYears(10)));
		 users.add(new User(++userCount,"Jim",LocalDate.now().plusYears(10)));

	}
	
	public List<User> findAll() {
		return users;
	}
	
	public User findOne(int id ) {
		Predicate<? super User > predicate = user -> user.getId()==id;
		return users.stream().filter(predicate).findFirst().orElse(null);
	}
	
	public User save(User user) {
		user.setId(++userCount);
		users.add(user);
		return  user;
	
	}
	
	public void deleteById(int id ) {
		
		Predicate <? super User> predicate= user->user.getId()==id;
		users.removeIf(predicate);
	}
}
