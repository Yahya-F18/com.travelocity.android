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
/* compiled from: CreditCardApplicationFormOperation.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0012\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\bj\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0014"}, m122960d2 = {"Lmd0/g70;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "k", "m", "n", "o", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class g70 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f191537f;

    /* renamed from: g */
    public static final g70 f191538g = new g70("EQ", 0, "EQ");

    /* renamed from: h */
    public static final g70 f191539h = new g70("GE", 1, "GE");

    /* renamed from: i */
    public static final g70 f191540i = new g70("GT", 2, "GT");

    /* renamed from: j */
    public static final g70 f191541j = new g70("LE", 3, "LE");

    /* renamed from: k */
    public static final g70 f191542k = new g70("LT", 4, "LT");

    /* renamed from: l */
    public static final g70 f191543l = new g70("NE", 5, "NE");

    /* renamed from: m */
    public static final g70 f191544m = new g70("NREX", 6, "NREX");

    /* renamed from: n */
    public static final g70 f191545n = new g70("REX", 7, "REX");

    /* renamed from: o */
    public static final g70 f191546o = new g70("UNKNOWN__", 8, "UNKNOWN__");

    /* renamed from: p */
    public static final /* synthetic */ g70[] f191547p;

    /* renamed from: q */
    public static final /* synthetic */ EnumEntries f191548q;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: CreditCardApplicationFormOperation.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/g70$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/g70;", "b", "(Ljava/lang/String;)Lmd0/g70;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.g70$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m150375a() {
            return g70.f191537f;
        }

        @NotNull
        /* renamed from: b */
        public final g70 m150376b(@NotNull String rawValue) {
            g70 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<g70> it = g70.m150373i().iterator();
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
            g70 g70Var = next;
            return g70Var == null ? g70.f191546o : g70Var;
        }

        public Companion() {
        }
    }

    static {
        g70[] g70VarArrM150371a = m150371a();
        f191547p = g70VarArrM150371a;
        f191548q = EnumEntriesKt.m123683a(g70VarArrM150371a);
        INSTANCE = new Companion(null);
        f191537f = new C46474g0("CreditCardApplicationFormOperation", C41063f.m123530q("EQ", "GE", "GT", "LE", "LT", "NE", "NREX", "REX"));
    }

    public g70(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ g70[] m150371a() {
        return new g70[]{f191538g, f191539h, f191540i, f191541j, f191542k, f191543l, f191544m, f191545n, f191546o};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<g70> m150373i() {
        return f191548q;
    }

    public static g70 valueOf(String str) {
        return (g70) Enum.valueOf(g70.class, str);
    }

    public static g70[] values() {
        return (g70[]) f191547p.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
