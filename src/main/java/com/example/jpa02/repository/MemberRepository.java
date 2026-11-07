package com.example.jpa02.repository;

import com.example.jpa02.entity.JpaMember;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MemberRepository extends JpaRepository<JpaMember,Long> {

}
