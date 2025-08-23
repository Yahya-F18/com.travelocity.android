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
/* compiled from: InsurtechCustomErrorType.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, m122960d2 = {"Lmd0/gs1;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "k", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class gs1 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f191886f;

    /* renamed from: g */
    public static final gs1 f191887g = new gs1("CACHED_PRODUCT_UNAVAILABLE", 0, "CACHED_PRODUCT_UNAVAILABLE");

    /* renamed from: h */
    public static final gs1 f191888h = new gs1("GENERIC_ERROR", 1, "GENERIC_ERROR");

    /* renamed from: i */
    public static final gs1 f191889i = new gs1("INVALID_USER", 2, "INVALID_USER");

    /* renamed from: j */
    public static final gs1 f191890j = new gs1("USER_BUCKETED_FOR_LEGACY_PAGE", 3, "USER_BUCKETED_FOR_LEGACY_PAGE");

    /* renamed from: k */
    public static final gs1 f191891k = new gs1("UNKNOWN__", 4, "UNKNOWN__");

    /* renamed from: l */
    public static final /* synthetic */ gs1[] f191892l;

    /* renamed from: m */
    public static final /* synthetic */ EnumEntries f191893m;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: InsurtechCustomErrorType.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/gs1$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/gs1;", "b", "(Ljava/lang/String;)Lmd0/gs1;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.gs1$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m150692a() {
            return gs1.f191886f;
        }

        @NotNull
        /* renamed from: b */
        public final gs1 m150693b(@NotNull String rawValue) {
            gs1 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<gs1> it = gs1.m150690i().iterator();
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
            gs1 gs1Var = next;
            return gs1Var == null ? gs1.f191891k : gs1Var;
        }

        public Companion() {
        }
    }

    static {
        gs1[] gs1VarArrM150688a = m150688a();
        f191892l = gs1VarArrM150688a;
        f191893m = EnumEntriesKt.m123683a(gs1VarArrM150688a);
        INSTANCE = new Companion(null);
        f191886f = new C46474g0("InsurtechCustomErrorType", C41063f.m123530q("CACHED_PRODUCT_UNAVAILABLE", "GENERIC_ERROR", "INVALID_USER", "USER_BUCKETED_FOR_LEGACY_PAGE"));
    }

    public gs1(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ gs1[] m150688a() {
        return new gs1[]{f191887g, f191888h, f191889i, f191890j, f191891k};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<gs1> m150690i() {
        return f191893m;
    }

    public static gs1 valueOf(String str) {
        return (gs1) Enum.valueOf(gs1.class, str);
    }

    public static gs1[] values() {
        return (gs1[]) f191892l.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
