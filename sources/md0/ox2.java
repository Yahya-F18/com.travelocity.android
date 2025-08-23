package md0;

import com.expedia.bookings.utils.Constants;
import com.expedia.bookingservicing.genericBooking.headsUp.tracking.BookingServicingHeadsUpTrackingKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.packages.data.PackagesConstants;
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
/* compiled from: ProductLine.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0015\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\bj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016¨\u0006\u0017"}, m122960d2 = {"Lmd0/ox2;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "i", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "j", "k", "l", "m", "n", "o", "p", "q", "r", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class ox2 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f197331f;

    /* renamed from: g */
    public static final ox2 f197332g = new ox2("ACTIVITY", 0, "ACTIVITY");

    /* renamed from: h */
    public static final ox2 f197333h = new ox2("CAR", 1, "CAR");

    /* renamed from: i */
    public static final ox2 f197334i = new ox2("CRUISE", 2, "CRUISE");

    /* renamed from: j */
    public static final ox2 f197335j = new ox2(BookingServicingHeadsUpTrackingKt.BOOKING_SERVICING_HEADS_UP_SCREEN_PRODUCT_FLIGHTS, 3, BookingServicingHeadsUpTrackingKt.BOOKING_SERVICING_HEADS_UP_SCREEN_PRODUCT_FLIGHTS);

    /* renamed from: k */
    public static final ox2 f197336k = new ox2("GROUND_TRANSFER", 4, "GROUND_TRANSFER");

    /* renamed from: l */
    public static final ox2 f197337l = new ox2("INSURANCE", 5, "INSURANCE");

    /* renamed from: m */
    public static final ox2 f197338m = new ox2(Constants.LODGING_LOB_SURVEY, 6, Constants.LODGING_LOB_SURVEY);

    /* renamed from: n */
    public static final ox2 f197339n = new ox2(PackagesConstants.UDP_LOB, 7, PackagesConstants.UDP_LOB);

    /* renamed from: o */
    public static final ox2 f197340o = new ox2("PRODUCT_LINE_INVALID", 8, "PRODUCT_LINE_INVALID");

    /* renamed from: p */
    public static final ox2 f197341p = new ox2("RAIL", 9, "RAIL");

    /* renamed from: q */
    public static final ox2 f197342q = new ox2("UNRECOGNIZED", 10, "UNRECOGNIZED");

    /* renamed from: r */
    public static final ox2 f197343r = new ox2("UNKNOWN__", 11, "UNKNOWN__");

    /* renamed from: s */
    public static final /* synthetic */ ox2[] f197344s;

    /* renamed from: t */
    public static final /* synthetic */ EnumEntries f197345t;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: ProductLine.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lmd0/ox2$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/ox2;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lmd0/ox2;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.ox2$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final ox2 m155281a(@NotNull String rawValue) {
            ox2 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<ox2> it = ox2.m155279b().iterator();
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
            ox2 ox2Var = next;
            return ox2Var == null ? ox2.f197343r : ox2Var;
        }

        public Companion() {
        }
    }

    static {
        ox2[] ox2VarArrM155278a = m155278a();
        f197344s = ox2VarArrM155278a;
        f197345t = EnumEntriesKt.m123683a(ox2VarArrM155278a);
        INSTANCE = new Companion(null);
        f197331f = new C46474g0("ProductLine", C41063f.m123530q("ACTIVITY", "CAR", "CRUISE", BookingServicingHeadsUpTrackingKt.BOOKING_SERVICING_HEADS_UP_SCREEN_PRODUCT_FLIGHTS, "GROUND_TRANSFER", "INSURANCE", Constants.LODGING_LOB_SURVEY, PackagesConstants.UDP_LOB, "PRODUCT_LINE_INVALID", "RAIL", "UNRECOGNIZED"));
    }

    public ox2(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ ox2[] m155278a() {
        return new ox2[]{f197332g, f197333h, f197334i, f197335j, f197336k, f197337l, f197338m, f197339n, f197340o, f197341p, f197342q, f197343r};
    }

    @NotNull
    /* renamed from: b */
    public static EnumEntries<ox2> m155279b() {
        return f197345t;
    }

    public static ox2 valueOf(String str) {
        return (ox2) Enum.valueOf(ox2.class, str);
    }

    public static ox2[] values() {
        return (ox2[]) f197344s.clone();
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
