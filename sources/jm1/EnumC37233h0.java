package jm1;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: CheckoutSignal.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Ljm1/h0;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jm1.h0 */
/* loaded from: classes18.dex */
public final class EnumC37233h0 {

    /* renamed from: d */
    public static final EnumC37233h0 f143098d = new EnumC37233h0("RECOVERABLE", 0);

    /* renamed from: e */
    public static final EnumC37233h0 f143099e = new EnumC37233h0("NON_RECOVERABLE", 1);

    /* renamed from: f */
    public static final /* synthetic */ EnumC37233h0[] f143100f;

    /* renamed from: g */
    public static final /* synthetic */ EnumEntries f143101g;

    static {
        EnumC37233h0[] enumC37233h0ArrM111385a = m111385a();
        f143100f = enumC37233h0ArrM111385a;
        f143101g = EnumEntriesKt.m123683a(enumC37233h0ArrM111385a);
    }

    public EnumC37233h0(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC37233h0[] m111385a() {
        return new EnumC37233h0[]{f143098d, f143099e};
    }

    public static EnumC37233h0 valueOf(String str) {
        return (EnumC37233h0) Enum.valueOf(EnumC37233h0.class, str);
    }

    public static EnumC37233h0[] values() {
        return (EnumC37233h0[]) f143100f.clone();
    }
}
