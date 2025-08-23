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
/* compiled from: PaymentEntryURN.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0014\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\bj\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015¨\u0006\u0016"}, m122960d2 = {"Lmd0/ao2;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "k", "m", "n", "o", "p", "q", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class ao2 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f187987f;

    /* renamed from: g */
    public static final ao2 f187988g = new ao2("PAYMENT_APPLE_PAY_COUNTRY_CODE", 0, "PAYMENT_APPLE_PAY_COUNTRY_CODE");

    /* renamed from: h */
    public static final ao2 f187989h = new ao2("PAYMENT_APPLE_PAY_EMAIL_ADDRESS", 1, "PAYMENT_APPLE_PAY_EMAIL_ADDRESS");

    /* renamed from: i */
    public static final ao2 f187990i = new ao2("PAYMENT_APPLE_PAY_FIRST_NAME", 2, "PAYMENT_APPLE_PAY_FIRST_NAME");

    /* renamed from: j */
    public static final ao2 f187991j = new ao2("PAYMENT_APPLE_PAY_LAST_NAME", 3, "PAYMENT_APPLE_PAY_LAST_NAME");

    /* renamed from: k */
    public static final ao2 f187992k = new ao2("PAYMENT_APPLE_PAY_PHONE_NUMBER", 4, "PAYMENT_APPLE_PAY_PHONE_NUMBER");

    /* renamed from: l */
    public static final ao2 f187993l = new ao2("PAYMENT_APPLE_PAY_POSTAL_CODE", 5, "PAYMENT_APPLE_PAY_POSTAL_CODE");

    /* renamed from: m */
    public static final ao2 f187994m = new ao2("PAYMENT_BILLING_ZIPCODE", 6, "PAYMENT_BILLING_ZIPCODE");

    /* renamed from: n */
    public static final ao2 f187995n = new ao2("PAYMENT_CONTACT_EMAIL", 7, "PAYMENT_CONTACT_EMAIL");

    /* renamed from: o */
    public static final ao2 f187996o = new ao2("PAYMENT_CONTACT_PHONE", 8, "PAYMENT_CONTACT_PHONE");

    /* renamed from: p */
    public static final ao2 f187997p = new ao2("UNKNOWN", 9, "UNKNOWN");

    /* renamed from: q */
    public static final ao2 f187998q = new ao2("UNKNOWN__", 10, "UNKNOWN__");

    /* renamed from: r */
    public static final /* synthetic */ ao2[] f187999r;

    /* renamed from: s */
    public static final /* synthetic */ EnumEntries f188000s;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: PaymentEntryURN.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/ao2$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/ao2;", "b", "(Ljava/lang/String;)Lmd0/ao2;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.ao2$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m147379a() {
            return ao2.f187987f;
        }

        @NotNull
        /* renamed from: b */
        public final ao2 m147380b(@NotNull String rawValue) {
            ao2 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<ao2> it = ao2.m147377i().iterator();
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
            ao2 ao2Var = next;
            return ao2Var == null ? ao2.f187998q : ao2Var;
        }

        public Companion() {
        }
    }

    static {
        ao2[] ao2VarArrM147375a = m147375a();
        f187999r = ao2VarArrM147375a;
        f188000s = EnumEntriesKt.m123683a(ao2VarArrM147375a);
        INSTANCE = new Companion(null);
        f187987f = new C46474g0("PaymentEntryURN", C41063f.m123530q("PAYMENT_APPLE_PAY_COUNTRY_CODE", "PAYMENT_APPLE_PAY_EMAIL_ADDRESS", "PAYMENT_APPLE_PAY_FIRST_NAME", "PAYMENT_APPLE_PAY_LAST_NAME", "PAYMENT_APPLE_PAY_PHONE_NUMBER", "PAYMENT_APPLE_PAY_POSTAL_CODE", "PAYMENT_BILLING_ZIPCODE", "PAYMENT_CONTACT_EMAIL", "PAYMENT_CONTACT_PHONE", "UNKNOWN"));
    }

    public ao2(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ ao2[] m147375a() {
        return new ao2[]{f187988g, f187989h, f187990i, f187991j, f187992k, f187993l, f187994m, f187995n, f187996o, f187997p, f187998q};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<ao2> m147377i() {
        return f188000s;
    }

    public static ao2 valueOf(String str) {
        return (ao2) Enum.valueOf(ao2.class, str);
    }

    public static ao2[] values() {
        return (ao2[]) f187999r.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
