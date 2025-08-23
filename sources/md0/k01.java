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
/* compiled from: FlightsAncillarySelectionErrorType.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\b¨\u0006\u0011"}, m122960d2 = {"Lmd0/k01;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "k", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class k01 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f194047f;

    /* renamed from: g */
    public static final k01 f194048g = new k01("BAGGAGE_DETAILS_LOADED_FAILED", 0, "BAGGAGE_DETAILS_LOADED_FAILED");

    /* renamed from: h */
    public static final k01 f194049h = new k01("DETAILS_LOADING_FAILED", 1, "DETAILS_LOADING_FAILED");

    /* renamed from: i */
    public static final k01 f194050i = new k01("PRE_SELECTION_FAILED", 2, "PRE_SELECTION_FAILED");

    /* renamed from: j */
    public static final k01 f194051j = new k01("SELECTION_FAILED", 3, "SELECTION_FAILED");

    /* renamed from: k */
    public static final k01 f194052k = new k01("SELECTION_UNAVAILABLE", 4, "SELECTION_UNAVAILABLE");

    /* renamed from: l */
    public static final k01 f194053l = new k01("UNKNOWN__", 5, "UNKNOWN__");

    /* renamed from: m */
    public static final /* synthetic */ k01[] f194054m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f194055n;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: FlightsAncillarySelectionErrorType.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/k01$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/k01;", "b", "(Ljava/lang/String;)Lmd0/k01;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.k01$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m152463a() {
            return k01.f194047f;
        }

        @NotNull
        /* renamed from: b */
        public final k01 m152464b(@NotNull String rawValue) {
            k01 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<k01> it = k01.m152461i().iterator();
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
            k01 k01Var = next;
            return k01Var == null ? k01.f194053l : k01Var;
        }

        public Companion() {
        }
    }

    static {
        k01[] k01VarArrM152459a = m152459a();
        f194054m = k01VarArrM152459a;
        f194055n = EnumEntriesKt.m123683a(k01VarArrM152459a);
        INSTANCE = new Companion(null);
        f194047f = new C46474g0("FlightsAncillarySelectionErrorType", C41063f.m123530q("BAGGAGE_DETAILS_LOADED_FAILED", "DETAILS_LOADING_FAILED", "PRE_SELECTION_FAILED", "SELECTION_FAILED", "SELECTION_UNAVAILABLE"));
    }

    public k01(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ k01[] m152459a() {
        return new k01[]{f194048g, f194049h, f194050i, f194051j, f194052k, f194053l};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<k01> m152461i() {
        return f194055n;
    }

    public static k01 valueOf(String str) {
        return (k01) Enum.valueOf(k01.class, str);
    }

    public static k01[] values() {
        return (k01[]) f194054m.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
