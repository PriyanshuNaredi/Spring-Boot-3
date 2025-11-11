package com.PNaredi.Content_Calendar.repository;

import com.PNaredi.Content_Calendar.model.Content;
import com.PNaredi.Content_Calendar.model.Status;
import org.springframework.data.jdbc.repository.query.Query;
import org.springframework.data.repository.ListCrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

// Uses Spring Data JDBC for database simplification
public interface ContentRepository extends ListCrudRepository<Content,Integer> {

        // query derivation
        List<Content> findAllByTitleContains(String keyword);

        // manual query
        @Query("""
            SELECT * FROM Content 
            WHERE status = :status
            """)
        List<Content> listByStatusEquals(@Param("status") Status status);

}
