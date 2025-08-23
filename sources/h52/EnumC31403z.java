package h52;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: FlightsDetailsAndFaresScrollAnalytics.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m122960d2 = {"Lh52/z;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: h52.z */
/* loaded from: classes19.dex */
public final class EnumC31403z {

    /* renamed from: d */
    public static final EnumC31403z f117734d = new EnumC31403z("SCROLL_UP", 0);

    /* renamed from: e */
    public static final EnumC31403z f117735e = new EnumC31403z("SCROLL_DOWN", 1);

    /* renamed from: f */
    public static final EnumC31403z f117736f = new EnumC31403z("SCROLL_LEFT", 2);

    /* renamed from: g */
    public static final EnumC31403z f117737g = new EnumC31403z("SCROLL_RIGHT", 3);

    /* renamed from: h */
    public static final EnumC31403z f117738h = new EnumC31403z("SCROLL_DOWN_WITH_BUTTON_CLICK", 4);

    /* renamed from: i */
    public static final /* synthetic */ EnumC31403z[] f117739i;

    /* renamed from: j */
    public static final /* synthetic */ EnumEntries f117740j;

    static {
        EnumC31403z[] enumC31403zArrM93567a = m93567a();
        f117739i = enumC31403zArrM93567a;
        f117740j = EnumEntriesKt.m123683a(enumC31403zArrM93567a);
    }

    public EnumC31403z(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC31403z[] m93567a() {
        return new EnumC31403z[]{f117734d, f117735e, f117736f, f117737g, f117738h};
    }

    public static EnumC31403z valueOf(String str) {
        return (EnumC31403z) Enum.valueOf(EnumC31403z.class, str);
    }

    public static EnumC31403z[] values() {
        return (EnumC31403z[]) f117739i.clone();
    }
}
