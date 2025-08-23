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
/* compiled from: ResponseTagType.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u001a\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\bj\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001b¨\u0006\u001c"}, m122960d2 = {"Lmd0/o53;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "k", "m", "n", "o", "p", "q", "r", "s", "t", "u", Defaults.ABLY_VERSION_PARAM, "w", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class o53 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f196849f;

    /* renamed from: g */
    public static final o53 f196850g = new o53("CACHE_SOURCE_AIRBLAZE", 0, "CACHE_SOURCE_AIRBLAZE");

    /* renamed from: h */
    public static final o53 f196851h = new o53("CACHE_SOURCE_BYOT_AIRBLAZE", 1, "CACHE_SOURCE_BYOT_AIRBLAZE");

    /* renamed from: i */
    public static final o53 f196852i = new o53("EXPERIENCE_SEARCH_CACHE_HYDRATOR", 2, "EXPERIENCE_SEARCH_CACHE_HYDRATOR");

    /* renamed from: j */
    public static final o53 f196853j = new o53("LISTINGS_PAGINATED_SLICED", 3, "LISTINGS_PAGINATED_SLICED");

    /* renamed from: k */
    public static final o53 f196854k = new o53("LISTING_CACHE_SOURCE", 4, "LISTING_CACHE_SOURCE");

    /* renamed from: l */
    public static final o53 f196855l = new o53("LISTING_DOWNLEVEL_SOURCE", 5, "LISTING_DOWNLEVEL_SOURCE");

    /* renamed from: m */
    public static final o53 f196856m = new o53("MAIN_SEARCH_STACK", 6, "MAIN_SEARCH_STACK");

    /* renamed from: n */
    public static final o53 f196857n = new o53("RESPONSE_SUMMARY_CACHED_CONFIG", 7, "RESPONSE_SUMMARY_CACHED_CONFIG");

    /* renamed from: o */
    public static final o53 f196858o = new o53("RESPONSE_SUMMARY_CACHED_ML", 8, "RESPONSE_SUMMARY_CACHED_ML");

    /* renamed from: p */
    public static final o53 f196859p = new o53("RESPONSE_SUMMARY_HYBRID", 9, "RESPONSE_SUMMARY_HYBRID");

    /* renamed from: q */
    public static final o53 f196860q = new o53("RESPONSE_SUMMARY_LIVE", 10, "RESPONSE_SUMMARY_LIVE");

    /* renamed from: r */
    public static final o53 f196861r = new o53("RESPONSE_SUMMARY_REFINEMENTS_CACHE_LIVE", 11, "RESPONSE_SUMMARY_REFINEMENTS_CACHE_LIVE");

    /* renamed from: s */
    public static final o53 f196862s = new o53("RESPONSE_SUMMARY_REFINEMENTS_CACHE_REDIS", 12, "RESPONSE_SUMMARY_REFINEMENTS_CACHE_REDIS");

    /* renamed from: t */
    public static final o53 f196863t = new o53("RESPONSE_SUMMARY_REFINEMENTS_USER_CACHE", 13, "RESPONSE_SUMMARY_REFINEMENTS_USER_CACHE");

    /* renamed from: u */
    public static final o53 f196864u = new o53("TEST_SEARCH_STACK", 14, "TEST_SEARCH_STACK");

    /* renamed from: v */
    public static final o53 f196865v = new o53("UNRECOGNIZED", 15, "UNRECOGNIZED");

    /* renamed from: w */
    public static final o53 f196866w = new o53("UNKNOWN__", 16, "UNKNOWN__");

    /* renamed from: x */
    public static final /* synthetic */ o53[] f196867x;

    /* renamed from: y */
    public static final /* synthetic */ EnumEntries f196868y;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: ResponseTagType.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/o53$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/o53;", "b", "(Ljava/lang/String;)Lmd0/o53;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.o53$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m154863a() {
            return o53.f196849f;
        }

        @NotNull
        /* renamed from: b */
        public final o53 m154864b(@NotNull String rawValue) {
            o53 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<o53> it = o53.m154861i().iterator();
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
            o53 o53Var = next;
            return o53Var == null ? o53.f196866w : o53Var;
        }

        public Companion() {
        }
    }

    static {
        o53[] o53VarArrM154859a = m154859a();
        f196867x = o53VarArrM154859a;
        f196868y = EnumEntriesKt.m123683a(o53VarArrM154859a);
        INSTANCE = new Companion(null);
        f196849f = new C46474g0("ResponseTagType", C41063f.m123530q("CACHE_SOURCE_AIRBLAZE", "CACHE_SOURCE_BYOT_AIRBLAZE", "EXPERIENCE_SEARCH_CACHE_HYDRATOR", "LISTINGS_PAGINATED_SLICED", "LISTING_CACHE_SOURCE", "LISTING_DOWNLEVEL_SOURCE", "MAIN_SEARCH_STACK", "RESPONSE_SUMMARY_CACHED_CONFIG", "RESPONSE_SUMMARY_CACHED_ML", "RESPONSE_SUMMARY_HYBRID", "RESPONSE_SUMMARY_LIVE", "RESPONSE_SUMMARY_REFINEMENTS_CACHE_LIVE", "RESPONSE_SUMMARY_REFINEMENTS_CACHE_REDIS", "RESPONSE_SUMMARY_REFINEMENTS_USER_CACHE", "TEST_SEARCH_STACK", "UNRECOGNIZED"));
    }

    public o53(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ o53[] m154859a() {
        return new o53[]{f196850g, f196851h, f196852i, f196853j, f196854k, f196855l, f196856m, f196857n, f196858o, f196859p, f196860q, f196861r, f196862s, f196863t, f196864u, f196865v, f196866w};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<o53> m154861i() {
        return f196868y;
    }

    public static o53 valueOf(String str) {
        return (o53) Enum.valueOf(o53.class, str);
    }

    public static o53[] values() {
        return (o53[]) f196867x.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
