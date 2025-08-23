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
/* compiled from: PaymentMethodType.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0015\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\bj\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016¨\u0006\u0017"}, m122960d2 = {"Lmd0/mp2;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "k", "m", "n", "o", "p", "q", "r", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class mp2 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f195865f;

    /* renamed from: g */
    public static final mp2 f195866g = new mp2("ADYEN", 0, "ADYEN");

    /* renamed from: h */
    public static final mp2 f195867h = new mp2("AFFIRM", 1, "AFFIRM");

    /* renamed from: i */
    public static final mp2 f195868i = new mp2("APPLE_PAY", 2, "APPLE_PAY");

    /* renamed from: j */
    public static final mp2 f195869j = new mp2("CREDIT_CARD", 3, "CREDIT_CARD");

    /* renamed from: k */
    public static final mp2 f195870k = new mp2("GIFT_CARD", 4, "GIFT_CARD");

    /* renamed from: l */
    public static final mp2 f195871l = new mp2("INVALID", 5, "INVALID");

    /* renamed from: m */
    public static final mp2 f195872m = new mp2("LOYALTY", 6, "LOYALTY");

    /* renamed from: n */
    public static final mp2 f195873n = new mp2("NAVER_PAY", 7, "NAVER_PAY");

    /* renamed from: o */
    public static final mp2 f195874o = new mp2("PAYPAL", 8, "PAYPAL");

    /* renamed from: p */
    public static final mp2 f195875p = new mp2("UNRECOGNIZED", 9, "UNRECOGNIZED");

    /* renamed from: q */
    public static final mp2 f195876q = new mp2("BRAINTREE", 10, "BRAINTREE");

    /* renamed from: r */
    public static final mp2 f195877r = new mp2("UNKNOWN__", 11, "UNKNOWN__");

    /* renamed from: s */
    public static final /* synthetic */ mp2[] f195878s;

    /* renamed from: t */
    public static final /* synthetic */ EnumEntries f195879t;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: PaymentMethodType.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/mp2$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/mp2;", "b", "(Ljava/lang/String;)Lmd0/mp2;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.mp2$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m153972a() {
            return mp2.f195865f;
        }

        @NotNull
        /* renamed from: b */
        public final mp2 m153973b(@NotNull String rawValue) {
            mp2 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<mp2> it = mp2.m153970i().iterator();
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
            mp2 mp2Var = next;
            return mp2Var == null ? mp2.f195877r : mp2Var;
        }

        public Companion() {
        }
    }

    static {
        mp2[] mp2VarArrM153968a = m153968a();
        f195878s = mp2VarArrM153968a;
        f195879t = EnumEntriesKt.m123683a(mp2VarArrM153968a);
        INSTANCE = new Companion(null);
        f195865f = new C46474g0("PaymentMethodType", C41063f.m123530q("ADYEN", "AFFIRM", "APPLE_PAY", "CREDIT_CARD", "GIFT_CARD", "INVALID", "LOYALTY", "NAVER_PAY", "PAYPAL", "UNRECOGNIZED", "BRAINTREE"));
    }

    public mp2(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ mp2[] m153968a() {
        return new mp2[]{f195866g, f195867h, f195868i, f195869j, f195870k, f195871l, f195872m, f195873n, f195874o, f195875p, f195876q, f195877r};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<mp2> m153970i() {
        return f195879t;
    }

    public static mp2 valueOf(String str) {
        return (mp2) Enum.valueOf(mp2.class, str);
    }

    public static mp2[] values() {
        return (mp2[]) f195878s.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
