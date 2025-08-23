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
/* compiled from: TripsContentTheme.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, m122960d2 = {"Lmd0/zt3;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "k", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class zt3 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f207864f;

    /* renamed from: g */
    public static final zt3 f207865g = new zt3("BULLETS", 0, "BULLETS");

    /* renamed from: h */
    public static final zt3 f207866h = new zt3("NO_BULLETS", 1, "NO_BULLETS");

    /* renamed from: i */
    public static final zt3 f207867i = new zt3("ORDERED", 2, "ORDERED");

    /* renamed from: j */
    public static final zt3 f207868j = new zt3("PARAGRAPH", 3, "PARAGRAPH");

    /* renamed from: k */
    public static final zt3 f207869k = new zt3("UNKNOWN__", 4, "UNKNOWN__");

    /* renamed from: l */
    public static final /* synthetic */ zt3[] f207870l;

    /* renamed from: m */
    public static final /* synthetic */ EnumEntries f207871m;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: TripsContentTheme.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/zt3$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/zt3;", "b", "(Ljava/lang/String;)Lmd0/zt3;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.zt3$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m163589a() {
            return zt3.f207864f;
        }

        @NotNull
        /* renamed from: b */
        public final zt3 m163590b(@NotNull String rawValue) {
            zt3 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<zt3> it = zt3.m163587i().iterator();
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
            zt3 zt3Var = next;
            return zt3Var == null ? zt3.f207869k : zt3Var;
        }

        public Companion() {
        }
    }

    static {
        zt3[] zt3VarArrM163585a = m163585a();
        f207870l = zt3VarArrM163585a;
        f207871m = EnumEntriesKt.m123683a(zt3VarArrM163585a);
        INSTANCE = new Companion(null);
        f207864f = new C46474g0("TripsContentTheme", C41063f.m123530q("BULLETS", "NO_BULLETS", "ORDERED", "PARAGRAPH"));
    }

    public zt3(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ zt3[] m163585a() {
        return new zt3[]{f207865g, f207866h, f207867i, f207868j, f207869k};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<zt3> m163587i() {
        return f207871m;
    }

    public static zt3 valueOf(String str) {
        return (zt3) Enum.valueOf(zt3.class, str);
    }

    public static zt3[] values() {
        return (zt3[]) f207870l.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
