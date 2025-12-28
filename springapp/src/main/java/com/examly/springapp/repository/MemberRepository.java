package com.examly.springapp.repository;

import com.examly.springapp.model.Member;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MemberRepository
        extends PagingAndSortingRepository<Member, Long> {
}
