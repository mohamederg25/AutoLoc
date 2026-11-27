package tn.esprit.autoloc.web.mapper;

import java.util.List;

/**
 * Contrat commun des mappers entité <-> DTO (y compris pour les listes).
 *
 * @param <E> type de l'entité
 * @param <D> type du DTO
 */
public interface GenericMapper<E, D> {

    D toDto(E entity);

    E fromDto(D dto);

    List<D> toDtoList(List<E> entities);

    List<E> fromDtoList(List<D> dtos);
}
