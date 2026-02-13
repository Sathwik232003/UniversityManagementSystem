package org.university.service;

import org.university.dto.UserCreateRequest;
import org.university.entity.User;

public interface UserService {
	User registetr(UserCreateRequest request);

}
