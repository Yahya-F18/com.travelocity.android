package md0;

import com.expedia.bookings.launch.referral.ShortJourneyConstants;
import com.expedia.cars.utils.OfferCardTestingTags;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.p148vm.UniversalLoginViewModelImpl;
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
/* compiled from: FunnelLocation.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0015\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\bj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016¨\u0006\u0017"}, m122960d2 = {"Lmd0/pe1;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "i", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "j", "k", "l", "m", "n", "o", "p", "q", "r", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class pe1 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f197701f;

    /* renamed from: g */
    public static final pe1 f197702g = new pe1("CHECKOUT", 0, "CHECKOUT");

    /* renamed from: h */
    public static final pe1 f197703h = new pe1("CHECKOUT_ERROR", 1, "CHECKOUT_ERROR");

    /* renamed from: i */
    public static final pe1 f197704i = new pe1(ShortJourneyConstants.SHORT_JOURNEY_PAGE_CONFIRMATION, 2, ShortJourneyConstants.SHORT_JOURNEY_PAGE_CONFIRMATION);

    /* renamed from: j */
    public static final pe1 f197705j = new pe1("DETAILS", 3, "DETAILS");

    /* renamed from: k */
    public static final pe1 f197706k = new pe1("ENTRY", 4, "ENTRY");

    /* renamed from: l */
    public static final pe1 f197707l = new pe1(OfferCardTestingTags.FEATURES, 5, OfferCardTestingTags.FEATURES);

    /* renamed from: m */
    public static final pe1 f197708m = new pe1("PAYMENT_ERROR", 6, "PAYMENT_ERROR");

    /* renamed from: n */
    public static final pe1 f197709n = new pe1("POST_BOOKING", 7, "POST_BOOKING");

    /* renamed from: o */
    public static final pe1 f197710o = new pe1("SEARCH_RESULTS", 8, "SEARCH_RESULTS");

    /* renamed from: p */
    public static final pe1 f197711p = new pe1(UniversalLoginViewModelImpl.PAGE_IDENTIFIER_ONBOARDING_V2, 9, UniversalLoginViewModelImpl.PAGE_IDENTIFIER_ONBOARDING_V2);

    /* renamed from: q */
    public static final pe1 f197712q = new pe1("USER", 10, "USER");

    /* renamed from: r */
    public static final pe1 f197713r = new pe1("UNKNOWN__", 11, "UNKNOWN__");

    /* renamed from: s */
    public static final /* synthetic */ pe1[] f197714s;

    /* renamed from: t */
    public static final /* synthetic */ EnumEntries f197715t;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: FunnelLocation.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lmd0/pe1$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/pe1;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lmd0/pe1;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.pe1$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final pe1 m155607a(@NotNull String rawValue) {
            pe1 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<pe1> it = pe1.m155605b().iterator();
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
            pe1 pe1Var = next;
            return pe1Var == null ? pe1.f197713r : pe1Var;
        }

        public Companion() {
        }
    }

    static {
        pe1[] pe1VarArrM155604a = m155604a();
        f197714s = pe1VarArrM155604a;
        f197715t = EnumEntriesKt.m123683a(pe1VarArrM155604a);
        INSTANCE = new Companion(null);
        f197701f = new C46474g0("FunnelLocation", C41063f.m123530q("CHECKOUT", "CHECKOUT_ERROR", ShortJourneyConstants.SHORT_JOURNEY_PAGE_CONFIRMATION, "DETAILS", "ENTRY", OfferCardTestingTags.FEATURES, "PAYMENT_ERROR", "POST_BOOKING", "SEARCH_RESULTS", UniversalLoginViewModelImpl.PAGE_IDENTIFIER_ONBOARDING_V2, "USER"));
    }

    public pe1(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ pe1[] m155604a() {
        return new pe1[]{f197702g, f197703h, f197704i, f197705j, f197706k, f197707l, f197708m, f197709n, f197710o, f197711p, f197712q, f197713r};
    }

    @NotNull
    /* renamed from: b */
    public static EnumEntries<pe1> m155605b() {
        return f197715t;
    }

    public static pe1 valueOf(String str) {
        return (pe1) Enum.valueOf(pe1.class, str);
    }

    public static pe1[] values() {
        return (pe1[]) f197714s.clone();
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
