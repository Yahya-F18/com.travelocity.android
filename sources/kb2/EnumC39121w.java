package kb2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.launch.referral.ShortJourneyConstants;
import com.expedia.cars.utils.OfferCardTestingTags;
import com.expedia.p148vm.UniversalLoginViewModelImpl;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageLocation.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0010\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, m122960d2 = {"Lkb2/w;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "m", "n", "o", "p", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kb2.w */
/* loaded from: classes19.dex */
public final class EnumC39121w {

    /* renamed from: d */
    public static final EnumC39121w f151708d = new EnumC39121w("CHECKOUT", 0);

    /* renamed from: e */
    public static final EnumC39121w f151709e = new EnumC39121w("CHECKOUT_ERROR", 1);

    /* renamed from: f */
    public static final EnumC39121w f151710f = new EnumC39121w(ShortJourneyConstants.SHORT_JOURNEY_PAGE_CONFIRMATION, 2);

    /* renamed from: g */
    public static final EnumC39121w f151711g = new EnumC39121w("DETAILS", 3);

    /* renamed from: h */
    public static final EnumC39121w f151712h = new EnumC39121w("ENTRY", 4);

    /* renamed from: i */
    public static final EnumC39121w f151713i = new EnumC39121w(OfferCardTestingTags.FEATURES, 5);

    /* renamed from: j */
    public static final EnumC39121w f151714j = new EnumC39121w("PAYMENT_ERROR", 6);

    /* renamed from: k */
    public static final EnumC39121w f151715k = new EnumC39121w("POST_BOOKING", 7);

    /* renamed from: l */
    public static final EnumC39121w f151716l = new EnumC39121w("SEARCH_RESULTS", 8);

    /* renamed from: m */
    public static final EnumC39121w f151717m = new EnumC39121w(UniversalLoginViewModelImpl.PAGE_IDENTIFIER_ONBOARDING_V2, 9);

    /* renamed from: n */
    public static final EnumC39121w f151718n = new EnumC39121w("USER", 10);

    /* renamed from: o */
    public static final EnumC39121w f151719o = new EnumC39121w("INSURANCE_DETAILS", 11);

    /* renamed from: p */
    public static final EnumC39121w f151720p = new EnumC39121w("UNKNOWN", 12);

    /* renamed from: q */
    public static final /* synthetic */ EnumC39121w[] f151721q;

    /* renamed from: r */
    public static final /* synthetic */ EnumEntries f151722r;

    static {
        EnumC39121w[] enumC39121wArrM116882a = m116882a();
        f151721q = enumC39121wArrM116882a;
        f151722r = EnumEntriesKt.m123683a(enumC39121wArrM116882a);
    }

    public EnumC39121w(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC39121w[] m116882a() {
        return new EnumC39121w[]{f151708d, f151709e, f151710f, f151711g, f151712h, f151713i, f151714j, f151715k, f151716l, f151717m, f151718n, f151719o, f151720p};
    }

    public static EnumC39121w valueOf(String str) {
        return (EnumC39121w) Enum.valueOf(EnumC39121w.class, str);
    }

    public static EnumC39121w[] values() {
        return (EnumC39121w[]) f151721q.clone();
    }
}
