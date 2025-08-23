package kb2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: TripsImageSlimCardVM.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lkb2/p0;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kb2.p0 */
/* loaded from: classes19.dex */
public final class EnumC39101p0 {

    /* renamed from: d */
    public static final EnumC39101p0 f151624d = new EnumC39101p0("SELECTED", 0);

    /* renamed from: e */
    public static final EnumC39101p0 f151625e = new EnumC39101p0("UNSELECTED", 1);

    /* renamed from: f */
    public static final EnumC39101p0 f151626f = new EnumC39101p0("UNKNOWN", 2);

    /* renamed from: g */
    public static final /* synthetic */ EnumC39101p0[] f151627g;

    /* renamed from: h */
    public static final /* synthetic */ EnumEntries f151628h;

    static {
        EnumC39101p0[] enumC39101p0ArrM116802a = m116802a();
        f151627g = enumC39101p0ArrM116802a;
        f151628h = EnumEntriesKt.m123683a(enumC39101p0ArrM116802a);
    }

    public EnumC39101p0(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC39101p0[] m116802a() {
        return new EnumC39101p0[]{f151624d, f151625e, f151626f};
    }

    public static EnumC39101p0 valueOf(String str) {
        return (EnumC39101p0) Enum.valueOf(EnumC39101p0.class, str);
    }

    public static EnumC39101p0[] values() {
        return (EnumC39101p0[]) f151627g.clone();
    }
}
