package kb2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: TripsButtonVM.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m122960d2 = {"Lkb2/l0;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kb2.l0 */
/* loaded from: classes19.dex */
public final class EnumC39087l0 {

    /* renamed from: d */
    public static final EnumC39087l0 f151565d = new EnumC39087l0("PRIMARY", 0);

    /* renamed from: e */
    public static final EnumC39087l0 f151566e = new EnumC39087l0("SECONDARY", 1);

    /* renamed from: f */
    public static final EnumC39087l0 f151567f = new EnumC39087l0("TERTIARY", 2);

    /* renamed from: g */
    public static final EnumC39087l0 f151568g = new EnumC39087l0("UNKNOWN", 3);

    /* renamed from: h */
    public static final /* synthetic */ EnumC39087l0[] f151569h;

    /* renamed from: i */
    public static final /* synthetic */ EnumEntries f151570i;

    static {
        EnumC39087l0[] enumC39087l0ArrM116746a = m116746a();
        f151569h = enumC39087l0ArrM116746a;
        f151570i = EnumEntriesKt.m123683a(enumC39087l0ArrM116746a);
    }

    public EnumC39087l0(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC39087l0[] m116746a() {
        return new EnumC39087l0[]{f151565d, f151566e, f151567f, f151568g};
    }

    public static EnumC39087l0 valueOf(String str) {
        return (EnumC39087l0) Enum.valueOf(EnumC39087l0.class, str);
    }

    public static EnumC39087l0[] values() {
        return (EnumC39087l0[]) f151569h.clone();
    }
}
