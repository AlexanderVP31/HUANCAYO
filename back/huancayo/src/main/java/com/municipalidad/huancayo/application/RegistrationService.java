package com.municipalidad.huancayo.application;

import com.municipalidad.huancayo.domain.model.User;
import com.municipalidad.huancayo.domain.port.IUserRepository;

public class RegistrationService {
    private final IUserRepository iUserRepository;

    public RegistrationService(IUserRepository iUserRepository) {
        this.iUserRepository = iUserRepository;
    }

    public User register (User user){
        return iUserRepository.save(user);
    }
}
