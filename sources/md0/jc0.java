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
/* compiled from: DatePeriodUnit.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, m122960d2 = {"Lmd0/jc0;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "k", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class jc0 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f193585f;

    /* renamed from: g */
    public static final jc0 f193586g = new jc0("DAY", 0, "DAY");

    /* renamed from: h */
    public static final jc0 f193587h = new jc0("MONTH", 1, "MONTH");

    /* renamed from: i */
    public static final jc0 f193588i = new jc0("WEEK", 2, "WEEK");

    /* renamed from: j */
    public static final jc0 f193589j = new jc0("WEEKEND", 3, "WEEKEND");

    /* renamed from: k */
    public static final jc0 f193590k = new jc0("UNKNOWN__", 4, "UNKNOWN__");

    /* renamed from: l */
    public static final /* synthetic */ jc0[] f193591l;

    /* renamed from: m */
    public static final /* synthetic */ EnumEntries f193592m;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: DatePeriodUnit.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/jc0$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/jc0;", "b", "(Ljava/lang/String;)Lmd0/jc0;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.jc0$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m152091a() {
            return jc0.f193585f;
        }

        @NotNull
        /* renamed from: b */
        public final jc0 m152092b(@NotNull String rawValue) {
            jc0 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<jc0> it = jc0.m152089i().iterator();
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
            jc0 jc0Var = next;
            return jc0Var == null ? jc0.f193590k : jc0Var;
        }

        public Companion() {
        }
    }

    static {
        jc0[] jc0VarArrM152087a = m152087a();
        f193591l = jc0VarArrM152087a;
        f193592m = EnumEntriesKt.m123683a(jc0VarArrM152087a);
        INSTANCE = new Companion(null);
        f193585f = new C46474g0("DatePeriodUnit", C41063f.m123530q("DAY", "MONTH", "WEEK", "WEEKEND"));
    }

    public jc0(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ jc0[] m152087a() {
        return new jc0[]{f193586g, f193587h, f193588i, f193589j, f193590k};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<jc0> m152089i() {
        return f193592m;
    }

    public static jc0 valueOf(String str) {
        return (jc0) Enum.valueOf(jc0.class, str);
    }

    public static jc0[] values() {
        return (jc0[]) f193591l.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
