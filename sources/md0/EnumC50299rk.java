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
/* compiled from: AmenityCategory.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\bD\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\bj\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.j\u0002\b/j\u0002\b0j\u0002\b1j\u0002\b2j\u0002\b3j\u0002\b4j\u0002\b5j\u0002\b6j\u0002\b7j\u0002\b8j\u0002\b9j\u0002\b:j\u0002\b;j\u0002\b<j\u0002\b=j\u0002\b>j\u0002\b?j\u0002\b@j\u0002\bAj\u0002\bBj\u0002\bCj\u0002\bDj\u0002\bE¨\u0006F"}, m122960d2 = {"Lmd0/rk;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "k", "m", "n", "o", "p", "q", "r", "s", "t", "u", Defaults.ABLY_VERSION_PARAM, "w", "x", "y", "z", "A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R", "S", "T", "U", "V", "W", "X", "Y", "Z", "u0", "v0", "w0", "x0", "y0", "z0", "A0", "B0", "C0", "D0", "E0", "F0", "G0", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.rk */
/* loaded from: classes17.dex */
public final class EnumC50299rk {

    /* renamed from: H0 */
    public static final /* synthetic */ EnumC50299rk[] f199192H0;

    /* renamed from: I0 */
    public static final /* synthetic */ EnumEntries f199194I0;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f199213f;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* renamed from: g */
    public static final EnumC50299rk f199214g = new EnumC50299rk("ACCESSIBLE_ROLL_IN_SHOWER", 0, "ACCESSIBLE_ROLL_IN_SHOWER");

    /* renamed from: h */
    public static final EnumC50299rk f199215h = new EnumC50299rk("AIR_CONDITIONING", 1, "AIR_CONDITIONING");

    /* renamed from: i */
    public static final EnumC50299rk f199216i = new EnumC50299rk("ALL_INCLUSIVE", 2, "ALL_INCLUSIVE");

    /* renamed from: j */
    public static final EnumC50299rk f199217j = new EnumC50299rk("ARCADE", 3, "ARCADE");

    /* renamed from: k */
    public static final EnumC50299rk f199218k = new EnumC50299rk("BABYSITTING", 4, "BABYSITTING");

    /* renamed from: l */
    public static final EnumC50299rk f199219l = new EnumC50299rk("BAR", 5, "BAR");

    /* renamed from: m */
    public static final EnumC50299rk f199220m = new EnumC50299rk("BARBECUE", 6, "BARBECUE");

    /* renamed from: n */
    public static final EnumC50299rk f199221n = new EnumC50299rk("BOWLING", 7, "BOWLING");

    /* renamed from: o */
    public static final EnumC50299rk f199222o = new EnumC50299rk("BREAKFAST_AVAILABLE", 8, "BREAKFAST_AVAILABLE");

    /* renamed from: p */
    public static final EnumC50299rk f199223p = new EnumC50299rk("BREAKFAST_INCLUDED", 9, "BREAKFAST_INCLUDED");

    /* renamed from: q */
    public static final EnumC50299rk f199224q = new EnumC50299rk("BREAKFAST_NOT_AVAILABLE", 10, "BREAKFAST_NOT_AVAILABLE");

    /* renamed from: r */
    public static final EnumC50299rk f199225r = new EnumC50299rk("BUSINESS_SERVICES", 11, "BUSINESS_SERVICES");

    /* renamed from: s */
    public static final EnumC50299rk f199226s = new EnumC50299rk("CHILDREN_CLUB", 12, "CHILDREN_CLUB");

    /* renamed from: t */
    public static final EnumC50299rk f199227t = new EnumC50299rk("DAILY_HOUSEKEEPING", 13, "DAILY_HOUSEKEEPING");

    /* renamed from: u */
    public static final EnumC50299rk f199228u = new EnumC50299rk("EXTRA_BED", 14, "EXTRA_BED");

