package com.orgsurat.util;

import java.time.LocalDate;

public class LetterNumberGenerator {

    // Format: 001/ORG/UKM/12/2025
    public static String generate(int runningNumber, String unit) {
        String no = String.format("%03d", runningNumber); // perhitungan + String
        LocalDate now = LocalDate.now();                  // Date
        String month = String.format("%02d", now.getMonthValue());
        String year = String.valueOf(now.getYear());

        return no + "/ORG/" + unit.toUpperCase() + "/" + month + "/" + year;
    }
}
