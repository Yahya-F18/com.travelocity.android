package com.salesforce.marketingcloud.analytics;

import android.annotation.SuppressLint;
import androidx.annotation.NonNull;
import java.util.List;

@SuppressLint({"UnknownNullness"})
/* renamed from: com.salesforce.marketingcloud.analytics.c */
/* loaded from: classes11.dex */
public final class C20076c {
    private C20076c() {
    }

    /* renamed from: a */
    public static String[] m57626a(@NonNull String str) {
        return str.split("\\s*,\\s*");
    }

    /* renamed from: a */
    public static String m57625a(List<C20075b> list) {
        StringBuilder sb4 = new StringBuilder();
        boolean z14 = true;
        for (C20075b c20075b : list) {
            if (c20075b != null) {
                if (z14) {
                    z14 = false;
                } else {
                    sb4.append(',');
                }
                sb4.append(c20075b.m57616d());
            }
        }
        return sb4.toString();
    }
}
