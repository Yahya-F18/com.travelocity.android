package com.google.android.material.internal;

import android.R;
import android.annotation.TargetApi;
import android.content.Context;
import android.view.Window;
import androidx.annotation.NonNull;
import com.expedia.android.maps.api.DefaultPolylineConfiguration;
import nl3.C55414a;
import p423m3.C46079q1;

/* compiled from: EdgeToEdgeUtils.java */
/* renamed from: com.google.android.material.internal.d */
/* loaded from: classes10.dex */
public class C18966d {
    /* renamed from: a */
    public static void m51068a(@NonNull Window window, boolean z14, Integer num, Integer num2) {
        boolean z15 = num == null || num.intValue() == 0;
        boolean z16 = num2 == null || num2.intValue() == 0;
        if (z15 || z16) {
            int iM172599b = C55414a.m172599b(window.getContext(), R.attr.colorBackground, DefaultPolylineConfiguration.color);
            if (z15) {
                num = Integer.valueOf(iM172599b);
            }
            if (z16) {
                num2 = Integer.valueOf(iM172599b);
            }
        }
        C46079q1.m145380b(window, !z14);
        int iM51070c = m51070c(window.getContext(), z14);
        int iM51069b = m51069b(window.getContext(), z14);
        window.setStatusBarColor(iM51070c);
        window.setNavigationBarColor(iM51069b);
        m51073f(window, m51071d(iM51070c, C55414a.m172604g(num.intValue())));
        m51072e(window, m51071d(iM51069b, C55414a.m172604g(num2.intValue())));
    }

    @TargetApi(21)
    /* renamed from: b */
    public static int m51069b(Context context, boolean z14) {
        if (z14) {
            return 0;
        }
        return C55414a.m172599b(context, R.attr.navigationBarColor, DefaultPolylineConfiguration.color);
    }

    @TargetApi(21)
    /* renamed from: c */
    public static int m51070c(Context context, boolean z14) {
        if (z14) {
            return 0;
        }
        return C55414a.m172599b(context, R.attr.statusBarColor, DefaultPolylineConfiguration.color);
    }

    /* renamed from: d */
    public static boolean m51071d(int i14, boolean z14) {
        if (C55414a.m172604g(i14)) {
            return true;
        }
        return i14 == 0 && z14;
    }

    /* renamed from: e */
    public static void m51072e(@NonNull Window window, boolean z14) {
        C46079q1.m145379a(window, window.getDecorView()).m145424d(z14);
    }

    /* renamed from: f */
    public static void m51073f(@NonNull Window window, boolean z14) {
        C46079q1.m145379a(window, window.getDecorView()).m145425e(z14);
    }
}
