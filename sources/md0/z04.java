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
/* compiled from: TripsScreen.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u001b\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\bj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001c¨\u0006\u001d"}, m122960d2 = {"Lmd0/z04;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "i", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "j", "k", "l", "m", "n", "o", "p", "q", "r", "s", "t", "u", Defaults.ABLY_VERSION_PARAM, "w", "x", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class z04 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f207334f;

    /* renamed from: g */
    public static final z04 f207335g = new z04("INVITE_LANDING_PAGE", 0, "INVITE_LANDING_PAGE");

    /* renamed from: h */
    public static final z04 f207336h = new z04("PUBLIC_TRIP_BOARD", 1, "PUBLIC_TRIP_BOARD");

    /* renamed from: i */
    public static final z04 f207337i = new z04("TRIP_ASSIST", 2, "TRIP_ASSIST");

    /* renamed from: j */
    public static final z04 f207338j = new z04("TRIP_BOOKED_LIST", 3, "TRIP_BOOKED_LIST");

    /* renamed from: k */
    public static final z04 f207339k = new z04("TRIP_CANCELLED_LIST", 4, "TRIP_CANCELLED_LIST");

    /* renamed from: l */
    public static final z04 f207340l = new z04("TRIP_ITEM_DETAILS", 5, "TRIP_ITEM_DETAILS");

    /* renamed from: m */
    public static final z04 f207341m = new z04("TRIP_ITEM_ITINERARY", 6, "TRIP_ITEM_ITINERARY");

    /* renamed from: n */
    public static final z04 f207342n = new z04("TRIP_ITEM_MANAGE_BOOKING", 7, "TRIP_ITEM_MANAGE_BOOKING");

    /* renamed from: o */
    public static final z04 f207343o = new z04("TRIP_ITEM_PRICING_REWARDS", 8, "TRIP_ITEM_PRICING_REWARDS");

    /* renamed from: p */
    public static final z04 f207344p = new z04("TRIP_ITEM_RECEIPT", 9, "TRIP_ITEM_RECEIPT");

    /* renamed from: q */
    public static final z04 f207345q = new z04("TRIP_LIST", 10, "TRIP_LIST");

    /* renamed from: r */
    public static final z04 f207346r = new z04("TRIP_MANAGE_GUESTS", 11, "TRIP_MANAGE_GUESTS");

    /* renamed from: s */
    public static final z04 f207347s = new z04("TRIP_OVERVIEW", 12, "TRIP_OVERVIEW");

    /* renamed from: t */
    public static final z04 f207348t = new z04("TRIP_OVERVIEW_ITINERARY", 13, "TRIP_OVERVIEW_ITINERARY");

    /* renamed from: u */
    public static final z04 f207349u = new z04("TRIP_PAST_LIST", 14, "TRIP_PAST_LIST");

    /* renamed from: v */
    public static final z04 f207350v = new z04("TRIP_SAVED_LIST", 15, "TRIP_SAVED_LIST");

    /* renamed from: w */
    public static final z04 f207351w = new z04("TRIP_RIDE_SHARE", 16, "TRIP_RIDE_SHARE");

    /* renamed from: x */
    public static final z04 f207352x = new z04("UNKNOWN__", 17, "UNKNOWN__");

    /* renamed from: y */
    public static final /* synthetic */ z04[] f207353y;

    /* renamed from: z */
    public static final /* synthetic */ EnumEntries f207354z;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: TripsScreen.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lmd0/z04$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/z04;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lmd0/z04;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.z04$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final z04 m163155a(@NotNull String rawValue) {
            z04 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<z04> it = z04.m163153b().iterator();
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
            z04 z04Var = next;
            return z04Var == null ? z04.f207352x : z04Var;
        }

        public Companion() {
        }
    }

    static {
        z04[] z04VarArrM163152a = m163152a();
        f207353y = z04VarArrM163152a;
        f207354z = EnumEntriesKt.m123683a(z04VarArrM163152a);
        INSTANCE = new Companion(null);
        f207334f = new C46474g0("TripsScreen", C41063f.m123530q("INVITE_LANDING_PAGE", "PUBLIC_TRIP_BOARD", "TRIP_ASSIST", "TRIP_BOOKED_LIST", "TRIP_CANCELLED_LIST", "TRIP_ITEM_DETAILS", "TRIP_ITEM_ITINERARY", "TRIP_ITEM_MANAGE_BOOKING", "TRIP_ITEM_PRICING_REWARDS", "TRIP_ITEM_RECEIPT", "TRIP_LIST", "TRIP_MANAGE_GUESTS", "TRIP_OVERVIEW", "TRIP_OVERVIEW_ITINERARY", "TRIP_PAST_LIST", "TRIP_SAVED_LIST", "TRIP_RIDE_SHARE"));
    }

    public z04(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ z04[] m163152a() {
        return new z04[]{f207335g, f207336h, f207337i, f207338j, f207339k, f207340l, f207341m, f207342n, f207343o, f207344p, f207345q, f207346r, f207347s, f207348t, f207349u, f207350v, f207351w, f207352x};
    }

    @NotNull
    /* renamed from: b */
    public static EnumEntries<z04> m163153b() {
        return f207354z;
    }

    public static z04 valueOf(String str) {
        return (z04) Enum.valueOf(z04.class, str);
    }

    public static z04[] values() {
        return (z04[]) f207353y.clone();
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
