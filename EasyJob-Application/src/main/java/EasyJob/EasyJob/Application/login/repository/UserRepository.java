package EasyJob.EasyJob.Application.login.repository;

import EasyJob.EasyJob.Application.login.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User,String> {

    //Using Optional to avoid NullPointerException.
    Optional<User> findByEmail(String email);
    Optional<User> findByUsername(String username);

}
