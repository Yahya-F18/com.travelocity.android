package ax1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: DealListingUiItem.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, m122960d2 = {"Lax1/m;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "m", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ax1.m */
/* loaded from: classes18.dex */
public final class EnumC5664m {

    /* renamed from: d */
    public static final EnumC5664m f30167d = new EnumC5664m("DEAL_OFFER_CARD", 0);

    /* renamed from: e */
    public static final EnumC5664m f30168e = new EnumC5664m("DEAL_UNAVAILABLE_CARD", 1);

    /* renamed from: f */
    public static final EnumC5664m f30169f = new EnumC5664m("DEAL_OFFER_GROUP_HEADER", 2);

    /* renamed from: g */
    public static final EnumC5664m f30170g = new EnumC5664m("DEAL_LISTING_HEADER", 3);

    /* renamed from: h */
    public static final EnumC5664m f30171h = new EnumC5664m("SEE_ALL_DEALS", 4);

    /* renamed from: i */
    public static final EnumC5664m f30172i = new EnumC5664m("DEAL_FILTER_LIST", 5);

    /* renamed from: j */
    public static final EnumC5664m f30173j = new EnumC5664m("DEAL_SEARCH_FORM_LINK", 6);

    /* renamed from: k */
    public static final EnumC5664m f30174k = new EnumC5664m("DEAL_GROUP_BOTTOM_SPACER", 7);

    /* renamed from: l */
    public static final EnumC5664m f30175l = new EnumC5664m("DEAL_TRACKING_TOGGLE", 8);

    /* renamed from: m */
    public static final EnumC5664m f30176m = new EnumC5664m("DEAL_TRACKING_CAROUSEL", 9);

    /* renamed from: n */
    public static final /* synthetic */ EnumC5664m[] f30177n;

    /* renamed from: o */
    public static final /* synthetic */ EnumEntries f30178o;

    static {
        EnumC5664m[] enumC5664mArrM25865a = m25865a();
        f30177n = enumC5664mArrM25865a;
        f30178o = EnumEntriesKt.m123683a(enumC5664mArrM25865a);
    }

    public EnumC5664m(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC5664m[] m25865a() {
        return new EnumC5664m[]{f30167d, f30168e, f30169f, f30170g, f30171h, f30172i, f30173j, f30174k, f30175l, f30176m};
    }

    public static EnumC5664m valueOf(String str) {
        return (EnumC5664m) Enum.valueOf(EnumC5664m.class, str);
    }

    public static EnumC5664m[] values() {
        return (EnumC5664m[]) f30177n.clone();
    }
}
