package md0;

import com.expedia.bookings.utils.Constants;
import com.expedia.bookingservicing.genericBooking.headsUp.tracking.BookingServicingHeadsUpTrackingKt;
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
/* compiled from: ExpLineOfBusiness.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0013\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\bj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014¨\u0006\u0015"}, m122960d2 = {"Lmd0/mt0;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "i", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "j", "k", "l", "m", "n", "o", "p", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class mt0 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f195964f;

    /* renamed from: g */
    public static final mt0 f195965g = new mt0("ACTIVITIES", 0, "ACTIVITIES");

    /* renamed from: h */
    public static final mt0 f195966h = new mt0("CAR", 1, "CAR");

    /* renamed from: i */
    public static final mt0 f195967i = new mt0("CRUISES", 2, "CRUISES");

    /* renamed from: j */
    public static final mt0 f195968j = new mt0(BookingServicingHeadsUpTrackingKt.BOOKING_SERVICING_HEADS_UP_SCREEN_PRODUCT_FLIGHTS, 3, BookingServicingHeadsUpTrackingKt.BOOKING_SERVICING_HEADS_UP_SCREEN_PRODUCT_FLIGHTS);

    /* renamed from: k */
    public static final mt0 f195969k = new mt0("GROUNDTRANSFERS", 4, "GROUNDTRANSFERS");

    /* renamed from: l */
    public static final mt0 f195970l = new mt0("HOTEL", 5, "HOTEL");

    /* renamed from: m */
    public static final mt0 f195971m = new mt0(Constants.PACKAGES_LOB_SURVEY, 6, Constants.PACKAGES_LOB_SURVEY);

    /* renamed from: n */
    public static final mt0 f195972n = new mt0("RAILS", 7, "RAILS");

    /* renamed from: o */
    public static final mt0 f195973o = new mt0("UNCLASSIFIED", 8, "UNCLASSIFIED");

    /* renamed from: p */
    public static final mt0 f195974p = new mt0("UNKNOWN__", 9, "UNKNOWN__");

    /* renamed from: q */
    public static final /* synthetic */ mt0[] f195975q;

    /* renamed from: r */
    public static final /* synthetic */ EnumEntries f195976r;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: ExpLineOfBusiness.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lmd0/mt0$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/mt0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lmd0/mt0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.mt0$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final mt0 m154059a(@NotNull String rawValue) {
            mt0 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<mt0> it = mt0.m154057b().iterator();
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
            mt0 mt0Var = next;
            return mt0Var == null ? mt0.f195974p : mt0Var;
        }

        public Companion() {
        }
    }

    static {
        mt0[] mt0VarArrM154056a = m154056a();
        f195975q = mt0VarArrM154056a;
        f195976r = EnumEntriesKt.m123683a(mt0VarArrM154056a);
        INSTANCE = new Companion(null);
        f195964f = new C46474g0("ExpLineOfBusiness", C41063f.m123530q("ACTIVITIES", "CAR", "CRUISES", BookingServicingHeadsUpTrackingKt.BOOKING_SERVICING_HEADS_UP_SCREEN_PRODUCT_FLIGHTS, "GROUNDTRANSFERS", "HOTEL", Constants.PACKAGES_LOB_SURVEY, "RAILS", "UNCLASSIFIED"));
    }

    public mt0(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ mt0[] m154056a() {
        return new mt0[]{f195965g, f195966h, f195967i, f195968j, f195969k, f195970l, f195971m, f195972n, f195973o, f195974p};
    }

    @NotNull
    /* renamed from: b */
    public static EnumEntries<mt0> m154057b() {
        return f195976r;
    }

    public static mt0 valueOf(String str) {
        return (mt0) Enum.valueOf(mt0.class, str);
    }

    public static mt0[] values() {
        return (mt0[]) f195975q.clone();
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
