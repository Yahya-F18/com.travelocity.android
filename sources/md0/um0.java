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
/* compiled from: EGDSHeadingStyle.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0012\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\bj\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0014"}, m122960d2 = {"Lmd0/um0;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "k", "m", "n", "o", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class um0 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f202299f;

    /* renamed from: g */
    public static final um0 f202300g = new um0("H1", 0, "H1");

    /* renamed from: h */
    public static final um0 f202301h = new um0("H2", 1, "H2");

    /* renamed from: i */
    public static final um0 f202302i = new um0("H3", 2, "H3");

    /* renamed from: j */
    public static final um0 f202303j = new um0("H4", 3, "H4");

    /* renamed from: k */
    public static final um0 f202304k = new um0("H5", 4, "H5");

    /* renamed from: l */
    public static final um0 f202305l = new um0("H6", 5, "H6");

    /* renamed from: m */
    public static final um0 f202306m = new um0("H7", 6, "H7");

    /* renamed from: n */
    public static final um0 f202307n = new um0("H8", 7, "H8");

    /* renamed from: o */
    public static final um0 f202308o = new um0("UNKNOWN__", 8, "UNKNOWN__");

    /* renamed from: p */
    public static final /* synthetic */ um0[] f202309p;

    /* renamed from: q */
    public static final /* synthetic */ EnumEntries f202310q;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: EGDSHeadingStyle.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/um0$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/um0;", "b", "(Ljava/lang/String;)Lmd0/um0;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.um0$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m159223a() {
            return um0.f202299f;
        }

        @NotNull
        /* renamed from: b */
        public final um0 m159224b(@NotNull String rawValue) {
            um0 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<um0> it = um0.m159221i().iterator();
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
            um0 um0Var = next;
            return um0Var == null ? um0.f202308o : um0Var;
        }

        public Companion() {
        }
    }

    static {
        um0[] um0VarArrM159219a = m159219a();
        f202309p = um0VarArrM159219a;
        f202310q = EnumEntriesKt.m123683a(um0VarArrM159219a);
        INSTANCE = new Companion(null);
        f202299f = new C46474g0("EGDSHeadingStyle", C41063f.m123530q("H1", "H2", "H3", "H4", "H5", "H6", "H7", "H8"));
    }

    public um0(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ um0[] m159219a() {
        return new um0[]{f202300g, f202301h, f202302i, f202303j, f202304k, f202305l, f202306m, f202307n, f202308o};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<um0> m159221i() {
        return f202310q;
    }

    public static um0 valueOf(String str) {
        return (um0) Enum.valueOf(um0.class, str);
    }

    public static um0[] values() {
        return (um0[]) f202309p.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
