package md0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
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
/* compiled from: TripsPlanSourceType.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0015\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\bj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016¨\u0006\u0017"}, m122960d2 = {"Lmd0/hz3;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "i", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "j", "k", "l", "m", "n", "o", "p", "q", "r", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class hz3 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f192604f;

    /* renamed from: g */
    public static final hz3 f192605g = new hz3("ACTIVITY_DETAILS", 0, "ACTIVITY_DETAILS");

    /* renamed from: h */
    public static final hz3 f192606h = new hz3("ACTIVITY_SEARCH", 1, "ACTIVITY_SEARCH");

    /* renamed from: i */
    public static final hz3 f192607i = new hz3("CAR_INFOSITE", 2, "CAR_INFOSITE");

    /* renamed from: j */
    public static final hz3 f192608j = new hz3("CAR_INFOSITE_V2", 3, "CAR_INFOSITE_V2");

    /* renamed from: k */
    public static final hz3 f192609k = new hz3("CAR_SEARCH", 4, "CAR_SEARCH");

    /* renamed from: l */
    public static final hz3 f192610l = new hz3("CAR_SEARCH_V2", 5, "CAR_SEARCH_V2");

    /* renamed from: m */
    @Deprecated
    public static final hz3 f192611m = new hz3("HOTEL_SEARCH", 6, "HOTEL_SEARCH");

    /* renamed from: n */
    public static final hz3 f192612n = new hz3("LODGING_DETAILS", 7, "LODGING_DETAILS");

    /* renamed from: o */
    public static final hz3 f192613o = new hz3("LODGING_SEARCH", 8, "LODGING_SEARCH");

    /* renamed from: p */
    public static final hz3 f192614p = new hz3("PACKAGE_DETAILS", 9, "PACKAGE_DETAILS");

    /* renamed from: q */
    public static final hz3 f192615q = new hz3("TRIP_OVERVIEW", 10, "TRIP_OVERVIEW");

    /* renamed from: r */
    public static final hz3 f192616r = new hz3("UNKNOWN__", 11, "UNKNOWN__");

    /* renamed from: s */
    public static final /* synthetic */ hz3[] f192617s;

    /* renamed from: t */
    public static final /* synthetic */ EnumEntries f192618t;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: TripsPlanSourceType.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lmd0/hz3$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/hz3;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lmd0/hz3;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.hz3$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final hz3 m151348a(@NotNull String rawValue) {
            hz3 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<hz3> it = hz3.m151346b().iterator();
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
            hz3 hz3Var = next;
            return hz3Var == null ? hz3.f192616r : hz3Var;
        }

        public Companion() {
        }
    }

    static {
        hz3[] hz3VarArrM151345a = m151345a();
        f192617s = hz3VarArrM151345a;
        f192618t = EnumEntriesKt.m123683a(hz3VarArrM151345a);
        INSTANCE = new Companion(null);
        f192604f = new C46474g0("TripsPlanSourceType", C41063f.m123530q("ACTIVITY_DETAILS", "ACTIVITY_SEARCH", "CAR_INFOSITE", "CAR_INFOSITE_V2", "CAR_SEARCH", "CAR_SEARCH_V2", "HOTEL_SEARCH", "LODGING_DETAILS", "LODGING_SEARCH", "PACKAGE_DETAILS", "TRIP_OVERVIEW"));
    }

    public hz3(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ hz3[] m151345a() {
        return new hz3[]{f192605g, f192606h, f192607i, f192608j, f192609k, f192610l, f192611m, f192612n, f192613o, f192614p, f192615q, f192616r};
    }

    @NotNull
    /* renamed from: b */
    public static EnumEntries<hz3> m151346b() {
        return f192618t;
    }

    public static hz3 valueOf(String str) {
        return (hz3) Enum.valueOf(hz3.class, str);
    }

    public static hz3[] values() {
        return (hz3[]) f192617s.clone();
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
