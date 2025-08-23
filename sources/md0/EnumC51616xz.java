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
/* compiled from: CheckinValidityWithReason.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0014\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\bj\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015¨\u0006\u0016"}, m122960d2 = {"Lmd0/xz;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "k", "m", "n", "o", "p", "q", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.xz */
/* loaded from: classes17.dex */
public final class EnumC51616xz {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f206441f;

    /* renamed from: g */
    public static final EnumC51616xz f206442g = new EnumC51616xz("INVALID", 0, "INVALID");

    /* renamed from: h */
    public static final EnumC51616xz f206443h = new EnumC51616xz("INVALID_DUE_TO_BEING_IN_PAST", 1, "INVALID_DUE_TO_BEING_IN_PAST");

    /* renamed from: i */
    public static final EnumC51616xz f206444i = new EnumC51616xz("INVALID_DUE_TO_CHANGEOVER_EXCLUSION", 2, "INVALID_DUE_TO_CHANGEOVER_EXCLUSION");

    /* renamed from: j */
    public static final EnumC51616xz f206445j = new EnumC51616xz("INVALID_DUE_TO_MAX_FUTURE_BOOKING", 3, "INVALID_DUE_TO_MAX_FUTURE_BOOKING");

    /* renamed from: k */
    public static final EnumC51616xz f206446k = new EnumC51616xz("INVALID_DUE_TO_MIN_PRIOR_NOTIFICATION", 4, "INVALID_DUE_TO_MIN_PRIOR_NOTIFICATION");

    /* renamed from: l */
    public static final EnumC51616xz f206447l = new EnumC51616xz("INVALID_DUE_TO_MIN_STAY_NOT_ACHIEVABLE", 5, "INVALID_DUE_TO_MIN_STAY_NOT_ACHIEVABLE");

    /* renamed from: m */
    public static final EnumC51616xz f206448m = new EnumC51616xz("INVALID_DUE_TO_NON_CHANGEOVER_DAY_OF_WEEK", 6, "INVALID_DUE_TO_NON_CHANGEOVER_DAY_OF_WEEK");

    /* renamed from: n */
    public static final EnumC51616xz f206449n = new EnumC51616xz("INVALID_DUE_TO_NOT_AVAILABLE", 7, "INVALID_DUE_TO_NOT_AVAILABLE");

    /* renamed from: o */
    public static final EnumC51616xz f206450o = new EnumC51616xz("INVALID_DUE_TO_NO_VALID_CHECKOUT_WITHIN_CONSTRAINTS", 8, "INVALID_DUE_TO_NO_VALID_CHECKOUT_WITHIN_CONSTRAINTS");

    /* renamed from: p */
    public static final EnumC51616xz f206451p = new EnumC51616xz("VALID", 9, "VALID");

    /* renamed from: q */
    public static final EnumC51616xz f206452q = new EnumC51616xz("UNKNOWN__", 10, "UNKNOWN__");

    /* renamed from: r */
    public static final /* synthetic */ EnumC51616xz[] f206453r;

    /* renamed from: s */
    public static final /* synthetic */ EnumEntries f206454s;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: CheckinValidityWithReason.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/xz$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/xz;", "b", "(Ljava/lang/String;)Lmd0/xz;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.xz$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m162566a() {
            return EnumC51616xz.f206441f;
        }

        @NotNull
        /* renamed from: b */
        public final EnumC51616xz m162567b(@NotNull String rawValue) {
            EnumC51616xz next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<EnumC51616xz> it = EnumC51616xz.m162564i().iterator();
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
            EnumC51616xz enumC51616xz = next;
            return enumC51616xz == null ? EnumC51616xz.f206452q : enumC51616xz;
        }

        public Companion() {
        }
    }

    static {
        EnumC51616xz[] enumC51616xzArrM162562a = m162562a();
        f206453r = enumC51616xzArrM162562a;
        f206454s = EnumEntriesKt.m123683a(enumC51616xzArrM162562a);
        INSTANCE = new Companion(null);
        f206441f = new C46474g0("CheckinValidityWithReason", C41063f.m123530q("INVALID", "INVALID_DUE_TO_BEING_IN_PAST", "INVALID_DUE_TO_CHANGEOVER_EXCLUSION", "INVALID_DUE_TO_MAX_FUTURE_BOOKING", "INVALID_DUE_TO_MIN_PRIOR_NOTIFICATION", "INVALID_DUE_TO_MIN_STAY_NOT_ACHIEVABLE", "INVALID_DUE_TO_NON_CHANGEOVER_DAY_OF_WEEK", "INVALID_DUE_TO_NOT_AVAILABLE", "INVALID_DUE_TO_NO_VALID_CHECKOUT_WITHIN_CONSTRAINTS", "VALID"));
    }

    public EnumC51616xz(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC51616xz[] m162562a() {
        return new EnumC51616xz[]{f206442g, f206443h, f206444i, f206445j, f206446k, f206447l, f206448m, f206449n, f206450o, f206451p, f206452q};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<EnumC51616xz> m162564i() {
        return f206454s;
    }

    public static EnumC51616xz valueOf(String str) {
        return (EnumC51616xz) Enum.valueOf(EnumC51616xz.class, str);
    }

    public static EnumC51616xz[] values() {
        return (EnumC51616xz[]) f206453r.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
