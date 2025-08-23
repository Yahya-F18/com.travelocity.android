package md0;

import com.expedia.bookings.launch.referral.ShortJourneyConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import io.ably.lib.transport.Defaults;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.C46474g0;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: Page.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b+\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\bj\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,¨\u0006-"}, m122960d2 = {"Lmd0/vl2;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "k", "m", "n", "o", "p", "q", "r", "s", "t", "u", Defaults.ABLY_VERSION_PARAM, "w", "x", "y", "z", "A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L", "M", "N", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class vl2 {

    /* renamed from: O */
    public static final /* synthetic */ vl2[] f204822O;

    /* renamed from: P */
    public static final /* synthetic */ EnumEntries f204823P;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f204825f;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* renamed from: g */
    public static final vl2 f204826g = new vl2("ACTIVITY_SEARCH", 0, "ACTIVITY_SEARCH");

    /* renamed from: h */
    public static final vl2 f204827h = new vl2("APP_LAUNCHSCREEN", 1, "APP_LAUNCHSCREEN");

    /* renamed from: i */
    public static final vl2 f204828i = new vl2("CAR_INFOSITE", 2, "CAR_INFOSITE");

    /* renamed from: j */
    public static final vl2 f204829j = new vl2("CAR_SEARCH", 3, "CAR_SEARCH");

    /* renamed from: k */
    public static final vl2 f204830k = new vl2(ShortJourneyConstants.SHORT_JOURNEY_PAGE_CONFIRMATION, 4, ShortJourneyConstants.SHORT_JOURNEY_PAGE_CONFIRMATION);

    /* renamed from: l */
    public static final vl2 f204831l = new vl2("FLIGHT_SEARCH", 5, "FLIGHT_SEARCH");

    /* renamed from: m */
    public static final vl2 f204832m = new vl2("HOME_PAGE", 6, "HOME_PAGE");

    /* renamed from: n */
    public static final vl2 f204833n = new vl2("HOTEL_INFOSITE", 7, "HOTEL_INFOSITE");

    /* renamed from: o */
    public static final vl2 f204834o = new vl2("HOTEL_SEARCH", 8, "HOTEL_SEARCH");

    /* renamed from: p */
    public static final vl2 f204835p = new vl2("INVITE_LANDING_PAGE", 9, "INVITE_LANDING_PAGE");

    /* renamed from: q */
    public static final vl2 f204836q = new vl2("LANDING_PAGE", 10, "LANDING_PAGE");

    /* renamed from: r */
    public static final vl2 f204837r = new vl2("PRODUCT_DETAILS_PAGE", 11, "PRODUCT_DETAILS_PAGE");

    /* renamed from: s */
    public static final vl2 f204838s = new vl2("PUBLIC_TRIP_BOARD", 12, "PUBLIC_TRIP_BOARD");

    /* renamed from: t */
    public static final vl2 f204839t = new vl2("STOREFRONT", 13, "STOREFRONT");

    /* renamed from: u */
    public static final vl2 f204840u = new vl2("TRIPS", 14, "TRIPS");

    /* renamed from: v */
    public static final vl2 f204841v = new vl2("TRIPS_FILTERED", 15, "TRIPS_FILTERED");

    /* renamed from: w */
    public static final vl2 f204842w = new vl2("TRIP_FIND_ITINERARY", 16, "TRIP_FIND_ITINERARY");

    /* renamed from: x */
    public static final vl2 f204843x = new vl2("TRIP_FIND_ITINERARY_RESULT", 17, "TRIP_FIND_ITINERARY_RESULT");

    /* renamed from: y */
    public static final vl2 f204844y = new vl2("TRIP_ITEM_DETAILS", 18, "TRIP_ITEM_DETAILS");

    /* renamed from: z */
    public static final vl2 f204845z = new vl2("TRIP_ITEM_DETAILS_CANCELLED", 19, "TRIP_ITEM_DETAILS_CANCELLED");

    /* renamed from: A */
    public static final vl2 f204808A = new vl2("TRIP_ITEM_ESSENTIAL_INFO", 20, "TRIP_ITEM_ESSENTIAL_INFO");

    /* renamed from: B */
    public static final vl2 f204809B = new vl2("TRIP_ITEM_ITINERARY", 21, "TRIP_ITEM_ITINERARY");

    /* renamed from: C */
    public static final vl2 f204810C = new vl2("TRIP_ITEM_MANAGE_BOOKING", 22, "TRIP_ITEM_MANAGE_BOOKING");

    /* renamed from: D */
    public static final vl2 f204811D = new vl2("TRIP_ITEM_PRICING_REWARDS", 23, "TRIP_ITEM_PRICING_REWARDS");

    /* renamed from: E */
    public static final vl2 f204812E = new vl2("TRIP_ITEM_RECEIPT", 24, "TRIP_ITEM_RECEIPT");

    /* renamed from: F */
    public static final vl2 f204813F = new vl2("TRIP_ITEM_VOUCHER", 25, "TRIP_ITEM_VOUCHER");

    /* renamed from: G */
    public static final vl2 f204814G = new vl2("TRIP_ITEM_VOUCHER_PRINT", 26, "TRIP_ITEM_VOUCHER_PRINT");

    /* renamed from: H */
    public static final vl2 f204815H = new vl2("TRIP_MANAGE_GUESTS", 27, "TRIP_MANAGE_GUESTS");

    /* renamed from: I */
    public static final vl2 f204816I = new vl2("TRIP_OVERVIEW", 28, "TRIP_OVERVIEW");

    /* renamed from: J */
    public static final vl2 f204817J = new vl2("TRIP_OVERVIEW_ITINERARY", 29, "TRIP_OVERVIEW_ITINERARY");

    /* renamed from: K */
    public static final vl2 f204818K = new vl2("TRIP_SEARCH_BOOKING", 30, "TRIP_SEARCH_BOOKING");

    /* renamed from: L */
    public static final vl2 f204819L = new vl2("TRIP_SEARCH_BOOKING_RESULT", 31, "TRIP_SEARCH_BOOKING_RESULT");

    /* renamed from: M */
    public static final vl2 f204820M = new vl2("UDP", 32, "UDP");

    /* renamed from: N */
    public static final vl2 f204821N = new vl2("UNKNOWN__", 33, "UNKNOWN__");

    /* compiled from: Page.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/vl2$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/vl2;", "b", "(Ljava/lang/String;)Lmd0/vl2;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.vl2$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m161238a() {
            return vl2.f204825f;
        }

        @NotNull
        /* renamed from: b */
        public final vl2 m161239b(@NotNull String rawValue) {
            vl2 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<vl2> it = vl2.m161236i().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (Intrinsics.m123810e(next.getRawValue(), rawValue)) {
                    break;
                }
            }
            vl2 vl2Var = next;
            return vl2Var == null ? vl2.f204821N : vl2Var;
        }

        public Companion() {
        }
    }

    static {
        vl2[] vl2VarArrM161234a = m161234a();
        f204822O = vl2VarArrM161234a;
        f204823P = EnumEntriesKt.m123683a(vl2VarArrM161234a);
        INSTANCE = new Companion(null);
        f204825f = new C46474g0("Page", C41063f.m123530q("ACTIVITY_SEARCH", "APP_LAUNCHSCREEN", "CAR_INFOSITE", "CAR_SEARCH", ShortJourneyConstants.SHORT_JOURNEY_PAGE_CONFIRMATION, "FLIGHT_SEARCH", "HOME_PAGE", "HOTEL_INFOSITE", "HOTEL_SEARCH", "INVITE_LANDING_PAGE", "LANDING_PAGE", "PRODUCT_DETAILS_PAGE", "PUBLIC_TRIP_BOARD", "STOREFRONT", "TRIPS", "TRIPS_FILTERED", "TRIP_FIND_ITINERARY", "TRIP_FIND_ITINERARY_RESULT", "TRIP_ITEM_DETAILS", "TRIP_ITEM_DETAILS_CANCELLED", "TRIP_ITEM_ESSENTIAL_INFO", "TRIP_ITEM_ITINERARY", "TRIP_ITEM_MANAGE_BOOKING", "TRIP_ITEM_PRICING_REWARDS", "TRIP_ITEM_RECEIPT", "TRIP_ITEM_VOUCHER", "TRIP_ITEM_VOUCHER_PRINT", "TRIP_MANAGE_GUESTS", "TRIP_OVERVIEW", "TRIP_OVERVIEW_ITINERARY", "TRIP_SEARCH_BOOKING", "TRIP_SEARCH_BOOKING_RESULT", "UDP"));
    }

    public vl2(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ vl2[] m161234a() {
        return new vl2[]{f204826g, f204827h, f204828i, f204829j, f204830k, f204831l, f204832m, f204833n, f204834o, f204835p, f204836q, f204837r, f204838s, f204839t, f204840u, f204841v, f204842w, f204843x, f204844y, f204845z, f204808A, f204809B, f204810C, f204811D, f204812E, f204813F, f204814G, f204815H, f204816I, f204817J, f204818K, f204819L, f204820M, f204821N};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<vl2> m161236i() {
        return f204823P;
    }

    public static vl2 valueOf(String str) {
        return (vl2) Enum.valueOf(vl2.class, str);
    }

    public static vl2[] values() {
        return (vl2[]) f204822O.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
