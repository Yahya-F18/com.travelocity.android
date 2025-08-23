package com.salesforce.marketingcloud.util;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import java.util.Collection;

@SuppressLint({"UnknownNullness"})
/* renamed from: com.salesforce.marketingcloud.util.g */
/* loaded from: classes11.dex */
public final class C20351g {
    private C20351g() {
    }

    /* renamed from: a */
    public static boolean m59063a(boolean z14, String str) {
        if (z14) {
            return true;
        }
        throw new IllegalArgumentException(str);
    }

    /* renamed from: a */
    public static <T extends CharSequence> T m59060a(T t14, String str) {
        if (TextUtils.isEmpty(t14)) {
            throw new IllegalArgumentException(str);
        }
        return t14;
    }

    /* renamed from: a */
    public static <T extends Collection> T m59062a(T t14, String str) {
        if (t14.isEmpty()) {
            throw new IllegalArgumentException(str);
        }
        return t14;
    }

    /* renamed from: a */
    public static <T> T m59061a(T t14, String str) {
        if (t14 != null) {
            return t14;
        }
        throw new NullPointerException(str);
    }
}
