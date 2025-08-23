package md0;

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
/* compiled from: SponsoredContentProductType.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0014\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\bj\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015¨\u0006\u0016"}, m122960d2 = {"Lmd0/cm3;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "k", "m", "n", "o", "p", "q", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class cm3 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f189266f;

    /* renamed from: g */
    public static final cm3 f189267g = new cm3("ALTERNATE_DESTINATIONS_CAROUSEL", 0, "ALTERNATE_DESTINATIONS_CAROUSEL");

    /* renamed from: h */
    public static final cm3 f189268h = new cm3("BRAND_RESULT_LISTING", 1, "BRAND_RESULT_LISTING");

    /* renamed from: i */
    public static final cm3 f189269i = new cm3("BRAND_RESULT_LISTING_CARS", 2, "BRAND_RESULT_LISTING_CARS");

    /* renamed from: j */
    public static final cm3 f189270j = new cm3("BRAND_RESULT_LISTING_CRUISES", 3, "BRAND_RESULT_LISTING_CRUISES");

    /* renamed from: k */
    public static final cm3 f189271k = new cm3("BRAND_RESULT_LISTING_FLIGHTS", 4, "BRAND_RESULT_LISTING_FLIGHTS");

    /* renamed from: l */
    public static final cm3 f189272l = new cm3("BRAND_RESULT_LISTING_LODGING", 5, "BRAND_RESULT_LISTING_LODGING");

    /* renamed from: m */
    public static final cm3 f189273m = new cm3("BRAND_RESULT_LISTING_LX", 6, "BRAND_RESULT_LISTING_LX");

    /* renamed from: n */
    public static final cm3 f189274n = new cm3("DESTINATION_EXPERIENCE", 7, "DESTINATION_EXPERIENCE");

    /* renamed from: o */
    public static final cm3 f189275o = new cm3("MULTI_LISTING_AD", 8, "MULTI_LISTING_AD");

    /* renamed from: p */
    public static final cm3 f189276p = new cm3("SPONSORED_PROPERTIES_CAROUSEL", 9, "SPONSORED_PROPERTIES_CAROUSEL");

    /* renamed from: q */
    public static final cm3 f189277q = new cm3("UNKNOWN__", 10, "UNKNOWN__");

    /* renamed from: r */
    public static final /* synthetic */ cm3[] f189278r;

    /* renamed from: s */
    public static final /* synthetic */ EnumEntries f189279s;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: SponsoredContentProductType.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/cm3$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/cm3;", "b", "(Ljava/lang/String;)Lmd0/cm3;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.cm3$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m148401a() {
            return cm3.f189266f;
        }

        @NotNull
        /* renamed from: b */
        public final cm3 m148402b(@NotNull String rawValue) {
            cm3 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<cm3> it = cm3.m148399i().iterator();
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
            cm3 cm3Var = next;
            return cm3Var == null ? cm3.f189277q : cm3Var;
        }

        public Companion() {
        }
    }

    static {
        cm3[] cm3VarArrM148397a = m148397a();
        f189278r = cm3VarArrM148397a;
        f189279s = EnumEntriesKt.m123683a(cm3VarArrM148397a);
        INSTANCE = new Companion(null);
        f189266f = new C46474g0("SponsoredContentProductType", C41063f.m123530q("ALTERNATE_DESTINATIONS_CAROUSEL", "BRAND_RESULT_LISTING", "BRAND_RESULT_LISTING_CARS", "BRAND_RESULT_LISTING_CRUISES", "BRAND_RESULT_LISTING_FLIGHTS", "BRAND_RESULT_LISTING_LODGING", "BRAND_RESULT_LISTING_LX", "DESTINATION_EXPERIENCE", "MULTI_LISTING_AD", "SPONSORED_PROPERTIES_CAROUSEL"));
    }

    public cm3(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ cm3[] m148397a() {
        return new cm3[]{f189267g, f189268h, f189269i, f189270j, f189271k, f189272l, f189273m, f189274n, f189275o, f189276p, f189277q};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<cm3> m148399i() {
        return f189279s;
    }

    public static cm3 valueOf(String str) {
        return (cm3) Enum.valueOf(cm3.class, str);
    }

    public static cm3[] values() {
        return (cm3[]) f189278r.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
