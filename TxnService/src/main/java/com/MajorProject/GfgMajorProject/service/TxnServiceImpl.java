package com.MajorProject.GfgMajorProject.service;

import com.MajorProject.CommonConstants;
import com.MajorProject.GfgMajorProject.dto.TxnRequestDto;
import com.MajorProject.GfgMajorProject.model.Txn;
import com.MajorProject.GfgMajorProject.model.TxnStatus;
import com.MajorProject.GfgMajorProject.model.Wallet;
import com.MajorProject.GfgMajorProject.repository.TxnRepository;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import exceptions.TxnException;
import org.json.simple.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class TxnServiceImpl {
    @Autowired
    private RestTemplate restTemplate;

    @Autowired
    private KafkaTemplate<String,String> kafkaTemplate;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private TxnRepository txnRepository;



    public Txn createTxn(TxnRequestDto txnRequestDto) throws JsonProcessingException {
        //first check if sender has right balance or not
        Integer senderId = txnRequestDto.getSenderId();
        Integer receiverId = txnRequestDto.getReceiverId();
        Double amount = txnRequestDto.getAmount();

        //sync call
        Wallet senderDetail = restTemplate.getForEntity("http://localhost:8081/wallets?userId="+senderId, Wallet.class).getBody();
        Wallet receiverDetail = restTemplate.getForEntity("http://localhost:8081/wallets?userId="+receiverId, Wallet.class).getBody();
        if(senderDetail == null || receiverDetail==null){
            //throw exception
             throw new TxnException("sender or receiver info is incorrect");
        }

        //check for balance
        if(senderDetail.getBalance()<amount){
            throw new TxnException("you don't have enough funds");
        }

        //make a kafka call to start the transaction
        //go to wallet service and make the payment
        //async or sync call
        //async call
        //send userId for both sender and receiver
        //amount
        JSONObject jsonObject = new JSONObject();
        jsonObject.put(CommonConstants.senderUserId,senderDetail.getUserId());
        jsonObject.put(CommonConstants.receiverUserId,receiverDetail.getUserId());
        jsonObject.put(CommonConstants.amount,amount);




        Txn txn = Txn.builder()
                .amount(amount)
                .txnStatus(TxnStatus.INITIATED)
                .receiverId(receiverDetail.getUserId())
                .senderId(senderDetail.getUserId())
                .build();
        txn = txnRepository.save(txn);
        jsonObject.put(CommonConstants.txnId,txn.getId());
        kafkaTemplate.send(CommonConstants.TXN_INITATED_TOPIC,objectMapper.writeValueAsString(jsonObject));
        return txn;

    }
}
