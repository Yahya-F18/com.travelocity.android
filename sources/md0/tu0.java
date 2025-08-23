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
/* compiled from: ExperimentalImageRounded.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0012\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\bj\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0014"}, m122960d2 = {"Lmd0/tu0;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "k", "m", "n", "o", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class tu0 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f201770f;

    /* renamed from: g */
    public static final tu0 f201771g = new tu0("ALL", 0, "ALL");

    /* renamed from: h */
    public static final tu0 f201772h = new tu0("END_END", 1, "END_END");

    /* renamed from: i */
    public static final tu0 f201773i = new tu0("END_START", 2, "END_START");

    /* renamed from: j */
    public static final tu0 f201774j = new tu0("FALSE", 3, "FALSE");

    /* renamed from: k */
    public static final tu0 f201775k = new tu0("MAX", 4, "MAX");

    /* renamed from: l */
    public static final tu0 f201776l = new tu0("START_END", 5, "START_END");

    /* renamed from: m */
    public static final tu0 f201777m = new tu0("START_START", 6, "START_START");

    /* renamed from: n */
    public static final tu0 f201778n = new tu0("TRUE", 7, "TRUE");

    /* renamed from: o */
    public static final tu0 f201779o = new tu0("UNKNOWN__", 8, "UNKNOWN__");

    /* renamed from: p */
    public static final /* synthetic */ tu0[] f201780p;

    /* renamed from: q */
    public static final /* synthetic */ EnumEntries f201781q;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: ExperimentalImageRounded.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/tu0$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/tu0;", "b", "(Ljava/lang/String;)Lmd0/tu0;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.tu0$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m158779a() {
            return tu0.f201770f;
        }

        @NotNull
        /* renamed from: b */
        public final tu0 m158780b(@NotNull String rawValue) {
            tu0 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<tu0> it = tu0.m158777i().iterator();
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
            tu0 tu0Var = next;
            return tu0Var == null ? tu0.f201779o : tu0Var;
        }

        public Companion() {
        }
    }

    static {
        tu0[] tu0VarArrM158775a = m158775a();
        f201780p = tu0VarArrM158775a;
        f201781q = EnumEntriesKt.m123683a(tu0VarArrM158775a);
        INSTANCE = new Companion(null);
        f201770f = new C46474g0("ExperimentalImageRounded", C41063f.m123530q("ALL", "END_END", "END_START", "FALSE", "MAX", "START_END", "START_START", "TRUE"));
    }

    public tu0(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ tu0[] m158775a() {
        return new tu0[]{f201771g, f201772h, f201773i, f201774j, f201775k, f201776l, f201777m, f201778n, f201779o};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<tu0> m158777i() {
        return f201781q;
    }

    public static tu0 valueOf(String str) {
        return (tu0) Enum.valueOf(tu0.class, str);
    }

    public static tu0[] values() {
        return (tu0[]) f201780p.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
