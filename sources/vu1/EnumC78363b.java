package vu1;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: CardContainerParent.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Lvu1/b;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: vu1.b */
/* loaded from: classes18.dex */
public final class EnumC78363b {

    /* renamed from: d */
    public static final EnumC78363b f320990d = new EnumC78363b("ComparisonHeader", 0);

    /* renamed from: e */
    public static final EnumC78363b f320991e = new EnumC78363b("ComparisonTable", 1);

    /* renamed from: f */
    public static final /* synthetic */ EnumC78363b[] f320992f;

    /* renamed from: g */
    public static final /* synthetic */ EnumEntries f320993g;

    static {
        EnumC78363b[] enumC78363bArrM246125a = m246125a();
        f320992f = enumC78363bArrM246125a;
        f320993g = EnumEntriesKt.m123683a(enumC78363bArrM246125a);
    }

    public EnumC78363b(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC78363b[] m246125a() {
        return new EnumC78363b[]{f320990d, f320991e};
    }

    public static EnumC78363b valueOf(String str) {
        return (EnumC78363b) Enum.valueOf(EnumC78363b.class, str);
    }

    public static EnumC78363b[] values() {
        return (EnumC78363b[]) f320992f.clone();
    }
}
