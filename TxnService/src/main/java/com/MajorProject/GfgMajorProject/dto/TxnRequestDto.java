package com.MajorProject.GfgMajorProject.dto;

import com.MajorProject.GfgMajorProject.model.TxnStatus;
import jakarta.persistence.Entity;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class TxnRequestDto {
    private Integer senderId;
    private Integer receiverId;
    Double amount;
}
