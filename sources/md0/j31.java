package md0;

import com.expedia.flights.shared.FlightsConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import io.ably.lib.transport.Defaults;
import java.util.Iterator;
import kotlin.Deprecated;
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
/* compiled from: FlightsDialogId.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b6\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\bj\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.j\u0002\b/j\u0002\b0j\u0002\b1j\u0002\b2j\u0002\b3j\u0002\b4j\u0002\b5j\u0002\b6j\u0002\b7¨\u00068"}, m122960d2 = {"Lmd0/j31;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "k", "m", "n", "o", "p", "q", "r", "s", "t", "u", Defaults.ABLY_VERSION_PARAM, "w", "x", "y", "z", "A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R", "S", "T", "U", "V", "W", "X", "Y", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class j31 {

    /* renamed from: Z */
    public static final /* synthetic */ j31[] f193365Z;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f193367f;

    /* renamed from: u0 */
    public static final /* synthetic */ EnumEntries f193383u0;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* renamed from: g */
    public static final j31 f193368g = new j31("AIRLINE_CREDITS", 0, "AIRLINE_CREDITS");

    /* renamed from: h */
    public static final j31 f193369h = new j31("BAGGAGE_CLOSE_COMPLETE_DIALOG", 1, "BAGGAGE_CLOSE_COMPLETE_DIALOG");

    /* renamed from: i */
    @Deprecated
    public static final j31 f193370i = new j31("BAGGAGE_CLOSE_DIALOG", 2, "BAGGAGE_CLOSE_DIALOG");

    /* renamed from: j */
    public static final j31 f193371j = new j31("BAGGAGE_CLOSE_INCOMPLETE_DIALOG", 3, "BAGGAGE_CLOSE_INCOMPLETE_DIALOG");

    /* renamed from: k */
    public static final j31 f193372k = new j31("BAGGAGE_CONTINUE_BOOKING", 4, "BAGGAGE_CONTINUE_BOOKING");

    /* renamed from: l */
    public static final j31 f193373l = new j31("BAGGAGE_DETAILS_DIALOG", 5, "BAGGAGE_DETAILS_DIALOG");

    /* renamed from: m */
    public static final j31 f193374m = new j31("BAGS_POPUP_ON_CHECKOUT", 6, "BAGS_POPUP_ON_CHECKOUT");

    /* renamed from: n */
    public static final j31 f193375n = new j31("CHECK_CREDITS_DIALOG", 7, "CHECK_CREDITS_DIALOG");

    /* renamed from: o */
    public static final j31 f193376o = new j31("CKO_REASSURANCE_DISCLAIMER_DIALOG", 8, "CKO_REASSURANCE_DISCLAIMER_DIALOG");

    /* renamed from: p */
    public static final j31 f193377p = new j31("FLIGHTS_AVION_MORE_INFO_DIALOG", 9, "FLIGHTS_AVION_MORE_INFO_DIALOG");

    /* renamed from: q */
    public static final j31 f193378q = new j31("FLIGHTS_BAG_DIMENSION_BOTTOM_SHEET", 10, "FLIGHTS_BAG_DIMENSION_BOTTOM_SHEET");

    /* renamed from: r */
    public static final j31 f193379r = new j31("FLIGHTS_BAG_DIMENSION_BOTTOM_SHEET_FIRST", 11, "FLIGHTS_BAG_DIMENSION_BOTTOM_SHEET_FIRST");

    /* renamed from: s */
    public static final j31 f193380s = new j31("FLIGHTS_BAG_DIMENSION_BOTTOM_SHEET_SECOND", 12, "FLIGHTS_BAG_DIMENSION_BOTTOM_SHEET_SECOND");

    /* renamed from: t */
    public static final j31 f193381t = new j31("FLIGHTS_DETAILS_AND_FARES", 13, "FLIGHTS_DETAILS_AND_FARES");

    /* renamed from: u */
    public static final j31 f193382u = new j31("FLIGHTS_DETAILS_DIALOG", 14, "FLIGHTS_DETAILS_DIALOG");

    /* renamed from: v */
    public static final j31 f193384v = new j31("FLIGHTS_EXIT_SEAT_DIALOG", 15, "FLIGHTS_EXIT_SEAT_DIALOG");

    /* renamed from: w */
    public static final j31 f193385w = new j31("FORCED_CHOICE_MODAL", 16, "FORCED_CHOICE_MODAL");

    /* renamed from: x */
    public static final j31 f193386x = new j31("FSR_EXPIRED_DEALS_DIALOG", 17, "FSR_EXPIRED_DEALS_DIALOG");

    /* renamed from: y */
    public static final j31 f193387y = new j31("FSR_HOW_DEALS_WORK_SHEET", 18, "FSR_HOW_DEALS_WORK_SHEET");

    /* renamed from: z */
    public static final j31 f193388z = new j31("FSR_OUT_DISCLAIMER_DIALOG", 19, "FSR_OUT_DISCLAIMER_DIALOG");

    /* renamed from: A */
    public static final j31 f193340A = new j31("HOW_CREDITS_WORK", 20, "HOW_CREDITS_WORK");

    /* renamed from: B */
    public static final j31 f193341B = new j31("LEAVE_TO_COUPONS", 21, "LEAVE_TO_COUPONS");

    /* renamed from: C */
    public static final j31 f193342C = new j31("MEMBER_SIGN_IN_DIALOG", 22, "MEMBER_SIGN_IN_DIALOG");

    /* renamed from: D */
    public static final j31 f193343D = new j31("MERCHANDISING_SELECTIONS_BOOKING_LOADING", 23, "MERCHANDISING_SELECTIONS_BOOKING_LOADING");

    /* renamed from: E */
    public static final j31 f193344E = new j31("MERCHANDISING_SELECTIONS_EXPIRY", 24, "MERCHANDISING_SELECTIONS_EXPIRY");

    /* renamed from: F */
    public static final j31 f193345F = new j31("MOBILE_APP_DOWNLOAD_SHEET", 25, "MOBILE_APP_DOWNLOAD_SHEET");

    /* renamed from: G */
    public static final j31 f193346G = new j31("ONE_CLICK_FARE_DOWNGRADE_DIALOG", 26, "ONE_CLICK_FARE_DOWNGRADE_DIALOG");

    /* renamed from: H */
    public static final j31 f193347H = new j31("ONE_CLICK_FARE_SPLIT_TICKET_BANNER_SHEET", 27, "ONE_CLICK_FARE_SPLIT_TICKET_BANNER_SHEET");

    /* renamed from: I */
    public static final j31 f193348I = new j31("PAID_BAGS_DIALOG", 28, "PAID_BAGS_DIALOG");

    /* renamed from: J */
    public static final j31 f193349J = new j31(FlightsConstants.PMP_DIALOG_ID, 29, FlightsConstants.PMP_DIALOG_ID);

    /* renamed from: K */
    public static final j31 f193350K = new j31("PMP_ONE_KEY_WEB_DIALOG", 30, "PMP_ONE_KEY_WEB_DIALOG");

    /* renamed from: L */
    public static final j31 f193351L = new j31("PMP_REMOVE_DIALOG", 31, "PMP_REMOVE_DIALOG");

    /* renamed from: M */
    public static final j31 f193352M = new j31("SEATS_POPUP_ON_CHECKOUT", 32, "SEATS_POPUP_ON_CHECKOUT");

    /* renamed from: N */
    public static final j31 f193353N = new j31("SEAT_CELL_DETAILS_DIALOG", 33, "SEAT_CELL_DETAILS_DIALOG");

    /* renamed from: O */
    public static final j31 f193354O = new j31("SEAT_CLOSE_COMPLETE_DIALOG", 34, "SEAT_CLOSE_COMPLETE_DIALOG");

    /* renamed from: P */
    public static final j31 f193355P = new j31("SEAT_CONTINUE_BOOKING", 35, "SEAT_CONTINUE_BOOKING");

    /* renamed from: Q */
    public static final j31 f193356Q = new j31("SEAT_LEGEND_DIALOG", 36, "SEAT_LEGEND_DIALOG");

    /* renamed from: R */
    public static final j31 f193357R = new j31("SEAT_SELECTION_DIALOG", 37, "SEAT_SELECTION_DIALOG");

    /* renamed from: S */
    public static final j31 f193358S = new j31("SKIP_TO_BAGS_SEATS_INCOMPLETE_SELECTION_DIALOG", 38, "SKIP_TO_BAGS_SEATS_INCOMPLETE_SELECTION_DIALOG");

    /* renamed from: T */
    public static final j31 f193359T = new j31("SKIP_TO_BAGS_SEATS_NO_SELECTION_DIALOG", 39, "SKIP_TO_BAGS_SEATS_NO_SELECTION_DIALOG");

    /* renamed from: U */
    public static final j31 f193360U = new j31("SKIP_TO_CKO_BAGS_DIALOG", 40, "SKIP_TO_CKO_BAGS_DIALOG");

    /* renamed from: V */
    public static final j31 f193361V = new j31("SKIP_TO_CKO_SEATS_AND_BAGS_DIALOG", 41, "SKIP_TO_CKO_SEATS_AND_BAGS_DIALOG");

    /* renamed from: W */
    public static final j31 f193362W = new j31("SKIP_TO_CKO_SEATS_DIALOG", 42, "SKIP_TO_CKO_SEATS_DIALOG");

    /* renamed from: X */
    public static final j31 f193363X = new j31("TRAVELER_MISMATCH_DIALOG", 43, "TRAVELER_MISMATCH_DIALOG");

    /* renamed from: Y */
    public static final j31 f193364Y = new j31("UNKNOWN__", 44, "UNKNOWN__");

    /* compiled from: FlightsDialogId.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/j31$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/j31;", "b", "(Ljava/lang/String;)Lmd0/j31;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.j31$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m151938a() {
            return j31.f193367f;
        }

        @NotNull
        /* renamed from: b */
        public final j31 m151939b(@NotNull String rawValue) {
            j31 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<j31> it = j31.m151936i().iterator();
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
            j31 j31Var = next;
            return j31Var == null ? j31.f193364Y : j31Var;
        }

        public Companion() {
        }
    }

    static {
        j31[] j31VarArrM151934a = m151934a();
        f193365Z = j31VarArrM151934a;
        f193383u0 = EnumEntriesKt.m123683a(j31VarArrM151934a);
        INSTANCE = new Companion(null);
        f193367f = new C46474g0("FlightsDialogId", C41063f.m123530q("AIRLINE_CREDITS", "BAGGAGE_CLOSE_COMPLETE_DIALOG", "BAGGAGE_CLOSE_DIALOG", "BAGGAGE_CLOSE_INCOMPLETE_DIALOG", "BAGGAGE_CONTINUE_BOOKING", "BAGGAGE_DETAILS_DIALOG", "BAGS_POPUP_ON_CHECKOUT", "CHECK_CREDITS_DIALOG", "CKO_REASSURANCE_DISCLAIMER_DIALOG", "FLIGHTS_AVION_MORE_INFO_DIALOG", "FLIGHTS_BAG_DIMENSION_BOTTOM_SHEET", "FLIGHTS_BAG_DIMENSION_BOTTOM_SHEET_FIRST", "FLIGHTS_BAG_DIMENSION_BOTTOM_SHEET_SECOND", "FLIGHTS_DETAILS_AND_FARES", "FLIGHTS_DETAILS_DIALOG", "FLIGHTS_EXIT_SEAT_DIALOG", "FORCED_CHOICE_MODAL", "FSR_EXPIRED_DEALS_DIALOG", "FSR_HOW_DEALS_WORK_SHEET", "FSR_OUT_DISCLAIMER_DIALOG", "HOW_CREDITS_WORK", "LEAVE_TO_COUPONS", "MEMBER_SIGN_IN_DIALOG", "MERCHANDISING_SELECTIONS_BOOKING_LOADING", "MERCHANDISING_SELECTIONS_EXPIRY", "MOBILE_APP_DOWNLOAD_SHEET", "ONE_CLICK_FARE_DOWNGRADE_DIALOG", "ONE_CLICK_FARE_SPLIT_TICKET_BANNER_SHEET", "PAID_BAGS_DIALOG", FlightsConstants.PMP_DIALOG_ID, "PMP_ONE_KEY_WEB_DIALOG", "PMP_REMOVE_DIALOG", "SEATS_POPUP_ON_CHECKOUT", "SEAT_CELL_DETAILS_DIALOG", "SEAT_CLOSE_COMPLETE_DIALOG", "SEAT_CONTINUE_BOOKING", "SEAT_LEGEND_DIALOG", "SEAT_SELECTION_DIALOG", "SKIP_TO_BAGS_SEATS_INCOMPLETE_SELECTION_DIALOG", "SKIP_TO_BAGS_SEATS_NO_SELECTION_DIALOG", "SKIP_TO_CKO_BAGS_DIALOG", "SKIP_TO_CKO_SEATS_AND_BAGS_DIALOG", "SKIP_TO_CKO_SEATS_DIALOG", "TRAVELER_MISMATCH_DIALOG"));
    }

    public j31(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ j31[] m151934a() {
        return new j31[]{f193368g, f193369h, f193370i, f193371j, f193372k, f193373l, f193374m, f193375n, f193376o, f193377p, f193378q, f193379r, f193380s, f193381t, f193382u, f193384v, f193385w, f193386x, f193387y, f193388z, f193340A, f193341B, f193342C, f193343D, f193344E, f193345F, f193346G, f193347H, f193348I, f193349J, f193350K, f193351L, f193352M, f193353N, f193354O, f193355P, f193356Q, f193357R, f193358S, f193359T, f193360U, f193361V, f193362W, f193363X, f193364Y};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<j31> m151936i() {
        return f193383u0;
    }

    public static j31 valueOf(String str) {
        return (j31) Enum.valueOf(j31.class, str);
    }

    public static j31[] values() {
        return (j31[]) f193365Z.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
