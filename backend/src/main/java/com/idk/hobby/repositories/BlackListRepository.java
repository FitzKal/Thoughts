package com.idk.hobby.repositories;

import com.idk.hobby.models.JWTBlackListedTokens;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BlackListRepository extends JpaRepository<JWTBlackListedTokens,String> {
}
