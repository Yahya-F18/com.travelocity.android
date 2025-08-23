package j93;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: EGDSTeamTabButtonType.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m122960d2 = {"Lj93/d;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "air-app-excellence_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: j93.d */
/* loaded from: classes7.dex */
public final class EnumC36307d {

    /* renamed from: d */
    public static final EnumC36307d f139348d = new EnumC36307d("SELECTED", 0);

    /* renamed from: e */
    public static final EnumC36307d f139349e = new EnumC36307d("UNSELECTED", 1);

    /* renamed from: f */
    public static final EnumC36307d f139350f = new EnumC36307d("UNSELECTED_UNAVAILABLE", 2);

    /* renamed from: g */
    public static final EnumC36307d f139351g = new EnumC36307d("UNSELECTED_NEGATIVE", 3);

    /* renamed from: h */
    public static final EnumC36307d f139352h = new EnumC36307d("UNSELECTED_POSITIVE", 4);

    /* renamed from: i */
    public static final /* synthetic */ EnumC36307d[] f139353i;

    /* renamed from: j */
    public static final /* synthetic */ EnumEntries f139354j;

    static {
        EnumC36307d[] enumC36307dArrM108583a = m108583a();
        f139353i = enumC36307dArrM108583a;
        f139354j = EnumEntriesKt.m123683a(enumC36307dArrM108583a);
    }

    public EnumC36307d(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC36307d[] m108583a() {
        return new EnumC36307d[]{f139348d, f139349e, f139350f, f139351g, f139352h};
    }

    public static EnumC36307d valueOf(String str) {
        return (EnumC36307d) Enum.valueOf(EnumC36307d.class, str);
    }

    public static EnumC36307d[] values() {
        return (EnumC36307d[]) f139353i.clone();
    }
}
