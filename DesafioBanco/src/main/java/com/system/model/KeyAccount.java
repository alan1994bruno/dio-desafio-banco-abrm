package com.system.model;

import java.util.Objects;

public record KeyAccount(String numberAgencyBank, String numberAccount) {

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        KeyAccount that = (KeyAccount) o;
        return Objects.equals(numberAccount, that.numberAccount) && Objects.equals(numberAgencyBank, that.numberAgencyBank);
    }

    @Override
    public int hashCode() {
        return Objects.hash(numberAgencyBank, numberAccount);
    }
}
