package algo.teatimeback.repositories;

import algo.teatimeback.entity.UserTable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<UserTable, Long> {

    UserTable findByUsername(String username);

    Boolean existsByUsername(String username);

    @Query("SELECT u.password FROM UserTable u WHERE u.username = :username")
    String findPasswordByUsername(@Param("username") String username);

}
