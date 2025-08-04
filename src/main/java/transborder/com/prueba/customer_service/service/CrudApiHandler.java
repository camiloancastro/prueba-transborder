package transborder.com.prueba.customer_service.service;

import org.springframework.data.domain.Page;

/**
 * Interfaz generica que define el CRUD para una entidad
 * @param <R> Objeto request
 * @param <S> Objeto response
 */
public interface CrudApiHandler <R, S>{

    S create(R request);

    S getById(Long id);

}
