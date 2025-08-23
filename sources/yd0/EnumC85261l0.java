package yd0;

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
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0014\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\bj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015¨\u0006\u0016"}, m122960d2 = {"Lyd0/l0;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "i", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "j", "k", "l", "m", "n", "o", "p", "q", "network_productionRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: yd0.l0 */
/* loaded from: classes17.dex */
public final class EnumC85261l0 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f351800f;

    /* renamed from: g */
    public static final EnumC85261l0 f351801g = new EnumC85261l0("PAYMENT_APPLE_PAY_COUNTRY_CODE", 0, "PAYMENT_APPLE_PAY_COUNTRY_CODE");

    /* renamed from: h */
    public static final EnumC85261l0 f351802h = new EnumC85261l0("PAYMENT_APPLE_PAY_EMAIL_ADDRESS", 1, "PAYMENT_APPLE_PAY_EMAIL_ADDRESS");

    /* renamed from: i */
    public static final EnumC85261l0 f351803i = new EnumC85261l0("PAYMENT_APPLE_PAY_FIRST_NAME", 2, "PAYMENT_APPLE_PAY_FIRST_NAME");

    /* renamed from: j */
    public static final EnumC85261l0 f351804j = new EnumC85261l0("PAYMENT_APPLE_PAY_LAST_NAME", 3, "PAYMENT_APPLE_PAY_LAST_NAME");

    /* renamed from: k */
    public static final EnumC85261l0 f351805k = new EnumC85261l0("PAYMENT_APPLE_PAY_PHONE_NUMBER", 4, "PAYMENT_APPLE_PAY_PHONE_NUMBER");

    /* renamed from: l */
    public static final EnumC85261l0 f351806l = new EnumC85261l0("PAYMENT_APPLE_PAY_POSTAL_CODE", 5, "PAYMENT_APPLE_PAY_POSTAL_CODE");

    /* renamed from: m */
    public static final EnumC85261l0 f351807m = new EnumC85261l0("PAYMENT_BILLING_ZIPCODE", 6, "PAYMENT_BILLING_ZIPCODE");

    /* renamed from: n */
    public static final EnumC85261l0 f351808n = new EnumC85261l0("PAYMENT_CONTACT_EMAIL", 7, "PAYMENT_CONTACT_EMAIL");

    /* renamed from: o */
    public static final EnumC85261l0 f351809o = new EnumC85261l0("PAYMENT_CONTACT_PHONE", 8, "PAYMENT_CONTACT_PHONE");

    /* renamed from: p */
    public static final EnumC85261l0 f351810p = new EnumC85261l0("UNKNOWN", 9, "UNKNOWN");

    /* renamed from: q */
    public static final EnumC85261l0 f351811q = new EnumC85261l0("UNKNOWN__", 10, "UNKNOWN__");

    /* renamed from: r */
    public static final /* synthetic */ EnumC85261l0[] f351812r;

    /* renamed from: s */
    public static final /* synthetic */ EnumEntries f351813s;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: PaymentEntryURN.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lyd0/l0$a;", "", "<init>", "()V", "", "rawValue", "Lyd0/l0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lyd0/l0;", "network_productionRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: yd0.l0$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final EnumC85261l0 m267997a(@NotNull String rawValue) {
            EnumC85261l0 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<EnumC85261l0> it = EnumC85261l0.m267995b().iterator();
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
            EnumC85261l0 enumC85261l0 = next;
            return enumC85261l0 == null ? EnumC85261l0.f351811q : enumC85261l0;
        }

        public Companion() {
        }
    }

    static {
        EnumC85261l0[] enumC85261l0ArrM267994a = m267994a();
        f351812r = enumC85261l0ArrM267994a;
        f351813s = EnumEntriesKt.m123683a(enumC85261l0ArrM267994a);
        INSTANCE = new Companion(null);
        f351800f = new C46474g0("PaymentEntryURN", C41063f.m123530q("PAYMENT_APPLE_PAY_COUNTRY_CODE", "PAYMENT_APPLE_PAY_EMAIL_ADDRESS", "PAYMENT_APPLE_PAY_FIRST_NAME", "PAYMENT_APPLE_PAY_LAST_NAME", "PAYMENT_APPLE_PAY_PHONE_NUMBER", "PAYMENT_APPLE_PAY_POSTAL_CODE", "PAYMENT_BILLING_ZIPCODE", "PAYMENT_CONTACT_EMAIL", "PAYMENT_CONTACT_PHONE", "UNKNOWN"));
    }

    public EnumC85261l0(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC85261l0[] m267994a() {
        return new EnumC85261l0[]{f351801g, f351802h, f351803i, f351804j, f351805k, f351806l, f351807m, f351808n, f351809o, f351810p, f351811q};
    }

    @NotNull
    /* renamed from: b */
    public static EnumEntries<EnumC85261l0> m267995b() {
        return f351813s;
    }

    public static EnumC85261l0 valueOf(String str) {
        return (EnumC85261l0) Enum.valueOf(EnumC85261l0.class, str);
    }

    public static EnumC85261l0[] values() {
        return (EnumC85261l0[]) f351812r.clone();
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
