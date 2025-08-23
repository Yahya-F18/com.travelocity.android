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
/* compiled from: SeatVariant.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0015\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\bj\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016¨\u0006\u0017"}, m122960d2 = {"Lmd0/c93;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "k", "m", "n", "o", "p", "q", "r", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class c93 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f189036f;

    /* renamed from: g */
    public static final c93 f189037g = new c93("ACCESSIBLE", 0, "ACCESSIBLE");

    /* renamed from: h */
    public static final c93 f189038h = new c93("AISLE", 1, "AISLE");

    /* renamed from: i */
    public static final c93 f189039i = new c93("AVAILABLE", 2, "AVAILABLE");

    /* renamed from: j */
    public static final c93 f189040j = new c93("COLUMN", 3, "COLUMN");

    /* renamed from: k */
    public static final c93 f189041k = new c93("EXIT", 4, "EXIT");

    /* renamed from: l */
    public static final c93 f189042l = new c93("GALLEY", 5, "GALLEY");

    /* renamed from: m */
    public static final c93 f189043m = new c93("PREFERRED", 6, "PREFERRED");

    /* renamed from: n */
    public static final c93 f189044n = new c93("RESTROOM", 7, "RESTROOM");

    /* renamed from: o */
    public static final c93 f189045o = new c93("ROW", 8, "ROW");

    /* renamed from: p */
    public static final c93 f189046p = new c93("SELECTED", 9, "SELECTED");

    /* renamed from: q */
    public static final c93 f189047q = new c93("UNAVAILABLE", 10, "UNAVAILABLE");

    /* renamed from: r */
    public static final c93 f189048r = new c93("UNKNOWN__", 11, "UNKNOWN__");

    /* renamed from: s */
    public static final /* synthetic */ c93[] f189049s;

    /* renamed from: t */
    public static final /* synthetic */ EnumEntries f189050t;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: SeatVariant.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/c93$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/c93;", "b", "(Ljava/lang/String;)Lmd0/c93;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.c93$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m148197a() {
            return c93.f189036f;
        }

        @NotNull
        /* renamed from: b */
        public final c93 m148198b(@NotNull String rawValue) {
            c93 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<c93> it = c93.m148195i().iterator();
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
            c93 c93Var = next;
            return c93Var == null ? c93.f189048r : c93Var;
        }

        public Companion() {
        }
    }

    static {
        c93[] c93VarArrM148193a = m148193a();
        f189049s = c93VarArrM148193a;
        f189050t = EnumEntriesKt.m123683a(c93VarArrM148193a);
        INSTANCE = new Companion(null);
        f189036f = new C46474g0("SeatVariant", C41063f.m123530q("ACCESSIBLE", "AISLE", "AVAILABLE", "COLUMN", "EXIT", "GALLEY", "PREFERRED", "RESTROOM", "ROW", "SELECTED", "UNAVAILABLE"));
    }

    public c93(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ c93[] m148193a() {
        return new c93[]{f189037g, f189038h, f189039i, f189040j, f189041k, f189042l, f189043m, f189044n, f189045o, f189046p, f189047q, f189048r};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<c93> m148195i() {
        return f189050t;
    }

    public static c93 valueOf(String str) {
        return (c93) Enum.valueOf(c93.class, str);
    }

    public static c93[] values() {
        return (c93[]) f189049s.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
