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
/* compiled from: FlightsStep.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, m122960d2 = {"Lmd0/mc1;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "k", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class mc1 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f195655f;

    /* renamed from: g */
    public static final mc1 f195656g = new mc1("BAGS", 0, "BAGS");

    /* renamed from: h */
    public static final mc1 f195657h = new mc1("CHECKOUT", 1, "CHECKOUT");

    /* renamed from: i */
    public static final mc1 f195658i = new mc1("FLIGHT_DETAILS", 2, "FLIGHT_DETAILS");

    /* renamed from: j */
    public static final mc1 f195659j = new mc1("SEATS", 3, "SEATS");

    /* renamed from: k */
    public static final mc1 f195660k = new mc1("UNKNOWN__", 4, "UNKNOWN__");

    /* renamed from: l */
    public static final /* synthetic */ mc1[] f195661l;

    /* renamed from: m */
    public static final /* synthetic */ EnumEntries f195662m;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: FlightsStep.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/mc1$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/mc1;", "b", "(Ljava/lang/String;)Lmd0/mc1;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.mc1$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m153786a() {
            return mc1.f195655f;
        }

        @NotNull
        /* renamed from: b */
        public final mc1 m153787b(@NotNull String rawValue) {
            mc1 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<mc1> it = mc1.m153784i().iterator();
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
            mc1 mc1Var = next;
            return mc1Var == null ? mc1.f195660k : mc1Var;
        }

        public Companion() {
        }
    }

    static {
        mc1[] mc1VarArrM153782a = m153782a();
        f195661l = mc1VarArrM153782a;
        f195662m = EnumEntriesKt.m123683a(mc1VarArrM153782a);
        INSTANCE = new Companion(null);
        f195655f = new C46474g0("FlightsStep", C41063f.m123530q("BAGS", "CHECKOUT", "FLIGHT_DETAILS", "SEATS"));
    }

    public mc1(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ mc1[] m153782a() {
        return new mc1[]{f195656g, f195657h, f195658i, f195659j, f195660k};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<mc1> m153784i() {
        return f195662m;
    }

    public static mc1 valueOf(String str) {
        return (mc1) Enum.valueOf(mc1.class, str);
    }

    public static mc1[] values() {
        return (mc1[]) f195661l.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
