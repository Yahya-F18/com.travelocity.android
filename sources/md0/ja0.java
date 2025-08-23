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
/* compiled from: CreditCardScreen.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0014\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\bj\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015¨\u0006\u0016"}, m122960d2 = {"Lmd0/ja0;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "k", "m", "n", "o", "p", "q", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class ja0 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f193521f;

    /* renamed from: g */
    public static final ja0 f193522g = new ja0("APPLICATION_FORM", 0, "APPLICATION_FORM");

    /* renamed from: h */
    public static final ja0 f193523h = new ja0("ERROR", 1, "ERROR");

    /* renamed from: i */
    public static final ja0 f193524i = new ja0("FRAUD_OTP_GENERATE", 2, "FRAUD_OTP_GENERATE");

    /* renamed from: j */
    public static final ja0 f193525j = new ja0("FRAUD_OTP_VERIFY", 3, "FRAUD_OTP_VERIFY");

    /* renamed from: k */
    public static final ja0 f193526k = new ja0("OFFER", 4, "OFFER");

    /* renamed from: l */
    public static final ja0 f193527l = new ja0("ORIGIN", 5, "ORIGIN");

    /* renamed from: m */
    public static final ja0 f193528m = new ja0("PREFILL_CONFIRM_YOUR_IDENTITY", 6, "PREFILL_CONFIRM_YOUR_IDENTITY");

    /* renamed from: n */
    public static final ja0 f193529n = new ja0("TERMS_AND_CONDITIONS", 7, "TERMS_AND_CONDITIONS");

    /* renamed from: o */
    public static final ja0 f193530o = new ja0("THANK_YOU_APPROVED", 8, "THANK_YOU_APPROVED");

    /* renamed from: p */
    public static final ja0 f193531p = new ja0("THANK_YOU_PENDING", 9, "THANK_YOU_PENDING");

    /* renamed from: q */
    public static final ja0 f193532q = new ja0("UNKNOWN__", 10, "UNKNOWN__");

    /* renamed from: r */
    public static final /* synthetic */ ja0[] f193533r;

    /* renamed from: s */
    public static final /* synthetic */ EnumEntries f193534s;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: CreditCardScreen.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/ja0$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/ja0;", "b", "(Ljava/lang/String;)Lmd0/ja0;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.ja0$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m152051a() {
            return ja0.f193521f;
        }

        @NotNull
        /* renamed from: b */
        public final ja0 m152052b(@NotNull String rawValue) {
            ja0 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<ja0> it = ja0.m152049i().iterator();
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
            ja0 ja0Var = next;
            return ja0Var == null ? ja0.f193532q : ja0Var;
        }

        public Companion() {
        }
    }

    static {
        ja0[] ja0VarArrM152047a = m152047a();
        f193533r = ja0VarArrM152047a;
        f193534s = EnumEntriesKt.m123683a(ja0VarArrM152047a);
        INSTANCE = new Companion(null);
        f193521f = new C46474g0("CreditCardScreen", C41063f.m123530q("APPLICATION_FORM", "ERROR", "FRAUD_OTP_GENERATE", "FRAUD_OTP_VERIFY", "OFFER", "ORIGIN", "PREFILL_CONFIRM_YOUR_IDENTITY", "TERMS_AND_CONDITIONS", "THANK_YOU_APPROVED", "THANK_YOU_PENDING"));
    }

    public ja0(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ ja0[] m152047a() {
        return new ja0[]{f193522g, f193523h, f193524i, f193525j, f193526k, f193527l, f193528m, f193529n, f193530o, f193531p, f193532q};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<ja0> m152049i() {
        return f193534s;
    }

    public static ja0 valueOf(String str) {
        return (ja0) Enum.valueOf(ja0.class, str);
    }

    public static ja0[] values() {
        return (ja0[]) f193533r.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
