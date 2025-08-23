package eb2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: TripsAction.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, m122960d2 = {"Leb2/o;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: eb2.o */
/* loaded from: classes19.dex */
public final class EnumC24457o {

    /* renamed from: d */
    public static final EnumC24457o f87041d = new EnumC24457o("ACTIVITY_PRODUCT", 0);

    /* renamed from: e */
    public static final EnumC24457o f87042e = new EnumC24457o("FLIGHT_SEARCH", 1);

    /* renamed from: f */
    public static final EnumC24457o f87043f = new EnumC24457o("LODGING_PRODUCT", 2);

    /* renamed from: g */
    public static final EnumC24457o f87044g = new EnumC24457o("CAR_PRODUCT", 3);

    /* renamed from: h */
    public static final EnumC24457o f87045h = new EnumC24457o("PACKAGE_PRODUCT", 4);

    /* renamed from: i */
    public static final EnumC24457o f87046i = new EnumC24457o("UNKNOWN", 5);

    /* renamed from: j */
    public static final /* synthetic */ EnumC24457o[] f87047j;

    /* renamed from: k */
    public static final /* synthetic */ EnumEntries f87048k;

    static {
        EnumC24457o[] enumC24457oArrM72244a = m72244a();
        f87047j = enumC24457oArrM72244a;
        f87048k = EnumEntriesKt.m123683a(enumC24457oArrM72244a);
    }

    public EnumC24457o(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC24457o[] m72244a() {
        return new EnumC24457o[]{f87041d, f87042e, f87043f, f87044g, f87045h, f87046i};
    }

    public static EnumC24457o valueOf(String str) {
        return (EnumC24457o) Enum.valueOf(EnumC24457o.class, str);
    }

    public static EnumC24457o[] values() {
        return (EnumC24457o[]) f87047j.clone();
    }
}
