package md0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Iterator;
import java.util.List;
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
/* compiled from: FlightsTripType.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, m122960d2 = {"Lmd0/ud1;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class ud1 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f202148f;

    /* renamed from: g */
    public static final ud1 f202149g = new ud1("MULTI_DESTINATION", 0, "MULTI_DESTINATION");

    /* renamed from: h */
    public static final ud1 f202150h = new ud1("ONE_WAY", 1, "ONE_WAY");

    /* renamed from: i */
    public static final ud1 f202151i = new ud1("ROUND_TRIP", 2, "ROUND_TRIP");

    /* renamed from: j */
    public static final ud1 f202152j = new ud1("UNKNOWN__", 3, "UNKNOWN__");

    /* renamed from: k */
    public static final /* synthetic */ ud1[] f202153k;

    /* renamed from: l */
    public static final /* synthetic */ EnumEntries f202154l;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: FlightsTripType.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u000e8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, m122960d2 = {"Lmd0/ud1$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/ud1;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;)Lmd0/ud1;", "Lma/g0;", "type", "Lma/g0;", "b", "()Lma/g0;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "knownEntries", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.ud1$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final List<ud1> m159104a() {
            return C41063f.m123530q(ud1.f202149g, ud1.f202150h, ud1.f202151i);
        }

        @NotNull
        /* renamed from: b */
        public final C46474g0 m159105b() {
            return ud1.f202148f;
        }

        @NotNull
        /* renamed from: c */
        public final ud1 m159106c(@NotNull String rawValue) {
            ud1 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<ud1> it = ud1.m159102i().iterator();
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
            ud1 ud1Var = next;
            return ud1Var == null ? ud1.f202152j : ud1Var;
        }

        public Companion() {
        }
    }

    static {
        ud1[] ud1VarArrM159100a = m159100a();
        f202153k = ud1VarArrM159100a;
        f202154l = EnumEntriesKt.m123683a(ud1VarArrM159100a);
        INSTANCE = new Companion(null);
        f202148f = new C46474g0("FlightsTripType", C41063f.m123530q("MULTI_DESTINATION", "ONE_WAY", "ROUND_TRIP"));
    }

    public ud1(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ ud1[] m159100a() {
        return new ud1[]{f202149g, f202150h, f202151i, f202152j};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<ud1> m159102i() {
        return f202154l;
    }

    public static ud1 valueOf(String str) {
        return (ud1) Enum.valueOf(ud1.class, str);
    }

    public static ud1[] values() {
        return (ud1[]) f202153k.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
