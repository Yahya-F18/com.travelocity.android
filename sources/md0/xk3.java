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
/* compiled from: SortAndFilterSignalCondition.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\b¨\u0006\u0011"}, m122960d2 = {"Lmd0/xk3;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "k", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class xk3 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f206179f;

    /* renamed from: g */
    public static final xk3 f206180g = new xk3("DEFAULT_TO_NON_DEFAULT", 0, "DEFAULT_TO_NON_DEFAULT");

    /* renamed from: h */
    public static final xk3 f206181h = new xk3("NON_DEFAULT_TO_DEFAULT", 1, "NON_DEFAULT_TO_DEFAULT");

    /* renamed from: i */
    public static final xk3 f206182i = new xk3("NON_DEFAULT_TO_NON_DEFAULT", 2, "NON_DEFAULT_TO_NON_DEFAULT");

    /* renamed from: j */
    public static final xk3 f206183j = new xk3("SELECTED", 3, "SELECTED");

    /* renamed from: k */
    public static final xk3 f206184k = new xk3("UNSELECTED", 4, "UNSELECTED");

    /* renamed from: l */
    public static final xk3 f206185l = new xk3("UNKNOWN__", 5, "UNKNOWN__");

    /* renamed from: m */
    public static final /* synthetic */ xk3[] f206186m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f206187n;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: SortAndFilterSignalCondition.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/xk3$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/xk3;", "b", "(Ljava/lang/String;)Lmd0/xk3;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.xk3$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m162354a() {
            return xk3.f206179f;
        }

        @NotNull
        /* renamed from: b */
        public final xk3 m162355b(@NotNull String rawValue) {
            xk3 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<xk3> it = xk3.m162352i().iterator();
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
            xk3 xk3Var = next;
            return xk3Var == null ? xk3.f206185l : xk3Var;
        }

        public Companion() {
        }
    }

    static {
        xk3[] xk3VarArrM162350a = m162350a();
        f206186m = xk3VarArrM162350a;
        f206187n = EnumEntriesKt.m123683a(xk3VarArrM162350a);
        INSTANCE = new Companion(null);
        f206179f = new C46474g0("SortAndFilterSignalCondition", C41063f.m123530q("DEFAULT_TO_NON_DEFAULT", "NON_DEFAULT_TO_DEFAULT", "NON_DEFAULT_TO_NON_DEFAULT", "SELECTED", "UNSELECTED"));
    }

    public xk3(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ xk3[] m162350a() {
        return new xk3[]{f206180g, f206181h, f206182i, f206183j, f206184k, f206185l};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<xk3> m162352i() {
        return f206187n;
    }

    public static xk3 valueOf(String str) {
        return (xk3) Enum.valueOf(xk3.class, str);
    }

    public static xk3[] values() {
        return (xk3[]) f206186m.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
