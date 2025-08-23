package yh2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PropertyAvailabilityData.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m122960d2 = {"Lyh2/g;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: yh2.g */
/* loaded from: classes19.dex */
public final class EnumC85449g {

    /* renamed from: d */
    public static final EnumC85449g f352709d = new EnumC85449g("AVAILABLE", 0);

    /* renamed from: e */
    public static final EnumC85449g f352710e = new EnumC85449g("UNAVAILABLE", 1);

    /* renamed from: f */
    public static final EnumC85449g f352711f = new EnumC85449g("AM_UNAVAILABLE", 2);

    /* renamed from: g */
    public static final EnumC85449g f352712g = new EnumC85449g("PM_UNAVAILABLE", 3);

    /* renamed from: h */
    public static final /* synthetic */ EnumC85449g[] f352713h;

    /* renamed from: i */
    public static final /* synthetic */ EnumEntries f352714i;

    static {
        EnumC85449g[] enumC85449gArrM268476a = m268476a();
        f352713h = enumC85449gArrM268476a;
        f352714i = EnumEntriesKt.m123683a(enumC85449gArrM268476a);
    }

    public EnumC85449g(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC85449g[] m268476a() {
        return new EnumC85449g[]{f352709d, f352710e, f352711f, f352712g};
    }

    public static EnumC85449g valueOf(String str) {
        return (EnumC85449g) Enum.valueOf(EnumC85449g.class, str);
    }

    public static EnumC85449g[] values() {
        return (EnumC85449g[]) f352713h.clone();
    }
}
