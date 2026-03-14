package com.municipalidad.huancayo.domain.port;

import com.municipalidad.huancayo.domain.model.Category;

public interface ICategoryRepository {
    Category save (Category category);
    Iterable<Category> findAll();
    Category findById(Integer id);
    void deleteById(Integer id);

}
