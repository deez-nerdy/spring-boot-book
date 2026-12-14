package spring.bookstore.springbootintro.service.user;

import java.util.Set;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import spring.bookstore.springbootintro.dto.request.UserRegistrationRequestDto;
import spring.bookstore.springbootintro.dto.response.UserResponseDto;
import spring.bookstore.springbootintro.exception.RegistrationException;
import spring.bookstore.springbootintro.mapper.UserMapper;
import spring.bookstore.springbootintro.model.Role;
import spring.bookstore.springbootintro.model.RoleName;
import spring.bookstore.springbootintro.model.ShoppingCart;
import spring.bookstore.springbootintro.model.User;
import spring.bookstore.springbootintro.repository.role.RoleRepository;
import spring.bookstore.springbootintro.repository.shopping.cart.ShoppingCartRepository;
import spring.bookstore.springbootintro.repository.user.UserRepository;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final PasswordEncoder passwordEncoder;
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final UserMapper userMapper;
    private final ShoppingCartRepository shoppingCartRepository;

    @Transactional
    @Override
    public UserResponseDto register(UserRegistrationRequestDto userRegistrationRequestDto)
            throws RegistrationException {
        if (userRepository.existsByEmail(userRegistrationRequestDto.getEmail())) {
            throw new RegistrationException("Email already exists: "
                    + userRegistrationRequestDto.getEmail());
        }

        User user = userMapper.toUser(userRegistrationRequestDto);
        user.setPassword(
                passwordEncoder.encode(userRegistrationRequestDto.getPassword())
        );

        Role userRole = roleRepository.getRoleByRoleName(RoleName.USER);
        user.setRoles(Set.of(userRole));

        User savedUser = userRepository.save(user);

        ShoppingCart shoppingCart = new ShoppingCart();
        shoppingCart.setUser(savedUser);
        shoppingCartRepository.save(shoppingCart);

        return userMapper.toUserResponse(savedUser);
    }
}
