package v62;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.flights.results.oneKeyLoyalty.presentation.view.OneKeyLoyaltyFragment;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: SupportedFeature.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lv62/b;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "global-navigation_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: v62.b */
/* loaded from: classes19.dex */
public final class EnumC77319b {

    /* renamed from: d */
    public static final EnumC77319b f314165d = new EnumC77319b("LOYALTY", 0);

    /* renamed from: e */
    public static final EnumC77319b f314166e = new EnumC77319b("GEOLOCATION", 1);

    /* renamed from: f */
    public static final EnumC77319b f314167f = new EnumC77319b(OneKeyLoyaltyFragment.SIGN_IN, 2);

    /* renamed from: g */
    public static final /* synthetic */ EnumC77319b[] f314168g;

    /* renamed from: h */
    public static final /* synthetic */ EnumEntries f314169h;

    static {
        EnumC77319b[] enumC77319bArrM242628a = m242628a();
        f314168g = enumC77319bArrM242628a;
        f314169h = EnumEntriesKt.m123683a(enumC77319bArrM242628a);
    }

    public EnumC77319b(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC77319b[] m242628a() {
        return new EnumC77319b[]{f314165d, f314166e, f314167f};
    }

    public static EnumC77319b valueOf(String str) {
        return (EnumC77319b) Enum.valueOf(EnumC77319b.class, str);
    }

    public static EnumC77319b[] values() {
        return (EnumC77319b[]) f314168g.clone();
    }
}
