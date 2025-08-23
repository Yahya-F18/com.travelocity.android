package md0;

import com.expedia.bookings.utils.Constants;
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
/* compiled from: FlightsCabinClass.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\b¨\u0006\u0011"}, m122960d2 = {"Lmd0/t11;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "k", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class t11 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f201223f;

    /* renamed from: g */
    public static final t11 f201224g = new t11("ANY", 0, "ANY");

    /* renamed from: h */
    public static final t11 f201225h = new t11("BUSINESS", 1, "BUSINESS");

    /* renamed from: i */
    public static final t11 f201226i = new t11(Constants.DEFAULT_CABIN_CLASS, 2, Constants.DEFAULT_CABIN_CLASS);

    /* renamed from: j */
    public static final t11 f201227j = new t11("FIRST", 3, "FIRST");

    /* renamed from: k */
    public static final t11 f201228k = new t11("PREMIUM_ECONOMY", 4, "PREMIUM_ECONOMY");

    /* renamed from: l */
    public static final t11 f201229l = new t11("UNKNOWN__", 5, "UNKNOWN__");

    /* renamed from: m */
    public static final /* synthetic */ t11[] f201230m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f201231n;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: FlightsCabinClass.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/t11$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/t11;", "b", "(Ljava/lang/String;)Lmd0/t11;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.t11$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m158328a() {
            return t11.f201223f;
        }

        @NotNull
        /* renamed from: b */
        public final t11 m158329b(@NotNull String rawValue) {
            t11 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<t11> it = t11.m158326i().iterator();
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
            t11 t11Var = next;
            return t11Var == null ? t11.f201229l : t11Var;
        }

        public Companion() {
        }
    }

    static {
        t11[] t11VarArrM158324a = m158324a();
        f201230m = t11VarArrM158324a;
        f201231n = EnumEntriesKt.m123683a(t11VarArrM158324a);
        INSTANCE = new Companion(null);
        f201223f = new C46474g0("FlightsCabinClass", C41063f.m123530q("ANY", "BUSINESS", Constants.DEFAULT_CABIN_CLASS, "FIRST", "PREMIUM_ECONOMY"));
    }

    public t11(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ t11[] m158324a() {
        return new t11[]{f201224g, f201225h, f201226i, f201227j, f201228k, f201229l};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<t11> m158326i() {
        return f201231n;
    }

    public static t11 valueOf(String str) {
        return (t11) Enum.valueOf(t11.class, str);
    }

    public static t11[] values() {
        return (t11[]) f201230m.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
