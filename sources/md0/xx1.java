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
/* compiled from: LineOfBusinessDomain.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0013\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\bj\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014¨\u0006\u0015"}, m122960d2 = {"Lmd0/xx1;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "k", "m", "n", "o", "p", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class xx1 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f206402f;

    /* renamed from: g */
    public static final xx1 f206403g = new xx1("ACTIVITIES", 0, "ACTIVITIES");

    /* renamed from: h */
    public static final xx1 f206404h = new xx1("CAR", 1, "CAR");

    /* renamed from: i */
    public static final xx1 f206405i = new xx1("CRUISES", 2, "CRUISES");

    /* renamed from: j */
    public static final xx1 f206406j = new xx1(BookingServicingHeadsUpTrackingKt.BOOKING_SERVICING_HEADS_UP_SCREEN_PRODUCT_FLIGHTS, 3, BookingServicingHeadsUpTrackingKt.BOOKING_SERVICING_HEADS_UP_SCREEN_PRODUCT_FLIGHTS);

    /* renamed from: k */
    public static final xx1 f206407k = new xx1("GROUNDTRANSFERS", 4, "GROUNDTRANSFERS");

    /* renamed from: l */
    public static final xx1 f206408l = new xx1(Constants.LODGING_LOB_SURVEY, 5, Constants.LODGING_LOB_SURVEY);

    /* renamed from: m */
    public static final xx1 f206409m = new xx1(Constants.PACKAGES_LOB_SURVEY, 6, Constants.PACKAGES_LOB_SURVEY);

    /* renamed from: n */
    public static final xx1 f206410n = new xx1("RAILS", 7, "RAILS");

    /* renamed from: o */
    public static final xx1 f206411o = new xx1("UNCLASSIFIED", 8, "UNCLASSIFIED");

    /* renamed from: p */
    public static final xx1 f206412p = new xx1("UNKNOWN__", 9, "UNKNOWN__");

    /* renamed from: q */
    public static final /* synthetic */ xx1[] f206413q;

    /* renamed from: r */
    public static final /* synthetic */ EnumEntries f206414r;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: LineOfBusinessDomain.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/xx1$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/xx1;", "b", "(Ljava/lang/String;)Lmd0/xx1;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.xx1$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m162540a() {
            return xx1.f206402f;
        }

        @NotNull
        /* renamed from: b */
        public final xx1 m162541b(@NotNull String rawValue) {
            xx1 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<xx1> it = xx1.m162538i().iterator();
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
            xx1 xx1Var = next;
            return xx1Var == null ? xx1.f206412p : xx1Var;
        }

        public Companion() {
        }
    }

    static {
        xx1[] xx1VarArrM162536a = m162536a();
        f206413q = xx1VarArrM162536a;
        f206414r = EnumEntriesKt.m123683a(xx1VarArrM162536a);
        INSTANCE = new Companion(null);
        f206402f = new C46474g0("LineOfBusinessDomain", C41063f.m123530q("ACTIVITIES", "CAR", "CRUISES", BookingServicingHeadsUpTrackingKt.BOOKING_SERVICING_HEADS_UP_SCREEN_PRODUCT_FLIGHTS, "GROUNDTRANSFERS", Constants.LODGING_LOB_SURVEY, Constants.PACKAGES_LOB_SURVEY, "RAILS", "UNCLASSIFIED"));
    }

    public xx1(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ xx1[] m162536a() {
        return new xx1[]{f206403g, f206404h, f206405i, f206406j, f206407k, f206408l, f206409m, f206410n, f206411o, f206412p};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<xx1> m162538i() {
        return f206414r;
    }

    public static xx1 valueOf(String str) {
        return (xx1) Enum.valueOf(xx1.class, str);
    }

    public static xx1[] values() {
        return (xx1[]) f206413q.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
