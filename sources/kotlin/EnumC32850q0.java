package kotlin;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.cars.analytics.Analytics;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ShoppingQuickAccessFilterBar.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m122960d2 = {"Lhr2/q0;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "sort-and-filter_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: hr2.q0 */
/* loaded from: classes2.dex */
public final class EnumC32850q0 {

    /* renamed from: d */
    public static final EnumC32850q0 f123733d = new EnumC32850q0(Constants.LODGING_LOB_SURVEY, 0);

    /* renamed from: e */
    public static final EnumC32850q0 f123734e = new EnumC32850q0("FLIGHTS", 1);

    /* renamed from: f */
    public static final EnumC32850q0 f123735f = new EnumC32850q0(Analytics.CARS_LOB, 2);

    /* renamed from: g */
    public static final EnumC32850q0 f123736g = new EnumC32850q0("UNKNOWN", 3);

    /* renamed from: h */
    public static final /* synthetic */ EnumC32850q0[] f123737h;

    /* renamed from: i */
    public static final /* synthetic */ EnumEntries f123738i;

    static {
        EnumC32850q0[] enumC32850q0ArrM97417a = m97417a();
        f123737h = enumC32850q0ArrM97417a;
        f123738i = EnumEntriesKt.m123683a(enumC32850q0ArrM97417a);
    }

    public EnumC32850q0(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC32850q0[] m97417a() {
        return new EnumC32850q0[]{f123733d, f123734e, f123735f, f123736g};
    }

    public static EnumC32850q0 valueOf(String str) {
        return (EnumC32850q0) Enum.valueOf(EnumC32850q0.class, str);
    }

    public static EnumC32850q0[] values() {
        return (EnumC32850q0[]) f123737h.clone();
    }
}
