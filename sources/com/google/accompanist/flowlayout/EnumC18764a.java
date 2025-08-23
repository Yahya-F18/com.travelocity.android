package com.google.accompanist.flowlayout;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: Flow.kt */
@Deprecated
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lcom/google/accompanist/flowlayout/a;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "flowlayout_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: com.google.accompanist.flowlayout.a */
/* loaded from: classes10.dex */
public final class EnumC18764a {

    /* renamed from: d */
    public static final EnumC18764a f61125d = new EnumC18764a("Center", 0);

    /* renamed from: e */
    public static final EnumC18764a f61126e = new EnumC18764a("Start", 1);

    /* renamed from: f */
    public static final EnumC18764a f61127f = new EnumC18764a("End", 2);

    /* renamed from: g */
    public static final /* synthetic */ EnumC18764a[] f61128g;

    /* renamed from: h */
    public static final /* synthetic */ EnumEntries f61129h;

    static {
        EnumC18764a[] enumC18764aArrM49515a = m49515a();
        f61128g = enumC18764aArrM49515a;
        f61129h = EnumEntriesKt.m123683a(enumC18764aArrM49515a);
    }

    public EnumC18764a(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC18764a[] m49515a() {
        return new EnumC18764a[]{f61125d, f61126e, f61127f};
    }

    public static EnumC18764a valueOf(String str) {
        return (EnumC18764a) Enum.valueOf(EnumC18764a.class, str);
    }

    public static EnumC18764a[] values() {
        return (EnumC18764a[]) f61128g.clone();
    }
}
