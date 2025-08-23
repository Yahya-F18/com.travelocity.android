package md0;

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
/* compiled from: InventoryType.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b@\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\bj\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.j\u0002\b/j\u0002\b0j\u0002\b1j\u0002\b2j\u0002\b3j\u0002\b4j\u0002\b5j\u0002\b6j\u0002\b7j\u0002\b8j\u0002\b9j\u0002\b:j\u0002\b;j\u0002\b<j\u0002\b=j\u0002\b>j\u0002\b?j\u0002\b@j\u0002\bA¨\u0006B"}, m122960d2 = {"Lmd0/ax1;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "k", "m", "n", "o", "p", "q", "r", "s", "t", "u", Defaults.ABLY_VERSION_PARAM, "w", "x", "y", "z", "A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R", "S", "T", "U", "V", "W", "X", "Y", "Z", "u0", "v0", "w0", "x0", "y0", "z0", "A0", "B0", "C0", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class ax1 {

    /* renamed from: D0 */
    public static final /* synthetic */ ax1[] f188121D0;

    /* renamed from: E0 */
    public static final /* synthetic */ EnumEntries f188123E0;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f188146f;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* renamed from: g */
    public static final ax1 f188147g = new ax1("AICTRAVELGROUP", 0, "AICTRAVELGROUP");

    /* renamed from: h */
    public static final ax1 f188148h = new ax1("AMOMA", 1, "AMOMA");

    /* renamed from: i */
    public static final ax1 f188149i = new ax1("ANA", 2, "ANA");

    /* renamed from: j */
    public static final ax1 f188150j = new ax1("BESTBUYHOTEL", 3, "BESTBUYHOTEL");

    /* renamed from: k */
    public static final ax1 f188151k = new ax1("BONOTEL", 4, "BONOTEL");

    /* renamed from: l */
    public static final ax1 f188152l = new ax1("CNTRAVEL", 5, "CNTRAVEL");

    /* renamed from: m */
    @Deprecated
    public static final ax1 f188153m = new ax1("CTRIP", 6, "CTRIP");

    /* renamed from: n */
    public static final ax1 f188154n = new ax1("DESPEGAR", 7, "DESPEGAR");

    /* renamed from: o */
    public static final ax1 f188155o = new ax1("DIDATRAVEL", 8, "DIDATRAVEL");

    /* renamed from: p */
    public static final ax1 f188156p = new ax1("DIRECT_AGENCY", 9, "DIRECT_AGENCY");

    /* renamed from: q */
    public static final ax1 f188157q = new ax1("EUROPLAYAS", 10, "EUROPLAYAS");

    /* renamed from: r */
    public static final ax1 f188158r = new ax1("EXCITEHOLIDAYS", 11, "EXCITEHOLIDAYS");

    /* renamed from: s */
    public static final ax1 f188159s = new ax1("EZZEGO_1", 12, "EZZEGO_1");

    /* renamed from: t */
    public static final ax1 f188160t = new ax1("GETAROOM", 13, "GETAROOM");

    /* renamed from: u */
    public static final ax1 f188161u = new ax1("HOME_AWAY", 14, "HOME_AWAY");

    /* renamed from: v */
    public static final ax1 f188163v = new ax1("HOTEL_BEDS", 15, "HOTEL_BEDS");

    /* renamed from: w */
    public static final ax1 f188165w = new ax1("HOTELDOBESTDAYTRAVEL", 16, "HOTELDOBESTDAYTRAVEL");

    /* renamed from: x */
    @Deprecated
    public static final ax1 f188167x = new ax1("HRS", 17, "HRS");

    /* renamed from: y */
    public static final ax1 f188169y = new ax1("JAC_TRAVEL", 18, "JAC_TRAVEL");

    /* renamed from: z */
    public static final ax1 f188171z = new ax1("JAL", 19, "JAL");

    /* renamed from: A */
    public static final ax1 f188114A = new ax1("JALAN", 20, "JALAN");

    /* renamed from: B */
    public static final ax1 f188116B = new ax1("JTB", 21, "JTB");

    /* renamed from: C */
    public static final ax1 f188118C = new ax1("JUMBOTOURS", 22, "JUMBOTOURS");

    /* renamed from: D */
    public static final ax1 f188120D = new ax1("MAGICROOMS", 23, "MAGICROOMS");

    /* renamed from: E */
    public static final ax1 f188122E = new ax1("MERCHANT", 24, "MERCHANT");

    /* renamed from: F */
    public static final ax1 f188124F = new ax1("MGBEDBANK", 25, "MGBEDBANK");

    /* renamed from: G */
    public static final ax1 f188125G = new ax1("MIKI", 26, "MIKI");

    /* renamed from: H */
    public static final ax1 f188126H = new ax1("MTS", 27, "MTS");

    /* renamed from: I */
    public static final ax1 f188127I = new ax1("NTA", 28, "NTA");

    /* renamed from: J */
    public static final ax1 f188128J = new ax1("NUITEE", 29, "NUITEE");

    /* renamed from: K */
    public static final ax1 f188129K = new ax1("OPAQUE", 30, "OPAQUE");

    /* renamed from: L */
    public static final ax1 f188130L = new ax1("OSTROVOK", 31, "OSTROVOK");

    /* renamed from: M */
    public static final ax1 f188131M = new ax1("PEGASUS", 32, "PEGASUS");

    /* renamed from: N */
    public static final ax1 f188132N = new ax1("RAKUTEN", 33, "RAKUTEN");

    /* renamed from: O */
    public static final ax1 f188133O = new ax1("RESTEL", 34, "RESTEL");

    /* renamed from: P */
    public static final ax1 f188134P = new ax1("ROOMER", 35, "ROOMER");

    /* renamed from: Q */
    public static final ax1 f188135Q = new ax1("SMYROOMS", 36, "SMYROOMS");

    /* renamed from: R */
    public static final ax1 f188136R = new ax1("SUNHOTELS", 37, "SUNHOTELS");

    /* renamed from: S */
    public static final ax1 f188137S = new ax1("THOMASCOOK_EUR", 38, "THOMASCOOK_EUR");

    /* renamed from: T */
    public static final ax1 f188138T = new ax1("THOMASCOOK_UK", 39, "THOMASCOOK_UK");

    /* renamed from: U */
    public static final ax1 f188139U = new ax1("TOURICO", 40, "TOURICO");

    /* renamed from: V */
    public static final ax1 f188140V = new ax1("TRAVELLANDA", 41, "TRAVELLANDA");

    /* renamed from: W */
    public static final ax1 f188141W = new ax1("TRAVELREPUBLIC", 42, "TRAVELREPUBLIC");

    /* renamed from: X */
    public static final ax1 f188142X = new ax1("TRIPCOM", 43, "TRIPCOM");

    /* renamed from: Y */
    public static final ax1 f188143Y = new ax1("VENERE", 44, "VENERE");

    /* renamed from: Z */
    public static final ax1 f188144Z = new ax1("VRBO", 45, "VRBO");

    /* renamed from: u0 */
    public static final ax1 f188162u0 = new ax1("VRBO_MUVR", 46, "VRBO_MUVR");

    /* renamed from: v0 */
    public static final ax1 f188164v0 = new ax1("WELCOME_BEDS", 47, "WELCOME_BEDS");

    /* renamed from: w0 */
    public static final ax1 f188166w0 = new ax1("WOORI", 48, "WOORI");

    /* renamed from: x0 */
    public static final ax1 f188168x0 = new ax1("WORLDHOTELLINK", 49, "WORLDHOTELLINK");

    /* renamed from: y0 */
    public static final ax1 f188170y0 = new ax1("WORLDSPAN", 50, "WORLDSPAN");

    /* renamed from: z0 */
    public static final ax1 f188172z0 = new ax1("WOTIF", 51, "WOTIF");

    /* renamed from: A0 */
    public static final ax1 f188115A0 = new ax1("YOUTRAVEL", 52, "YOUTRAVEL");

    /* renamed from: B0 */
    public static final ax1 f188117B0 = new ax1("ZUMATA", 53, "ZUMATA");

    /* renamed from: C0 */
    public static final ax1 f188119C0 = new ax1("UNKNOWN__", 54, "UNKNOWN__");

    /* compiled from: InventoryType.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/ax1$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/ax1;", "b", "(Ljava/lang/String;)Lmd0/ax1;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.ax1$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m147494a() {
            return ax1.f188146f;
        }

        @NotNull
        /* renamed from: b */
        public final ax1 m147495b(@NotNull String rawValue) {
            ax1 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<ax1> it = ax1.m147492i().iterator();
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
            ax1 ax1Var = next;
            return ax1Var == null ? ax1.f188119C0 : ax1Var;
        }

        public Companion() {
        }
    }

    static {
        ax1[] ax1VarArrM147490a = m147490a();
        f188121D0 = ax1VarArrM147490a;
        f188123E0 = EnumEntriesKt.m123683a(ax1VarArrM147490a);
        INSTANCE = new Companion(null);
        f188146f = new C46474g0("InventoryType", C41063f.m123530q("AICTRAVELGROUP", "AMOMA", "ANA", "BESTBUYHOTEL", "BONOTEL", "CNTRAVEL", "CTRIP", "DESPEGAR", "DIDATRAVEL", "DIRECT_AGENCY", "EUROPLAYAS", "EXCITEHOLIDAYS", "EZZEGO_1", "GETAROOM", "HOME_AWAY", "HOTEL_BEDS", "HOTELDOBESTDAYTRAVEL", "HRS", "JAC_TRAVEL", "JAL", "JALAN", "JTB", "JUMBOTOURS", "MAGICROOMS", "MERCHANT", "MGBEDBANK", "MIKI", "MTS", "NTA", "NUITEE", "OPAQUE", "OSTROVOK", "PEGASUS", "RAKUTEN", "RESTEL", "ROOMER", "SMYROOMS", "SUNHOTELS", "THOMASCOOK_EUR", "THOMASCOOK_UK", "TOURICO", "TRAVELLANDA", "TRAVELREPUBLIC", "TRIPCOM", "VENERE", "VRBO", "VRBO_MUVR", "WELCOME_BEDS", "WOORI", "WORLDHOTELLINK", "WORLDSPAN", "WOTIF", "YOUTRAVEL", "ZUMATA"));
    }

    public ax1(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ ax1[] m147490a() {
        return new ax1[]{f188147g, f188148h, f188149i, f188150j, f188151k, f188152l, f188153m, f188154n, f188155o, f188156p, f188157q, f188158r, f188159s, f188160t, f188161u, f188163v, f188165w, f188167x, f188169y, f188171z, f188114A, f188116B, f188118C, f188120D, f188122E, f188124F, f188125G, f188126H, f188127I, f188128J, f188129K, f188130L, f188131M, f188132N, f188133O, f188134P, f188135Q, f188136R, f188137S, f188138T, f188139U, f188140V, f188141W, f188142X, f188143Y, f188144Z, f188162u0, f188164v0, f188166w0, f188168x0, f188170y0, f188172z0, f188115A0, f188117B0, f188119C0};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<ax1> m147492i() {
        return f188123E0;
    }

    public static ax1 valueOf(String str) {
        return (ax1) Enum.valueOf(ax1.class, str);
    }

    public static ax1[] values() {
        return (ax1[]) f188121D0.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
