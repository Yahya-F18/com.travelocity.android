package cx1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.reviews.ReviewsScreenConstantsKt;
import com.expedia.flights.results.oneKeyLoyalty.presentation.view.OneKeyLoyaltyFragment;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: FlightShoppingCardDurationTimelineTheme.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lcx1/c;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: cx1.c */
/* loaded from: classes18.dex */
public final class EnumC20916c {

    /* renamed from: d */
    public static final EnumC20916c f72028d = new EnumC20916c(OneKeyLoyaltyFragment.DEFAULT, 0);

    /* renamed from: e */
    public static final EnumC20916c f72029e = new EnumC20916c("MUTE", 1);

    /* renamed from: f */
    public static final EnumC20916c f72030f = new EnumC20916c(ReviewsScreenConstantsKt.OFFER_MESSAGE_THEME_SUCCESS, 2);

    /* renamed from: g */
    public static final /* synthetic */ EnumC20916c[] f72031g;

    /* renamed from: h */
    public static final /* synthetic */ EnumEntries f72032h;

    static {
        EnumC20916c[] enumC20916cArrM61200a = m61200a();
        f72031g = enumC20916cArrM61200a;
        f72032h = EnumEntriesKt.m123683a(enumC20916cArrM61200a);
    }

    public EnumC20916c(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC20916c[] m61200a() {
        return new EnumC20916c[]{f72028d, f72029e, f72030f};
    }

    public static EnumC20916c valueOf(String str) {
        return (EnumC20916c) Enum.valueOf(EnumC20916c.class, str);
    }

    public static EnumC20916c[] values() {
        return (EnumC20916c[]) f72031g.clone();
    }
}
