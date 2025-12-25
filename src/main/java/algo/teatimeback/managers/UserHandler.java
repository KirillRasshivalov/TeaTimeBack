package algo.teatimeback.managers;

import algo.teatimeback.dto.RegisterRequest;
import algo.teatimeback.dto.UserInfo;
import algo.teatimeback.entity.UserTable;
import algo.teatimeback.eums.Roles;
import algo.teatimeback.repositories.Datasource;
import algo.teatimeback.repositories.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@Transactional
@RequiredArgsConstructor
public class UserHandler implements Datasource {

    private final UserRepository userRepository;

    @Override
    public void addUser(RegisterRequest user) {
        UserTable userTable = new UserTable();
        userTable.setUsername(user.getUsername());
        userTable.setPassword(user.getPassword());
        userTable.setEmail(user.getEmail());
        userTable.setRole(Roles.USER);
        userRepository.save(userTable);
    }

}
