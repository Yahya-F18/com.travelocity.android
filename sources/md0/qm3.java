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
/* compiled from: StatusType.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0015\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\bj\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016¨\u0006\u0017"}, m122960d2 = {"Lmd0/qm3;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "k", "m", "n", "o", "p", "q", "r", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class qm3 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f198471f;

    /* renamed from: g */
    public static final qm3 f198472g = new qm3("STATUS_TYPE_BOOKED", 0, "STATUS_TYPE_BOOKED");

    /* renamed from: h */
    public static final qm3 f198473h = new qm3("STATUS_TYPE_CANCELLED", 1, "STATUS_TYPE_CANCELLED");

    /* renamed from: i */
    public static final qm3 f198474i = new qm3("STATUS_TYPE_EXPIRED", 2, "STATUS_TYPE_EXPIRED");

    /* renamed from: j */
    public static final qm3 f198475j = new qm3("STATUS_TYPE_FAILED", 3, "STATUS_TYPE_FAILED");

    /* renamed from: k */
    public static final qm3 f198476k = new qm3("STATUS_TYPE_INVALID", 4, "STATUS_TYPE_INVALID");

    /* renamed from: l */
    public static final qm3 f198477l = new qm3("STATUS_TYPE_PENDING", 5, "STATUS_TYPE_PENDING");

    /* renamed from: m */
    public static final qm3 f198478m = new qm3("STATUS_TYPE_PLANNING", 6, "STATUS_TYPE_PLANNING");

    /* renamed from: n */
    public static final qm3 f198479n = new qm3("STATUS_TYPE_POSSIBLE", 7, "STATUS_TYPE_POSSIBLE");

    /* renamed from: o */
    public static final qm3 f198480o = new qm3("STATUS_TYPE_RECENTLY_VIEWED", 8, "STATUS_TYPE_RECENTLY_VIEWED");

    /* renamed from: p */
    public static final qm3 f198481p = new qm3("STATUS_TYPE_RECENT_SEARCHES", 9, "STATUS_TYPE_RECENT_SEARCHES");

    /* renamed from: q */
    public static final qm3 f198482q = new qm3("UNRECOGNIZED", 10, "UNRECOGNIZED");

    /* renamed from: r */
    public static final qm3 f198483r = new qm3("UNKNOWN__", 11, "UNKNOWN__");

    /* renamed from: s */
    public static final /* synthetic */ qm3[] f198484s;

    /* renamed from: t */
    public static final /* synthetic */ EnumEntries f198485t;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: StatusType.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/qm3$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/qm3;", "b", "(Ljava/lang/String;)Lmd0/qm3;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.qm3$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m156282a() {
            return qm3.f198471f;
        }

        @NotNull
        /* renamed from: b */
        public final qm3 m156283b(@NotNull String rawValue) {
            qm3 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<qm3> it = qm3.m156280i().iterator();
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
            qm3 qm3Var = next;
            return qm3Var == null ? qm3.f198483r : qm3Var;
        }

        public Companion() {
        }
    }

    static {
        qm3[] qm3VarArrM156278a = m156278a();
        f198484s = qm3VarArrM156278a;
        f198485t = EnumEntriesKt.m123683a(qm3VarArrM156278a);
        INSTANCE = new Companion(null);
        f198471f = new C46474g0("StatusType", C41063f.m123530q("STATUS_TYPE_BOOKED", "STATUS_TYPE_CANCELLED", "STATUS_TYPE_EXPIRED", "STATUS_TYPE_FAILED", "STATUS_TYPE_INVALID", "STATUS_TYPE_PENDING", "STATUS_TYPE_PLANNING", "STATUS_TYPE_POSSIBLE", "STATUS_TYPE_RECENTLY_VIEWED", "STATUS_TYPE_RECENT_SEARCHES", "UNRECOGNIZED"));
    }

    public qm3(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ qm3[] m156278a() {
        return new qm3[]{f198472g, f198473h, f198474i, f198475j, f198476k, f198477l, f198478m, f198479n, f198480o, f198481p, f198482q, f198483r};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<qm3> m156280i() {
        return f198485t;
    }

    public static qm3 valueOf(String str) {
        return (qm3) Enum.valueOf(qm3.class, str);
    }

    public static qm3[] values() {
        return (qm3[]) f198484s.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
