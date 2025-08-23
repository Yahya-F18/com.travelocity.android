package ra3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.flights.results.oneKeyLoyalty.presentation.view.OneKeyLoyaltyFragment;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: DayTemplateParameters.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m122960d2 = {"Lra3/b;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: ra3.b */
/* loaded from: classes7.dex */
public final class EnumC63918b {

    /* renamed from: d */
    public static final EnumC63918b f254862d = new EnumC63918b(OneKeyLoyaltyFragment.DEFAULT, 0);

    /* renamed from: e */
    public static final EnumC63918b f254863e = new EnumC63918b("IS_PAST", 1);

    /* renamed from: f */
    public static final EnumC63918b f254864f = new EnumC63918b("IS_TODAY", 2);

    /* renamed from: g */
    public static final EnumC63918b f254865g = new EnumC63918b("IS_FUTURE", 3);

    /* renamed from: h */
    public static final /* synthetic */ EnumC63918b[] f254866h;

    /* renamed from: i */
    public static final /* synthetic */ EnumEntries f254867i;

    static {
        EnumC63918b[] enumC63918bArrM198795a = m198795a();
        f254866h = enumC63918bArrM198795a;
        f254867i = EnumEntriesKt.m123683a(enumC63918bArrM198795a);
    }

    public EnumC63918b(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC63918b[] m198795a() {
        return new EnumC63918b[]{f254862d, f254863e, f254864f, f254865g};
    }

    public static EnumC63918b valueOf(String str) {
        return (EnumC63918b) Enum.valueOf(EnumC63918b.class, str);
    }

    public static EnumC63918b[] values() {
        return (EnumC63918b[]) f254866h.clone();
    }
}
