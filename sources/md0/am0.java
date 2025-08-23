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
/* compiled from: EGDSDayName.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\bj\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0013"}, m122960d2 = {"Lmd0/am0;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "k", "m", "n", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class am0 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f187913f;

    /* renamed from: g */
    public static final am0 f187914g = new am0("FRI", 0, "FRI");

    /* renamed from: h */
    public static final am0 f187915h = new am0("MON", 1, "MON");

    /* renamed from: i */
    public static final am0 f187916i = new am0("SAT", 2, "SAT");

    /* renamed from: j */
    public static final am0 f187917j = new am0("SUN", 3, "SUN");

    /* renamed from: k */
    public static final am0 f187918k = new am0("THU", 4, "THU");

    /* renamed from: l */
    public static final am0 f187919l = new am0("TUE", 5, "TUE");

    /* renamed from: m */
    public static final am0 f187920m = new am0("WED", 6, "WED");

    /* renamed from: n */
    public static final am0 f187921n = new am0("UNKNOWN__", 7, "UNKNOWN__");

    /* renamed from: o */
    public static final /* synthetic */ am0[] f187922o;

    /* renamed from: p */
    public static final /* synthetic */ EnumEntries f187923p;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: EGDSDayName.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/am0$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/am0;", "b", "(Ljava/lang/String;)Lmd0/am0;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.am0$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m147324a() {
            return am0.f187913f;
        }

        @NotNull
        /* renamed from: b */
        public final am0 m147325b(@NotNull String rawValue) {
            am0 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<am0> it = am0.m147322i().iterator();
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
            am0 am0Var = next;
            return am0Var == null ? am0.f187921n : am0Var;
        }

        public Companion() {
        }
    }

    static {
        am0[] am0VarArrM147320a = m147320a();
        f187922o = am0VarArrM147320a;
        f187923p = EnumEntriesKt.m123683a(am0VarArrM147320a);
        INSTANCE = new Companion(null);
        f187913f = new C46474g0("EGDSDayName", C41063f.m123530q("FRI", "MON", "SAT", "SUN", "THU", "TUE", "WED"));
    }

    public am0(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ am0[] m147320a() {
        return new am0[]{f187914g, f187915h, f187916i, f187917j, f187918k, f187919l, f187920m, f187921n};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<am0> m147322i() {
        return f187923p;
    }

    public static am0 valueOf(String str) {
        return (am0) Enum.valueOf(am0.class, str);
    }

    public static am0[] values() {
        return (am0[]) f187922o.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
