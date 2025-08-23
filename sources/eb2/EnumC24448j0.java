package eb2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: TripsAction.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Leb2/j0;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: eb2.j0 */
/* loaded from: classes19.dex */
public final class EnumC24448j0 {

    /* renamed from: d */
    public static final EnumC24448j0 f86989d = new EnumC24448j0("EXTERNAL", 0);

    /* renamed from: e */
    public static final EnumC24448j0 f86990e = new EnumC24448j0("INTERNAL", 1);

    /* renamed from: f */
    public static final EnumC24448j0 f86991f = new EnumC24448j0("UNKNOWN", 2);

    /* renamed from: g */
    public static final /* synthetic */ EnumC24448j0[] f86992g;

    /* renamed from: h */
    public static final /* synthetic */ EnumEntries f86993h;

    static {
        EnumC24448j0[] enumC24448j0ArrM72219a = m72219a();
        f86992g = enumC24448j0ArrM72219a;
        f86993h = EnumEntriesKt.m123683a(enumC24448j0ArrM72219a);
    }

    public EnumC24448j0(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC24448j0[] m72219a() {
        return new EnumC24448j0[]{f86989d, f86990e, f86991f};
    }

    public static EnumC24448j0 valueOf(String str) {
        return (EnumC24448j0) Enum.valueOf(EnumC24448j0.class, str);
    }

    public static EnumC24448j0[] values() {
        return (EnumC24448j0[]) f86992g.clone();
    }
}
