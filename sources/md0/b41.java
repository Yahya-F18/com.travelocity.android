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
/* compiled from: FlightsFaresSeparationType.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\bj\u0002\b\u0011¨\u0006\u0012"}, m122960d2 = {"Lmd0/b41;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "k", "m", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class b41 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f188332f;

    /* renamed from: g */
    public static final b41 f188333g = new b41("BASE_AND_UPSELL", 0, "BASE_AND_UPSELL");

    /* renamed from: h */
    public static final b41 f188334h = new b41("NONSTOP_BASE_AND_UPSELL", 1, "NONSTOP_BASE_AND_UPSELL");

    /* renamed from: i */
    public static final b41 f188335i = new b41("NONSTOP_ONLY_BASE", 2, "NONSTOP_ONLY_BASE");

    /* renamed from: j */
    public static final b41 f188336j = new b41("NONSTOP_ONLY_UPSELL", 3, "NONSTOP_ONLY_UPSELL");

    /* renamed from: k */
    public static final b41 f188337k = new b41("ONLY_BASE", 4, "ONLY_BASE");

    /* renamed from: l */
    public static final b41 f188338l = new b41("ONLY_UPSELL", 5, "ONLY_UPSELL");

    /* renamed from: m */
    public static final b41 f188339m = new b41("UNKNOWN__", 6, "UNKNOWN__");

    /* renamed from: n */
    public static final /* synthetic */ b41[] f188340n;

    /* renamed from: o */
    public static final /* synthetic */ EnumEntries f188341o;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: FlightsFaresSeparationType.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/b41$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/b41;", "b", "(Ljava/lang/String;)Lmd0/b41;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.b41$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m147635a() {
            return b41.f188332f;
        }

        @NotNull
        /* renamed from: b */
        public final b41 m147636b(@NotNull String rawValue) {
            b41 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<b41> it = b41.m147633i().iterator();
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
            b41 b41Var = next;
            return b41Var == null ? b41.f188339m : b41Var;
        }

        public Companion() {
        }
    }

    static {
        b41[] b41VarArrM147631a = m147631a();
        f188340n = b41VarArrM147631a;
        f188341o = EnumEntriesKt.m123683a(b41VarArrM147631a);
        INSTANCE = new Companion(null);
        f188332f = new C46474g0("FlightsFaresSeparationType", C41063f.m123530q("BASE_AND_UPSELL", "NONSTOP_BASE_AND_UPSELL", "NONSTOP_ONLY_BASE", "NONSTOP_ONLY_UPSELL", "ONLY_BASE", "ONLY_UPSELL"));
    }

    public b41(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ b41[] m147631a() {
        return new b41[]{f188333g, f188334h, f188335i, f188336j, f188337k, f188338l, f188339m};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<b41> m147633i() {
        return f188341o;
    }

    public static b41 valueOf(String str) {
        return (b41) Enum.valueOf(b41.class, str);
    }

    public static b41[] values() {
        return (b41[]) f188340n.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
