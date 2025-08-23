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
/* compiled from: FlightsSortType.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0013\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\bj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014¨\u0006\u0015"}, m122960d2 = {"Lmd0/fc1;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "i", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "j", "k", "l", "m", "n", "o", "p", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class fc1 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f190979f;

    /* renamed from: g */
    public static final fc1 f190980g = new fc1("ARRIVAL", 0, "ARRIVAL");

    /* renamed from: h */
    public static final fc1 f190981h = new fc1("BEST_BETS", 1, "BEST_BETS");

    /* renamed from: i */
    public static final fc1 f190982i = new fc1("BEST_SORT", 2, "BEST_SORT");

    /* renamed from: j */
    public static final fc1 f190983j = new fc1("CROSS_SORT", 3, "CROSS_SORT");

    /* renamed from: k */
    public static final fc1 f190984k = new fc1("DEPARTURE", 4, "DEPARTURE");

    /* renamed from: l */
    public static final fc1 f190985l = new fc1("DURATION", 5, "DURATION");

    /* renamed from: m */
    public static final fc1 f190986m = new fc1("NONSTOP", 6, "NONSTOP");

    /* renamed from: n */
    public static final fc1 f190987n = new fc1("PRICE", 7, "PRICE");

    /* renamed from: o */
    public static final fc1 f190988o = new fc1("RECOMMENDED", 8, "RECOMMENDED");

    /* renamed from: p */
    public static final fc1 f190989p = new fc1("UNKNOWN__", 9, "UNKNOWN__");

    /* renamed from: q */
    public static final /* synthetic */ fc1[] f190990q;

    /* renamed from: r */
    public static final /* synthetic */ EnumEntries f190991r;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: FlightsSortType.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lmd0/fc1$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/fc1;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lmd0/fc1;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.fc1$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final fc1 m149887a(@NotNull String rawValue) {
            fc1 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<fc1> it = fc1.m149885b().iterator();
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
            fc1 fc1Var = next;
            return fc1Var == null ? fc1.f190989p : fc1Var;
        }

        public Companion() {
        }
    }

    static {
        fc1[] fc1VarArrM149884a = m149884a();
        f190990q = fc1VarArrM149884a;
        f190991r = EnumEntriesKt.m123683a(fc1VarArrM149884a);
        INSTANCE = new Companion(null);
        f190979f = new C46474g0("FlightsSortType", C41063f.m123530q("ARRIVAL", "BEST_BETS", "BEST_SORT", "CROSS_SORT", "DEPARTURE", "DURATION", "NONSTOP", "PRICE", "RECOMMENDED"));
    }

    public fc1(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ fc1[] m149884a() {
        return new fc1[]{f190980g, f190981h, f190982i, f190983j, f190984k, f190985l, f190986m, f190987n, f190988o, f190989p};
    }

    @NotNull
    /* renamed from: b */
    public static EnumEntries<fc1> m149885b() {
        return f190991r;
    }

    public static fc1 valueOf(String str) {
        return (fc1) Enum.valueOf(fc1.class, str);
    }

    public static fc1[] values() {
        return (fc1[]) f190990q.clone();
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
