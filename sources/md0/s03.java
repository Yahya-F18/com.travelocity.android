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
/* compiled from: PropertyFilterAmenity.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b,\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\bj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-¨\u0006."}, m122960d2 = {"Lmd0/s03;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "i", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "j", "k", "l", "m", "n", "o", "p", "q", "r", "s", "t", "u", Defaults.ABLY_VERSION_PARAM, "w", "x", "y", "z", "A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L", "M", "N", "O", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class s03 {

    /* renamed from: P */
    public static final /* synthetic */ s03[] f199509P;

    /* renamed from: Q */
    public static final /* synthetic */ EnumEntries f199510Q;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f199512f;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* renamed from: g */
    public static final s03 f199513g = new s03("AIR_CONDITIONING", 0, "AIR_CONDITIONING");

    /* renamed from: h */
    public static final s03 f199514h = new s03("ALL_INCLUSIVE", 1, "ALL_INCLUSIVE");

    /* renamed from: i */
    public static final s03 f199515i = new s03("BALCONY_OR_TERRACE", 2, "BALCONY_OR_TERRACE");

    /* renamed from: j */
    public static final s03 f199516j = new s03("BAR", 3, "BAR");

    /* renamed from: k */
    public static final s03 f199517k = new s03("BEACH", 4, "BEACH");

    /* renamed from: l */
    public static final s03 f199518l = new s03("BEACH_FRONT", 5, "BEACH_FRONT");

    /* renamed from: m */
    public static final s03 f199519m = new s03("BED_LINENS", 6, "BED_LINENS");

    /* renamed from: n */
    public static final s03 f199520n = new s03("CASINO", 7, "CASINO");

    /* renamed from: o */
    public static final s03 f199521o = new s03("CRIB", 8, "CRIB");

    /* renamed from: p */
    public static final s03 f199522p = new s03("DISHWASHER", 9, "DISHWASHER");

    /* renamed from: q */
    public static final s03 f199523q = new s03("DRYER", 10, "DRYER");

    /* renamed from: r */
    public static final s03 f199524r = new s03("ELECTRIC_CAR", 11, "ELECTRIC_CAR");

    /* renamed from: s */
    public static final s03 f199525s = new s03("FIREPLACE", 12, "FIREPLACE");

    /* renamed from: t */
    public static final s03 f199526t = new s03("FREE_AIRPORT_TRANSPORTATION", 13, "FREE_AIRPORT_TRANSPORTATION");

    /* renamed from: u */
    public static final s03 f199527u = new s03("FREE_BREAKFAST", 14, "FREE_BREAKFAST");

    /* renamed from: v */
    public static final s03 f199528v = new s03("FREE_PARKING", 15, "FREE_PARKING");

    /* renamed from: w */
    public static final s03 f199529w = new s03("GOLF", 16, "GOLF");

    /* renamed from: x */
    public static final s03 f199530x = new s03("GOLF_COURSE", 17, "GOLF_COURSE");

    /* renamed from: y */
    public static final s03 f199531y = new s03("GYM", 18, "GYM");

    /* renamed from: z */
    public static final s03 f199532z = new s03("HOT_SPRING", 19, "HOT_SPRING");

    /* renamed from: A */
    public static final s03 f199494A = new s03("HOT_TUB", 20, "HOT_TUB");

    /* renamed from: B */
    public static final s03 f199495B = new s03("KITCHEN_KITCHEN", 21, "KITCHEN_KITCHEN");

    /* renamed from: C */
    public static final s03 f199496C = new s03("KITCHEN_KITCHENETTE", 22, "KITCHEN_KITCHENETTE");

    /* renamed from: D */
    public static final s03 f199497D = new s03("OCEAN_VIEW", 23, "OCEAN_VIEW");

    /* renamed from: E */
    public static final s03 f199498E = new s03("PARKING", 24, "PARKING");

    /* renamed from: F */
    public static final s03 f199499F = new s03("PETS", 25, "PETS");

    /* renamed from: G */
    public static final s03 f199500G = new s03("POOL", 26, "POOL");

    /* renamed from: H */
    public static final s03 f199501H = new s03("RESTAURANT_IN_HOTEL", 27, "RESTAURANT_IN_HOTEL");

    /* renamed from: I */
    public static final s03 f199502I = new s03("SPA_ON_SITE", 28, "SPA_ON_SITE");

    /* renamed from: J */
    public static final s03 f199503J = new s03("TELEVISION", 29, "TELEVISION");

    /* renamed from: K */
    public static final s03 f199504K = new s03("WASHER", 30, "WASHER");

    /* renamed from: L */
    public static final s03 f199505L = new s03("WASHER_DRYER", 31, "WASHER_DRYER");

    /* renamed from: M */
    public static final s03 f199506M = new s03("WATER_PARK", 32, "WATER_PARK");

    /* renamed from: N */
    public static final s03 f199507N = new s03("WIFI", 33, "WIFI");

    /* renamed from: O */
    public static final s03 f199508O = new s03("UNKNOWN__", 34, "UNKNOWN__");

    /* compiled from: PropertyFilterAmenity.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lmd0/s03$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/s03;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lmd0/s03;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.s03$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final s03 m157062a(@NotNull String rawValue) {
            s03 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<s03> it = s03.m157060b().iterator();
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
            s03 s03Var = next;
            return s03Var == null ? s03.f199508O : s03Var;
        }

        public Companion() {
        }
    }

    static {
        s03[] s03VarArrM157059a = m157059a();
        f199509P = s03VarArrM157059a;
        f199510Q = EnumEntriesKt.m123683a(s03VarArrM157059a);
        INSTANCE = new Companion(null);
        f199512f = new C46474g0("PropertyFilterAmenity", C41063f.m123530q("AIR_CONDITIONING", "ALL_INCLUSIVE", "BALCONY_OR_TERRACE", "BAR", "BEACH", "BEACH_FRONT", "BED_LINENS", "CASINO", "CRIB", "DISHWASHER", "DRYER", "ELECTRIC_CAR", "FIREPLACE", "FREE_AIRPORT_TRANSPORTATION", "FREE_BREAKFAST", "FREE_PARKING", "GOLF", "GOLF_COURSE", "GYM", "HOT_SPRING", "HOT_TUB", "KITCHEN_KITCHEN", "KITCHEN_KITCHENETTE", "OCEAN_VIEW", "PARKING", "PETS", "POOL", "RESTAURANT_IN_HOTEL", "SPA_ON_SITE", "TELEVISION", "WASHER", "WASHER_DRYER", "WATER_PARK", "WIFI"));
    }

    public s03(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ s03[] m157059a() {
        return new s03[]{f199513g, f199514h, f199515i, f199516j, f199517k, f199518l, f199519m, f199520n, f199521o, f199522p, f199523q, f199524r, f199525s, f199526t, f199527u, f199528v, f199529w, f199530x, f199531y, f199532z, f199494A, f199495B, f199496C, f199497D, f199498E, f199499F, f199500G, f199501H, f199502I, f199503J, f199504K, f199505L, f199506M, f199507N, f199508O};
    }

    @NotNull
    /* renamed from: b */
    public static EnumEntries<s03> m157060b() {
        return f199510Q;
    }

    public static s03 valueOf(String str) {
        return (s03) Enum.valueOf(s03.class, str);
    }

    public static s03[] values() {
        return (s03[]) f199509P.clone();
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
