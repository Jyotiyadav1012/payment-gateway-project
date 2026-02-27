package com.MajorProject.GfgMajorProject.controller;

import com.MajorProject.GfgMajorProject.dto.TxnRequestDto;
import com.MajorProject.GfgMajorProject.model.Txn;
import com.MajorProject.GfgMajorProject.service.TxnServiceImpl;
import com.fasterxml.jackson.core.JsonProcessingException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/txns")
public class TxnController {

    @Autowired
    private TxnServiceImpl txnService;


    @PostMapping
    public Txn createTxn(@RequestBody TxnRequestDto txnRequestDto) throws JsonProcessingException {
        return txnService.createTxn(txnRequestDto);
    }
}
