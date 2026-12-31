package com.ui.documindai.service;

import java.text.NumberFormat;
import java.util.Locale;

public class FormatNum {
    private String formatted;

    public void setFormat(int num) {
        NumberFormat format = NumberFormat.getCompactNumberInstance(Locale.US, NumberFormat.Style.SHORT);
        this.formatted = format.format(num);
    }

    public String getFormat() {
        return this.formatted;
    }
}
