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
/* compiled from: DiscoveryRecommendationStrategy.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u001a\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\bj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001b¨\u0006\u001c"}, m122960d2 = {"Lmd0/ti0;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "i", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "j", "k", "l", "m", "n", "o", "p", "q", "r", "s", "t", "u", Defaults.ABLY_VERSION_PARAM, "w", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class ti0 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f201529f;

    /* renamed from: g */
    public static final ti0 f201530g = new ti0("ALTERNATIVE", 0, "ALTERNATIVE");

    /* renamed from: h */
    public static final ti0 f201531h = new ti0("EG_PLACES", 1, "EG_PLACES");

    /* renamed from: i */
    public static final ti0 f201532i = new ti0("EG_SEARCH_NEAR_PLACE", 2, "EG_SEARCH_NEAR_PLACE");

    /* renamed from: j */
    public static final ti0 f201533j = new ti0("EG_SEARCH_RECOMMENDED_SELECTION", 3, "EG_SEARCH_RECOMMENDED_SELECTION");

    /* renamed from: k */
    @Deprecated
    public static final ti0 f201534k = new ti0("EG_SEARCH_SELECTION", 4, "EG_SEARCH_SELECTION");

    /* renamed from: l */
    public static final ti0 f201535l = new ti0("EG_SEARCH_SELECTION_SORT_GUEST_RATING", 5, "EG_SEARCH_SELECTION_SORT_GUEST_RATING");

    /* renamed from: m */
    public static final ti0 f201536m = new ti0("LOOKUP_AND_ASSEMBLE", 6, "LOOKUP_AND_ASSEMBLE");

    /* renamed from: n */
    public static final ti0 f201537n = new ti0("NEARBY", 7, "NEARBY");

    /* renamed from: o */
    public static final ti0 f201538o = new ti0("POPULAR", 8, "POPULAR");

    /* renamed from: p */
    public static final ti0 f201539p = new ti0("SEM_RESULT", 9, "SEM_RESULT");

    /* renamed from: q */
    public static final ti0 f201540q = new ti0("SIMILAR", 10, "SIMILAR");

    /* renamed from: r */
    public static final ti0 f201541r = new ti0("SPONSORED", 11, "SPONSORED");

    /* renamed from: s */
    public static final ti0 f201542s = new ti0("THEMED_POPULAR", 12, "THEMED_POPULAR");

    /* renamed from: t */
    public static final ti0 f201543t = new ti0("THEMED_REFINEMENT", 13, "THEMED_REFINEMENT");

    /* renamed from: u */
    public static final ti0 f201544u = new ti0("TOP_CITIES", 14, "TOP_CITIES");

    /* renamed from: v */
    public static final ti0 f201545v = new ti0("TRENDING", 15, "TRENDING");

    /* renamed from: w */
    public static final ti0 f201546w = new ti0("UNKNOWN__", 16, "UNKNOWN__");

    /* renamed from: x */
    public static final /* synthetic */ ti0[] f201547x;

    /* renamed from: y */
    public static final /* synthetic */ EnumEntries f201548y;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: DiscoveryRecommendationStrategy.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lmd0/ti0$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/ti0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lmd0/ti0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.ti0$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final ti0 m158598a(@NotNull String rawValue) {
            ti0 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<ti0> it = ti0.m158596b().iterator();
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
            ti0 ti0Var = next;
            return ti0Var == null ? ti0.f201546w : ti0Var;
        }

        public Companion() {
        }
    }

    static {
        ti0[] ti0VarArrM158595a = m158595a();
        f201547x = ti0VarArrM158595a;
        f201548y = EnumEntriesKt.m123683a(ti0VarArrM158595a);
        INSTANCE = new Companion(null);
        f201529f = new C46474g0("DiscoveryRecommendationStrategy", C41063f.m123530q("ALTERNATIVE", "EG_PLACES", "EG_SEARCH_NEAR_PLACE", "EG_SEARCH_RECOMMENDED_SELECTION", "EG_SEARCH_SELECTION", "EG_SEARCH_SELECTION_SORT_GUEST_RATING", "LOOKUP_AND_ASSEMBLE", "NEARBY", "POPULAR", "SEM_RESULT", "SIMILAR", "SPONSORED", "THEMED_POPULAR", "THEMED_REFINEMENT", "TOP_CITIES", "TRENDING"));
    }

    public ti0(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ ti0[] m158595a() {
        return new ti0[]{f201530g, f201531h, f201532i, f201533j, f201534k, f201535l, f201536m, f201537n, f201538o, f201539p, f201540q, f201541r, f201542s, f201543t, f201544u, f201545v, f201546w};
    }

    @NotNull
    /* renamed from: b */
    public static EnumEntries<ti0> m158596b() {
        return f201548y;
    }

    public static ti0 valueOf(String str) {
        return (ti0) Enum.valueOf(ti0.class, str);
    }

    public static ti0[] values() {
        return (ti0[]) f201547x.clone();
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
