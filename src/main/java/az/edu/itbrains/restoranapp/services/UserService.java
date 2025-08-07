package az.edu.itbrains.restoranapp.services;

import az.edu.itbrains.restoranapp.dtos.user.RegisterDto;

public interface UserService {
    boolean registerUser(RegisterDto registerDto);
}
