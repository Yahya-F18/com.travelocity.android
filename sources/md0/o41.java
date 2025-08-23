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
/* compiled from: FlightsHeadingSize.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\bj\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0013"}, m122960d2 = {"Lmd0/o41;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "k", "m", "n", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class o41 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f196820f;

    /* renamed from: g */
    public static final o41 f196821g = new o41("EIGHT", 0, "EIGHT");

    /* renamed from: h */
    public static final o41 f196822h = new o41("FIVE", 1, "FIVE");

    /* renamed from: i */
    public static final o41 f196823i = new o41("FOUR", 2, "FOUR");

    /* renamed from: j */
    public static final o41 f196824j = new o41("ONE", 3, "ONE");

    /* renamed from: k */
    public static final o41 f196825k = new o41("SEVEN", 4, "SEVEN");

    /* renamed from: l */
    public static final o41 f196826l = new o41("SIX", 5, "SIX");

    /* renamed from: m */
    public static final o41 f196827m = new o41("THREE", 6, "THREE");

    /* renamed from: n */
    public static final o41 f196828n = new o41("UNKNOWN__", 7, "UNKNOWN__");

    /* renamed from: o */
    public static final /* synthetic */ o41[] f196829o;

    /* renamed from: p */
    public static final /* synthetic */ EnumEntries f196830p;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: FlightsHeadingSize.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/o41$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/o41;", "b", "(Ljava/lang/String;)Lmd0/o41;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.o41$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m154841a() {
            return o41.f196820f;
        }

        @NotNull
        /* renamed from: b */
        public final o41 m154842b(@NotNull String rawValue) {
            o41 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<o41> it = o41.m154839i().iterator();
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
            o41 o41Var = next;
            return o41Var == null ? o41.f196828n : o41Var;
        }

        public Companion() {
        }
    }

    static {
        o41[] o41VarArrM154837a = m154837a();
        f196829o = o41VarArrM154837a;
        f196830p = EnumEntriesKt.m123683a(o41VarArrM154837a);
        INSTANCE = new Companion(null);
        f196820f = new C46474g0("FlightsHeadingSize", C41063f.m123530q("EIGHT", "FIVE", "FOUR", "ONE", "SEVEN", "SIX", "THREE"));
    }

    public o41(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ o41[] m154837a() {
        return new o41[]{f196821g, f196822h, f196823i, f196824j, f196825k, f196826l, f196827m, f196828n};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<o41> m154839i() {
        return f196830p;
    }

    public static o41 valueOf(String str) {
        return (o41) Enum.valueOf(o41.class, str);
    }

    public static o41[] values() {
        return (o41[]) f196829o.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
