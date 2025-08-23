package ce3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.flights.results.oneKeyLoyalty.presentation.view.OneKeyLoyaltyFragment;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: EGDSTeamAvailabilityBackground.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lce3/b;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "lodging_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ce3.b */
/* loaded from: classes8.dex */
public final class EnumC8038b {

    /* renamed from: d */
    public static final EnumC8038b f41341d = new EnumC8038b(OneKeyLoyaltyFragment.DEFAULT, 0);

    /* renamed from: e */
    public static final EnumC8038b f41342e = new EnumC8038b("CHECKIN_ONLY", 1);

    /* renamed from: f */
    public static final EnumC8038b f41343f = new EnumC8038b("CHECKOUT_ONLY", 2);

    /* renamed from: g */
    public static final /* synthetic */ EnumC8038b[] f41344g;

    /* renamed from: h */
    public static final /* synthetic */ EnumEntries f41345h;

    static {
        EnumC8038b[] enumC8038bArrM33092a = m33092a();
        f41344g = enumC8038bArrM33092a;
        f41345h = EnumEntriesKt.m123683a(enumC8038bArrM33092a);
    }

    public EnumC8038b(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC8038b[] m33092a() {
        return new EnumC8038b[]{f41341d, f41342e, f41343f};
    }

    public static EnumC8038b valueOf(String str) {
        return (EnumC8038b) Enum.valueOf(EnumC8038b.class, str);
    }

    public static EnumC8038b[] values() {
        return (EnumC8038b[]) f41344g.clone();
    }
}
