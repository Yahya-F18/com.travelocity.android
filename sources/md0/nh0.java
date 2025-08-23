package md0;

import com.expedia.bookings.launch.referral.ShortJourneyConstants;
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
/* compiled from: DiscoveryCardContentSize.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0015\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\bj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016¨\u0006\u0017"}, m122960d2 = {"Lmd0/nh0;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "i", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "j", "k", "l", "m", "n", "o", "p", "q", "r", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class nh0 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f196372f;

    /* renamed from: g */
    public static final nh0 f196373g = new nh0("ABBREVIATED", 0, "ABBREVIATED");

    /* renamed from: h */
    public static final nh0 f196374h = new nh0("FOUNDATION", 1, "FOUNDATION");

    /* renamed from: i */
    public static final nh0 f196375i = new nh0("FOUNDATION_DETAILS_LIST", 2, "FOUNDATION_DETAILS_LIST");

    /* renamed from: j */
    public static final nh0 f196376j = new nh0(ShortJourneyConstants.SHORT_JOURNEY_PAGE_LANDING, 3, ShortJourneyConstants.SHORT_JOURNEY_PAGE_LANDING);

    /* renamed from: k */
    public static final nh0 f196377k = new nh0("LONG_FORM", 4, "LONG_FORM");

    /* renamed from: l */
    public static final nh0 f196378l = new nh0("LONG_FORM_FEATURED", 5, "LONG_FORM_FEATURED");

    /* renamed from: m */
    public static final nh0 f196379m = new nh0("SHORT_FORM", 6, "SHORT_FORM");

    /* renamed from: n */
    public static final nh0 f196380n = new nh0("SMART_LANDING", 7, "SMART_LANDING");

    /* renamed from: o */
    public static final nh0 f196381o = new nh0("UBER_ABBREVIATED", 8, "UBER_ABBREVIATED");

    /* renamed from: p */
    public static final nh0 f196382p = new nh0("UBER_ABBREVIATED_PRICE", 9, "UBER_ABBREVIATED_PRICE");

    /* renamed from: q */
    public static final nh0 f196383q = new nh0("UBER_ABBREVIATED_RATING", 10, "UBER_ABBREVIATED_RATING");

    /* renamed from: r */
    public static final nh0 f196384r = new nh0("UNKNOWN__", 11, "UNKNOWN__");

    /* renamed from: s */
    public static final /* synthetic */ nh0[] f196385s;

    /* renamed from: t */
    public static final /* synthetic */ EnumEntries f196386t;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: DiscoveryCardContentSize.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lmd0/nh0$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/nh0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lmd0/nh0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.nh0$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final nh0 m154415a(@NotNull String rawValue) {
            nh0 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<nh0> it = nh0.m154413b().iterator();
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
            nh0 nh0Var = next;
            return nh0Var == null ? nh0.f196384r : nh0Var;
        }

        public Companion() {
        }
    }

    static {
        nh0[] nh0VarArrM154412a = m154412a();
        f196385s = nh0VarArrM154412a;
        f196386t = EnumEntriesKt.m123683a(nh0VarArrM154412a);
        INSTANCE = new Companion(null);
        f196372f = new C46474g0("DiscoveryCardContentSize", C41063f.m123530q("ABBREVIATED", "FOUNDATION", "FOUNDATION_DETAILS_LIST", ShortJourneyConstants.SHORT_JOURNEY_PAGE_LANDING, "LONG_FORM", "LONG_FORM_FEATURED", "SHORT_FORM", "SMART_LANDING", "UBER_ABBREVIATED", "UBER_ABBREVIATED_PRICE", "UBER_ABBREVIATED_RATING"));
    }

    public nh0(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ nh0[] m154412a() {
        return new nh0[]{f196373g, f196374h, f196375i, f196376j, f196377k, f196378l, f196379m, f196380n, f196381o, f196382p, f196383q, f196384r};
    }

    @NotNull
    /* renamed from: b */
    public static EnumEntries<nh0> m154413b() {
        return f196386t;
    }

    public static nh0 valueOf(String str) {
        return (nh0) Enum.valueOf(nh0.class, str);
    }

    public static nh0[] values() {
        return (nh0[]) f196385s.clone();
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
