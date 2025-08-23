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
/* compiled from: DiscoveryContainerType.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\bj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, m122960d2 = {"Lmd0/qh0;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "i", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "j", "k", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class qh0 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f198376f;

    /* renamed from: g */
    public static final qh0 f198377g = new qh0("CAROUSEL", 0, "CAROUSEL");

    /* renamed from: h */
    public static final qh0 f198378h = new qh0("EXPANDO", 1, "EXPANDO");

    /* renamed from: i */
    public static final qh0 f198379i = new qh0("GRID", 2, "GRID");

    /* renamed from: j */
    public static final qh0 f198380j = new qh0("LIST", 3, "LIST");

    /* renamed from: k */
    public static final qh0 f198381k = new qh0("UNKNOWN__", 4, "UNKNOWN__");

    /* renamed from: l */
    public static final /* synthetic */ qh0[] f198382l;

    /* renamed from: m */
    public static final /* synthetic */ EnumEntries f198383m;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: DiscoveryContainerType.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lmd0/qh0$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/qh0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lmd0/qh0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.qh0$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final qh0 m156198a(@NotNull String rawValue) {
            qh0 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<qh0> it = qh0.m156196b().iterator();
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
            qh0 qh0Var = next;
            return qh0Var == null ? qh0.f198381k : qh0Var;
        }

        public Companion() {
        }
    }

    static {
        qh0[] qh0VarArrM156195a = m156195a();
        f198382l = qh0VarArrM156195a;
        f198383m = EnumEntriesKt.m123683a(qh0VarArrM156195a);
        INSTANCE = new Companion(null);
        f198376f = new C46474g0("DiscoveryContainerType", C41063f.m123530q("CAROUSEL", "EXPANDO", "GRID", "LIST"));
    }

    public qh0(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ qh0[] m156195a() {
        return new qh0[]{f198377g, f198378h, f198379i, f198380j, f198381k};
    }

    @NotNull
    /* renamed from: b */
    public static EnumEntries<qh0> m156196b() {
        return f198383m;
    }

    public static qh0 valueOf(String str) {
        return (qh0) Enum.valueOf(qh0.class, str);
    }

    public static qh0[] values() {
        return (qh0[]) f198382l.clone();
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
