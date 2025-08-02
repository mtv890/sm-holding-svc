package com.shilton.smholdingsvc.domain.holding;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class HoldingId implements Serializable {
    private String userId;
    private String symbol;
}
