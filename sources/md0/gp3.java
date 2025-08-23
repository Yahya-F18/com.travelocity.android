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
/* compiled from: TravelerType.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\bj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012"}, m122960d2 = {"Lmd0/gp3;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "i", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "j", "k", "l", "m", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class gp3 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f191836f;

    /* renamed from: g */
    public static final gp3 f191837g = new gp3("ADULTS_ONLY", 0, "ADULTS_ONLY");

    /* renamed from: h */
    public static final gp3 f191838h = new gp3("BUSINESS", 1, "BUSINESS");

    /* renamed from: i */
    public static final gp3 f191839i = new gp3("ECO_CERTIFIED", 2, "ECO_CERTIFIED");

    /* renamed from: j */
    public static final gp3 f191840j = new gp3("FAMILY", 3, "FAMILY");

    /* renamed from: k */
    public static final gp3 f191841k = new gp3("LGBT", 4, "LGBT");

    /* renamed from: l */
    public static final gp3 f191842l = new gp3("ROMANTIC", 5, "ROMANTIC");

    /* renamed from: m */
    public static final gp3 f191843m = new gp3("UNKNOWN__", 6, "UNKNOWN__");

    /* renamed from: n */
    public static final /* synthetic */ gp3[] f191844n;

    /* renamed from: o */
    public static final /* synthetic */ EnumEntries f191845o;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: TravelerType.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lmd0/gp3$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/gp3;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lmd0/gp3;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.gp3$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final gp3 m150652a(@NotNull String rawValue) {
            gp3 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<gp3> it = gp3.m150650b().iterator();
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
            gp3 gp3Var = next;
            return gp3Var == null ? gp3.f191843m : gp3Var;
        }

        public Companion() {
        }
    }

    static {
        gp3[] gp3VarArrM150649a = m150649a();
        f191844n = gp3VarArrM150649a;
        f191845o = EnumEntriesKt.m123683a(gp3VarArrM150649a);
        INSTANCE = new Companion(null);
        f191836f = new C46474g0("TravelerType", C41063f.m123530q("ADULTS_ONLY", "BUSINESS", "ECO_CERTIFIED", "FAMILY", "LGBT", "ROMANTIC"));
    }

    public gp3(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ gp3[] m150649a() {
        return new gp3[]{f191837g, f191838h, f191839i, f191840j, f191841k, f191842l, f191843m};
    }

    @NotNull
    /* renamed from: b */
    public static EnumEntries<gp3> m150650b() {
        return f191845o;
    }

    public static gp3 valueOf(String str) {
        return (gp3) Enum.valueOf(gp3.class, str);
    }

    public static gp3[] values() {
        return (gp3[]) f191844n.clone();
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
