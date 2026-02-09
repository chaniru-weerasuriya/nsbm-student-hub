package lk.nsbm.studenthub.service;

import lk.nsbm.studenthub.dto.RegisterRequest;
import lk.nsbm.studenthub.entity.AppUser;

public interface UserService {
    AppUser registerUser(RegisterRequest request);
}
