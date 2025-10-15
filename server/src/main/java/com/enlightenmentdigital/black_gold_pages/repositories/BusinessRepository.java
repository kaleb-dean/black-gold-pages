package com.enlightenmentdigital.black_gold_pages.repositories;

import java.util.List;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import com.enlightenmentdigital.black_gold_pages.models.Business;

@Repository
public interface BusinessRepository extends JpaRepository<Business, Integer> {
    @Query(value = """
            select b.*
            from business b
            join tags t on b.id = t.business_id
            where t.tag in :tags
            group By b.id 
            having count(Distinct t.tag) = :tagCount
            """, nativeQuery = true)
    List<Business> findAllByTags(@Param("tags") List<String> tags, @Param("tagCount") long tagCount);
    // Usage: 
    // List<String> tags = new List<String> OR List.of('', ...);
    // List<Business> results = businessRepository.findAllByTags(tags, tags.size());
}
