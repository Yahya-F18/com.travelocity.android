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
/* compiled from: ActivityGroupType.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u001d\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\bj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001e¨\u0006\u001f"}, m122960d2 = {"Lmd0/t1;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "i", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "j", "k", "l", "m", "n", "o", "p", "q", "r", "s", "t", "u", Defaults.ABLY_VERSION_PARAM, "w", "x", "y", "z", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.t1 */
/* loaded from: classes17.dex */
public final class EnumC50603t1 {

    /* renamed from: A */
    public static final /* synthetic */ EnumC50603t1[] f201189A;

    /* renamed from: B */
    public static final /* synthetic */ EnumEntries f201190B;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f201192f;

    /* renamed from: g */
    public static final EnumC50603t1 f201193g = new EnumC50603t1("ACTIVITY_LIST", 0, "ACTIVITY_LIST");

    /* renamed from: h */
    public static final EnumC50603t1 f201194h = new EnumC50603t1("ACTIVITY_MESSAGE", 1, "ACTIVITY_MESSAGE");

    /* renamed from: i */
    public static final EnumC50603t1 f201195i = new EnumC50603t1("AVAILABLE_TODAY", 2, "AVAILABLE_TODAY");

    /* renamed from: j */
    public static final EnumC50603t1 f201196j = new EnumC50603t1("CATEGORY", 3, "CATEGORY");

    /* renamed from: k */
    public static final EnumC50603t1 f201197k = new EnumC50603t1("FILTERED_ACTIVITIES", 4, "FILTERED_ACTIVITIES");

    /* renamed from: l */
    public static final EnumC50603t1 f201198l = new EnumC50603t1("INTERESTS", 5, "INTERESTS");

    /* renamed from: m */
    public static final EnumC50603t1 f201199m = new EnumC50603t1("KEYWORD_SEARCH", 6, "KEYWORD_SEARCH");

    /* renamed from: n */
    public static final EnumC50603t1 f201200n = new EnumC50603t1("MORE_ACTIVITIES", 7, "MORE_ACTIVITIES");

    /* renamed from: o */
    public static final EnumC50603t1 f201201o = new EnumC50603t1("NEIGHBOURHOOD", 8, "NEIGHBOURHOOD");

    /* renamed from: p */
    public static final EnumC50603t1 f201202p = new EnumC50603t1("PINNED_ACTIVITY", 9, "PINNED_ACTIVITY");

    /* renamed from: q */
    public static final EnumC50603t1 f201203q = new EnumC50603t1("POI", 10, "POI");

    /* renamed from: r */
    public static final EnumC50603t1 f201204r = new EnumC50603t1("RECOMMENDATIONS", 11, "RECOMMENDATIONS");

    /* renamed from: s */
    public static final EnumC50603t1 f201205s = new EnumC50603t1("SLIM_CATEGORY", 12, "SLIM_CATEGORY");

    /* renamed from: t */
    public static final EnumC50603t1 f201206t = new EnumC50603t1("SUB_CATEGORIES", 13, "SUB_CATEGORIES");

    /* renamed from: u */
    public static final EnumC50603t1 f201207u = new EnumC50603t1("SUB_CATEGORY", 14, "SUB_CATEGORY");

    /* renamed from: v */
    public static final EnumC50603t1 f201208v = new EnumC50603t1("SWP_SORT_SECTION", 15, "SWP_SORT_SECTION");

    /* renamed from: w */
    public static final EnumC50603t1 f201209w = new EnumC50603t1("TOP_ACTIVITIES", 16, "TOP_ACTIVITIES");

    /* renamed from: x */
    public static final EnumC50603t1 f201210x = new EnumC50603t1("TRIPS_ACTIVITY_LIST", 17, "TRIPS_ACTIVITY_LIST");

    /* renamed from: y */
    public static final EnumC50603t1 f201211y = new EnumC50603t1("XSELL_RECOMMENDATIONS", 18, "XSELL_RECOMMENDATIONS");

    /* renamed from: z */
    public static final EnumC50603t1 f201212z = new EnumC50603t1("UNKNOWN__", 19, "UNKNOWN__");

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: ActivityGroupType.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lmd0/t1$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/t1;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lmd0/t1;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.t1$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final EnumC50603t1 m158319a(@NotNull String rawValue) {
            EnumC50603t1 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<EnumC50603t1> it = EnumC50603t1.m158317b().iterator();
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
            EnumC50603t1 enumC50603t1 = next;
            return enumC50603t1 == null ? EnumC50603t1.f201212z : enumC50603t1;
        }

        public Companion() {
        }
    }

    static {
        EnumC50603t1[] enumC50603t1ArrM158316a = m158316a();
        f201189A = enumC50603t1ArrM158316a;
        f201190B = EnumEntriesKt.m123683a(enumC50603t1ArrM158316a);
        INSTANCE = new Companion(null);
        f201192f = new C46474g0("ActivityGroupType", C41063f.m123530q("ACTIVITY_LIST", "ACTIVITY_MESSAGE", "AVAILABLE_TODAY", "CATEGORY", "FILTERED_ACTIVITIES", "INTERESTS", "KEYWORD_SEARCH", "MORE_ACTIVITIES", "NEIGHBOURHOOD", "PINNED_ACTIVITY", "POI", "RECOMMENDATIONS", "SLIM_CATEGORY", "SUB_CATEGORIES", "SUB_CATEGORY", "SWP_SORT_SECTION", "TOP_ACTIVITIES", "TRIPS_ACTIVITY_LIST", "XSELL_RECOMMENDATIONS"));
    }

    public EnumC50603t1(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC50603t1[] m158316a() {
        return new EnumC50603t1[]{f201193g, f201194h, f201195i, f201196j, f201197k, f201198l, f201199m, f201200n, f201201o, f201202p, f201203q, f201204r, f201205s, f201206t, f201207u, f201208v, f201209w, f201210x, f201211y, f201212z};
    }

    @NotNull
    /* renamed from: b */
    public static EnumEntries<EnumC50603t1> m158317b() {
        return f201190B;
    }

    public static EnumC50603t1 valueOf(String str) {
        return (EnumC50603t1) Enum.valueOf(EnumC50603t1.class, str);
    }

    public static EnumC50603t1[] values() {
        return (EnumC50603t1[]) f201189A.clone();
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
