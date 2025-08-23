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
/* compiled from: PropertySort.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b#\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\bj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$¨\u0006%"}, m122960d2 = {"Lmd0/i33;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "i", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "j", "k", "l", "m", "n", "o", "p", "q", "r", "s", "t", "u", Defaults.ABLY_VERSION_PARAM, "w", "x", "y", "z", "A", "B", "C", "D", "E", "F", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class i33 {

    /* renamed from: G */
    public static final /* synthetic */ i33[] f192720G;

    /* renamed from: H */
    public static final /* synthetic */ EnumEntries f192721H;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f192723f;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* renamed from: g */
    public static final i33 f192724g = new i33("AARP_MEMBER_DISCOUNT", 0, "AARP_MEMBER_DISCOUNT");

    /* renamed from: h */
    public static final i33 f192725h = new i33("BEST", 1, "BEST");

    /* renamed from: i */
    public static final i33 f192726i = new i33("BEST_DEAL", 2, "BEST_DEAL");

    /* renamed from: j */
    public static final i33 f192727j = new i33("BUDGET", 3, "BUDGET");

    /* renamed from: k */
    public static final i33 f192728k = new i33("DEPARTURE_EARLY_TO_LATE", 4, "DEPARTURE_EARLY_TO_LATE");

    /* renamed from: l */
    public static final i33 f192729l = new i33("DEPARTURE_LATE_TO_EARLY", 5, "DEPARTURE_LATE_TO_EARLY");

    /* renamed from: m */
    public static final i33 f192730m = new i33("DISTANCE", 6, "DISTANCE");

    /* renamed from: n */
    public static final i33 f192731n = new i33("DURATION_LONG_TO_SHORT", 7, "DURATION_LONG_TO_SHORT");

    /* renamed from: o */
    public static final i33 f192732o = new i33("DURATION_SHORT_TO_LONG", 8, "DURATION_SHORT_TO_LONG");

    /* renamed from: p */
    public static final i33 f192733p = new i33("LUXURY", 9, "LUXURY");

    /* renamed from: q */
    public static final i33 f192734q = new i33("MAXIMUM_SAVINGS", 10, "MAXIMUM_SAVINGS");

    /* renamed from: r */
    public static final i33 f192735r = new i33("MAXIMUM_SAVINGS_PERCENT", 11, "MAXIMUM_SAVINGS_PERCENT");

    /* renamed from: s */
    public static final i33 f192736s = new i33("MEMBER_PRICING", 12, "MEMBER_PRICING");

    /* renamed from: t */
    public static final i33 f192737t = new i33("PACKAGE_SAVINGS", 13, "PACKAGE_SAVINGS");

    /* renamed from: u */
    public static final i33 f192738u = new i33("PRICE_HIGH_TO_LOW", 14, "PRICE_HIGH_TO_LOW");

    /* renamed from: v */
    public static final i33 f192739v = new i33("PRICE_LOW_TO_HIGH", 15, "PRICE_LOW_TO_HIGH");

    /* renamed from: w */
    public static final i33 f192740w = new i33("PRICE_RELEVANT", 16, "PRICE_RELEVANT");

    /* renamed from: x */
    public static final i33 f192741x = new i33("PROPERTY_CLASS", 17, "PROPERTY_CLASS");

    /* renamed from: y */
    public static final i33 f192742y = new i33("PROPERTY_NAME", 18, "PROPERTY_NAME");

    /* renamed from: z */
    public static final i33 f192743z = new i33("RECOMMENDED", 19, "RECOMMENDED");

    /* renamed from: A */
    public static final i33 f192714A = new i33("REVIEW", 20, "REVIEW");

    /* renamed from: B */
    public static final i33 f192715B = new i33("REVIEW_COUNT", 21, "REVIEW_COUNT");

    /* renamed from: C */
    public static final i33 f192716C = new i33("REVIEW_PRICE", 22, "REVIEW_PRICE");

    /* renamed from: D */
    public static final i33 f192717D = new i33("REVIEW_RELEVANT", 23, "REVIEW_RELEVANT");

    /* renamed from: E */
    public static final i33 f192718E = new i33("VACATION_RENTAL", 24, "VACATION_RENTAL");

    /* renamed from: F */
    public static final i33 f192719F = new i33("UNKNOWN__", 25, "UNKNOWN__");

    /* compiled from: PropertySort.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lmd0/i33$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/i33;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lmd0/i33;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.i33$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final i33 m151422a(@NotNull String rawValue) {
            i33 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<i33> it = i33.m151420b().iterator();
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
            i33 i33Var = next;
            return i33Var == null ? i33.f192719F : i33Var;
        }

        public Companion() {
        }
    }

    static {
        i33[] i33VarArrM151419a = m151419a();
        f192720G = i33VarArrM151419a;
        f192721H = EnumEntriesKt.m123683a(i33VarArrM151419a);
        INSTANCE = new Companion(null);
        f192723f = new C46474g0("PropertySort", C41063f.m123530q("AARP_MEMBER_DISCOUNT", "BEST", "BEST_DEAL", "BUDGET", "DEPARTURE_EARLY_TO_LATE", "DEPARTURE_LATE_TO_EARLY", "DISTANCE", "DURATION_LONG_TO_SHORT", "DURATION_SHORT_TO_LONG", "LUXURY", "MAXIMUM_SAVINGS", "MAXIMUM_SAVINGS_PERCENT", "MEMBER_PRICING", "PACKAGE_SAVINGS", "PRICE_HIGH_TO_LOW", "PRICE_LOW_TO_HIGH", "PRICE_RELEVANT", "PROPERTY_CLASS", "PROPERTY_NAME", "RECOMMENDED", "REVIEW", "REVIEW_COUNT", "REVIEW_PRICE", "REVIEW_RELEVANT", "VACATION_RENTAL"));
    }

    public i33(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ i33[] m151419a() {
        return new i33[]{f192724g, f192725h, f192726i, f192727j, f192728k, f192729l, f192730m, f192731n, f192732o, f192733p, f192734q, f192735r, f192736s, f192737t, f192738u, f192739v, f192740w, f192741x, f192742y, f192743z, f192714A, f192715B, f192716C, f192717D, f192718E, f192719F};
    }

    @NotNull
    /* renamed from: b */
    public static EnumEntries<i33> m151420b() {
        return f192721H;
    }

    public static i33 valueOf(String str) {
        return (i33) Enum.valueOf(i33.class, str);
    }

    public static i33[] values() {
        return (i33[]) f192720G.clone();
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
