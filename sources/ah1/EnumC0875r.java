package ah1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.reviews.ReviewsScreenConstantsKt;
import com.expedia.flights.results.oneKeyLoyalty.presentation.view.OneKeyLoyaltyFragment;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ContentAnimation.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m122960d2 = {"Lah1/r;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "choreography_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ah1.r */
/* loaded from: classes14.dex */
public final class EnumC0875r {

    /* renamed from: d */
    public static final EnumC0875r f4275d = new EnumC0875r(ReviewsScreenConstantsKt.DEFAULT_HOTEL_GALLERY_CODE, 0);

    /* renamed from: e */
    public static final EnumC0875r f4276e = new EnumC0875r(OneKeyLoyaltyFragment.DEFAULT, 1);

    /* renamed from: f */
    public static final EnumC0875r f4277f = new EnumC0875r("ANIMATE_SLIDE_IN_SLIDE_OUT", 2);

    /* renamed from: g */
    public static final EnumC0875r f4278g = new EnumC0875r("ANIMATE_FADE_IN_FADE_OUT", 3);

    /* renamed from: h */
    public static final EnumC0875r f4279h = new EnumC0875r("ANIMATE_SLIDE_WITH_FADE", 4);

    /* renamed from: i */
    public static final /* synthetic */ EnumC0875r[] f4280i;

    /* renamed from: j */
    public static final /* synthetic */ EnumEntries f4281j;

    static {
        EnumC0875r[] enumC0875rArrM2765a = m2765a();
        f4280i = enumC0875rArrM2765a;
        f4281j = EnumEntriesKt.m123683a(enumC0875rArrM2765a);
    }

    public EnumC0875r(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC0875r[] m2765a() {
        return new EnumC0875r[]{f4275d, f4276e, f4277f, f4278g, f4279h};
    }

    public static EnumC0875r valueOf(String str) {
        return (EnumC0875r) Enum.valueOf(EnumC0875r.class, str);
    }

    public static EnumC0875r[] values() {
        return (EnumC0875r[]) f4280i.clone();
    }
}
