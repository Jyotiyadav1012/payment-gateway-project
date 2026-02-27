package com.MajorProject.GfgMajorProject.repository;

import com.MajorProject.GfgMajorProject.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface UserRepo extends JpaRepository<User,Integer> {

    User findByContactNo(String contactNo);
}
