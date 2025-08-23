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
/* compiled from: ExperimentalFlexAlign.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\b¨\u0006\u0011"}, m122960d2 = {"Lmd0/mu0;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "k", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class mu0 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f195989f;

    /* renamed from: g */
    public static final mu0 f195990g = new mu0("BASELINE", 0, "BASELINE");

    /* renamed from: h */
    public static final mu0 f195991h = new mu0("CENTER", 1, "CENTER");

    /* renamed from: i */
    public static final mu0 f195992i = new mu0("END", 2, "END");

    /* renamed from: j */
    public static final mu0 f195993j = new mu0("START", 3, "START");

    /* renamed from: k */
    public static final mu0 f195994k = new mu0("STRETCH", 4, "STRETCH");

    /* renamed from: l */
    public static final mu0 f195995l = new mu0("UNKNOWN__", 5, "UNKNOWN__");

    /* renamed from: m */
    public static final /* synthetic */ mu0[] f195996m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f195997n;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: ExperimentalFlexAlign.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/mu0$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/mu0;", "b", "(Ljava/lang/String;)Lmd0/mu0;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.mu0$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m154074a() {
            return mu0.f195989f;
        }

        @NotNull
        /* renamed from: b */
        public final mu0 m154075b(@NotNull String rawValue) {
            mu0 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<mu0> it = mu0.m154072i().iterator();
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
            mu0 mu0Var = next;
            return mu0Var == null ? mu0.f195995l : mu0Var;
        }

        public Companion() {
        }
    }

    static {
        mu0[] mu0VarArrM154070a = m154070a();
        f195996m = mu0VarArrM154070a;
        f195997n = EnumEntriesKt.m123683a(mu0VarArrM154070a);
        INSTANCE = new Companion(null);
        f195989f = new C46474g0("ExperimentalFlexAlign", C41063f.m123530q("BASELINE", "CENTER", "END", "START", "STRETCH"));
    }

    public mu0(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ mu0[] m154070a() {
        return new mu0[]{f195990g, f195991h, f195992i, f195993j, f195994k, f195995l};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<mu0> m154072i() {
        return f195997n;
    }

    public static mu0 valueOf(String str) {
        return (mu0) Enum.valueOf(mu0.class, str);
    }

    public static mu0[] values() {
        return (mu0[]) f195996m.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
