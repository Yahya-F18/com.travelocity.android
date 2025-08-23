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
/* compiled from: CarActionType.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b/\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\bj\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.j\u0002\b/j\u0002\b0¨\u00061"}, m122960d2 = {"Lmd0/bv;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "k", "m", "n", "o", "p", "q", "r", "s", "t", "u", Defaults.ABLY_VERSION_PARAM, "w", "x", "y", "z", "A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.bv */
/* loaded from: classes17.dex */
public final class EnumC47048bv {

    /* renamed from: S */
    public static final /* synthetic */ EnumC47048bv[] f188814S;

    /* renamed from: T */
    public static final /* synthetic */ EnumEntries f188815T;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f188817f;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* renamed from: g */
    public static final EnumC47048bv f188818g = new EnumC47048bv("APPLY_LOYALTY_POINTS", 0, "APPLY_LOYALTY_POINTS");

    /* renamed from: h */
    public static final EnumC47048bv f188819h = new EnumC47048bv("CAR_MAP_MARKER", 1, "CAR_MAP_MARKER");

    /* renamed from: i */
    public static final EnumC47048bv f188820i = new EnumC47048bv("CHANGE_SEARCH", 2, "CHANGE_SEARCH");

    /* renamed from: j */
    public static final EnumC47048bv f188821j = new EnumC47048bv("DISMISS", 3, "DISMISS");

    /* renamed from: k */
    public static final EnumC47048bv f188822k = new EnumC47048bv("FILTER_SALE_OFFER", 4, "FILTER_SALE_OFFER");

    /* renamed from: l */
    public static final EnumC47048bv f188823l = new EnumC47048bv("FORM_SUBMISSION", 5, "FORM_SUBMISSION");

    /* renamed from: m */
    public static final EnumC47048bv f188824m = new EnumC47048bv("GO_BACK_TO_SEARCH", 6, "GO_BACK_TO_SEARCH");

    /* renamed from: n */
    public static final EnumC47048bv f188825n = new EnumC47048bv("GO_TO_CANCELLATION_POLICY", 7, "GO_TO_CANCELLATION_POLICY");

    /* renamed from: o */
    public static final EnumC47048bv f188826o = new EnumC47048bv("GO_TO_CHECKOUT", 8, "GO_TO_CHECKOUT");

    /* renamed from: p */
    public static final EnumC47048bv f188827p = new EnumC47048bv("GO_TO_CLEANLINESS_DIALOG", 9, "GO_TO_CLEANLINESS_DIALOG");

    /* renamed from: q */
    public static final EnumC47048bv f188828q = new EnumC47048bv("GO_TO_DELTA_CAMPAIGN_LINK", 10, "GO_TO_DELTA_CAMPAIGN_LINK");

    /* renamed from: r */
    public static final EnumC47048bv f188829r = new EnumC47048bv("GO_TO_DETAILS", 11, "GO_TO_DETAILS");

    /* renamed from: s */
    public static final EnumC47048bv f188830s = new EnumC47048bv("GO_TO_PACKAGES", 12, "GO_TO_PACKAGES");

    /* renamed from: t */
    public static final EnumC47048bv f188831t = new EnumC47048bv("GO_TO_RECOMMENDED_SORT_FAQ", 13, "GO_TO_RECOMMENDED_SORT_FAQ");

    /* renamed from: u */
    public static final EnumC47048bv f188832u = new EnumC47048bv("GO_TO_SIGNIN", 14, "GO_TO_SIGNIN");

    /* renamed from: v */
    public static final EnumC47048bv f188833v = new EnumC47048bv("GO_TO_SIGNUP", 15, "GO_TO_SIGNUP");

    /* renamed from: w */
    public static final EnumC47048bv f188834w = new EnumC47048bv("GO_TO_SIGN_IN_AND_UNLOCK_CAR_SALES", 16, "GO_TO_SIGN_IN_AND_UNLOCK_CAR_SALES");

    /* renamed from: x */
    public static final EnumC47048bv f188835x = new EnumC47048bv("GO_TO_WPLUS_MEMBER_TRIAL_LINK", 17, "GO_TO_WPLUS_MEMBER_TRIAL_LINK");

    /* renamed from: y */
    public static final EnumC47048bv f188836y = new EnumC47048bv("LOAD_MORE", 18, "LOAD_MORE");

    /* renamed from: z */
    public static final EnumC47048bv f188837z = new EnumC47048bv("OFF_AIRPORT_CHANGE_SEARCH", 19, "OFF_AIRPORT_CHANGE_SEARCH");

    /* renamed from: A */
    public static final EnumC47048bv f188796A = new EnumC47048bv("OPEN_DIALOG", 20, "OPEN_DIALOG");

    /* renamed from: B */
    public static final EnumC47048bv f188797B = new EnumC47048bv("OPEN_DOC", 21, "OPEN_DOC");

    /* renamed from: C */
    public static final EnumC47048bv f188798C = new EnumC47048bv("OPEN_GROUND_TRANSFERS", 22, "OPEN_GROUND_TRANSFERS");

    /* renamed from: D */
    public static final EnumC47048bv f188799D = new EnumC47048bv("OPEN_INLINE_TIME_WIZARD", 23, "OPEN_INLINE_TIME_WIZARD");

    /* renamed from: E */
    public static final EnumC47048bv f188800E = new EnumC47048bv("OPEN_INLINE_WIZARD", 24, "OPEN_INLINE_WIZARD");

    /* renamed from: F */
    public static final EnumC47048bv f188801F = new EnumC47048bv("OPEN_NEW_TAB", 25, "OPEN_NEW_TAB");

