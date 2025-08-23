package com.google.accompanist.flowlayout;

import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: Flow.kt */
@Deprecated
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Lcom/google/accompanist/flowlayout/e;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", "flowlayout_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: com.google.accompanist.flowlayout.e */
/* loaded from: classes10.dex */
public final class EnumC18768e {

    /* renamed from: d */
    public static final EnumC18768e f61147d = new EnumC18768e("Wrap", 0);

    /* renamed from: e */
    public static final EnumC18768e f61148e = new EnumC18768e("Expand", 1);

    /* renamed from: f */
    public static final /* synthetic */ EnumC18768e[] f61149f;

    /* renamed from: g */
    public static final /* synthetic */ EnumEntries f61150g;

    static {
        EnumC18768e[] enumC18768eArrM49522a = m49522a();
        f61149f = enumC18768eArrM49522a;
        f61150g = EnumEntriesKt.m123683a(enumC18768eArrM49522a);
    }

    public EnumC18768e(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC18768e[] m49522a() {
        return new EnumC18768e[]{f61147d, f61148e};
    }

    public static EnumC18768e valueOf(String str) {
        return (EnumC18768e) Enum.valueOf(EnumC18768e.class, str);
    }

    public static EnumC18768e[] values() {
        return (EnumC18768e[]) f61149f.clone();
    }
}
