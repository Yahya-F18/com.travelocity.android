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
/* compiled from: FlightsTimeOfDay.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\bj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, m122960d2 = {"Lmd0/kd1;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "i", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "j", "k", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class kd1 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f194277f;

    /* renamed from: g */
    public static final kd1 f194278g = new kd1("AFTERNOON", 0, "AFTERNOON");

    /* renamed from: h */
    public static final kd1 f194279h = new kd1("EARLY_MORNING", 1, "EARLY_MORNING");

    /* renamed from: i */
    public static final kd1 f194280i = new kd1("EVENING", 2, "EVENING");

    /* renamed from: j */
    public static final kd1 f194281j = new kd1("MORNING", 3, "MORNING");

    /* renamed from: k */
    public static final kd1 f194282k = new kd1("UNKNOWN__", 4, "UNKNOWN__");

    /* renamed from: l */
    public static final /* synthetic */ kd1[] f194283l;

    /* renamed from: m */
    public static final /* synthetic */ EnumEntries f194284m;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: FlightsTimeOfDay.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lmd0/kd1$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/kd1;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lmd0/kd1;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.kd1$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final kd1 m152667a(@NotNull String rawValue) {
            kd1 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<kd1> it = kd1.m152665b().iterator();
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
            kd1 kd1Var = next;
            return kd1Var == null ? kd1.f194282k : kd1Var;
        }

        public Companion() {
        }
    }

    static {
        kd1[] kd1VarArrM152664a = m152664a();
        f194283l = kd1VarArrM152664a;
        f194284m = EnumEntriesKt.m123683a(kd1VarArrM152664a);
        INSTANCE = new Companion(null);
        f194277f = new C46474g0("FlightsTimeOfDay", C41063f.m123530q("AFTERNOON", "EARLY_MORNING", "EVENING", "MORNING"));
    }

    public kd1(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ kd1[] m152664a() {
        return new kd1[]{f194278g, f194279h, f194280i, f194281j, f194282k};
    }

    @NotNull
    /* renamed from: b */
    public static EnumEntries<kd1> m152665b() {
        return f194284m;
    }

    public static kd1 valueOf(String str) {
        return (kd1) Enum.valueOf(kd1.class, str);
    }

    public static kd1[] values() {
        return (kd1[]) f194283l.clone();
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
