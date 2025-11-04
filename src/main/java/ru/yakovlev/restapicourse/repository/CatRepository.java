package ru.yakovlev.restapicourse.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.yakovlev.restapicourse.entity.Cat;

@Repository
public interface CatRepository extends JpaRepository<Cat, Integer> {

}