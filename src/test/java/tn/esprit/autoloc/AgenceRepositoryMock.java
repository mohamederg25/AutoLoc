package tn.esprit.autoloc;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import tn.esprit.autoloc.domain.Agence;

@Repository
interface AgenceRepositoryMock extends CrudRepository<Agence, Long> {
}
