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
/* compiled from: EGDSCardBackgroundTheme.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0012\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\bj\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0014"}, m122960d2 = {"Lmd0/el0;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "k", "m", "n", "o", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class el0 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f190483f;

    /* renamed from: g */
    public static final el0 f190484g = new el0("GLOBAL_LOYALTY_EXTRAHIGH", 0, "GLOBAL_LOYALTY_EXTRAHIGH");

    /* renamed from: h */
    public static final el0 f190485h = new el0("GLOBAL_LOYALTY_HIGH", 1, "GLOBAL_LOYALTY_HIGH");

    /* renamed from: i */
    public static final el0 f190486i = new el0("GLOBAL_LOYALTY_LOW", 2, "GLOBAL_LOYALTY_LOW");

    /* renamed from: j */
    public static final el0 f190487j = new el0("GLOBAL_LOYALTY_MIDDLE", 3, "GLOBAL_LOYALTY_MIDDLE");

    /* renamed from: k */
    public static final el0 f190488k = new el0("GLOBAL_LOYALTY_STANDARD", 4, "GLOBAL_LOYALTY_STANDARD");

    /* renamed from: l */
    public static final el0 f190489l = new el0("HIGHLIGHT", 5, "HIGHLIGHT");

    /* renamed from: m */
    public static final el0 f190490m = new el0("PRIMARY", 6, "PRIMARY");

    /* renamed from: n */
    public static final el0 f190491n = new el0("SECONDARY", 7, "SECONDARY");

    /* renamed from: o */
    public static final el0 f190492o = new el0("UNKNOWN__", 8, "UNKNOWN__");

    /* renamed from: p */
    public static final /* synthetic */ el0[] f190493p;

    /* renamed from: q */
    public static final /* synthetic */ EnumEntries f190494q;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: EGDSCardBackgroundTheme.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/el0$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/el0;", "b", "(Ljava/lang/String;)Lmd0/el0;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.el0$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m149470a() {
            return el0.f190483f;
        }

        @NotNull
        /* renamed from: b */
        public final el0 m149471b(@NotNull String rawValue) {
            el0 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<el0> it = el0.m149468i().iterator();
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
            el0 el0Var = next;
            return el0Var == null ? el0.f190492o : el0Var;
        }

        public Companion() {
        }
    }

    static {
        el0[] el0VarArrM149466a = m149466a();
        f190493p = el0VarArrM149466a;
        f190494q = EnumEntriesKt.m123683a(el0VarArrM149466a);
        INSTANCE = new Companion(null);
        f190483f = new C46474g0("EGDSCardBackgroundTheme", C41063f.m123530q("GLOBAL_LOYALTY_EXTRAHIGH", "GLOBAL_LOYALTY_HIGH", "GLOBAL_LOYALTY_LOW", "GLOBAL_LOYALTY_MIDDLE", "GLOBAL_LOYALTY_STANDARD", "HIGHLIGHT", "PRIMARY", "SECONDARY"));
    }

    public el0(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ el0[] m149466a() {
        return new el0[]{f190484g, f190485h, f190486i, f190487j, f190488k, f190489l, f190490m, f190491n, f190492o};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<el0> m149468i() {
        return f190494q;
    }

    public static el0 valueOf(String str) {
        return (el0) Enum.valueOf(el0.class, str);
    }

    public static el0[] values() {
        return (el0[]) f190493p.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
