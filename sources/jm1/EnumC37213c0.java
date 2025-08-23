package jm1;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: CheckoutLogEvent.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Ljm1/c0;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jm1.c0 */
/* loaded from: classes18.dex */
public final class EnumC37213c0 {

    /* renamed from: d */
    public static final EnumC37213c0 f143006d = new EnumC37213c0("NETWORK", 0);

    /* renamed from: e */
    public static final EnumC37213c0 f143007e = new EnumC37213c0("CACHE", 1);

    /* renamed from: f */
    public static final /* synthetic */ EnumC37213c0[] f143008f;

    /* renamed from: g */
    public static final /* synthetic */ EnumEntries f143009g;

    static {
        EnumC37213c0[] enumC37213c0ArrM111364a = m111364a();
        f143008f = enumC37213c0ArrM111364a;
        f143009g = EnumEntriesKt.m123683a(enumC37213c0ArrM111364a);
    }

    public EnumC37213c0(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC37213c0[] m111364a() {
        return new EnumC37213c0[]{f143006d, f143007e};
    }

    public static EnumC37213c0 valueOf(String str) {
        return (EnumC37213c0) Enum.valueOf(EnumC37213c0.class, str);
    }

    public static EnumC37213c0[] values() {
        return (EnumC37213c0[]) f143008f.clone();
    }
}
