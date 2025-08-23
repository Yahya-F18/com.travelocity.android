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
/* compiled from: SortAndFiltersViewType.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0013\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\bj\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014¨\u0006\u0015"}, m122960d2 = {"Lmd0/dl3;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "k", "m", "n", "o", "p", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class dl3 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f189872f;

    /* renamed from: g */
    public static final dl3 f189873g = new dl3("APPLIED_FILTERS", 0, "APPLIED_FILTERS");

    /* renamed from: h */
    public static final dl3 f189874h = new dl3("FILTER_BAR", 1, "FILTER_BAR");

    /* renamed from: i */
    public static final dl3 f189875i = new dl3("FILTER_DIALOG", 2, "FILTER_DIALOG");

    /* renamed from: j */
    public static final dl3 f189876j = new dl3("FILTERS", 3, "FILTERS");

    /* renamed from: k */
    public static final dl3 f189877k = new dl3("FILTERS_PILLS", 4, "FILTERS_PILLS");

    /* renamed from: l */
    public static final dl3 f189878l = new dl3("SORT", 5, "SORT");

    /* renamed from: m */
    public static final dl3 f189879m = new dl3("SORT_AND_FILTERS", 6, "SORT_AND_FILTERS");

    /* renamed from: n */
    public static final dl3 f189880n = new dl3("SORT_TABS", 7, "SORT_TABS");

    /* renamed from: o */
    public static final dl3 f189881o = new dl3("USE_REWARDS", 8, "USE_REWARDS");

    /* renamed from: p */
    public static final dl3 f189882p = new dl3("UNKNOWN__", 9, "UNKNOWN__");

    /* renamed from: q */
    public static final /* synthetic */ dl3[] f189883q;

    /* renamed from: r */
    public static final /* synthetic */ EnumEntries f189884r;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: SortAndFiltersViewType.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/dl3$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/dl3;", "b", "(Ljava/lang/String;)Lmd0/dl3;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.dl3$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m148906a() {
            return dl3.f189872f;
        }

        @NotNull
        /* renamed from: b */
        public final dl3 m148907b(@NotNull String rawValue) {
            dl3 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<dl3> it = dl3.m148904i().iterator();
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
            dl3 dl3Var = next;
            return dl3Var == null ? dl3.f189882p : dl3Var;
        }

        public Companion() {
        }
    }

    static {
        dl3[] dl3VarArrM148902a = m148902a();
        f189883q = dl3VarArrM148902a;
        f189884r = EnumEntriesKt.m123683a(dl3VarArrM148902a);
        INSTANCE = new Companion(null);
        f189872f = new C46474g0("SortAndFiltersViewType", C41063f.m123530q("APPLIED_FILTERS", "FILTER_BAR", "FILTER_DIALOG", "FILTERS", "FILTERS_PILLS", "SORT", "SORT_AND_FILTERS", "SORT_TABS", "USE_REWARDS"));
    }

    public dl3(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ dl3[] m148902a() {
        return new dl3[]{f189873g, f189874h, f189875i, f189876j, f189877k, f189878l, f189879m, f189880n, f189881o, f189882p};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<dl3> m148904i() {
        return f189884r;
    }

    public static dl3 valueOf(String str) {
        return (dl3) Enum.valueOf(dl3.class, str);
    }

    public static dl3[] values() {
        return (dl3[]) f189883q.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
