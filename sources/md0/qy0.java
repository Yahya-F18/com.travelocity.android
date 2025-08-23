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
/* compiled from: FlightPage.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0012\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\bj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0014"}, m122960d2 = {"Lmd0/qy0;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "i", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "j", "k", "l", "m", "n", "o", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class qy0 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f198723f;

    /* renamed from: g */
    public static final qy0 f198724g = new qy0("MULTIDEST_LEG_0", 0, "MULTIDEST_LEG_0");

    /* renamed from: h */
    public static final qy0 f198725h = new qy0("MULTIDEST_LEG_1", 1, "MULTIDEST_LEG_1");

    /* renamed from: i */
    public static final qy0 f198726i = new qy0("MULTIDEST_LEG_2", 2, "MULTIDEST_LEG_2");

    /* renamed from: j */
    public static final qy0 f198727j = new qy0("MULTIDEST_LEG_3", 3, "MULTIDEST_LEG_3");

    /* renamed from: k */
    public static final qy0 f198728k = new qy0("MULTIDEST_LEG_4", 4, "MULTIDEST_LEG_4");

    /* renamed from: l */
    public static final qy0 f198729l = new qy0("ONE_WAY", 5, "ONE_WAY");

    /* renamed from: m */
    public static final qy0 f198730m = new qy0("ROUNDTRIP_IN", 6, "ROUNDTRIP_IN");

    /* renamed from: n */
    public static final qy0 f198731n = new qy0("ROUNDTRIP_OUT", 7, "ROUNDTRIP_OUT");

    /* renamed from: o */
    public static final qy0 f198732o = new qy0("UNKNOWN__", 8, "UNKNOWN__");

    /* renamed from: p */
    public static final /* synthetic */ qy0[] f198733p;

    /* renamed from: q */
    public static final /* synthetic */ EnumEntries f198734q;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: FlightPage.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lmd0/qy0$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/qy0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lmd0/qy0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.qy0$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final qy0 m156478a(@NotNull String rawValue) {
            qy0 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<qy0> it = qy0.m156476b().iterator();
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
            qy0 qy0Var = next;
            return qy0Var == null ? qy0.f198732o : qy0Var;
        }

        public Companion() {
        }
    }

    static {
        qy0[] qy0VarArrM156475a = m156475a();
        f198733p = qy0VarArrM156475a;
        f198734q = EnumEntriesKt.m123683a(qy0VarArrM156475a);
        INSTANCE = new Companion(null);
        f198723f = new C46474g0("FlightPage", C41063f.m123530q("MULTIDEST_LEG_0", "MULTIDEST_LEG_1", "MULTIDEST_LEG_2", "MULTIDEST_LEG_3", "MULTIDEST_LEG_4", "ONE_WAY", "ROUNDTRIP_IN", "ROUNDTRIP_OUT"));
    }

    public qy0(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ qy0[] m156475a() {
        return new qy0[]{f198724g, f198725h, f198726i, f198727j, f198728k, f198729l, f198730m, f198731n, f198732o};
    }

    @NotNull
    /* renamed from: b */
    public static EnumEntries<qy0> m156476b() {
        return f198734q;
    }

    public static qy0 valueOf(String str) {
        return (qy0) Enum.valueOf(qy0.class, str);
    }

    public static qy0[] values() {
        return (qy0[]) f198733p.clone();
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
