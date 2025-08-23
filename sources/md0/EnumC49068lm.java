package md0;

import com.expedia.flights.results.oneKeyLoyalty.presentation.view.OneKeyLoyaltyFragment;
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
/* compiled from: AuthenticationFlowVariant.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\bj\u0002\b\u0011¨\u0006\u0012"}, m122960d2 = {"Lmd0/lm;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "k", "m", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.lm */
/* loaded from: classes17.dex */
public final class EnumC49068lm {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f195081f;

    /* renamed from: g */
    public static final EnumC49068lm f195082g = new EnumC49068lm(OneKeyLoyaltyFragment.DEFAULT, 0, OneKeyLoyaltyFragment.DEFAULT);

    /* renamed from: h */
    public static final EnumC49068lm f195083h = new EnumC49068lm("EMAIL_OTP_DEFAULT", 1, "EMAIL_OTP_DEFAULT");

    /* renamed from: i */
    public static final EnumC49068lm f195084i = new EnumC49068lm("EMAIL_OTP_WITH_PHONE_AUTH", 2, "EMAIL_OTP_WITH_PHONE_AUTH");

    /* renamed from: j */
    public static final EnumC49068lm f195085j = new EnumC49068lm("PASSWORD_DEFAULT", 3, "PASSWORD_DEFAULT");

    /* renamed from: k */
    public static final EnumC49068lm f195086k = new EnumC49068lm("PASSWORD_WITH_PHONE_AUTH", 4, "PASSWORD_WITH_PHONE_AUTH");

    /* renamed from: l */
    public static final EnumC49068lm f195087l = new EnumC49068lm("SMS_OTP_DEFAULT", 5, "SMS_OTP_DEFAULT");

    /* renamed from: m */
    public static final EnumC49068lm f195088m = new EnumC49068lm("UNKNOWN__", 6, "UNKNOWN__");

    /* renamed from: n */
    public static final /* synthetic */ EnumC49068lm[] f195089n;

    /* renamed from: o */
    public static final /* synthetic */ EnumEntries f195090o;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: AuthenticationFlowVariant.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/lm$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/lm;", "b", "(Ljava/lang/String;)Lmd0/lm;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.lm$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m153336a() {
            return EnumC49068lm.f195081f;
        }

        @NotNull
        /* renamed from: b */
        public final EnumC49068lm m153337b(@NotNull String rawValue) {
            EnumC49068lm next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<EnumC49068lm> it = EnumC49068lm.m153334i().iterator();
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
            EnumC49068lm enumC49068lm = next;
            return enumC49068lm == null ? EnumC49068lm.f195088m : enumC49068lm;
        }

        public Companion() {
        }
    }

    static {
        EnumC49068lm[] enumC49068lmArrM153332a = m153332a();
        f195089n = enumC49068lmArrM153332a;
        f195090o = EnumEntriesKt.m123683a(enumC49068lmArrM153332a);
        INSTANCE = new Companion(null);
        f195081f = new C46474g0("AuthenticationFlowVariant", C41063f.m123530q(OneKeyLoyaltyFragment.DEFAULT, "EMAIL_OTP_DEFAULT", "EMAIL_OTP_WITH_PHONE_AUTH", "PASSWORD_DEFAULT", "PASSWORD_WITH_PHONE_AUTH", "SMS_OTP_DEFAULT"));
    }

    public EnumC49068lm(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC49068lm[] m153332a() {
        return new EnumC49068lm[]{f195082g, f195083h, f195084i, f195085j, f195086k, f195087l, f195088m};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<EnumC49068lm> m153334i() {
        return f195090o;
    }

    public static EnumC49068lm valueOf(String str) {
        return (EnumC49068lm) Enum.valueOf(EnumC49068lm.class, str);
    }

    public static EnumC49068lm[] values() {
        return (EnumC49068lm[]) f195089n.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
