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
/* compiled from: NotificationInModuleModuleName.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\bj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, m122960d2 = {"Lmd0/ve2;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "i", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "j", "k", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class ve2 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f204700f;

    /* renamed from: g */
    public static final ve2 f204701g = new ve2("COMMON_PAYMENT_MODULE", 0, "COMMON_PAYMENT_MODULE");

    /* renamed from: h */
    public static final ve2 f204702h = new ve2("COUPON_MODULE", 1, "COUPON_MODULE");

    /* renamed from: i */
    public static final ve2 f204703i = new ve2("LOYALTY_BURN_MODULE", 2, "LOYALTY_BURN_MODULE");

    /* renamed from: j */
    public static final ve2 f204704j = new ve2("PROMOTION_CHANGED_MODULE", 3, "PROMOTION_CHANGED_MODULE");

    /* renamed from: k */
    public static final ve2 f204705k = new ve2("UNKNOWN__", 4, "UNKNOWN__");

    /* renamed from: l */
    public static final /* synthetic */ ve2[] f204706l;

    /* renamed from: m */
    public static final /* synthetic */ EnumEntries f204707m;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: NotificationInModuleModuleName.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lmd0/ve2$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/ve2;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lmd0/ve2;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.ve2$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final ve2 m161138a(@NotNull String rawValue) {
            ve2 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<ve2> it = ve2.m161136b().iterator();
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
            ve2 ve2Var = next;
            return ve2Var == null ? ve2.f204705k : ve2Var;
        }

        public Companion() {
        }
    }

    static {
        ve2[] ve2VarArrM161135a = m161135a();
        f204706l = ve2VarArrM161135a;
        f204707m = EnumEntriesKt.m123683a(ve2VarArrM161135a);
        INSTANCE = new Companion(null);
        f204700f = new C46474g0("NotificationInModuleModuleName", C41063f.m123530q("COMMON_PAYMENT_MODULE", "COUPON_MODULE", "LOYALTY_BURN_MODULE", "PROMOTION_CHANGED_MODULE"));
    }

    public ve2(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ ve2[] m161135a() {
        return new ve2[]{f204701g, f204702h, f204703i, f204704j, f204705k};
    }

    @NotNull
    /* renamed from: b */
    public static EnumEntries<ve2> m161136b() {
        return f204707m;
    }

    public static ve2 valueOf(String str) {
        return (ve2) Enum.valueOf(ve2.class, str);
    }

    public static ve2[] values() {
        return (ve2[]) f204706l.clone();
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
