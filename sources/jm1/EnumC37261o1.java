package jm1;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: CheckoutSignal.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Ljm1/o1;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jm1.o1 */
/* loaded from: classes18.dex */
public final class EnumC37261o1 {

    /* renamed from: d */
    public static final EnumC37261o1 f143154d = new EnumC37261o1("Initiate", 0);

    /* renamed from: e */
    public static final EnumC37261o1 f143155e = new EnumC37261o1("Success", 1);

    /* renamed from: f */
    public static final /* synthetic */ EnumC37261o1[] f143156f;

    /* renamed from: g */
    public static final /* synthetic */ EnumEntries f143157g;

    static {
        EnumC37261o1[] enumC37261o1ArrM111436a = m111436a();
        f143156f = enumC37261o1ArrM111436a;
        f143157g = EnumEntriesKt.m123683a(enumC37261o1ArrM111436a);
    }

    public EnumC37261o1(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC37261o1[] m111436a() {
        return new EnumC37261o1[]{f143154d, f143155e};
    }

    public static EnumC37261o1 valueOf(String str) {
        return (EnumC37261o1) Enum.valueOf(EnumC37261o1.class, str);
    }

    public static EnumC37261o1[] values() {
        return (EnumC37261o1[]) f143156f.clone();
    }
}
