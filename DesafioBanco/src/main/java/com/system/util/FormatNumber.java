package com.system.util;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class FormatNumber {

    private FormatNumber(){}

    public static double formatMoney(BigDecimal value){
        BigDecimal truncated = value.setScale(2, RoundingMode.DOWN);
        return truncated.doubleValue();
    }
}
