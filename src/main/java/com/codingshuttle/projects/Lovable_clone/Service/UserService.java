package com.codingshuttle.projects.Lovable_clone.Service;

import com.codingshuttle.projects.Lovable_clone.dto.auth.UserProfileReponse;

public interface UserService {

    UserProfileReponse getProfile(Long userId);
}
