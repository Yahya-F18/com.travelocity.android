package md0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Iterator;
import kotlin.Deprecated;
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
/* compiled from: IconSize.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0086\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012"}, m122960d2 = {"Lmd0/uh1;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getRawValue", "()Ljava/lang/String;", "Companion", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "EXTRA_SMALL", "LARGE", "MEDIUM", "MEDIUM_LARGE", "SMALL", "XLARGE", "UNKNOWN__", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class uh1 {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ uh1[] $VALUES;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    @NotNull
    private static final C46474g0 type;

    @NotNull
    private final String rawValue;
    public static final uh1 EXTRA_SMALL = new uh1("EXTRA_SMALL", 0, "EXTRA_SMALL");
    public static final uh1 LARGE = new uh1("LARGE", 1, "LARGE");
    public static final uh1 MEDIUM = new uh1("MEDIUM", 2, "MEDIUM");

    @Deprecated
    public static final uh1 MEDIUM_LARGE = new uh1("MEDIUM_LARGE", 3, "MEDIUM_LARGE");
    public static final uh1 SMALL = new uh1("SMALL", 4, "SMALL");
    public static final uh1 XLARGE = new uh1("XLARGE", 5, "XLARGE");
    public static final uh1 UNKNOWN__ = new uh1("UNKNOWN__", 6, "UNKNOWN__");

    /* compiled from: IconSize.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/uh1$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/uh1;", "b", "(Ljava/lang/String;)Lmd0/uh1;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.uh1$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m159157a() {
            return uh1.type;
        }

        @NotNull
        /* renamed from: b */
        public final uh1 m159158b(@NotNull String rawValue) {
            uh1 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<uh1> it = uh1.getEntries().iterator();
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
            uh1 uh1Var = next;
            return uh1Var == null ? uh1.UNKNOWN__ : uh1Var;
        }

        public Companion() {
        }
    }

    private static final /* synthetic */ uh1[] $values() {
        return new uh1[]{EXTRA_SMALL, LARGE, MEDIUM, MEDIUM_LARGE, SMALL, XLARGE, UNKNOWN__};
    }

    static {
        uh1[] uh1VarArr$values = $values();
        $VALUES = uh1VarArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(uh1VarArr$values);
        INSTANCE = new Companion(null);
        type = new C46474g0("IconSize", C41063f.m123530q("EXTRA_SMALL", "LARGE", "MEDIUM", "MEDIUM_LARGE", "SMALL", "XLARGE"));
    }

    private uh1(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    @NotNull
    public static EnumEntries<uh1> getEntries() {
        return $ENTRIES;
    }

    public static uh1 valueOf(String str) {
        return (uh1) Enum.valueOf(uh1.class, str);
    }

    public static uh1[] values() {
        return (uh1[]) $VALUES.clone();
    }

    @NotNull
    public final String getRawValue() {
        return this.rawValue;
    }
}
