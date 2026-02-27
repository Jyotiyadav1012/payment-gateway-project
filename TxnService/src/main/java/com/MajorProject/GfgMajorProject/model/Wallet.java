package com.MajorProject.GfgMajorProject.model;

import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Wallet {

    private Integer id;

    private Integer userId;

    private Double balance;
}
