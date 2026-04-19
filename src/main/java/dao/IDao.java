package dao;

import java.util.List;

/**
 * Interface DAO générique — définit les 5 opérations CRUD de base.
 * @param <T> Type de l'entité gérée
 */
public interface IDao<T> {
    boolean create(T o);
    boolean delete(T o);
    boolean update(T o);
    T findById(int id);
    List<T> findAll();
}
