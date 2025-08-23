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
/* compiled from: PageLocation.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0018\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\bj\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019¨\u0006\u001a"}, m122960d2 = {"Lmd0/zl2;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "k", "m", "n", "o", "p", "q", "r", "s", "t", "u", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class zl2 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f207710f;

    /* renamed from: g */
    public static final zl2 f207711g = new zl2("CFAR_DETAILS", 0, "CFAR_DETAILS");

    /* renamed from: h */
    public static final zl2 f207712h = new zl2("CHECKOUT", 1, "CHECKOUT");

    /* renamed from: i */
    public static final zl2 f207713i = new zl2("CHECKOUT_ERROR", 2, "CHECKOUT_ERROR");

    /* renamed from: j */
    public static final zl2 f207714j = new zl2(ShortJourneyConstants.SHORT_JOURNEY_PAGE_CONFIRMATION, 3, ShortJourneyConstants.SHORT_JOURNEY_PAGE_CONFIRMATION);

    /* renamed from: k */
    public static final zl2 f207715k = new zl2("DETAILS", 4, "DETAILS");

    /* renamed from: l */
    public static final zl2 f207716l = new zl2("ENTRY", 5, "ENTRY");

    /* renamed from: m */
    public static final zl2 f207717m = new zl2(OfferCardTestingTags.FEATURES, 6, OfferCardTestingTags.FEATURES);

    /* renamed from: n */
    public static final zl2 f207718n = new zl2("INSURANCE_DETAILS", 7, "INSURANCE_DETAILS");

    /* renamed from: o */
    public static final zl2 f207719o = new zl2("ITINERARY", 8, "ITINERARY");

    /* renamed from: p */
    public static final zl2 f207720p = new zl2("PAYMENT_ERROR", 9, "PAYMENT_ERROR");

    /* renamed from: q */
    public static final zl2 f207721q = new zl2("POST_BOOKING", 10, "POST_BOOKING");

    /* renamed from: r */
    public static final zl2 f207722r = new zl2("SEARCH_RESULTS", 11, "SEARCH_RESULTS");

    /* renamed from: s */
    public static final zl2 f207723s = new zl2(UniversalLoginViewModelImpl.PAGE_IDENTIFIER_ONBOARDING_V2, 12, UniversalLoginViewModelImpl.PAGE_IDENTIFIER_ONBOARDING_V2);

    /* renamed from: t */
    public static final zl2 f207724t = new zl2("USER", 13, "USER");

    /* renamed from: u */
    public static final zl2 f207725u = new zl2("UNKNOWN__", 14, "UNKNOWN__");

    /* renamed from: v */
    public static final /* synthetic */ zl2[] f207726v;

    /* renamed from: w */
    public static final /* synthetic */ EnumEntries f207727w;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: PageLocation.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/zl2$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/zl2;", "b", "(Ljava/lang/String;)Lmd0/zl2;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.zl2$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m163463a() {
            return zl2.f207710f;
        }

        @NotNull
        /* renamed from: b */
        public final zl2 m163464b(@NotNull String rawValue) {
            zl2 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<zl2> it = zl2.m163461i().iterator();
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
            zl2 zl2Var = next;
            return zl2Var == null ? zl2.f207725u : zl2Var;
        }

        public Companion() {
        }
    }

    static {
        zl2[] zl2VarArrM163459a = m163459a();
        f207726v = zl2VarArrM163459a;
        f207727w = EnumEntriesKt.m123683a(zl2VarArrM163459a);
        INSTANCE = new Companion(null);
        f207710f = new C46474g0("PageLocation", C41063f.m123530q("CFAR_DETAILS", "CHECKOUT", "CHECKOUT_ERROR", ShortJourneyConstants.SHORT_JOURNEY_PAGE_CONFIRMATION, "DETAILS", "ENTRY", OfferCardTestingTags.FEATURES, "INSURANCE_DETAILS", "ITINERARY", "PAYMENT_ERROR", "POST_BOOKING", "SEARCH_RESULTS", UniversalLoginViewModelImpl.PAGE_IDENTIFIER_ONBOARDING_V2, "USER"));
    }

    public zl2(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ zl2[] m163459a() {
        return new zl2[]{f207711g, f207712h, f207713i, f207714j, f207715k, f207716l, f207717m, f207718n, f207719o, f207720p, f207721q, f207722r, f207723s, f207724t, f207725u};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<zl2> m163461i() {
        return f207727w;
    }

    public static zl2 valueOf(String str) {
        return (zl2) Enum.valueOf(zl2.class, str);
    }

    public static zl2[] values() {
        return (zl2[]) f207726v.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
