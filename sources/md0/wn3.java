package md0;

import com.expedia.bookings.reviews.ReviewsScreenConstantsKt;
import com.expedia.bookings.utils.BranchConstants;
import com.expedia.bookings.utils.Constants;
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
/* compiled from: Theme.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b)\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\bj\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*¨\u0006+"}, m122960d2 = {"Lmd0/wn3;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "k", "m", "n", "o", "p", "q", "r", "s", "t", "u", Defaults.ABLY_VERSION_PARAM, "w", "x", "y", "z", "A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class wn3 {

    /* renamed from: M */
    public static final /* synthetic */ wn3[] f205536M;

    /* renamed from: N */
    public static final /* synthetic */ EnumEntries f205537N;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f205539f;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* renamed from: g */
    public static final wn3 f205540g = new wn3(BranchConstants.BRAND_KEYWORD, 0, BranchConstants.BRAND_KEYWORD);

    /* renamed from: h */
    public static final wn3 f205541h = new wn3("BRANDED_DEAL", 1, "BRANDED_DEAL");

    /* renamed from: i */
    public static final wn3 f205542i = new wn3("DEAL_ADD_ON", 2, "DEAL_ADD_ON");

    /* renamed from: j */
    public static final wn3 f205543j = new wn3("DEAL_BUNDLED", 3, "DEAL_BUNDLED");

    /* renamed from: k */
    public static final wn3 f205544k = new wn3("DEAL_GENERIC", 4, "DEAL_GENERIC");

    /* renamed from: l */
    public static final wn3 f205545l = new wn3("DEAL_MEMBER", 5, "DEAL_MEMBER");

    /* renamed from: m */
    public static final wn3 f205546m = new wn3("EMPHASIS", 6, "EMPHASIS");

    /* renamed from: n */
    public static final wn3 f205547n = new wn3("FAMILY_FRIENDLY", 7, "FAMILY_FRIENDLY");

    /* renamed from: o */
    public static final wn3 f205548o = new wn3("INFO", 8, "INFO");

    /* renamed from: p */
    public static final wn3 f205549p = new wn3("LINK", 9, "LINK");

    /* renamed from: q */
    public static final wn3 f205550q = new wn3("LOYALTY", 10, "LOYALTY");

    /* renamed from: r */
    public static final wn3 f205551r = new wn3("LOYALTY_EXTRA_HIGH_TIER", 11, "LOYALTY_EXTRA_HIGH_TIER");

    /* renamed from: s */
    public static final wn3 f205552s = new wn3("LOYALTY_GLOBAL_EXTRA_HIGH_TIER", 12, "LOYALTY_GLOBAL_EXTRA_HIGH_TIER");

    /* renamed from: t */
    public static final wn3 f205553t = new wn3("LOYALTY_GLOBAL_HIGH_TIER", 13, "LOYALTY_GLOBAL_HIGH_TIER");

    /* renamed from: u */
    public static final wn3 f205554u = new wn3("LOYALTY_GLOBAL_LOW_TIER", 14, "LOYALTY_GLOBAL_LOW_TIER");

    /* renamed from: v */
    public static final wn3 f205555v = new wn3("LOYALTY_GLOBAL_MIDDLE_TIER", 15, "LOYALTY_GLOBAL_MIDDLE_TIER");

    /* renamed from: w */
    public static final wn3 f205556w = new wn3("LOYALTY_HIGH_TIER", 16, "LOYALTY_HIGH_TIER");

    /* renamed from: x */
    public static final wn3 f205557x = new wn3("LOYALTY_LOW_TIER", 17, "LOYALTY_LOW_TIER");

    /* renamed from: y */
    public static final wn3 f205558y = new wn3("LOYALTY_MIDDLE_TIER", 18, "LOYALTY_MIDDLE_TIER");

    /* renamed from: z */
    public static final wn3 f205559z = new wn3("NOTIFICATION", 19, "NOTIFICATION");

    /* renamed from: A */
    public static final wn3 f205524A = new wn3("PROMOTED", 20, "PROMOTED");

    /* renamed from: B */
    public static final wn3 f205525B = new wn3("SAVED", 21, "SAVED");

    /* renamed from: C */
    public static final wn3 f205526C = new wn3("SPONSORED", 22, "SPONSORED");

    /* renamed from: D */
    public static final wn3 f205527D = new wn3("STANDARD", 23, "STANDARD");

    /* renamed from: E */
    public static final wn3 f205528E = new wn3(ReviewsScreenConstantsKt.OFFER_MESSAGE_THEME_SUCCESS, 24, ReviewsScreenConstantsKt.OFFER_MESSAGE_THEME_SUCCESS);

    /* renamed from: F */
    public static final wn3 f205529F = new wn3("SUCCESS_MEDIUM", 25, "SUCCESS_MEDIUM");

    /* renamed from: G */
    public static final wn3 f205530G = new wn3("SUPPLIER_PROMO", 26, "SUPPLIER_PROMO");

    /* renamed from: H */
    public static final wn3 f205531H = new wn3("URGENT", 27, "URGENT");

    /* renamed from: I */
    public static final wn3 f205532I = new wn3("VIEWED", 28, "VIEWED");

    /* renamed from: J */
    public static final wn3 f205533J = new wn3(Constants.HOTEL_FILTER_VIP_VALUE, 29, Constants.HOTEL_FILTER_VIP_VALUE);

    /* renamed from: K */
    public static final wn3 f205534K = new wn3("VIP_ACCESS", 30, "VIP_ACCESS");

    /* renamed from: L */
    public static final wn3 f205535L = new wn3("UNKNOWN__", 31, "UNKNOWN__");

    /* compiled from: Theme.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/wn3$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/wn3;", "b", "(Ljava/lang/String;)Lmd0/wn3;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.wn3$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m161826a() {
            return wn3.f205539f;
        }

        @NotNull
        /* renamed from: b */
        public final wn3 m161827b(@NotNull String rawValue) {
            wn3 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<wn3> it = wn3.m161824i().iterator();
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
            wn3 wn3Var = next;
            return wn3Var == null ? wn3.f205535L : wn3Var;
        }

        public Companion() {
        }
    }

    static {
        wn3[] wn3VarArrM161822a = m161822a();
        f205536M = wn3VarArrM161822a;
        f205537N = EnumEntriesKt.m123683a(wn3VarArrM161822a);
        INSTANCE = new Companion(null);
        f205539f = new C46474g0("Theme", C41063f.m123530q(BranchConstants.BRAND_KEYWORD, "BRANDED_DEAL", "DEAL_ADD_ON", "DEAL_BUNDLED", "DEAL_GENERIC", "DEAL_MEMBER", "EMPHASIS", "FAMILY_FRIENDLY", "INFO", "LINK", "LOYALTY", "LOYALTY_EXTRA_HIGH_TIER", "LOYALTY_GLOBAL_EXTRA_HIGH_TIER", "LOYALTY_GLOBAL_HIGH_TIER", "LOYALTY_GLOBAL_LOW_TIER", "LOYALTY_GLOBAL_MIDDLE_TIER", "LOYALTY_HIGH_TIER", "LOYALTY_LOW_TIER", "LOYALTY_MIDDLE_TIER", "NOTIFICATION", "PROMOTED", "SAVED", "SPONSORED", "STANDARD", ReviewsScreenConstantsKt.OFFER_MESSAGE_THEME_SUCCESS, "SUCCESS_MEDIUM", "SUPPLIER_PROMO", "URGENT", "VIEWED", Constants.HOTEL_FILTER_VIP_VALUE, "VIP_ACCESS"));
    }

    public wn3(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ wn3[] m161822a() {
        return new wn3[]{f205540g, f205541h, f205542i, f205543j, f205544k, f205545l, f205546m, f205547n, f205548o, f205549p, f205550q, f205551r, f205552s, f205553t, f205554u, f205555v, f205556w, f205557x, f205558y, f205559z, f205524A, f205525B, f205526C, f205527D, f205528E, f205529F, f205530G, f205531H, f205532I, f205533J, f205534K, f205535L};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<wn3> m161824i() {
        return f205537N;
    }

    public static wn3 valueOf(String str) {
        return (wn3) Enum.valueOf(wn3.class, str);
    }

    public static wn3[] values() {
        return (wn3[]) f205536M.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
