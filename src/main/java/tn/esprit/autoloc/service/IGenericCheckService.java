package tn.esprit.autoloc.service;

public interface IGenericCheckService<T> {

    boolean check(T entity, boolean isNew);
}
