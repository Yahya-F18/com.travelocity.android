package md0;

import com.expedia.cars.utils.ShoppingSearchCriteria;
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
/* compiled from: PaymentType.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0013\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\bj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014¨\u0006\u0015"}, m122960d2 = {"Lmd0/tq2;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "i", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "j", "k", "l", "m", "n", "o", "p", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class tq2 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f201710f;

    /* renamed from: g */
    public static final tq2 f201711g = new tq2("COUPON_ELIGIBLE", 0, "COUPON_ELIGIBLE");

    /* renamed from: h */
    public static final tq2 f201712h = new tq2(ShoppingSearchCriteria.VALUE_FREE_CANCELLATION, 1, ShoppingSearchCriteria.VALUE_FREE_CANCELLATION);

    /* renamed from: i */
    public static final tq2 f201713i = new tq2("GIFT_CARD", 2, "GIFT_CARD");

    /* renamed from: j */
    public static final tq2 f201714j = new tq2("PAY_LATER", 3, "PAY_LATER");

    /* renamed from: k */
    public static final tq2 f201715k = new tq2("PAY_LATER_WITH_DEPOSIT", 4, "PAY_LATER_WITH_DEPOSIT");

    /* renamed from: l */
    public static final tq2 f201716l = new tq2("PAY_WITH_AFFIRM", 5, "PAY_WITH_AFFIRM");

    /* renamed from: m */
    public static final tq2 f201717m = new tq2("PAY_WITH_AFTERPAY", 6, "PAY_WITH_AFTERPAY");

    /* renamed from: n */
    public static final tq2 f201718n = new tq2("PAY_WITH_KLARNA", 7, "PAY_WITH_KLARNA");

    /* renamed from: o */
    public static final tq2 f201719o = new tq2("PAY_WITHOUT_CREDITCARD", 8, "PAY_WITHOUT_CREDITCARD");

    /* renamed from: p */
    public static final tq2 f201720p = new tq2("UNKNOWN__", 9, "UNKNOWN__");

    /* renamed from: q */
    public static final /* synthetic */ tq2[] f201721q;

    /* renamed from: r */
    public static final /* synthetic */ EnumEntries f201722r;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: PaymentType.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lmd0/tq2$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/tq2;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lmd0/tq2;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.tq2$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final tq2 m158729a(@NotNull String rawValue) {
            tq2 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<tq2> it = tq2.m158727b().iterator();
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
            tq2 tq2Var = next;
            return tq2Var == null ? tq2.f201720p : tq2Var;
        }

        public Companion() {
        }
    }

    static {
        tq2[] tq2VarArrM158726a = m158726a();
        f201721q = tq2VarArrM158726a;
        f201722r = EnumEntriesKt.m123683a(tq2VarArrM158726a);
        INSTANCE = new Companion(null);
        f201710f = new C46474g0("PaymentType", C41063f.m123530q("COUPON_ELIGIBLE", ShoppingSearchCriteria.VALUE_FREE_CANCELLATION, "GIFT_CARD", "PAY_LATER", "PAY_LATER_WITH_DEPOSIT", "PAY_WITH_AFFIRM", "PAY_WITH_AFTERPAY", "PAY_WITH_KLARNA", "PAY_WITHOUT_CREDITCARD"));
    }

    public tq2(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ tq2[] m158726a() {
        return new tq2[]{f201711g, f201712h, f201713i, f201714j, f201715k, f201716l, f201717m, f201718n, f201719o, f201720p};
    }

    @NotNull
    /* renamed from: b */
    public static EnumEntries<tq2> m158727b() {
        return f201722r;
    }

    public static tq2 valueOf(String str) {
        return (tq2) Enum.valueOf(tq2.class, str);
    }

    public static tq2[] values() {
        return (tq2[]) f201721q.clone();
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
