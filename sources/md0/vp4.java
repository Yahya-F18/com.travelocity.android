package md0;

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
/* compiled from: TripsViewType.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b,\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\bj\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-¨\u0006."}, m122960d2 = {"Lmd0/vp4;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "k", "m", "n", "o", "p", "q", "r", "s", "t", "u", Defaults.ABLY_VERSION_PARAM, "w", "x", "y", "z", "A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L", "M", "N", "O", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class vp4 {

    /* renamed from: P */
    public static final /* synthetic */ vp4[] f204947P;

    /* renamed from: Q */
    public static final /* synthetic */ EnumEntries f204948Q;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f204950f;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* renamed from: g */
    public static final vp4 f204951g = new vp4("ACTIVITIES_SEARCH_RESULTS", 0, "ACTIVITIES_SEARCH_RESULTS");

    /* renamed from: h */
    public static final vp4 f204952h = new vp4("ASC_ACCEPT", 1, "ASC_ACCEPT");

    /* renamed from: i */
    public static final vp4 f204953i = new vp4("ASC_CANCEL", 2, "ASC_CANCEL");

    /* renamed from: j */
    public static final vp4 f204954j = new vp4("BOOKING_FLIGHT_CANCEL", 3, "BOOKING_FLIGHT_CANCEL");

    /* renamed from: k */
    public static final vp4 f204955k = new vp4("BOOKING_FLIGHT_CHANGE", 4, "BOOKING_FLIGHT_CHANGE");

    /* renamed from: l */
    public static final vp4 f204956l = new vp4("BOOKING_LODGING_CHANGE", 5, "BOOKING_LODGING_CHANGE");

    /* renamed from: m */
    public static final vp4 f204957m = new vp4("BOOKING_SERVICING_HEADS_UP", 6, "BOOKING_SERVICING_HEADS_UP");

    /* renamed from: n */
    public static final vp4 f204958n = new vp4("CAMPAIGNS", 7, "CAMPAIGNS");

    /* renamed from: o */
    public static final vp4 f204959o = new vp4("CARS_SEARCH_RESULTS", 8, "CARS_SEARCH_RESULTS");

    /* renamed from: p */
    public static final vp4 f204960p = new vp4("CHECKOUT_VAS_CART", 9, "CHECKOUT_VAS_CART");

    /* renamed from: q */
    public static final vp4 f204961q = new vp4("FILTERED", 10, "FILTERED");

    /* renamed from: r */
    public static final vp4 f204962r = new vp4("FIND_ITINERARY_BY_OTHER_EMAIL", 11, "FIND_ITINERARY_BY_OTHER_EMAIL");

    /* renamed from: s */
    public static final vp4 f204963s = new vp4("FIND_ITINERARY_BY_USER_EMAIL", 12, "FIND_ITINERARY_BY_USER_EMAIL");

    /* renamed from: t */
    public static final vp4 f204964t = new vp4("FLIGHTS_SEARCH_RESULTS", 13, "FLIGHTS_SEARCH_RESULTS");

    /* renamed from: u */
    public static final vp4 f204965u = new vp4("ITEM_DETAILS", 14, "ITEM_DETAILS");

    /* renamed from: v */
    public static final vp4 f204966v = new vp4("ITEM_ESSENTIAL_INFO", 15, "ITEM_ESSENTIAL_INFO");

    /* renamed from: w */
    public static final vp4 f204967w = new vp4("ITEM_PRICING_AND_REWARDS", 16, "ITEM_PRICING_AND_REWARDS");

    /* renamed from: x */
    public static final vp4 f204968x = new vp4("ITEM_VOUCHER", 17, "ITEM_VOUCHER");

    /* renamed from: y */
    public static final vp4 f204969y = new vp4("ITINERARY", 18, "ITINERARY");

    /* renamed from: z */
    public static final vp4 f204970z = new vp4("LOB_SELECTION_VIEW", 19, "LOB_SELECTION_VIEW");

    /* renamed from: A */
    public static final vp4 f204932A = new vp4("LODGING_SEARCH_RESULTS", 20, "LODGING_SEARCH_RESULTS");

    /* renamed from: B */
    public static final vp4 f204933B = new vp4("LOGIN_PROMPT", 21, "LOGIN_PROMPT");

    /* renamed from: C */
    public static final vp4 f204934C = new vp4("MANAGE_BOOKING", 22, "MANAGE_BOOKING");

    /* renamed from: D */
    public static final vp4 f204935D = new vp4("MANAGE_GUESTS", 23, "MANAGE_GUESTS");

    /* renamed from: E */
    public static final vp4 f204936E = new vp4("OVERVIEW", 24, "OVERVIEW");

    /* renamed from: F */
    public static final vp4 f204937F = new vp4("PACKAGES_FC_SEARCH_RESULTS", 25, "PACKAGES_FC_SEARCH_RESULTS");

    /* renamed from: G */
    public static final vp4 f204938G = new vp4("PACKAGES_FHC_SEARCH_RESULTS", 26, "PACKAGES_FHC_SEARCH_RESULTS");

    /* renamed from: H */
    public static final vp4 f204939H = new vp4("PACKAGES_HC_SEARCH_RESULTS", 27, "PACKAGES_HC_SEARCH_RESULTS");

    /* renamed from: I */
    public static final vp4 f204940I = new vp4("PACKAGES_HF_SEARCH_RESULTS", 28, "PACKAGES_HF_SEARCH_RESULTS");

    /* renamed from: J */
    public static final vp4 f204941J = new vp4("PENDING_INVITE", 29, "PENDING_INVITE");

    /* renamed from: K */
    public static final vp4 f204942K = new vp4("SEARCH_BY_ITINERARY_NUMBER", 30, "SEARCH_BY_ITINERARY_NUMBER");

    /* renamed from: L */
    public static final vp4 f204943L = new vp4("SEARCH_BY_ITINERARY_NUMBER_AND_EMAIL", 31, "SEARCH_BY_ITINERARY_NUMBER_AND_EMAIL");

    /* renamed from: M */
    public static final vp4 f204944M = new vp4("TRIPS_LIST", 32, "TRIPS_LIST");

    /* renamed from: N */
    public static final vp4 f204945N = new vp4("TRIP_ASSIST", 33, "TRIP_ASSIST");

    /* renamed from: O */
    public static final vp4 f204946O = new vp4("UNKNOWN__", 34, "UNKNOWN__");

    /* compiled from: TripsViewType.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/vp4$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/vp4;", "b", "(Ljava/lang/String;)Lmd0/vp4;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.vp4$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m161325a() {
            return vp4.f204950f;
        }

        @NotNull
        /* renamed from: b */
        public final vp4 m161326b(@NotNull String rawValue) {
            vp4 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<vp4> it = vp4.m161323i().iterator();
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
            vp4 vp4Var = next;
            return vp4Var == null ? vp4.f204946O : vp4Var;
        }

        public Companion() {
        }
    }

    static {
        vp4[] vp4VarArrM161321a = m161321a();
        f204947P = vp4VarArrM161321a;
        f204948Q = EnumEntriesKt.m123683a(vp4VarArrM161321a);
        INSTANCE = new Companion(null);
        f204950f = new C46474g0("TripsViewType", C41063f.m123530q("ACTIVITIES_SEARCH_RESULTS", "ASC_ACCEPT", "ASC_CANCEL", "BOOKING_FLIGHT_CANCEL", "BOOKING_FLIGHT_CHANGE", "BOOKING_LODGING_CHANGE", "BOOKING_SERVICING_HEADS_UP", "CAMPAIGNS", "CARS_SEARCH_RESULTS", "CHECKOUT_VAS_CART", "FILTERED", "FIND_ITINERARY_BY_OTHER_EMAIL", "FIND_ITINERARY_BY_USER_EMAIL", "FLIGHTS_SEARCH_RESULTS", "ITEM_DETAILS", "ITEM_ESSENTIAL_INFO", "ITEM_PRICING_AND_REWARDS", "ITEM_VOUCHER", "ITINERARY", "LOB_SELECTION_VIEW", "LODGING_SEARCH_RESULTS", "LOGIN_PROMPT", "MANAGE_BOOKING", "MANAGE_GUESTS", "OVERVIEW", "PACKAGES_FC_SEARCH_RESULTS", "PACKAGES_FHC_SEARCH_RESULTS", "PACKAGES_HC_SEARCH_RESULTS", "PACKAGES_HF_SEARCH_RESULTS", "PENDING_INVITE", "SEARCH_BY_ITINERARY_NUMBER", "SEARCH_BY_ITINERARY_NUMBER_AND_EMAIL", "TRIPS_LIST", "TRIP_ASSIST"));
    }

    public vp4(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ vp4[] m161321a() {
        return new vp4[]{f204951g, f204952h, f204953i, f204954j, f204955k, f204956l, f204957m, f204958n, f204959o, f204960p, f204961q, f204962r, f204963s, f204964t, f204965u, f204966v, f204967w, f204968x, f204969y, f204970z, f204932A, f204933B, f204934C, f204935D, f204936E, f204937F, f204938G, f204939H, f204940I, f204941J, f204942K, f204943L, f204944M, f204945N, f204946O};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<vp4> m161323i() {
        return f204948Q;
    }

    public static vp4 valueOf(String str) {
        return (vp4) Enum.valueOf(vp4.class, str);
    }

    public static vp4[] values() {
        return (vp4[]) f204947P.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
