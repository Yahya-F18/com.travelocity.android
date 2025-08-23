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
/* compiled from: FlightsActionType.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\bG\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\bj\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.j\u0002\b/j\u0002\b0j\u0002\b1j\u0002\b2j\u0002\b3j\u0002\b4j\u0002\b5j\u0002\b6j\u0002\b7j\u0002\b8j\u0002\b9j\u0002\b:j\u0002\b;j\u0002\b<j\u0002\b=j\u0002\b>j\u0002\b?j\u0002\b@j\u0002\bAj\u0002\bBj\u0002\bCj\u0002\bDj\u0002\bEj\u0002\bFj\u0002\bGj\u0002\bH¨\u0006I"}, m122960d2 = {"Lmd0/qz0;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "k", "m", "n", "o", "p", "q", "r", "s", "t", "u", Defaults.ABLY_VERSION_PARAM, "w", "x", "y", "z", "A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R", "S", "T", "U", "V", "W", "X", "Y", "Z", "u0", "v0", "w0", "x0", "y0", "z0", "A0", "B0", "C0", "D0", "E0", "F0", "G0", "H0", "I0", "J0", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class qz0 {

    /* renamed from: K0 */
    public static final /* synthetic */ qz0[] f198767K0;

    /* renamed from: L0 */
    public static final /* synthetic */ EnumEntries f198769L0;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f198785f;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* renamed from: g */
    public static final qz0 f198786g = new qz0("ADD_PRICE_MATCH_PROMISE", 0, "ADD_PRICE_MATCH_PROMISE");

    /* renamed from: h */
    public static final qz0 f198787h = new qz0("ALL_SEATS_SELECTED_FOR_A_LEG", 1, "ALL_SEATS_SELECTED_FOR_A_LEG");

    /* renamed from: i */
    public static final qz0 f198788i = new qz0("APPLY_FARE", 2, "APPLY_FARE");

    /* renamed from: j */
    public static final qz0 f198789j = new qz0("CHOOSE_FARE", 3, "CHOOSE_FARE");

    /* renamed from: k */
    public static final qz0 f198790k = new qz0("CLICKING_NEXT_FLIGHT_BEFORE_FINISHING_CURRENT_FLIGHT_SEAT_SELECTION_DIALOG", 4, "CLICKING_NEXT_FLIGHT_BEFORE_FINISHING_CURRENT_FLIGHT_SEAT_SELECTION_DIALOG");

    /* renamed from: l */
    public static final qz0 f198791l = new qz0("CONTINUE_BOOKING_WITHOUT_SELECTING_SEATS_DIALOG", 5, "CONTINUE_BOOKING_WITHOUT_SELECTING_SEATS_DIALOG");

    /* renamed from: m */
    public static final qz0 f198792m = new qz0("COUPON_CREDIT", 6, "COUPON_CREDIT");

    /* renamed from: n */
    public static final qz0 f198793n = new qz0("DISMISS", 7, "DISMISS");

    /* renamed from: o */
    public static final qz0 f198794o = new qz0("ENABLE_SUGGESTED_FILTER", 8, "ENABLE_SUGGESTED_FILTER");

    /* renamed from: p */
    public static final qz0 f198795p = new qz0("FETCH_SEARCH_LISTINGS", 9, "FETCH_SEARCH_LISTINGS");

    /* renamed from: q */
    public static final qz0 f198796q = new qz0("GO_TO_AIRLINE_POLICY", 10, "GO_TO_AIRLINE_POLICY");

    /* renamed from: r */
    public static final qz0 f198797r = new qz0("GO_TO_AUTH", 11, "GO_TO_AUTH");

    /* renamed from: s */
    public static final qz0 f198798s = new qz0("GO_TO_CHECKOUT", 12, "GO_TO_CHECKOUT");

    /* renamed from: t */
    public static final qz0 f198799t = new qz0("GO_TO_CONFIRMATION", 13, "GO_TO_CONFIRMATION");

    /* renamed from: u */
    public static final qz0 f198800u = new qz0("GO_TO_DETAILS", 14, "GO_TO_DETAILS");

    /* renamed from: v */
    public static final qz0 f198802v = new qz0("GO_TO_MERCH_HUB", 15, "GO_TO_MERCH_HUB");

    /* renamed from: w */
    public static final qz0 f198804w = new qz0("GO_TO_NEXT_JOURNEY", 16, "GO_TO_NEXT_JOURNEY");

    /* renamed from: x */
    public static final qz0 f198806x = new qz0("GO_TO_PACKAGES", 17, "GO_TO_PACKAGES");

    /* renamed from: y */
    public static final qz0 f198808y = new qz0("GO_TO_SEARCH", 18, "GO_TO_SEARCH");

    /* renamed from: z */
    public static final qz0 f198810z = new qz0("GO_TO_STOREFRONT", 19, "GO_TO_STOREFRONT");

    /* renamed from: A */
    public static final qz0 f198746A = new qz0("GO_TO_TRIPS", 20, "GO_TO_TRIPS");

    /* renamed from: B */
    public static final qz0 f198748B = new qz0("LOAD_CROSS_SELL_DIALOG", 21, "LOAD_CROSS_SELL_DIALOG");

    /* renamed from: C */
    public static final qz0 f198750C = new qz0("LOAD_STANDARD_OFFER_FARE_RULE_MODULE", 22, "LOAD_STANDARD_OFFER_FARE_RULE_MODULE");

    /* renamed from: D */
    public static final qz0 f198752D = new qz0("LOAD_TAX_BREAKDOWN_DIALOG", 23, "LOAD_TAX_BREAKDOWN_DIALOG");

    /* renamed from: E */
    public static final qz0 f198754E = new qz0("MEMBER_SIGNIN", 24, "MEMBER_SIGNIN");

    /* renamed from: F */
    public static final qz0 f198756F = new qz0("NO_SEATS_SELECTED_FOR_A_LEG", 25, "NO_SEATS_SELECTED_FOR_A_LEG");

    /* renamed from: G */
    public static final qz0 f198758G = new qz0("OPEN_BAGS_SELECTION_ALERT_DIALOG_ON_CHECKOUT", 26, "OPEN_BAGS_SELECTION_ALERT_DIALOG_ON_CHECKOUT");

    /* renamed from: H */
    public static final qz0 f198760H = new qz0("OPEN_BAGS_SELECTION_SHEET", 27, "OPEN_BAGS_SELECTION_SHEET");

    /* renamed from: I */
    public static final qz0 f198762I = new qz0("OPEN_BOOK_DIRECTLY_WITH_AIRLINES_DIALOG", 28, "OPEN_BOOK_DIRECTLY_WITH_AIRLINES_DIALOG");

    /* renamed from: J */
    public static final qz0 f198764J = new qz0("OPEN_CREDIT_DIALOG", 29, "OPEN_CREDIT_DIALOG");

    /* renamed from: K */
    public static final qz0 f198766K = new qz0("OPEN_FARE_SEAT_MAP_SEAT_SHEET", 30, "OPEN_FARE_SEAT_MAP_SEAT_SHEET");

    /* renamed from: L */
    public static final qz0 f198768L = new qz0("OPEN_FARE_SEAT_MAP_VIEW", 31, "OPEN_FARE_SEAT_MAP_VIEW");

    /* renamed from: M */
    public static final qz0 f198770M = new qz0("OPEN_FARE_SEAT_SELECT_VIEW", 32, "OPEN_FARE_SEAT_SELECT_VIEW");

    /* renamed from: N */
    public static final qz0 f198771N = new qz0("OPEN_FLIGHT_LEG_DROP_DOWN_IN_SEAT_MAP_DIALOG", 33, "OPEN_FLIGHT_LEG_DROP_DOWN_IN_SEAT_MAP_DIALOG");

    /* renamed from: O */
    public static final qz0 f198772O = new qz0("OPEN_LEGEND_INFO_SHEET_MOBILE", 34, "OPEN_LEGEND_INFO_SHEET_MOBILE");

    /* renamed from: P */
    public static final qz0 f198773P = new qz0("OPEN_PRICE_SUMMARY", 35, "OPEN_PRICE_SUMMARY");

    /* renamed from: Q */
    public static final qz0 f198774Q = new qz0("OPEN_SEAT_SELECTION_ALERT_DIALOG_ON_CHECKOUT", 36, "OPEN_SEAT_SELECTION_ALERT_DIALOG_ON_CHECKOUT");

    /* renamed from: R */
    public static final qz0 f198775R = new qz0("REDIRECT_TO_AIRLINES_FOR_BOOKING", 37, "REDIRECT_TO_AIRLINES_FOR_BOOKING");

    /* renamed from: S */
    public static final qz0 f198776S = new qz0("REFRESH", 38, "REFRESH");

    /* renamed from: T */
    public static final qz0 f198777T = new qz0("SEARCH_FORM_ADD_JOURNEY", 39, "SEARCH_FORM_ADD_JOURNEY");

    /* renamed from: U */
    public static final qz0 f198778U = new qz0("SEARCH_FORM_CLOSE_BUTTON", 40, "SEARCH_FORM_CLOSE_BUTTON");

    /* renamed from: V */
    public static final qz0 f198779V = new qz0("SEARCH_FORM_REMOVE_JOURNEY", 41, "SEARCH_FORM_REMOVE_JOURNEY");

    /* renamed from: W */
    public static final qz0 f198780W = new qz0("SEAT_MAP_CLOSE_WITHOUT_SELECTING_SEATS_DIALOG", 42, "SEAT_MAP_CLOSE_WITHOUT_SELECTING_SEATS_DIALOG");

    /* renamed from: X */
    public static final qz0 f198781X = new qz0("SEAT_MAP_CONTINUE_BOOKING", 43, "SEAT_MAP_CONTINUE_BOOKING");

    /* renamed from: Y */
    public static final qz0 f198782Y = new qz0("SEAT_MAP_GO_TO_NEXT_FLIGHT", 44, "SEAT_MAP_GO_TO_NEXT_FLIGHT");

    /* renamed from: Z */
    public static final qz0 f198783Z = new qz0("SEAT_MAP_NEXT_FLIGHT", 45, "SEAT_MAP_NEXT_FLIGHT");

    /* renamed from: u0 */
    public static final qz0 f198801u0 = new qz0("SEAT_MAP_SAVE_AND_EXIT", 46, "SEAT_MAP_SAVE_AND_EXIT");

    /* renamed from: v0 */
    public static final qz0 f198803v0 = new qz0("SEAT_MAP_STAY_HERE", 47, "SEAT_MAP_STAY_HERE");

    /* renamed from: w0 */
    public static final qz0 f198805w0 = new qz0("SEAT_MAP_STAY_ON_THIS_PAGE", 48, "SEAT_MAP_STAY_ON_THIS_PAGE");

    /* renamed from: x0 */
    public static final qz0 f198807x0 = new qz0("SEAT_SELECT_DIALOG_CONTINUE_BOOKING", 49, "SEAT_SELECT_DIALOG_CONTINUE_BOOKING");

    /* renamed from: y0 */
    public static final qz0 f198809y0 = new qz0("SEAT_SELECT_PREVIEW_FOR_TRAVELER", 50, "SEAT_SELECT_PREVIEW_FOR_TRAVELER");

    /* renamed from: z0 */
    public static final qz0 f198811z0 = new qz0("SELECT_FLIGHT_LEG_IN_SEAT_MAP_DIALOG", 51, "SELECT_FLIGHT_LEG_IN_SEAT_MAP_DIALOG");

    /* renamed from: A0 */
    public static final qz0 f198747A0 = new qz0("SELECT_SEAT", 52, "SELECT_SEAT");

    /* renamed from: B0 */
    public static final qz0 f198749B0 = new qz0("SHARE_FEEDBACK", 53, "SHARE_FEEDBACK");

    /* renamed from: C0 */
    public static final qz0 f198751C0 = new qz0("SHOW_FREE_PRICE_MATCH_PROMISE_DETAILS", 54, "SHOW_FREE_PRICE_MATCH_PROMISE_DETAILS");

    /* renamed from: D0 */
    public static final qz0 f198753D0 = new qz0("SHOW_PRICE_MATCH_PROMISE_DETAILS", 55, "SHOW_PRICE_MATCH_PROMISE_DETAILS");

    /* renamed from: E0 */
    public static final qz0 f198755E0 = new qz0("SOME_SEATS_SELECTED_FOR_A_LEG", 56, "SOME_SEATS_SELECTED_FOR_A_LEG");

    /* renamed from: F0 */
    public static final qz0 f198757F0 = new qz0("SUBSCRIBE_TO_EMAILS", 57, "SUBSCRIBE_TO_EMAILS");

    /* renamed from: G0 */
    public static final qz0 f198759G0 = new qz0("TOGGLE_PRICE_ALERTS", 58, "TOGGLE_PRICE_ALERTS");

    /* renamed from: H0 */
    public static final qz0 f198761H0 = new qz0("UNSELECT_SEAT", 59, "UNSELECT_SEAT");

    /* renamed from: I0 */
    public static final qz0 f198763I0 = new qz0("UPGRADE_TO_NEXT_FARE", 60, "UPGRADE_TO_NEXT_FARE");

    /* renamed from: J0 */
    public static final qz0 f198765J0 = new qz0("UNKNOWN__", 61, "UNKNOWN__");

    /* compiled from: FlightsActionType.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/qz0$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/qz0;", "b", "(Ljava/lang/String;)Lmd0/qz0;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.qz0$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m156493a() {
            return qz0.f198785f;
        }

        @NotNull
        /* renamed from: b */
        public final qz0 m156494b(@NotNull String rawValue) {
            qz0 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<qz0> it = qz0.m156491i().iterator();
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
            qz0 qz0Var = next;
            return qz0Var == null ? qz0.f198765J0 : qz0Var;
        }

        public Companion() {
        }
    }

    static {
        qz0[] qz0VarArrM156489a = m156489a();
        f198767K0 = qz0VarArrM156489a;
        f198769L0 = EnumEntriesKt.m123683a(qz0VarArrM156489a);
        INSTANCE = new Companion(null);
        f198785f = new C46474g0("FlightsActionType", C41063f.m123530q("ADD_PRICE_MATCH_PROMISE", "ALL_SEATS_SELECTED_FOR_A_LEG", "APPLY_FARE", "CHOOSE_FARE", "CLICKING_NEXT_FLIGHT_BEFORE_FINISHING_CURRENT_FLIGHT_SEAT_SELECTION_DIALOG", "CONTINUE_BOOKING_WITHOUT_SELECTING_SEATS_DIALOG", "COUPON_CREDIT", "DISMISS", "ENABLE_SUGGESTED_FILTER", "FETCH_SEARCH_LISTINGS", "GO_TO_AIRLINE_POLICY", "GO_TO_AUTH", "GO_TO_CHECKOUT", "GO_TO_CONFIRMATION", "GO_TO_DETAILS", "GO_TO_MERCH_HUB", "GO_TO_NEXT_JOURNEY", "GO_TO_PACKAGES", "GO_TO_SEARCH", "GO_TO_STOREFRONT", "GO_TO_TRIPS", "LOAD_CROSS_SELL_DIALOG", "LOAD_STANDARD_OFFER_FARE_RULE_MODULE", "LOAD_TAX_BREAKDOWN_DIALOG", "MEMBER_SIGNIN", "NO_SEATS_SELECTED_FOR_A_LEG", "OPEN_BAGS_SELECTION_ALERT_DIALOG_ON_CHECKOUT", "OPEN_BAGS_SELECTION_SHEET", "OPEN_BOOK_DIRECTLY_WITH_AIRLINES_DIALOG", "OPEN_CREDIT_DIALOG", "OPEN_FARE_SEAT_MAP_SEAT_SHEET", "OPEN_FARE_SEAT_MAP_VIEW", "OPEN_FARE_SEAT_SELECT_VIEW", "OPEN_FLIGHT_LEG_DROP_DOWN_IN_SEAT_MAP_DIALOG", "OPEN_LEGEND_INFO_SHEET_MOBILE", "OPEN_PRICE_SUMMARY", "OPEN_SEAT_SELECTION_ALERT_DIALOG_ON_CHECKOUT", "REDIRECT_TO_AIRLINES_FOR_BOOKING", "REFRESH", "SEARCH_FORM_ADD_JOURNEY", "SEARCH_FORM_CLOSE_BUTTON", "SEARCH_FORM_REMOVE_JOURNEY", "SEAT_MAP_CLOSE_WITHOUT_SELECTING_SEATS_DIALOG", "SEAT_MAP_CONTINUE_BOOKING", "SEAT_MAP_GO_TO_NEXT_FLIGHT", "SEAT_MAP_NEXT_FLIGHT", "SEAT_MAP_SAVE_AND_EXIT", "SEAT_MAP_STAY_HERE", "SEAT_MAP_STAY_ON_THIS_PAGE", "SEAT_SELECT_DIALOG_CONTINUE_BOOKING", "SEAT_SELECT_PREVIEW_FOR_TRAVELER", "SELECT_FLIGHT_LEG_IN_SEAT_MAP_DIALOG", "SELECT_SEAT", "SHARE_FEEDBACK", "SHOW_FREE_PRICE_MATCH_PROMISE_DETAILS", "SHOW_PRICE_MATCH_PROMISE_DETAILS", "SOME_SEATS_SELECTED_FOR_A_LEG", "SUBSCRIBE_TO_EMAILS", "TOGGLE_PRICE_ALERTS", "UNSELECT_SEAT", "UPGRADE_TO_NEXT_FARE"));
    }

    public qz0(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ qz0[] m156489a() {
        return new qz0[]{f198786g, f198787h, f198788i, f198789j, f198790k, f198791l, f198792m, f198793n, f198794o, f198795p, f198796q, f198797r, f198798s, f198799t, f198800u, f198802v, f198804w, f198806x, f198808y, f198810z, f198746A, f198748B, f198750C, f198752D, f198754E, f198756F, f198758G, f198760H, f198762I, f198764J, f198766K, f198768L, f198770M, f198771N, f198772O, f198773P, f198774Q, f198775R, f198776S, f198777T, f198778U, f198779V, f198780W, f198781X, f198782Y, f198783Z, f198801u0, f198803v0, f198805w0, f198807x0, f198809y0, f198811z0, f198747A0, f198749B0, f198751C0, f198753D0, f198755E0, f198757F0, f198759G0, f198761H0, f198763I0, f198765J0};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<qz0> m156491i() {
        return f198769L0;
    }

    public static qz0 valueOf(String str) {
        return (qz0) Enum.valueOf(qz0.class, str);
    }

    public static qz0[] values() {
        return (qz0[]) f198767K0.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
