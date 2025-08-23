package w22;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.flights.results.oneKeyLoyalty.presentation.view.OneKeyLoyaltyFragment;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: SeatSelectionHelper.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, m122960d2 = {"Lw22/k1;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "m", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: w22.k1 */
/* loaded from: classes19.dex */
public final class EnumC78744k1 {

    /* renamed from: d */
    public static final EnumC78744k1 f323168d = new EnumC78744k1("TRIP_SELECTED", 0);

    /* renamed from: e */
    public static final EnumC78744k1 f323169e = new EnumC78744k1("FLIGHT_SELECTED", 1);

    /* renamed from: f */
    public static final EnumC78744k1 f323170f = new EnumC78744k1("SEAT_SELECTED", 2);

    /* renamed from: g */
    public static final EnumC78744k1 f323171g = new EnumC78744k1("SEAT_UNSELECTED", 3);

    /* renamed from: h */
    public static final EnumC78744k1 f323172h = new EnumC78744k1("SEAT_SELECTION_ERROR", 4);

    /* renamed from: i */
    public static final EnumC78744k1 f323173i = new EnumC78744k1("SELECT_SEAT_FOR_NEXT_TRAVELLER", 5);

    /* renamed from: j */
    public static final EnumC78744k1 f323174j = new EnumC78744k1("SEAT_UNSELECTION_ERROR", 6);

    /* renamed from: k */
    public static final EnumC78744k1 f323175k = new EnumC78744k1("SEAT_SELECTION_FOR_TRIP", 7);

    /* renamed from: l */
    public static final EnumC78744k1 f323176l = new EnumC78744k1("SELECT_SEAT_FOR_NEXT_FLIGHT", 8);

    /* renamed from: m */
    public static final EnumC78744k1 f323177m = new EnumC78744k1(OneKeyLoyaltyFragment.DEFAULT, 9);

    /* renamed from: n */
    public static final /* synthetic */ EnumC78744k1[] f323178n;

    /* renamed from: o */
    public static final /* synthetic */ EnumEntries f323179o;

    static {
        EnumC78744k1[] enumC78744k1ArrM247376a = m247376a();
        f323178n = enumC78744k1ArrM247376a;
        f323179o = EnumEntriesKt.m123683a(enumC78744k1ArrM247376a);
    }

    public EnumC78744k1(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC78744k1[] m247376a() {
        return new EnumC78744k1[]{f323168d, f323169e, f323170f, f323171g, f323172h, f323173i, f323174j, f323175k, f323176l, f323177m};
    }

    public static EnumC78744k1 valueOf(String str) {
        return (EnumC78744k1) Enum.valueOf(EnumC78744k1.class, str);
    }

    public static EnumC78744k1[] values() {
        return (EnumC78744k1[]) f323178n.clone();
    }
}
