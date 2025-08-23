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
/* compiled from: ExperimentalSpace.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\bj\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0013"}, m122960d2 = {"Lmd0/qv0;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "k", "m", "n", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class qv0 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f198638f;

    /* renamed from: g */
    public static final qv0 f198639g = new qv0("four", 0, "four");

    /* renamed from: h */
    public static final qv0 f198640h = new qv0("half", 1, "half");

    /* renamed from: i */
    public static final qv0 f198641i = new qv0("one", 2, "one");

    /* renamed from: j */
    public static final qv0 f198642j = new qv0("six", 3, "six");

    /* renamed from: k */
    public static final qv0 f198643k = new qv0("three", 4, "three");

    /* renamed from: l */
    public static final qv0 f198644l = new qv0("twelve", 5, "twelve");

    /* renamed from: m */
    public static final qv0 f198645m = new qv0("two", 6, "two");

    /* renamed from: n */
    public static final qv0 f198646n = new qv0("UNKNOWN__", 7, "UNKNOWN__");

    /* renamed from: o */
    public static final /* synthetic */ qv0[] f198647o;

    /* renamed from: p */
    public static final /* synthetic */ EnumEntries f198648p;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: ExperimentalSpace.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/qv0$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/qv0;", "b", "(Ljava/lang/String;)Lmd0/qv0;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.qv0$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m156423a() {
            return qv0.f198638f;
        }

        @NotNull
        /* renamed from: b */
        public final qv0 m156424b(@NotNull String rawValue) {
            qv0 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<qv0> it = qv0.m156421i().iterator();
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
            qv0 qv0Var = next;
            return qv0Var == null ? qv0.f198646n : qv0Var;
        }

        public Companion() {
        }
    }

    static {
        qv0[] qv0VarArrM156419a = m156419a();
        f198647o = qv0VarArrM156419a;
        f198648p = EnumEntriesKt.m123683a(qv0VarArrM156419a);
        INSTANCE = new Companion(null);
        f198638f = new C46474g0("ExperimentalSpace", C41063f.m123530q("four", "half", "one", "six", "three", "twelve", "two"));
    }

    public qv0(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ qv0[] m156419a() {
        return new qv0[]{f198639g, f198640h, f198641i, f198642j, f198643k, f198644l, f198645m, f198646n};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<qv0> m156421i() {
        return f198648p;
    }

    public static qv0 valueOf(String str) {
        return (qv0) Enum.valueOf(qv0.class, str);
    }

    public static qv0[] values() {
        return (qv0[]) f198647o.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
