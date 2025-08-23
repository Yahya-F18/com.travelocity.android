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
/* compiled from: TripsCancellationType.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\b¨\u0006\u0011"}, m122960d2 = {"Lmd0/it3;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "k", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class it3 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f193155f;

    /* renamed from: g */
    public static final it3 f193156g = new it3("ACTIVITY", 0, "ACTIVITY");

    /* renamed from: h */
    public static final it3 f193157h = new it3("CAR", 1, "CAR");

    /* renamed from: i */
    public static final it3 f193158i = new it3("CRUISE", 2, "CRUISE");

    /* renamed from: j */
    public static final it3 f193159j = new it3("HOTEL", 3, "HOTEL");

    /* renamed from: k */
    public static final it3 f193160k = new it3("INSURANCE", 4, "INSURANCE");

    /* renamed from: l */
    public static final it3 f193161l = new it3("UNKNOWN__", 5, "UNKNOWN__");

    /* renamed from: m */
    public static final /* synthetic */ it3[] f193162m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f193163n;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: TripsCancellationType.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/it3$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/it3;", "b", "(Ljava/lang/String;)Lmd0/it3;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.it3$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m151786a() {
            return it3.f193155f;
        }

        @NotNull
        /* renamed from: b */
        public final it3 m151787b(@NotNull String rawValue) {
            it3 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<it3> it = it3.m151784i().iterator();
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
            it3 it3Var = next;
            return it3Var == null ? it3.f193161l : it3Var;
        }

        public Companion() {
        }
    }

    static {
        it3[] it3VarArrM151782a = m151782a();
        f193162m = it3VarArrM151782a;
        f193163n = EnumEntriesKt.m123683a(it3VarArrM151782a);
        INSTANCE = new Companion(null);
        f193155f = new C46474g0("TripsCancellationType", C41063f.m123530q("ACTIVITY", "CAR", "CRUISE", "HOTEL", "INSURANCE"));
    }

    public it3(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ it3[] m151782a() {
        return new it3[]{f193156g, f193157h, f193158i, f193159j, f193160k, f193161l};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<it3> m151784i() {
        return f193163n;
    }

    public static it3 valueOf(String str) {
        return (it3) Enum.valueOf(it3.class, str);
    }

    public static it3[] values() {
        return (it3[]) f193162m.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