    /* renamed from: v */
    public static final EnumC50299rk f199230v = new EnumC50299rk("FIRE_PLACE", 15, "FIRE_PLACE");

    /* renamed from: w */
    public static final EnumC50299rk f199232w = new EnumC50299rk("FITNESS_EQUIPMENT", 16, "FITNESS_EQUIPMENT");

    /* renamed from: x */
    public static final EnumC50299rk f199234x = new EnumC50299rk("FREE_AIRPORT_TRANSPORTATION", 17, "FREE_AIRPORT_TRANSPORTATION");

    /* renamed from: y */
    public static final EnumC50299rk f199236y = new EnumC50299rk("FREE_BREAKFAST", 18, "FREE_BREAKFAST");

    /* renamed from: z */
    public static final EnumC50299rk f199238z = new EnumC50299rk("FREE_CANCEL", 19, "FREE_CANCEL");

    /* renamed from: A */
    public static final EnumC50299rk f199177A = new EnumC50299rk("FREE_PARKING", 20, "FREE_PARKING");

    /* renamed from: B */
    public static final EnumC50299rk f199179B = new EnumC50299rk("FREE_WELCOME_DRINK", 21, "FREE_WELCOME_DRINK");

    /* renamed from: C */
    public static final EnumC50299rk f199181C = new EnumC50299rk("FREE_WIRED_INTERNET", 22, "FREE_WIRED_INTERNET");

    /* renamed from: D */
    public static final EnumC50299rk f199183D = new EnumC50299rk("FRONT_DESK_24_HOURS", 23, "FRONT_DESK_24_HOURS");

    /* renamed from: E */
    public static final EnumC50299rk f199185E = new EnumC50299rk("GROCERY", 24, "GROCERY");

    /* renamed from: F */
    public static final EnumC50299rk f199187F = new EnumC50299rk("HIGH_SPEED_INTERNET", 25, "HIGH_SPEED_INTERNET");

    /* renamed from: G */
    public static final EnumC50299rk f199189G = new EnumC50299rk("HOT_TUB", 26, "HOT_TUB");

    /* renamed from: H */
    public static final EnumC50299rk f199191H = new EnumC50299rk("INTERNET_NOT_AVAILABLE", 27, "INTERNET_NOT_AVAILABLE");

    /* renamed from: I */
    public static final EnumC50299rk f199193I = new EnumC50299rk("IN_ROOM_INTERNET", 28, "IN_ROOM_INTERNET");

    /* renamed from: J */
    public static final EnumC50299rk f199195J = new EnumC50299rk("KIDS_POOL", 29, "KIDS_POOL");

    /* renamed from: K */
    public static final EnumC50299rk f199196K = new EnumC50299rk("KITCHEN", 30, "KITCHEN");

    /* renamed from: L */
    public static final EnumC50299rk f199197L = new EnumC50299rk("LAUNDRY", 31, "LAUNDRY");

    /* renamed from: M */
    public static final EnumC50299rk f199198M = new EnumC50299rk("LIVING_AREA", 32, "LIVING_AREA");

    /* renamed from: N */
    public static final EnumC50299rk f199199N = new EnumC50299rk("MICROWAVE", 33, "MICROWAVE");

    /* renamed from: O */
    public static final EnumC50299rk f199200O = new EnumC50299rk("MINI_GOLF", 34, "MINI_GOLF");

    /* renamed from: P */
    public static final EnumC50299rk f199201P = new EnumC50299rk("NON_REFUNDABLE", 35, "NON_REFUNDABLE");

    /* renamed from: Q */
    public static final EnumC50299rk f199202Q = new EnumC50299rk("ON_PRIVATE_BEACH", 36, "ON_PRIVATE_BEACH");

    /* renamed from: R */
    public static final EnumC50299rk f199203R = new EnumC50299rk("ON_THE_BEACH", 37, "ON_THE_BEACH");

