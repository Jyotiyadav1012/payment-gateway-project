package com.MajorProject.GfgMajorProject.consumer;

import com.MajorProject.CommonConstants;
import com.MajorProject.GfgMajorProject.model.Txn;
import com.MajorProject.GfgMajorProject.model.TxnStatus;
import com.MajorProject.GfgMajorProject.repository.TxnRepository;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.json.simple.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import java.util.Optional;


@Service
public class TxnCompltedConsumer {


    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private TxnRepository txnRepository;

    @KafkaListener(topics = {CommonConstants.TXN_COMPLETED_TOPIC}, groupId = "${txn.completed.id}")
    public void txnDone(String message) throws JsonProcessingException {
        JSONObject jsonObject = objectMapper.readValue(message, JSONObject.class);
        Integer txnId = (Integer) jsonObject.get(CommonConstants.txnId);
        //set status of this txn to be completed

        Optional<Txn> optionalTxn  = txnRepository.findById(txnId);
        if(optionalTxn.isPresent()){
            Txn txn = optionalTxn.get();
            txn.setTxnStatus(TxnStatus.SUCCESS);
            txnRepository.save(txn);
        }

    }
}
