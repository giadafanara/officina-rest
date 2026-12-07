package persistence.repository;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;
import persistence.entity.Proprietario;

@ApplicationScoped
public class ProprietarioRepository implements PanacheRepositoryBase<Proprietario, Integer> {

}
