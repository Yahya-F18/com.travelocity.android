package md0;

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
/* compiled from: TripsBadgeTheme.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0012\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\bj\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0014"}, m122960d2 = {"Lmd0/us3;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "k", "m", "n", "o", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class us3 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f202439f;

    /* renamed from: g */
    public static final us3 f202440g = new us3("LOYALTY_HIGH_TIER", 0, "LOYALTY_HIGH_TIER");

    /* renamed from: h */
    public static final us3 f202441h = new us3("LOYALTY_LOW_TIER", 1, "LOYALTY_LOW_TIER");

    /* renamed from: i */
    public static final us3 f202442i = new us3("LOYALTY_MIDDLE_TIER", 2, "LOYALTY_MIDDLE_TIER");

    /* renamed from: j */
    public static final us3 f202443j = new us3("SAVED", 3, "SAVED");

    /* renamed from: k */
    public static final us3 f202444k = new us3("STATUS_NEGATIVE", 4, "STATUS_NEGATIVE");

    /* renamed from: l */
    public static final us3 f202445l = new us3("STATUS_POSITIVE", 5, "STATUS_POSITIVE");

    /* renamed from: m */
    public static final us3 f202446m = new us3("UTILITY_STANDARD", 6, "UTILITY_STANDARD");

    /* renamed from: n */
    public static final us3 f202447n = new us3(Constants.HOTEL_FILTER_VIP_VALUE, 7, Constants.HOTEL_FILTER_VIP_VALUE);

    /* renamed from: o */
    public static final us3 f202448o = new us3("UNKNOWN__", 8, "UNKNOWN__");

    /* renamed from: p */
    public static final /* synthetic */ us3[] f202449p;

    /* renamed from: q */
    public static final /* synthetic */ EnumEntries f202450q;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: TripsBadgeTheme.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/us3$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/us3;", "b", "(Ljava/lang/String;)Lmd0/us3;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.us3$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m159356a() {
            return us3.f202439f;
        }

        @NotNull
        /* renamed from: b */
        public final us3 m159357b(@NotNull String rawValue) {
            us3 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<us3> it = us3.m159354i().iterator();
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
            us3 us3Var = next;
            return us3Var == null ? us3.f202448o : us3Var;
        }

        public Companion() {
        }
    }

    static {
        us3[] us3VarArrM159352a = m159352a();
        f202449p = us3VarArrM159352a;
        f202450q = EnumEntriesKt.m123683a(us3VarArrM159352a);
        INSTANCE = new Companion(null);
        f202439f = new C46474g0("TripsBadgeTheme", C41063f.m123530q("LOYALTY_HIGH_TIER", "LOYALTY_LOW_TIER", "LOYALTY_MIDDLE_TIER", "SAVED", "STATUS_NEGATIVE", "STATUS_POSITIVE", "UTILITY_STANDARD", Constants.HOTEL_FILTER_VIP_VALUE));
    }

    public us3(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ us3[] m159352a() {
        return new us3[]{f202440g, f202441h, f202442i, f202443j, f202444k, f202445l, f202446m, f202447n, f202448o};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<us3> m159354i() {
        return f202450q;
    }

    public static us3 valueOf(String str) {
        return (us3) Enum.valueOf(us3.class, str);
    }

    public static us3[] values() {
        return (us3[]) f202449p.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
