package md0;

import com.expedia.bookings.utils.Constants;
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
/* compiled from: StructureType.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b:\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\bj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.j\u0002\b/j\u0002\b0j\u0002\b1j\u0002\b2j\u0002\b3j\u0002\b4j\u0002\b5j\u0002\b6j\u0002\b7j\u0002\b8j\u0002\b9j\u0002\b:j\u0002\b;¨\u0006<"}, m122960d2 = {"Lmd0/bn3;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "i", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "j", "k", "l", "m", "n", "o", "p", "q", "r", "s", "t", "u", Defaults.ABLY_VERSION_PARAM, "w", "x", "y", "z", "A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R", "S", "T", "U", "V", "W", "X", "Y", "Z", "u0", "v0", "w0", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class bn3 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f188675f;

    /* renamed from: x0 */
    public static final /* synthetic */ bn3[] f188697x0;

    /* renamed from: y0 */
    public static final /* synthetic */ EnumEntries f188699y0;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* renamed from: g */
    public static final bn3 f188676g = new bn3("AGRITOURISM", 0, "AGRITOURISM");

    /* renamed from: h */
    public static final bn3 f188677h = new bn3("ALL_INCLUSIVE", 1, "ALL_INCLUSIVE");

    /* renamed from: i */
    public static final bn3 f188678i = new bn3("APART_HOTEL", 2, "APART_HOTEL");

    /* renamed from: j */
    public static final bn3 f188679j = new bn3("APARTMENT", 3, "APARTMENT");

    /* renamed from: k */
    public static final bn3 f188680k = new bn3("BED_AND_BREAKFAST", 4, "BED_AND_BREAKFAST");

    /* renamed from: l */
    public static final bn3 f188681l = new bn3("CABIN", 5, "CABIN");

    /* renamed from: m */
    public static final bn3 f188682m = new bn3("CAPSULE_HOTEL", 6, "CAPSULE_HOTEL");

    /* renamed from: n */
    public static final bn3 f188683n = new bn3("CARAVAN_PARK", 7, "CARAVAN_PARK");

    /* renamed from: o */
    public static final bn3 f188684o = new bn3("CASTLE", 8, "CASTLE");

    /* renamed from: p */
    public static final bn3 f188685p = new bn3("CHALET", 9, "CHALET");

    /* renamed from: q */
    public static final bn3 f188686q = new bn3("CONDO", 10, "CONDO");

    /* renamed from: r */
    public static final bn3 f188687r = new bn3("CONDO_RESORT", 11, "CONDO_RESORT");

    /* renamed from: s */
    public static final bn3 f188688s = new bn3("COTTAGE", 12, "COTTAGE");

    /* renamed from: t */
    public static final bn3 f188689t = new bn3("COUNTRY_HOUSE", 13, "COUNTRY_HOUSE");

    /* renamed from: u */
    public static final bn3 f188690u = new bn3("CRUISE", 14, "CRUISE");

    /* renamed from: v */
    public static final bn3 f188692v = new bn3("ECO_HOTEL", 15, "ECO_HOTEL");

    /* renamed from: w */
    public static final bn3 f188694w = new bn3("GUEST_HOUSE", 16, "GUEST_HOUSE");

    /* renamed from: x */
    public static final bn3 f188696x = new bn3("HOLIDAY_PARK", 17, "HOLIDAY_PARK");

    /* renamed from: y */
    public static final bn3 f188698y = new bn3("HOSTAL", 18, "HOSTAL");

    /* renamed from: z */
    public static final bn3 f188700z = new bn3("HOSTEL", 19, "HOSTEL");

    /* renamed from: A */
    public static final bn3 f188648A = new bn3("HOTEL", 20, "HOTEL");

    /* renamed from: B */
    public static final bn3 f188649B = new bn3("HOTEL_RESORT", 21, "HOTEL_RESORT");

    /* renamed from: C */
    public static final bn3 f188650C = new bn3("HOUSE_BOAT", 22, "HOUSE_BOAT");

    /* renamed from: D */
    public static final bn3 f188651D = new bn3("INN", 23, "INN");

    /* renamed from: E */
    public static final bn3 f188652E = new bn3("LODGE", 24, "LODGE");

    /* renamed from: F */
    public static final bn3 f188653F = new bn3("LONGHOUSE", 25, "LONGHOUSE");

    /* renamed from: G */
    public static final bn3 f188654G = new bn3("MOBILE_HOME", 26, "MOBILE_HOME");

    /* renamed from: H */
    public static final bn3 f188655H = new bn3("MOTEL", 27, "MOTEL");

    /* renamed from: I */
    public static final bn3 f188656I = new bn3("OVERWATER", 28, "OVERWATER");

    /* renamed from: J */
    public static final bn3 f188657J = new bn3("PALACE", 29, "PALACE");

    /* renamed from: K */
    public static final bn3 f188658K = new bn3("PENSION", 30, "PENSION");

    /* renamed from: L */
    public static final bn3 f188659L = new bn3("POUSADA_BRAZIL", 31, "POUSADA_BRAZIL");

    /* renamed from: M */
    public static final bn3 f188660M = new bn3("POUSADA_PORTUGAL", 32, "POUSADA_PORTUGAL");

    /* renamed from: N */
    public static final bn3 f188661N = new bn3("RANCH", 33, "RANCH");

    /* renamed from: O */
    public static final bn3 f188662O = new bn3("RESIDENCE", 34, "RESIDENCE");

    /* renamed from: P */
    public static final bn3 f188663P = new bn3("RIAD", 35, "RIAD");

    /* renamed from: Q */
    public static final bn3 f188664Q = new bn3("RYOKAN", 36, "RYOKAN");

    /* renamed from: R */
    public static final bn3 f188665R = new bn3("SAFARI", 37, "SAFARI");

    /* renamed from: S */
    public static final bn3 f188666S = new bn3("SERVICED_APARTMENT", 38, "SERVICED_APARTMENT");

    /* renamed from: T */
    public static final bn3 f188667T = new bn3("TOWNHOUSE", 39, "TOWNHOUSE");

    /* renamed from: U */
    public static final bn3 f188668U = new bn3("TRADITIONAL_BUILDING", 40, "TRADITIONAL_BUILDING");

    /* renamed from: V */
    public static final bn3 f188669V = new bn3("TREE_HOUSE", 41, "TREE_HOUSE");

    /* renamed from: W */
    public static final bn3 f188670W = new bn3("UNKNOWN", 42, "UNKNOWN");

    /* renamed from: X */
    public static final bn3 f188671X = new bn3("VACATION_HOME", 43, "VACATION_HOME");

    /* renamed from: Y */
    public static final bn3 f188672Y = new bn3("VACATION_RENTAL", 44, "VACATION_RENTAL");

    /* renamed from: Z */
    public static final bn3 f188673Z = new bn3("VACATION_RENTALS", 45, "VACATION_RENTALS");

    /* renamed from: u0 */
    public static final bn3 f188691u0 = new bn3("VILLA", 46, "VILLA");

    /* renamed from: v0 */
    public static final bn3 f188693v0 = new bn3(Constants.HOTEL_FILTER_VIP_VALUE, 47, Constants.HOTEL_FILTER_VIP_VALUE);

    /* renamed from: w0 */
    public static final bn3 f188695w0 = new bn3("UNKNOWN__", 48, "UNKNOWN__");

    /* compiled from: StructureType.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lmd0/bn3$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/bn3;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lmd0/bn3;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.bn3$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final bn3 m147899a(@NotNull String rawValue) {
            bn3 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<bn3> it = bn3.m147897b().iterator();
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
            bn3 bn3Var = next;
            return bn3Var == null ? bn3.f188695w0 : bn3Var;
        }

        public Companion() {
        }
    }

    static {
        bn3[] bn3VarArrM147896a = m147896a();
        f188697x0 = bn3VarArrM147896a;
        f188699y0 = EnumEntriesKt.m123683a(bn3VarArrM147896a);
        INSTANCE = new Companion(null);
        f188675f = new C46474g0("StructureType", C41063f.m123530q("AGRITOURISM", "ALL_INCLUSIVE", "APART_HOTEL", "APARTMENT", "BED_AND_BREAKFAST", "CABIN", "CAPSULE_HOTEL", "CARAVAN_PARK", "CASTLE", "CHALET", "CONDO", "CONDO_RESORT", "COTTAGE", "COUNTRY_HOUSE", "CRUISE", "ECO_HOTEL", "GUEST_HOUSE", "HOLIDAY_PARK", "HOSTAL", "HOSTEL", "HOTEL", "HOTEL_RESORT", "HOUSE_BOAT", "INN", "LODGE", "LONGHOUSE", "MOBILE_HOME", "MOTEL", "OVERWATER", "PALACE", "PENSION", "POUSADA_BRAZIL", "POUSADA_PORTUGAL", "RANCH", "RESIDENCE", "RIAD", "RYOKAN", "SAFARI", "SERVICED_APARTMENT", "TOWNHOUSE", "TRADITIONAL_BUILDING", "TREE_HOUSE", "UNKNOWN", "VACATION_HOME", "VACATION_RENTAL", "VACATION_RENTALS", "VILLA", Constants.HOTEL_FILTER_VIP_VALUE));
    }

    public bn3(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ bn3[] m147896a() {
        return new bn3[]{f188676g, f188677h, f188678i, f188679j, f188680k, f188681l, f188682m, f188683n, f188684o, f188685p, f188686q, f188687r, f188688s, f188689t, f188690u, f188692v, f188694w, f188696x, f188698y, f188700z, f188648A, f188649B, f188650C, f188651D, f188652E, f188653F, f188654G, f188655H, f188656I, f188657J, f188658K, f188659L, f188660M, f188661N, f188662O, f188663P, f188664Q, f188665R, f188666S, f188667T, f188668U, f188669V, f188670W, f188671X, f188672Y, f188673Z, f188691u0, f188693v0, f188695w0};
    }

    @NotNull
    /* renamed from: b */
    public static EnumEntries<bn3> m147897b() {
        return f188699y0;
    }

    public static bn3 valueOf(String str) {
        return (bn3) Enum.valueOf(bn3.class, str);
    }

    public static bn3[] values() {
        return (bn3[]) f188697x0.clone();
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
