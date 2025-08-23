package com.expedia.bookings.androidcommon.utils;

import ax3.C5701a;
import java.util.List;

/* loaded from: classes3.dex */
public class NetUtils {
    public static String getParamsForLogging(List<C5701a> list) {
        if (list == null) {
            return "";
        }
        StringBuilder sb4 = new StringBuilder();
        for (C5701a c5701a : list) {
            sb4.append(c5701a.m25966a() + "=" + c5701a.getValue() + "&");
        }
        return sb4.toString();
    }
}
