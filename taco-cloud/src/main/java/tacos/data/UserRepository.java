package tacos.data;

import org.springframework.data.repository.CrudRepository;
import tacos.User;

public interface UserRepository extends CrudRepository<User, Long> {
<<<<<<< HEAD

  User findByUsername(String username);

=======
  User findByUsername(String username);
>>>>>>> 94e30ba0403af0ee104f951c7bfd8731a85ee655
}