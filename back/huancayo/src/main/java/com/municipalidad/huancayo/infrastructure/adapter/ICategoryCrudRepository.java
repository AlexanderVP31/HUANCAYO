package com.municipalidad.huancayo.infrastructure.adapter;

import com.municipalidad.huancayo.infrastructure.entity.CategoryEntity;
import org.springframework.data.repository.CrudRepository;

public interface ICategoryCrudRepository extends CrudRepository<CategoryEntity, Integer> {

}
