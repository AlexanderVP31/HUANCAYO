package com.municipalidad.huancayo.domain.port;

import com.municipalidad.huancayo.domain.model.User;

public interface IUserRepository {
    User save(User user);
    User findByEmail(String email);
    User findById(Integer id);
}
