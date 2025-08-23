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
/* compiled from: SpacingOptions.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0013\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\bj\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014¨\u0006\u0015"}, m122960d2 = {"Lmd0/hl3;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "k", "m", "n", "o", "p", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class hl3 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f192346f;

    /* renamed from: g */
    public static final hl3 f192347g = new hl3("FOUR", 0, "FOUR");

    /* renamed from: h */
    public static final hl3 f192348h = new hl3("HALF", 1, "HALF");

    /* renamed from: i */
    public static final hl3 f192349i = new hl3("ONE", 2, "ONE");

    /* renamed from: j */
    public static final hl3 f192350j = new hl3("SIX", 3, "SIX");

    /* renamed from: k */
    public static final hl3 f192351k = new hl3("SIXTEEN", 4, "SIXTEEN");

    /* renamed from: l */
    public static final hl3 f192352l = new hl3("THREE", 5, "THREE");

    /* renamed from: m */
    public static final hl3 f192353m = new hl3("TWELVE", 6, "TWELVE");

    /* renamed from: n */
    public static final hl3 f192354n = new hl3("TWO", 7, "TWO");

    /* renamed from: o */
    public static final hl3 f192355o = new hl3("UNSET", 8, "UNSET");

    /* renamed from: p */
    public static final hl3 f192356p = new hl3("UNKNOWN__", 9, "UNKNOWN__");

    /* renamed from: q */
    public static final /* synthetic */ hl3[] f192357q;

    /* renamed from: r */
    public static final /* synthetic */ EnumEntries f192358r;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: SpacingOptions.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/hl3$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/hl3;", "b", "(Ljava/lang/String;)Lmd0/hl3;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.hl3$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m151123a() {
            return hl3.f192346f;
        }

        @NotNull
        /* renamed from: b */
        public final hl3 m151124b(@NotNull String rawValue) {
            hl3 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<hl3> it = hl3.m151121i().iterator();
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
            hl3 hl3Var = next;
            return hl3Var == null ? hl3.f192356p : hl3Var;
        }

        public Companion() {
        }
    }

    static {
        hl3[] hl3VarArrM151119a = m151119a();
        f192357q = hl3VarArrM151119a;
        f192358r = EnumEntriesKt.m123683a(hl3VarArrM151119a);
        INSTANCE = new Companion(null);
        f192346f = new C46474g0("SpacingOptions", C41063f.m123530q("FOUR", "HALF", "ONE", "SIX", "SIXTEEN", "THREE", "TWELVE", "TWO", "UNSET"));
    }

    public hl3(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ hl3[] m151119a() {
        return new hl3[]{f192347g, f192348h, f192349i, f192350j, f192351k, f192352l, f192353m, f192354n, f192355o, f192356p};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<hl3> m151121i() {
        return f192358r;
    }

    public static hl3 valueOf(String str) {
        return (hl3) Enum.valueOf(hl3.class, str);
    }

    public static hl3[] values() {
        return (hl3[]) f192357q.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
