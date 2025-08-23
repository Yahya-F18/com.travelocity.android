package md0;

import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import io.ably.lib.transport.Defaults;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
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
/* compiled from: CheckoutOptionType.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\"\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\bj\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#¨\u0006$"}, m122960d2 = {"Lmd0/j00;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "k", "m", "n", "o", "p", "q", "r", "s", "t", "u", Defaults.ABLY_VERSION_PARAM, "w", "x", "y", "z", "A", "B", "C", "D", "E", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class j00 {

    /* renamed from: F */
    public static final /* synthetic */ j00[] f193267F;

    /* renamed from: G */
    public static final /* synthetic */ EnumEntries f193268G;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f193270f;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* renamed from: g */
    public static final j00 f193271g = new j00("CROSS_SELL", 0, "CROSS_SELL");

    /* renamed from: h */
    public static final j00 f193272h = new j00("DESTINATION_ID", 1, "DESTINATION_ID");

    /* renamed from: i */
    public static final j00 f193273i = new j00("FENCING_ATTRIBUTES", 2, "FENCING_ATTRIBUTES");

    /* renamed from: j */
    public static final j00 f193274j = new j00("GUEST_CHOICE", 3, "GUEST_CHOICE");

    /* renamed from: k */
    @Deprecated
    public static final j00 f193275k = new j00("HOTEL_BUSINESS_MODEL", 4, "HOTEL_BUSINESS_MODEL");

    /* renamed from: l */
    public static final j00 f193276l = new j00("HOTEL_MARKETING_CHANNEL", 5, "HOTEL_MARKETING_CHANNEL");

    /* renamed from: m */
    public static final j00 f193277m = new j00("INSTANT_BOOK", 6, "INSTANT_BOOK");

    /* renamed from: n */
    public static final j00 f193278n = new j00("LEGACY_CHECKOUT_URL", 7, "LEGACY_CHECKOUT_URL");

    /* renamed from: o */
    public static final j00 f193279o = new j00("LOYALTY_REWARDS_ID", 8, "LOYALTY_REWARDS_ID");

    /* renamed from: p */
    public static final j00 f193280p = new j00("META_DEEPLINK", 9, "META_DEEPLINK");

    /* renamed from: q */
    public static final j00 f193281q = new j00("NATIVE", 10, "NATIVE");

    /* renamed from: r */
    public static final j00 f193282r = new j00("PRICE_TOKEN", 11, "PRICE_TOKEN");

    /* renamed from: s */
    public static final j00 f193283s = new j00("PROPERTY_UPSELL_AMOUNT", 12, "PROPERTY_UPSELL_AMOUNT");

    /* renamed from: t */
    public static final j00 f193284t = new j00("RATE_UPGRADE_ELIGIBLE", 13, "RATE_UPGRADE_ELIGIBLE");

    /* renamed from: u */
    public static final j00 f193285u = new j00("RATE_UPSELL", 14, "RATE_UPSELL");

    /* renamed from: v */
    public static final j00 f193286v = new j00("RATE_UPSELL_AMOUNT", 15, "RATE_UPSELL_AMOUNT");

    /* renamed from: w */
    public static final j00 f193287w = new j00("REFERRER_ID", 16, "REFERRER_ID");

    /* renamed from: x */
    public static final j00 f193288x = new j00("REFUNDABLE_DAMAGE_DEPOSIT_REQUIRED", 17, "REFUNDABLE_DAMAGE_DEPOSIT_REQUIRED");

    /* renamed from: y */
    public static final j00 f193289y = new j00("ROOM_UPGRADE_ELIGIBLE", 18, "ROOM_UPGRADE_ELIGIBLE");

    /* renamed from: z */
    public static final j00 f193290z = new j00("ROOM_UPSELL", 19, "ROOM_UPSELL");

    /* renamed from: A */
    public static final j00 f193262A = new j00("SEARCH_ID", 20, "SEARCH_ID");

    /* renamed from: B */
    public static final j00 f193263B = new j00("SHOPPING_DEAL_BADGE_PERCENTAGE", 21, "SHOPPING_DEAL_BADGE_PERCENTAGE");

    /* renamed from: C */
    public static final j00 f193264C = new j00(Constants.SHOP_WITH_POINTS, 22, Constants.SHOP_WITH_POINTS);

    /* renamed from: D */
    public static final j00 f193265D = new j00("TAAP_PACKAGE_RATES", 23, "TAAP_PACKAGE_RATES");

    /* renamed from: E */
    public static final j00 f193266E = new j00("UNKNOWN__", 24, "UNKNOWN__");

    /* compiled from: CheckoutOptionType.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00050\u00118F¢\u0006\f\u0012\u0004\b\u0014\u0010\u0003\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0016"}, m122960d2 = {"Lmd0/j00$a;", "", "<init>", "()V", "", "Lmd0/j00;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()[Lmd0/j00;", "", "rawValue", "d", "(Ljava/lang/String;)Lmd0/j00;", "Lma/g0;", "type", "Lma/g0;", "b", "()Lma/g0;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "getKnownEntries$annotations", "knownEntries", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.j00$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final List<j00> m151884a() {
            return C41063f.m123530q(j00.f193271g, j00.f193272h, j00.f193273i, j00.f193274j, j00.f193275k, j00.f193276l, j00.f193277m, j00.f193278n, j00.f193279o, j00.f193280p, j00.f193281q, j00.f193282r, j00.f193283s, j00.f193284t, j00.f193285u, j00.f193286v, j00.f193287w, j00.f193288x, j00.f193289y, j00.f193290z, j00.f193262A, j00.f193263B, j00.f193264C, j00.f193265D);
        }

        @NotNull
        /* renamed from: b */
        public final C46474g0 m151885b() {
            return j00.f193270f;
        }

        @Deprecated
        @NotNull
        /* renamed from: c */
        public final j00[] m151886c() {
            return (j00[]) m151884a().toArray(new j00[0]);
        }

        @NotNull
        /* renamed from: d */
        public final j00 m151887d(@NotNull String rawValue) {
            j00 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<j00> it = j00.m151882i().iterator();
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
            j00 j00Var = next;
            return j00Var == null ? j00.f193266E : j00Var;
        }

        public Companion() {
        }
    }

    static {
        j00[] j00VarArrM151880a = m151880a();
        f193267F = j00VarArrM151880a;
        f193268G = EnumEntriesKt.m123683a(j00VarArrM151880a);
        INSTANCE = new Companion(null);
        f193270f = new C46474g0("CheckoutOptionType", C41063f.m123530q("CROSS_SELL", "DESTINATION_ID", "FENCING_ATTRIBUTES", "GUEST_CHOICE", "HOTEL_BUSINESS_MODEL", "HOTEL_MARKETING_CHANNEL", "INSTANT_BOOK", "LEGACY_CHECKOUT_URL", "LOYALTY_REWARDS_ID", "META_DEEPLINK", "NATIVE", "PRICE_TOKEN", "PROPERTY_UPSELL_AMOUNT", "RATE_UPGRADE_ELIGIBLE", "RATE_UPSELL", "RATE_UPSELL_AMOUNT", "REFERRER_ID", "REFUNDABLE_DAMAGE_DEPOSIT_REQUIRED", "ROOM_UPGRADE_ELIGIBLE", "ROOM_UPSELL", "SEARCH_ID", "SHOPPING_DEAL_BADGE_PERCENTAGE", Constants.SHOP_WITH_POINTS, "TAAP_PACKAGE_RATES"));
    }

    public j00(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ j00[] m151880a() {
        return new j00[]{f193271g, f193272h, f193273i, f193274j, f193275k, f193276l, f193277m, f193278n, f193279o, f193280p, f193281q, f193282r, f193283s, f193284t, f193285u, f193286v, f193287w, f193288x, f193289y, f193290z, f193262A, f193263B, f193264C, f193265D, f193266E};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<j00> m151882i() {
        return f193268G;
    }

    public static j00 valueOf(String str) {
        return (j00) Enum.valueOf(j00.class, str);
    }

    public static j00[] values() {
        return (j00[]) f193267F.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
