package md0;

import com.expedia.bookings.utils.BranchConstants;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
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
/* compiled from: FlightsBadgeTheme.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0015\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\bj\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016¨\u0006\u0017"}, m122960d2 = {"Lmd0/t01;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "k", "m", "n", "o", "p", "q", "r", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class t01 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f201158f;

    /* renamed from: g */
    public static final t01 f201159g = new t01(BranchConstants.BRAND_KEYWORD, 0, BranchConstants.BRAND_KEYWORD);

    /* renamed from: h */
    public static final t01 f201160h = new t01("DEAL_BUNDLED", 1, "DEAL_BUNDLED");

    /* renamed from: i */
    public static final t01 f201161i = new t01("DEAL_GENERIC", 2, "DEAL_GENERIC");

    /* renamed from: j */
    public static final t01 f201162j = new t01("DEAL_MEMBER", 3, "DEAL_MEMBER");

    /* renamed from: k */
    public static final t01 f201163k = new t01("FAMILY_FRIENDLY", 4, "FAMILY_FRIENDLY");

    /* renamed from: l */
    public static final t01 f201164l = new t01("NOTIFICATION", 5, "NOTIFICATION");

    /* renamed from: m */
    public static final t01 f201165m = new t01("SAVED", 6, "SAVED");

    /* renamed from: n */
    public static final t01 f201166n = new t01("SPONSORED", 7, "SPONSORED");

    /* renamed from: o */
    public static final t01 f201167o = new t01("SUPPLIER_PROMO", 8, "SUPPLIER_PROMO");

    /* renamed from: p */
    public static final t01 f201168p = new t01("VIEWED", 9, "VIEWED");

    /* renamed from: q */
    public static final t01 f201169q = new t01(Constants.HOTEL_FILTER_VIP_VALUE, 10, Constants.HOTEL_FILTER_VIP_VALUE);

    /* renamed from: r */
    public static final t01 f201170r = new t01("UNKNOWN__", 11, "UNKNOWN__");

    /* renamed from: s */
    public static final /* synthetic */ t01[] f201171s;

    /* renamed from: t */
    public static final /* synthetic */ EnumEntries f201172t;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: FlightsBadgeTheme.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/t01$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/t01;", "b", "(Ljava/lang/String;)Lmd0/t01;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.t01$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m158306a() {
            return t01.f201158f;
        }

        @NotNull
        /* renamed from: b */
        public final t01 m158307b(@NotNull String rawValue) {
            t01 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<t01> it = t01.m158304i().iterator();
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
            t01 t01Var = next;
            return t01Var == null ? t01.f201170r : t01Var;
        }

        public Companion() {
        }
    }

    static {
        t01[] t01VarArrM158302a = m158302a();
        f201171s = t01VarArrM158302a;
        f201172t = EnumEntriesKt.m123683a(t01VarArrM158302a);
        INSTANCE = new Companion(null);
        f201158f = new C46474g0("FlightsBadgeTheme", C41063f.m123530q(BranchConstants.BRAND_KEYWORD, "DEAL_BUNDLED", "DEAL_GENERIC", "DEAL_MEMBER", "FAMILY_FRIENDLY", "NOTIFICATION", "SAVED", "SPONSORED", "SUPPLIER_PROMO", "VIEWED", Constants.HOTEL_FILTER_VIP_VALUE));
    }

    public t01(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ t01[] m158302a() {
        return new t01[]{f201159g, f201160h, f201161i, f201162j, f201163k, f201164l, f201165m, f201166n, f201167o, f201168p, f201169q, f201170r};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<t01> m158304i() {
        return f201172t;
    }

    public static t01 valueOf(String str) {
        return (t01) Enum.valueOf(t01.class, str);
    }

    public static t01[] values() {
        return (t01[]) f201171s.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
