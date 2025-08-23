package iq2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: LodgingScreenMode.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m122960d2 = {"Liq2/w;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: iq2.w */
/* loaded from: classes2.dex */
public final class EnumC35392w {

    /* renamed from: d */
    public static final EnumC35392w f135196d = new EnumC35392w("MAIN", 0);

    /* renamed from: e */
    public static final EnumC35392w f135197e = new EnumC35392w("DESTINATION", 1);

    /* renamed from: f */
    public static final EnumC35392w f135198f = new EnumC35392w("DATE_SELECTOR", 2);

    /* renamed from: g */
    public static final EnumC35392w f135199g = new EnumC35392w("TRAVELER_SELECTOR", 3);

    /* renamed from: h */
    public static final EnumC35392w f135200h = new EnumC35392w("ORIGIN", 4);

    /* renamed from: i */
    public static final /* synthetic */ EnumC35392w[] f135201i;

    /* renamed from: j */
    public static final /* synthetic */ EnumEntries f135202j;

    static {
        EnumC35392w[] enumC35392wArrM105759a = m105759a();
        f135201i = enumC35392wArrM105759a;
        f135202j = EnumEntriesKt.m123683a(enumC35392wArrM105759a);
    }

    public EnumC35392w(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC35392w[] m105759a() {
        return new EnumC35392w[]{f135196d, f135197e, f135198f, f135199g, f135200h};
    }

    public static EnumC35392w valueOf(String str) {
        return (EnumC35392w) Enum.valueOf(EnumC35392w.class, str);
    }

    public static EnumC35392w[] values() {
        return (EnumC35392w[]) f135201i.clone();
    }
}