    /* renamed from: S */
    public static final EnumC50299rk f199204S = new EnumC50299rk("OUTDOOR_SPACE", 38, "OUTDOOR_SPACE");

    /* renamed from: T */
    public static final EnumC50299rk f199205T = new EnumC50299rk("PARKING", 39, "PARKING");

    /* renamed from: U */
    public static final EnumC50299rk f199206U = new EnumC50299rk("PARTIAL_REFUND", 40, "PARTIAL_REFUND");

    /* renamed from: V */
    public static final EnumC50299rk f199207V = new EnumC50299rk("PETS_ALLOWED", 41, "PETS_ALLOWED");

    /* renamed from: W */
    public static final EnumC50299rk f199208W = new EnumC50299rk("PLAYGROUND", 42, "PLAYGROUND");

    /* renamed from: X */
    public static final EnumC50299rk f199209X = new EnumC50299rk("POOL", 43, "POOL");

    /* renamed from: Y */
    public static final EnumC50299rk f199210Y = new EnumC50299rk("RESERVE_NOW_PAY_DEPOSIT", 44, "RESERVE_NOW_PAY_DEPOSIT");

    /* renamed from: Z */
    public static final EnumC50299rk f199211Z = new EnumC50299rk("RESERVE_NOW_PAY_LATER", 45, "RESERVE_NOW_PAY_LATER");

    /* renamed from: u0 */
    public static final EnumC50299rk f199229u0 = new EnumC50299rk("RESTAURANT_IN_HOTEL", 46, "RESTAURANT_IN_HOTEL");

    /* renamed from: v0 */
    public static final EnumC50299rk f199231v0 = new EnumC50299rk("ROOM_SERVICE", 47, "ROOM_SERVICE");

    /* renamed from: w0 */
    public static final EnumC50299rk f199233w0 = new EnumC50299rk("SMOKE_FREE", 48, "SMOKE_FREE");

    /* renamed from: x0 */
    public static final EnumC50299rk f199235x0 = new EnumC50299rk("SOUNDPROOF_ROOM", 49, "SOUNDPROOF_ROOM");

    /* renamed from: y0 */
    public static final EnumC50299rk f199237y0 = new EnumC50299rk("SPA_SERVICES_ON_SITE", 50, "SPA_SERVICES_ON_SITE");

    /* renamed from: z0 */
    public static final EnumC50299rk f199239z0 = new EnumC50299rk("SPECIAL_DEAL", 51, "SPECIAL_DEAL");

    /* renamed from: A0 */
    public static final EnumC50299rk f199178A0 = new EnumC50299rk("TENNIS_COURT", 52, "TENNIS_COURT");

    /* renamed from: B0 */
    public static final EnumC50299rk f199180B0 = new EnumC50299rk("TOYS", 53, "TOYS");

    /* renamed from: C0 */
    public static final EnumC50299rk f199182C0 = new EnumC50299rk("WASHER", 54, "WASHER");

    /* renamed from: D0 */
    public static final EnumC50299rk f199184D0 = new EnumC50299rk("WATERSLIDE", 55, "WATERSLIDE");

    /* renamed from: E0 */
    public static final EnumC50299rk f199186E0 = new EnumC50299rk("WIFI_SURCHARGE", 56, "WIFI_SURCHARGE");

    /* renamed from: F0 */
    public static final EnumC50299rk f199188F0 = new EnumC50299rk("WIRED_INTERNET_SURCHARGE", 57, "WIRED_INTERNET_SURCHARGE");

    /* renamed from: G0 */
    public static final EnumC50299rk f199190G0 = new EnumC50299rk("UNKNOWN__", 58, "UNKNOWN__");

