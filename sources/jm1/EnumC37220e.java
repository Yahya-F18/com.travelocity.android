package jm1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: CheckoutContextProvider.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, m122960d2 = {"Ljm1/e;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "m", "n", "o", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jm1.e */
/* loaded from: classes18.dex */
public final class EnumC37220e {

    /* renamed from: d */
    public static final EnumC37220e f143050d = new EnumC37220e("HCOM", 0);

    /* renamed from: e */
    public static final EnumC37220e f143051e = new EnumC37220e("BEX", 1);

    /* renamed from: f */
    public static final EnumC37220e f143052f = new EnumC37220e("VRBO", 2);

    /* renamed from: g */
    public static final EnumC37220e f143053g = new EnumC37220e("HOMEAWAY", 3);

    /* renamed from: h */
    public static final EnumC37220e f143054h = new EnumC37220e("ORBITZ", 4);

    /* renamed from: i */
    public static final EnumC37220e f143055i = new EnumC37220e("EBOOKERS", 5);

    /* renamed from: j */
    public static final EnumC37220e f143056j = new EnumC37220e("CHEAPTICKETS", 6);

    /* renamed from: k */
    public static final EnumC37220e f143057k = new EnumC37220e("CARRENTALS", 7);

    /* renamed from: l */
    public static final EnumC37220e f143058l = new EnumC37220e("TRAVELOCITY", 8);

    /* renamed from: m */
    public static final EnumC37220e f143059m = new EnumC37220e("WOTIF", 9);

    /* renamed from: n */
    public static final EnumC37220e f143060n = new EnumC37220e("LASTMINUTE", 10);

    /* renamed from: o */
    public static final EnumC37220e f143061o = new EnumC37220e("UNKNOWN", 11);

    /* renamed from: p */
    public static final /* synthetic */ EnumC37220e[] f143062p;

    /* renamed from: q */
    public static final /* synthetic */ EnumEntries f143063q;

    static {
        EnumC37220e[] enumC37220eArrM111371a = m111371a();
        f143062p = enumC37220eArrM111371a;
        f143063q = EnumEntriesKt.m123683a(enumC37220eArrM111371a);
    }

    public EnumC37220e(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC37220e[] m111371a() {
        return new EnumC37220e[]{f143050d, f143051e, f143052f, f143053g, f143054h, f143055i, f143056j, f143057k, f143058l, f143059m, f143060n, f143061o};
    }

    public static EnumC37220e valueOf(String str) {
        return (EnumC37220e) Enum.valueOf(EnumC37220e.class, str);
    }

    public static EnumC37220e[] values() {
        return (EnumC37220e[]) f143062p.clone();
    }
}
