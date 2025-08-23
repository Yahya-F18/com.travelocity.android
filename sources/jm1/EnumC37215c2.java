package jm1;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: CheckoutSignal.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Ljm1/c2;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jm1.c2 */
/* loaded from: classes18.dex */
public final class EnumC37215c2 {

    /* renamed from: d */
    public static final EnumC37215c2 f143012d = new EnumC37215c2("PRE_BOOK_VALIDATION", 0);

    /* renamed from: e */
    public static final EnumC37215c2 f143013e = new EnumC37215c2("POST_BOOK_VALIDATION", 1);

    /* renamed from: f */
    public static final /* synthetic */ EnumC37215c2[] f143014f;

    /* renamed from: g */
    public static final /* synthetic */ EnumEntries f143015g;

    static {
        EnumC37215c2[] enumC37215c2ArrM111366a = m111366a();
        f143014f = enumC37215c2ArrM111366a;
        f143015g = EnumEntriesKt.m123683a(enumC37215c2ArrM111366a);
    }

    public EnumC37215c2(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC37215c2[] m111366a() {
        return new EnumC37215c2[]{f143012d, f143013e};
    }

    public static EnumC37215c2 valueOf(String str) {
        return (EnumC37215c2) Enum.valueOf(EnumC37215c2.class, str);
    }

    public static EnumC37215c2[] values() {
        return (EnumC37215c2[]) f143014f.clone();
    }
}
