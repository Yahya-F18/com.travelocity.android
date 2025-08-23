package jm1;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: CheckoutSignal.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Ljm1/o0;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jm1.o0 */
/* loaded from: classes18.dex */
public final class EnumC37260o0 {

    /* renamed from: d */
    public static final EnumC37260o0 f143150d = new EnumC37260o0("PRE_BOOK_MESSAGE", 0);

    /* renamed from: e */
    public static final EnumC37260o0 f143151e = new EnumC37260o0("POST_BOOK_MESSAGE", 1);

    /* renamed from: f */
    public static final /* synthetic */ EnumC37260o0[] f143152f;

    /* renamed from: g */
    public static final /* synthetic */ EnumEntries f143153g;

    static {
        EnumC37260o0[] enumC37260o0ArrM111435a = m111435a();
        f143152f = enumC37260o0ArrM111435a;
        f143153g = EnumEntriesKt.m123683a(enumC37260o0ArrM111435a);
    }

    public EnumC37260o0(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC37260o0[] m111435a() {
        return new EnumC37260o0[]{f143150d, f143151e};
    }

    public static EnumC37260o0 valueOf(String str) {
        return (EnumC37260o0) Enum.valueOf(EnumC37260o0.class, str);
    }

    public static EnumC37260o0[] values() {
        return (EnumC37260o0[]) f143152f.clone();
    }
}
