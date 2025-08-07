package az.edu.itbrains.restoranapp.services.impls;

import az.edu.itbrains.restoranapp.dtos.user.RegisterDto;
import az.edu.itbrains.restoranapp.models.User;
import az.edu.itbrains.restoranapp.repositories.UserRepository;
import az.edu.itbrains.restoranapp.services.UserService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;


@Service
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserServiceImpl(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public boolean registerUser(RegisterDto registerDto) {
        User findUser = userRepository.findByEmail(registerDto.getEmail());
        if(findUser != null){
            return false;
        }
        String password = passwordEncoder.encode(registerDto.getPassword());
        User user = new User();
        user.setFirstName(registerDto.getFirstName());
        user.setLastName(registerDto.getLastName());
        user.setEmail(registerDto.getEmail());
        user.setPassword(password);
        user.setEmailToken("dsahdhuasduha");
        userRepository.save(user);

        return true;
    }
}
