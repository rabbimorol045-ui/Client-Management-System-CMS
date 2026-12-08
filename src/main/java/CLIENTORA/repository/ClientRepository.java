
package CLIENTORA.repository;

import CLIENTORA.model.Client;
import CLIENTORA.model.User;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ClientRepository extends JpaRepository<Client, Long> {

    // নির্দিষ্ট User-এর সব Client
    List<Client> findByUser(User user);

    // নির্দিষ্ট Client নির্দিষ্ট User-এর কি না যাচাই
    Optional<Client> findByIdAndUser(Long id, User user);

    // নির্দিষ্ট User-এর মোট Client সংখ্যা
    long countByUser(User user);
}
