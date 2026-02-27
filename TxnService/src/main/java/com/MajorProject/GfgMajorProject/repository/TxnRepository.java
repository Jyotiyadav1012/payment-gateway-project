package com.MajorProject.GfgMajorProject.repository;

import com.MajorProject.GfgMajorProject.model.Txn;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import javax.swing.text.html.Option;
import java.util.Optional;

public interface TxnRepository extends JpaRepository<Txn,Integer> {

    Optional<Txn> findById(Integer id);
}
