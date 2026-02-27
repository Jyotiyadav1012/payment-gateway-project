package com.MajorProject.GfgMajorProject.dto;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class TxnUpdateDto {
    Integer senderUserId;
    Integer receiverUserId;
    Double amount;
}
