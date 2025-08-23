package com.google.android.material.internal;

import android.os.Build;
import java.util.Locale;

/* compiled from: ManufacturerUtils.java */
/* renamed from: com.google.android.material.internal.f */
/* loaded from: classes10.dex */
public class C18968f {
    /* renamed from: a */
    public static boolean m51075a() {
        return m51076b() || m51078d();
    }

    /* renamed from: b */
    public static boolean m51076b() {
        return Build.MANUFACTURER.toLowerCase(Locale.ENGLISH).equals("lge");
    }

    /* renamed from: c */
    public static boolean m51077c() {
        return Build.MANUFACTURER.toLowerCase(Locale.ENGLISH).equals("meizu");
    }

    /* renamed from: d */
    public static boolean m51078d() {
        return Build.MANUFACTURER.toLowerCase(Locale.ENGLISH).equals("samsung");
    }
}
