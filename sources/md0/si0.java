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
/* compiled from: DiscoveryRecommendationInputContext.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\bj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0013"}, m122960d2 = {"Lmd0/si0;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "i", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "j", "k", "l", "m", "n", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class si0 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f200810f;

    /* renamed from: g */
    public static final si0 f200811g = new si0("DESTINATION", 0, "DESTINATION");

    /* renamed from: h */
    public static final si0 f200812h = new si0("DISPLAYED_IMAGE", 1, "DISPLAYED_IMAGE");

    /* renamed from: i */
    public static final si0 f200813i = new si0("ORDER", 2, "ORDER");

    /* renamed from: j */
    public static final si0 f200814j = new si0("PRODUCT", 3, "PRODUCT");

    /* renamed from: k */
    public static final si0 f200815k = new si0("RECENTLY_VIEWED_PRODUCT", 4, "RECENTLY_VIEWED_PRODUCT");

    /* renamed from: l */
    public static final si0 f200816l = new si0("RECENT_SEARCHES", 5, "RECENT_SEARCHES");

    /* renamed from: m */
    public static final si0 f200817m = new si0("USER_LOCATION", 6, "USER_LOCATION");

    /* renamed from: n */
    public static final si0 f200818n = new si0("UNKNOWN__", 7, "UNKNOWN__");

    /* renamed from: o */
    public static final /* synthetic */ si0[] f200819o;

    /* renamed from: p */
    public static final /* synthetic */ EnumEntries f200820p;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: DiscoveryRecommendationInputContext.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lmd0/si0$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/si0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lmd0/si0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.si0$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final si0 m158013a(@NotNull String rawValue) {
            si0 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<si0> it = si0.m158011b().iterator();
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
            si0 si0Var = next;
            return si0Var == null ? si0.f200818n : si0Var;
        }

        public Companion() {
        }
    }

    static {
        si0[] si0VarArrM158010a = m158010a();
        f200819o = si0VarArrM158010a;
        f200820p = EnumEntriesKt.m123683a(si0VarArrM158010a);
        INSTANCE = new Companion(null);
        f200810f = new C46474g0("DiscoveryRecommendationInputContext", C41063f.m123530q("DESTINATION", "DISPLAYED_IMAGE", "ORDER", "PRODUCT", "RECENTLY_VIEWED_PRODUCT", "RECENT_SEARCHES", "USER_LOCATION"));
    }

    public si0(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ si0[] m158010a() {
        return new si0[]{f200811g, f200812h, f200813i, f200814j, f200815k, f200816l, f200817m, f200818n};
    }

    @NotNull
    /* renamed from: b */
    public static EnumEntries<si0> m158011b() {
        return f200820p;
    }

    public static si0 valueOf(String str) {
        return (si0) Enum.valueOf(si0.class, str);
    }

    public static si0[] values() {
        return (si0[]) f200819o.clone();
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
