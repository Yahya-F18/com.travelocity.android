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
/* compiled from: FlightsFlexibleSearchResultCellTheme.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0013\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\bj\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014¨\u0006\u0015"}, m122960d2 = {"Lmd0/l41;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "k", "m", "n", "o", "p", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class l41 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f194797f;

    /* renamed from: g */
    public static final l41 f194798g = new l41("DEFAULT_PRICE", 0, "DEFAULT_PRICE");

    /* renamed from: h */
    public static final l41 f194799h = new l41("HIGHEST_PRICE", 1, "HIGHEST_PRICE");

    /* renamed from: i */
    public static final l41 f194800i = new l41("LOWEST_PRICE", 2, "LOWEST_PRICE");

    /* renamed from: j */
    public static final l41 f194801j = new l41("NO_PRICE", 3, "NO_PRICE");

    /* renamed from: k */
    public static final l41 f194802k = new l41("SEARCHED_DATE", 4, "SEARCHED_DATE");

    /* renamed from: l */
    public static final l41 f194803l = new l41("SEARCHED_DATE_LOWEST_PRICE", 5, "SEARCHED_DATE_LOWEST_PRICE");

    /* renamed from: m */
    public static final l41 f194804m = new l41("SEARCHED_DATE_NO_PRICE", 6, "SEARCHED_DATE_NO_PRICE");

    /* renamed from: n */
    public static final l41 f194805n = new l41("SEARCHED_DATE_UNAVAILABLE_FLIGHTS", 7, "SEARCHED_DATE_UNAVAILABLE_FLIGHTS");

    /* renamed from: o */
    public static final l41 f194806o = new l41("UNAVAILABLE_FLIGHTS", 8, "UNAVAILABLE_FLIGHTS");

    /* renamed from: p */
    public static final l41 f194807p = new l41("UNKNOWN__", 9, "UNKNOWN__");

    /* renamed from: q */
    public static final /* synthetic */ l41[] f194808q;

    /* renamed from: r */
    public static final /* synthetic */ EnumEntries f194809r;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: FlightsFlexibleSearchResultCellTheme.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/l41$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/l41;", "b", "(Ljava/lang/String;)Lmd0/l41;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.l41$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m153090a() {
            return l41.f194797f;
        }

        @NotNull
        /* renamed from: b */
        public final l41 m153091b(@NotNull String rawValue) {
            l41 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<l41> it = l41.m153088i().iterator();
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
            l41 l41Var = next;
            return l41Var == null ? l41.f194807p : l41Var;
        }

        public Companion() {
        }
    }

    static {
        l41[] l41VarArrM153086a = m153086a();
        f194808q = l41VarArrM153086a;
        f194809r = EnumEntriesKt.m123683a(l41VarArrM153086a);
        INSTANCE = new Companion(null);
        f194797f = new C46474g0("FlightsFlexibleSearchResultCellTheme", C41063f.m123530q("DEFAULT_PRICE", "HIGHEST_PRICE", "LOWEST_PRICE", "NO_PRICE", "SEARCHED_DATE", "SEARCHED_DATE_LOWEST_PRICE", "SEARCHED_DATE_NO_PRICE", "SEARCHED_DATE_UNAVAILABLE_FLIGHTS", "UNAVAILABLE_FLIGHTS"));
    }

    public l41(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ l41[] m153086a() {
        return new l41[]{f194798g, f194799h, f194800i, f194801j, f194802k, f194803l, f194804m, f194805n, f194806o, f194807p};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<l41> m153088i() {
        return f194809r;
    }

    public static l41 valueOf(String str) {
        return (l41) Enum.valueOf(l41.class, str);
    }

    public static l41[] values() {
        return (l41[]) f194808q.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
