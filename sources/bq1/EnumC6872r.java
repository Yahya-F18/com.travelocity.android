package bq1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: LoadingModels.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, m122960d2 = {"Lbq1/r;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: bq1.r */
/* loaded from: classes18.dex */
public final class EnumC6872r {

    /* renamed from: d */
    public static final EnumC6872r f35858d = new EnumC6872r("Hotel", 0);

    /* renamed from: e */
    public static final EnumC6872r f35859e = new EnumC6872r("Flight", 1);

    /* renamed from: f */
    public static final EnumC6872r f35860f = new EnumC6872r("HotelFlight", 2);

    /* renamed from: g */
    public static final EnumC6872r f35861g = new EnumC6872r("Prebundle", 3);

    /* renamed from: h */
    public static final EnumC6872r f35862h = new EnumC6872r("Car", 4);

    /* renamed from: i */
    public static final EnumC6872r f35863i = new EnumC6872r("Unknown", 5);

    /* renamed from: j */
    public static final /* synthetic */ EnumC6872r[] f35864j;

    /* renamed from: k */
    public static final /* synthetic */ EnumEntries f35865k;

    static {
        EnumC6872r[] enumC6872rArrM29556a = m29556a();
        f35864j = enumC6872rArrM29556a;
        f35865k = EnumEntriesKt.m123683a(enumC6872rArrM29556a);
    }

    public EnumC6872r(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC6872r[] m29556a() {
        return new EnumC6872r[]{f35858d, f35859e, f35860f, f35861g, f35862h, f35863i};
    }

    public static EnumC6872r valueOf(String str) {
        return (EnumC6872r) Enum.valueOf(EnumC6872r.class, str);
    }

    public static EnumC6872r[] values() {
        return (EnumC6872r[]) f35864j.clone();
    }
}
