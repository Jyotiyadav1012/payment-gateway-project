package com.MajorProject.GfgMajorProject.consumer;

import com.MajorProject.CommonConstants;
import com.MajorProject.GfgMajorProject.dto.WalletDto;
import com.MajorProject.GfgMajorProject.model.Wallet;
import com.MajorProject.GfgMajorProject.repository.WalletRepo;
import com.MajorProject.GfgMajorProject.service.WalletServiceImpl;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.json.simple.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class KafkaCreatedConsumer {

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private WalletServiceImpl walletService;

    @Autowired
    private KafkaTemplate<String,String> kafkaTemplate;


    @Autowired
    private WalletRepo walletRepo;






    //consumer
    @KafkaListener(topics = {CommonConstants.USER_ALTERATION_TOPIC}, groupId = "${wallet.group.id}")
    public void userUpdated(String message) throws JsonProcessingException {
        JSONObject jsonObject = objectMapper.readValue(message, JSONObject.class);
        Integer userId = (Integer) jsonObject.get(CommonConstants.USER_ID);
        String isNewUser = (String) jsonObject.get(CommonConstants.IS_NEW_USER);
        if (isNewUser.equals("true")) {
            WalletDto walletDto = WalletDto.builder()
                    .userId(userId)
                    .build();
            Wallet wallet = walletService.addWallet(walletDto);
            if (wallet != null) {
                //as soon as wallet has been created just send  a notification that wallet has been created
                //now,it will act as producer
                kafkaTemplate.send(CommonConstants.WALLET_CREATION_TOPIC, objectMapper.writeValueAsString(jsonObject));

            }

        }
    }

//KAFKA will fix
        @KafkaListener(topics = {CommonConstants.TXN_INITATED_TOPIC}, groupId = "${wallet.group.txn}")
        public void doTxn(String message) throws JsonProcessingException {
            JSONObject jsonObject = objectMapper.readValue(message, JSONObject.class);
            //read the receiver id
            //read the sender id
            //make the transaction
            Integer senderId = (Integer) jsonObject.get(CommonConstants.senderUserId);
            Integer receiverId = (Integer)jsonObject.get(CommonConstants.receiverUserId);
            Double amount = (Double) jsonObject.get(CommonConstants.amount);
            Integer txnId = (Integer) jsonObject.get(CommonConstants.txnId);

            //update wallet for sender as well as receiver
            walletRepo.updateWallet(senderId,-amount);
            walletRepo.updateWallet(receiverId,amount);

            JSONObject jsonObjectComplted = new JSONObject();

            jsonObjectComplted.put(CommonConstants.txnId,txnId);
            kafkaTemplate.send(CommonConstants.TXN_COMPLETED_TOPIC,objectMapper.writeValueAsString(jsonObjectComplted));

    }




}
