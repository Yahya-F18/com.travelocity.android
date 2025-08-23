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
/* compiled from: DealsErrorStateType.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\bj\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0013"}, m122960d2 = {"Lmd0/xc0;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "k", "m", "n", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class xc0 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f206033f;

    /* renamed from: g */
    public static final xc0 f206034g = new xc0("NDF_DEFAULT", 0, "NDF_DEFAULT");

    /* renamed from: h */
    public static final xc0 f206035h = new xc0("NDF_TOGGLE_OFF_WITHOUT_FILTERS", 1, "NDF_TOGGLE_OFF_WITHOUT_FILTERS");

    /* renamed from: i */
    public static final xc0 f206036i = new xc0("NDF_TOGGLE_OFF_WITH_FILTERS", 2, "NDF_TOGGLE_OFF_WITH_FILTERS");

    /* renamed from: j */
    public static final xc0 f206037j = new xc0("NDF_TOGGLE_ON_WITHOUT_FILTERS", 3, "NDF_TOGGLE_ON_WITHOUT_FILTERS");

    /* renamed from: k */
    public static final xc0 f206038k = new xc0("NDF_TOGGLE_ON_WITH_FILTERS", 4, "NDF_TOGGLE_ON_WITH_FILTERS");

    /* renamed from: l */
    public static final xc0 f206039l = new xc0("NDF_TOGGLE_TURNED_ON", 5, "NDF_TOGGLE_TURNED_ON");

    /* renamed from: m */
    public static final xc0 f206040m = new xc0("SYSTEM_ERROR", 6, "SYSTEM_ERROR");

    /* renamed from: n */
    public static final xc0 f206041n = new xc0("UNKNOWN__", 7, "UNKNOWN__");

    /* renamed from: o */
    public static final /* synthetic */ xc0[] f206042o;

    /* renamed from: p */
    public static final /* synthetic */ EnumEntries f206043p;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: DealsErrorStateType.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/xc0$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/xc0;", "b", "(Ljava/lang/String;)Lmd0/xc0;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.xc0$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m162231a() {
            return xc0.f206033f;
        }

        @NotNull
        /* renamed from: b */
        public final xc0 m162232b(@NotNull String rawValue) {
            xc0 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<xc0> it = xc0.m162229i().iterator();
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
            xc0 xc0Var = next;
            return xc0Var == null ? xc0.f206041n : xc0Var;
        }

        public Companion() {
        }
    }

    static {
        xc0[] xc0VarArrM162227a = m162227a();
        f206042o = xc0VarArrM162227a;
        f206043p = EnumEntriesKt.m123683a(xc0VarArrM162227a);
        INSTANCE = new Companion(null);
        f206033f = new C46474g0("DealsErrorStateType", C41063f.m123530q("NDF_DEFAULT", "NDF_TOGGLE_OFF_WITHOUT_FILTERS", "NDF_TOGGLE_OFF_WITH_FILTERS", "NDF_TOGGLE_ON_WITHOUT_FILTERS", "NDF_TOGGLE_ON_WITH_FILTERS", "NDF_TOGGLE_TURNED_ON", "SYSTEM_ERROR"));
    }

    public xc0(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ xc0[] m162227a() {
        return new xc0[]{f206034g, f206035h, f206036i, f206037j, f206038k, f206039l, f206040m, f206041n};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<xc0> m162229i() {
        return f206043p;
    }

    public static xc0 valueOf(String str) {
        return (xc0) Enum.valueOf(xc0.class, str);
    }

    public static xc0[] values() {
        return (xc0[]) f206042o.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