    /* compiled from: AmenityCategory.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/rk$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/rk;", "b", "(Ljava/lang/String;)Lmd0/rk;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.rk$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m156824a() {
            return EnumC50299rk.f199213f;
        }

        @NotNull
        /* renamed from: b */
        public final EnumC50299rk m156825b(@NotNull String rawValue) {
            EnumC50299rk next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<EnumC50299rk> it = EnumC50299rk.m156822i().iterator();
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
            EnumC50299rk enumC50299rk = next;
            return enumC50299rk == null ? EnumC50299rk.f199190G0 : enumC50299rk;
        }

        public Companion() {
        }
    }

    static {
        EnumC50299rk[] enumC50299rkArrM156820a = m156820a();
        f199192H0 = enumC50299rkArrM156820a;
        f199194I0 = EnumEntriesKt.m123683a(enumC50299rkArrM156820a);
        INSTANCE = new Companion(null);
        f199213f = new C46474g0("AmenityCategory", C41063f.m123530q("ACCESSIBLE_ROLL_IN_SHOWER", "AIR_CONDITIONING", "ALL_INCLUSIVE", "ARCADE", "BABYSITTING", "BAR", "BARBECUE", "BOWLING", "BREAKFAST_AVAILABLE", "BREAKFAST_INCLUDED", "BREAKFAST_NOT_AVAILABLE", "BUSINESS_SERVICES", "CHILDREN_CLUB", "DAILY_HOUSEKEEPING", "EXTRA_BED", "FIRE_PLACE", "FITNESS_EQUIPMENT", "FREE_AIRPORT_TRANSPORTATION", "FREE_BREAKFAST", "FREE_CANCEL", "FREE_PARKING", "FREE_WELCOME_DRINK", "FREE_WIRED_INTERNET", "FRONT_DESK_24_HOURS", "GROCERY", "HIGH_SPEED_INTERNET", "HOT_TUB", "INTERNET_NOT_AVAILABLE", "IN_ROOM_INTERNET", "KIDS_POOL", "KITCHEN", "LAUNDRY", "LIVING_AREA", "MICROWAVE", "MINI_GOLF", "NON_REFUNDABLE", "ON_PRIVATE_BEACH", "ON_THE_BEACH", "OUTDOOR_SPACE", "PARKING", "PARTIAL_REFUND", "PETS_ALLOWED", "PLAYGROUND", "POOL", "RESERVE_NOW_PAY_DEPOSIT", "RESERVE_NOW_PAY_LATER", "RESTAURANT_IN_HOTEL", "ROOM_SERVICE", "SMOKE_FREE", "SOUNDPROOF_ROOM", "SPA_SERVICES_ON_SITE", "SPECIAL_DEAL", "TENNIS_COURT", "TOYS", "WASHER", "WATERSLIDE", "WIFI_SURCHARGE", "WIRED_INTERNET_SURCHARGE"));
    }

    public EnumC50299rk(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC50299rk[] m156820a() {
        return new EnumC50299rk[]{f199214g, f199215h, f199216i, f199217j, f199218k, f199219l, f199220m, f199221n, f199222o, f199223p, f199224q, f199225r, f199226s, f199227t, f199228u, f199230v, f199232w, f199234x, f199236y, f199238z, f199177A, f199179B, f199181C, f199183D, f199185E, f199187F, f199189G, f199191H, f199193I, f199195J, f199196K, f199197L, f199198M, f199199N, f199200O, f199201P, f199202Q, f199203R, f199204S, f199205T, f199206U, f199207V, f199208W, f199209X, f199210Y, f199211Z, f199229u0, f199231v0, f199233w0, f199235x0, f199237y0, f199239z0, f199178A0, f199180B0, f199182C0, f199184D0, f199186E0, f199188F0, f199190G0};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<EnumC50299rk> m156822i() {
        return f199194I0;
    }

    public static EnumC50299rk valueOf(String str) {
        return (EnumC50299rk) Enum.valueOf(EnumC50299rk.class, str);
    }

    public static EnumC50299rk[] values() {
        return (EnumC50299rk[]) f199192H0.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
