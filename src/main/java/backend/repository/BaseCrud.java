package backend.repository;

import java.util.List;

public interface BaseCrud <T>{
    String save (T objectForSave);
    T getById (Long id);
    List<T> getAll ();
    String updateById (Long id, T objectForUpdate);
    String deleteById (Long id);
}
