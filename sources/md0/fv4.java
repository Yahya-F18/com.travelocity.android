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
/* compiled from: UniversalProfileDependsOnFieldIdentificationCriteriaOperator.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, m122960d2 = {"Lmd0/fv4;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class fv4 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f191312f;

    /* renamed from: g */
    public static final fv4 f191313g = new fv4("EXCLUDES", 0, "EXCLUDES");

    /* renamed from: h */
    public static final fv4 f191314h = new fv4("INCLUDES", 1, "INCLUDES");

    /* renamed from: i */
    public static final fv4 f191315i = new fv4("UNKNOWN__", 2, "UNKNOWN__");

    /* renamed from: j */
    public static final /* synthetic */ fv4[] f191316j;

    /* renamed from: k */
    public static final /* synthetic */ EnumEntries f191317k;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: UniversalProfileDependsOnFieldIdentificationCriteriaOperator.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/fv4$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/fv4;", "b", "(Ljava/lang/String;)Lmd0/fv4;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.fv4$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m150187a() {
            return fv4.f191312f;
        }

        @NotNull
        /* renamed from: b */
        public final fv4 m150188b(@NotNull String rawValue) {
            fv4 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<fv4> it = fv4.m150185i().iterator();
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
            fv4 fv4Var = next;
            return fv4Var == null ? fv4.f191315i : fv4Var;
        }

        public Companion() {
        }
    }

    static {
        fv4[] fv4VarArrM150183a = m150183a();
        f191316j = fv4VarArrM150183a;
        f191317k = EnumEntriesKt.m123683a(fv4VarArrM150183a);
        INSTANCE = new Companion(null);
        f191312f = new C46474g0("UniversalProfileDependsOnFieldIdentificationCriteriaOperator", C41063f.m123530q("EXCLUDES", "INCLUDES"));
    }

    public fv4(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ fv4[] m150183a() {
        return new fv4[]{f191313g, f191314h, f191315i};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<fv4> m150185i() {
        return f191317k;
    }

    public static fv4 valueOf(String str) {
        return (fv4) Enum.valueOf(fv4.class, str);
    }

    public static fv4[] values() {
        return (fv4[]) f191316j.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