    /* renamed from: G */
    public static final EnumC47048bv f188802G = new EnumC47048bv("OPEN_ON_CURRENT_TAB", 26, "OPEN_ON_CURRENT_TAB");

    /* renamed from: H */
    public static final EnumC47048bv f188803H = new EnumC47048bv("OPEN_PARTNER_MESSAGING_LINK", 27, "OPEN_PARTNER_MESSAGING_LINK");

    /* renamed from: I */
    public static final EnumC47048bv f188804I = new EnumC47048bv("OPEN_RULE", 28, "OPEN_RULE");

    /* renamed from: J */
    public static final EnumC47048bv f188805J = new EnumC47048bv("OPEN_TEL", 29, "OPEN_TEL");

    /* renamed from: K */
    public static final EnumC47048bv f188806K = new EnumC47048bv("REFRESH", 30, "REFRESH");

    /* renamed from: L */
    public static final EnumC47048bv f188807L = new EnumC47048bv("REMOVE_LOYALTY_POINTS", 31, "REMOVE_LOYALTY_POINTS");

    /* renamed from: M */
    public static final EnumC47048bv f188808M = new EnumC47048bv("SEE_CARS_AT_MAP_MARKER", 32, "SEE_CARS_AT_MAP_MARKER");

    /* renamed from: N */
    public static final EnumC47048bv f188809N = new EnumC47048bv("SHARE_FEEDBACK", 33, "SHARE_FEEDBACK");

    /* renamed from: O */
    public static final EnumC47048bv f188810O = new EnumC47048bv("SHOW_AARP_EXCLUSIVE_OFFERS", 34, "SHOW_AARP_EXCLUSIVE_OFFERS");

    /* renamed from: P */
    public static final EnumC47048bv f188811P = new EnumC47048bv("SHOW_FREE_CANCELLATION_OFFERS", 35, "SHOW_FREE_CANCELLATION_OFFERS");

    /* renamed from: Q */
    public static final EnumC47048bv f188812Q = new EnumC47048bv("UNLOCK_CAR_SALES", 36, "UNLOCK_CAR_SALES");

    /* renamed from: R */
    public static final EnumC47048bv f188813R = new EnumC47048bv("UNKNOWN__", 37, "UNKNOWN__");

    /* compiled from: CarActionType.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/bv$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/bv;", "b", "(Ljava/lang/String;)Lmd0/bv;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.bv$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m148001a() {
            return EnumC47048bv.f188817f;
        }

        @NotNull
        /* renamed from: b */
        public final EnumC47048bv m148002b(@NotNull String rawValue) {
            EnumC47048bv next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<EnumC47048bv> it = EnumC47048bv.m147999i().iterator();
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
            EnumC47048bv enumC47048bv = next;
            return enumC47048bv == null ? EnumC47048bv.f188813R : enumC47048bv;
        }

        public Companion() {
        }
    }

    static {
        EnumC47048bv[] enumC47048bvArrM147997a = m147997a();
        f188814S = enumC47048bvArrM147997a;
        f188815T = EnumEntriesKt.m123683a(enumC47048bvArrM147997a);
        INSTANCE = new Companion(null);
        f188817f = new C46474g0("CarActionType", C41063f.m123530q("APPLY_LOYALTY_POINTS", "CAR_MAP_MARKER", "CHANGE_SEARCH", "DISMISS", "FILTER_SALE_OFFER", "FORM_SUBMISSION", "GO_BACK_TO_SEARCH", "GO_TO_CANCELLATION_POLICY", "GO_TO_CHECKOUT", "GO_TO_CLEANLINESS_DIALOG", "GO_TO_DELTA_CAMPAIGN_LINK", "GO_TO_DETAILS", "GO_TO_PACKAGES", "GO_TO_RECOMMENDED_SORT_FAQ", "GO_TO_SIGNIN", "GO_TO_SIGNUP", "GO_TO_SIGN_IN_AND_UNLOCK_CAR_SALES", "GO_TO_WPLUS_MEMBER_TRIAL_LINK", "LOAD_MORE", "OFF_AIRPORT_CHANGE_SEARCH", "OPEN_DIALOG", "OPEN_DOC", "OPEN_GROUND_TRANSFERS", "OPEN_INLINE_TIME_WIZARD", "OPEN_INLINE_WIZARD", "OPEN_NEW_TAB", "OPEN_ON_CURRENT_TAB", "OPEN_PARTNER_MESSAGING_LINK", "OPEN_RULE", "OPEN_TEL", "REFRESH", "REMOVE_LOYALTY_POINTS", "SEE_CARS_AT_MAP_MARKER", "SHARE_FEEDBACK", "SHOW_AARP_EXCLUSIVE_OFFERS", "SHOW_FREE_CANCELLATION_OFFERS", "UNLOCK_CAR_SALES"));
    }

    public EnumC47048bv(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC47048bv[] m147997a() {
        return new EnumC47048bv[]{f188818g, f188819h, f188820i, f188821j, f188822k, f188823l, f188824m, f188825n, f188826o, f188827p, f188828q, f188829r, f188830s, f188831t, f188832u, f188833v, f188834w, f188835x, f188836y, f188837z, f188796A, f188797B, f188798C, f188799D, f188800E, f188801F, f188802G, f188803H, f188804I, f188805J, f188806K, f188807L, f188808M, f188809N, f188810O, f188811P, f188812Q, f188813R};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<EnumC47048bv> m147999i() {
        return f188815T;
    }

    public static EnumC47048bv valueOf(String str) {
        return (EnumC47048bv) Enum.valueOf(EnumC47048bv.class, str);
    }

    public static EnumC47048bv[] values() {
        return (EnumC47048bv[]) f188814S.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
