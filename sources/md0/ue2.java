package md0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import io.ably.lib.transport.Defaults;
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
/* compiled from: NotificationInModuleMessageName.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b \b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\bj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!¨\u0006\""}, m122960d2 = {"Lmd0/ue2;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "i", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "j", "k", "l", "m", "n", "o", "p", "q", "r", "s", "t", "u", Defaults.ABLY_VERSION_PARAM, "w", "x", "y", "z", "A", "B", "C", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class ue2 {

    /* renamed from: D */
    public static final /* synthetic */ ue2[] f202171D;

    /* renamed from: E */
    public static final /* synthetic */ EnumEntries f202172E;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f202174f;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* renamed from: g */
    public static final ue2 f202175g = new ue2("COUPON_REMOVAL_FAILED_MESSAGE", 0, "COUPON_REMOVAL_FAILED_MESSAGE");

    /* renamed from: h */
    public static final ue2 f202176h = new ue2("CPM_CC_ON_FILE_MESSAGE", 1, "CPM_CC_ON_FILE_MESSAGE");

    /* renamed from: i */
    public static final ue2 f202177i = new ue2("CPM_CC_ON_FILE_MESSAGE_CAR", 2, "CPM_CC_ON_FILE_MESSAGE_CAR");

    /* renamed from: j */
    public static final ue2 f202178j = new ue2("CPM_CC_ON_FILE_ONLY_INSURANCE_PAYMENT_MESSAGE", 3, "CPM_CC_ON_FILE_ONLY_INSURANCE_PAYMENT_MESSAGE");

    /* renamed from: k */
    public static final ue2 f202179k = new ue2("CPM_NO_PAYMENT_DUE_MESSAGE", 4, "CPM_NO_PAYMENT_DUE_MESSAGE");

    /* renamed from: l */
    public static final ue2 f202180l = new ue2("CPM_NO_PAYMENT_DUE_MESSAGE_CAR", 5, "CPM_NO_PAYMENT_DUE_MESSAGE_CAR");

    /* renamed from: m */
    public static final ue2 f202181m = new ue2("CPM_ONLY_INSURANCE_PAYMENT_DUE_MESSAGE", 6, "CPM_ONLY_INSURANCE_PAYMENT_DUE_MESSAGE");

    /* renamed from: n */
    public static final ue2 f202182n = new ue2("OKC_ADD_FAILED_MESSAGE", 7, "OKC_ADD_FAILED_MESSAGE");

    /* renamed from: o */
    public static final ue2 f202183o = new ue2("OKC_REMOVAL_FAILED_MESSAGE", 8, "OKC_REMOVAL_FAILED_MESSAGE");

    /* renamed from: p */
    public static final ue2 f202184p = new ue2("PAY_NOW_CC_ON_FILE_GIFT_CARD_COUPON_TOTAL_AMOUNT", 9, "PAY_NOW_CC_ON_FILE_GIFT_CARD_COUPON_TOTAL_AMOUNT");

    /* renamed from: q */
    public static final ue2 f202185q = new ue2("PAY_NOW_CC_ON_FILE_GIFT_CARD_TOTAL_AMOUNT", 10, "PAY_NOW_CC_ON_FILE_GIFT_CARD_TOTAL_AMOUNT");

    /* renamed from: r */
    public static final ue2 f202186r = new ue2("PAY_NOW_CC_ON_FILE_OKC_COUPON_TOTAL_AMOUNT", 11, "PAY_NOW_CC_ON_FILE_OKC_COUPON_TOTAL_AMOUNT");

    /* renamed from: s */
    public static final ue2 f202187s = new ue2("PAY_NOW_CC_ON_FILE_OKC_GIFT_CARD_COUPON_TOTAL_AMOUNT", 12, "PAY_NOW_CC_ON_FILE_OKC_GIFT_CARD_COUPON_TOTAL_AMOUNT");

    /* renamed from: t */
    public static final ue2 f202188t = new ue2("PAY_NOW_CC_ON_FILE_OKC_GIFT_CARD_TOTAL_AMOUNT", 13, "PAY_NOW_CC_ON_FILE_OKC_GIFT_CARD_TOTAL_AMOUNT");

    /* renamed from: u */
    public static final ue2 f202189u = new ue2("PAY_NOW_CC_ON_FILE_OKC_TOTAL_AMOUNT", 14, "PAY_NOW_CC_ON_FILE_OKC_TOTAL_AMOUNT");

    /* renamed from: v */
    public static final ue2 f202190v = new ue2("PAY_NOW_GIFT_CARD_COUPON_TOTAL_AMOUNT", 15, "PAY_NOW_GIFT_CARD_COUPON_TOTAL_AMOUNT");

    /* renamed from: w */
    public static final ue2 f202191w = new ue2("PAY_NOW_GIFT_CARD_TOTAL_AMOUNT", 16, "PAY_NOW_GIFT_CARD_TOTAL_AMOUNT");

    /* renamed from: x */
    public static final ue2 f202192x = new ue2("PAY_NOW_OKC_COUPON_TOTAL_AMOUNT", 17, "PAY_NOW_OKC_COUPON_TOTAL_AMOUNT");

    /* renamed from: y */
    public static final ue2 f202193y = new ue2("PAY_NOW_OKC_GIFT_CARD_COUPON_TOTAL_AMOUNT", 18, "PAY_NOW_OKC_GIFT_CARD_COUPON_TOTAL_AMOUNT");

    /* renamed from: z */
    public static final ue2 f202194z = new ue2("PAY_NOW_OKC_GIFT_CARD_TOTAL_AMOUNT", 19, "PAY_NOW_OKC_GIFT_CARD_TOTAL_AMOUNT");

    /* renamed from: A */
    public static final ue2 f202168A = new ue2("PAY_NOW_OKC_TOTAL_AMOUNT", 20, "PAY_NOW_OKC_TOTAL_AMOUNT");

    /* renamed from: B */
    public static final ue2 f202169B = new ue2("PROMOTION_CHANGED_MESSAGE", 21, "PROMOTION_CHANGED_MESSAGE");

    /* renamed from: C */
    public static final ue2 f202170C = new ue2("UNKNOWN__", 22, "UNKNOWN__");

    /* compiled from: NotificationInModuleMessageName.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lmd0/ue2$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/ue2;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lmd0/ue2;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.ue2$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final ue2 m159122a(@NotNull String rawValue) {
            ue2 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<ue2> it = ue2.m159120b().iterator();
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
            ue2 ue2Var = next;
            return ue2Var == null ? ue2.f202170C : ue2Var;
        }

        public Companion() {
        }
    }

    static {
        ue2[] ue2VarArrM159119a = m159119a();
        f202171D = ue2VarArrM159119a;
        f202172E = EnumEntriesKt.m123683a(ue2VarArrM159119a);
        INSTANCE = new Companion(null);
        f202174f = new C46474g0("NotificationInModuleMessageName", C41063f.m123530q("COUPON_REMOVAL_FAILED_MESSAGE", "CPM_CC_ON_FILE_MESSAGE", "CPM_CC_ON_FILE_MESSAGE_CAR", "CPM_CC_ON_FILE_ONLY_INSURANCE_PAYMENT_MESSAGE", "CPM_NO_PAYMENT_DUE_MESSAGE", "CPM_NO_PAYMENT_DUE_MESSAGE_CAR", "CPM_ONLY_INSURANCE_PAYMENT_DUE_MESSAGE", "OKC_ADD_FAILED_MESSAGE", "OKC_REMOVAL_FAILED_MESSAGE", "PAY_NOW_CC_ON_FILE_GIFT_CARD_COUPON_TOTAL_AMOUNT", "PAY_NOW_CC_ON_FILE_GIFT_CARD_TOTAL_AMOUNT", "PAY_NOW_CC_ON_FILE_OKC_COUPON_TOTAL_AMOUNT", "PAY_NOW_CC_ON_FILE_OKC_GIFT_CARD_COUPON_TOTAL_AMOUNT", "PAY_NOW_CC_ON_FILE_OKC_GIFT_CARD_TOTAL_AMOUNT", "PAY_NOW_CC_ON_FILE_OKC_TOTAL_AMOUNT", "PAY_NOW_GIFT_CARD_COUPON_TOTAL_AMOUNT", "PAY_NOW_GIFT_CARD_TOTAL_AMOUNT", "PAY_NOW_OKC_COUPON_TOTAL_AMOUNT", "PAY_NOW_OKC_GIFT_CARD_COUPON_TOTAL_AMOUNT", "PAY_NOW_OKC_GIFT_CARD_TOTAL_AMOUNT", "PAY_NOW_OKC_TOTAL_AMOUNT", "PROMOTION_CHANGED_MESSAGE"));
    }

    public ue2(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ ue2[] m159119a() {
        return new ue2[]{f202175g, f202176h, f202177i, f202178j, f202179k, f202180l, f202181m, f202182n, f202183o, f202184p, f202185q, f202186r, f202187s, f202188t, f202189u, f202190v, f202191w, f202192x, f202193y, f202194z, f202168A, f202169B, f202170C};
    }

    @NotNull
    /* renamed from: b */
    public static EnumEntries<ue2> m159120b() {
        return f202172E;
    }

    public static ue2 valueOf(String str) {
        return (ue2) Enum.valueOf(ue2.class, str);
    }

    public static ue2[] values() {
        return (ue2[]) f202171D.clone();
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
