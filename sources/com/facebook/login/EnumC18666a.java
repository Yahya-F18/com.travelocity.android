package com.facebook.login;

import java.util.Arrays;
import kotlin.Metadata;

/* compiled from: CodeChallengeMethod.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0013\b\u0002\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m122960d2 = {"Lcom/facebook/login/a;", "", "", "s", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "e", "facebook-common_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: com.facebook.login.a */
/* loaded from: classes9.dex */
public enum EnumC18666a {
    S256("S256"),
    PLAIN("plain");

    EnumC18666a(String str) {
    }

    /* renamed from: values, reason: to resolve conflict with enum method */
    public static EnumC18666a[] valuesCustom() {
        EnumC18666a[] enumC18666aArrValuesCustom = values();
        return (EnumC18666a[]) Arrays.copyOf(enumC18666aArrValuesCustom, enumC18666aArrValuesCustom.length);
    }
}
