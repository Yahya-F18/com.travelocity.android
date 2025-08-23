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
/* compiled from: PaymentMethodType.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0012\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\bj\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0014"}, m122960d2 = {"Lyd0/p0;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "k", "m", "n", "o", "network_productionRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: yd0.p0 */
/* loaded from: classes17.dex */
public final class EnumC85269p0 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f351858f;

    /* renamed from: g */
    public static final EnumC85269p0 f351859g = new EnumC85269p0("AFFIRM", 0, "AFFIRM");

    /* renamed from: h */
    public static final EnumC85269p0 f351860h = new EnumC85269p0("APPLE_PAY", 1, "APPLE_PAY");

    /* renamed from: i */
    public static final EnumC85269p0 f351861i = new EnumC85269p0("CREDIT_CARD", 2, "CREDIT_CARD");

    /* renamed from: j */
    public static final EnumC85269p0 f351862j = new EnumC85269p0("GIFT_CARD", 3, "GIFT_CARD");

    /* renamed from: k */
    public static final EnumC85269p0 f351863k = new EnumC85269p0("INVALID", 4, "INVALID");

    /* renamed from: l */
    public static final EnumC85269p0 f351864l = new EnumC85269p0("LOYALTY", 5, "LOYALTY");

    /* renamed from: m */
    public static final EnumC85269p0 f351865m = new EnumC85269p0("NAVER_PAY", 6, "NAVER_PAY");

    /* renamed from: n */
    public static final EnumC85269p0 f351866n = new EnumC85269p0("UNRECOGNIZED", 7, "UNRECOGNIZED");

    /* renamed from: o */
    public static final EnumC85269p0 f351867o = new EnumC85269p0("UNKNOWN__", 8, "UNKNOWN__");

    /* renamed from: p */
    public static final /* synthetic */ EnumC85269p0[] f351868p;

    /* renamed from: q */
    public static final /* synthetic */ EnumEntries f351869q;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: PaymentMethodType.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lyd0/p0$a;", "", "<init>", "()V", "", "rawValue", "Lyd0/p0;", "b", "(Ljava/lang/String;)Lyd0/p0;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "network_productionRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: yd0.p0$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m268027a() {
            return EnumC85269p0.f351858f;
        }

        @NotNull
        /* renamed from: b */
        public final EnumC85269p0 m268028b(@NotNull String rawValue) {
            EnumC85269p0 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<EnumC85269p0> it = EnumC85269p0.m268025i().iterator();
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
            EnumC85269p0 enumC85269p0 = next;
            return enumC85269p0 == null ? EnumC85269p0.f351867o : enumC85269p0;
        }

        public Companion() {
        }
    }

    static {
        EnumC85269p0[] enumC85269p0ArrM268023a = m268023a();
        f351868p = enumC85269p0ArrM268023a;
        f351869q = EnumEntriesKt.m123683a(enumC85269p0ArrM268023a);
        INSTANCE = new Companion(null);
        f351858f = new C46474g0("PaymentMethodType", C41063f.m123530q("AFFIRM", "APPLE_PAY", "CREDIT_CARD", "GIFT_CARD", "INVALID", "LOYALTY", "NAVER_PAY", "UNRECOGNIZED"));
    }

    public EnumC85269p0(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC85269p0[] m268023a() {
        return new EnumC85269p0[]{f351859g, f351860h, f351861i, f351862j, f351863k, f351864l, f351865m, f351866n, f351867o};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<EnumC85269p0> m268025i() {
        return f351869q;
    }

    public static EnumC85269p0 valueOf(String str) {
        return (EnumC85269p0) Enum.valueOf(EnumC85269p0.class, str);
    }

    public static EnumC85269p0[] values() {
        return (EnumC85269p0[]) f351868p.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
