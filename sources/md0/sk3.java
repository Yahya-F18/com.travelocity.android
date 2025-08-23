package md0;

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
/* compiled from: SocialShareStrategy.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0013\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\bj\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014¨\u0006\u0015"}, m122960d2 = {"Lmd0/sk3;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "k", "m", "n", "o", "p", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class sk3 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f200863f;

    /* renamed from: g */
    public static final sk3 f200864g = new sk3("ACTIVITY", 0, "ACTIVITY");

    /* renamed from: h */
    public static final sk3 f200865h = new sk3("DESTINATION_GUIDES", 1, "DESTINATION_GUIDES");

    /* renamed from: i */
    public static final sk3 f200866i = new sk3(BookingServicingHeadsUpTrackingKt.BOOKING_SERVICING_HEADS_UP_SCREEN_PRODUCT_FLIGHTS, 2, BookingServicingHeadsUpTrackingKt.BOOKING_SERVICING_HEADS_UP_SCREEN_PRODUCT_FLIGHTS);

    /* renamed from: j */
    public static final sk3 f200867j = new sk3("FLIGHT_SEARCH", 3, "FLIGHT_SEARCH");

    /* renamed from: k */
    public static final sk3 f200868k = new sk3("PACKAGE_DETAILS", 4, "PACKAGE_DETAILS");

    /* renamed from: l */
    public static final sk3 f200869l = new sk3("PROPERTY", 5, "PROPERTY");

    /* renamed from: m */
    public static final sk3 f200870m = new sk3("PROPERTY_SEARCH", 6, "PROPERTY_SEARCH");

    /* renamed from: n */
    public static final sk3 f200871n = new sk3("REQUEST_TO_JOIN_TRIP", 7, "REQUEST_TO_JOIN_TRIP");

    /* renamed from: o */
    public static final sk3 f200872o = new sk3("TRIP_INVITE", 8, "TRIP_INVITE");

    /* renamed from: p */
    public static final sk3 f200873p = new sk3("UNKNOWN__", 9, "UNKNOWN__");

    /* renamed from: q */
    public static final /* synthetic */ sk3[] f200874q;

    /* renamed from: r */
    public static final /* synthetic */ EnumEntries f200875r;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: SocialShareStrategy.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/sk3$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/sk3;", "b", "(Ljava/lang/String;)Lmd0/sk3;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.sk3$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m158051a() {
            return sk3.f200863f;
        }

        @NotNull
        /* renamed from: b */
        public final sk3 m158052b(@NotNull String rawValue) {
            sk3 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<sk3> it = sk3.m158049i().iterator();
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
            sk3 sk3Var = next;
            return sk3Var == null ? sk3.f200873p : sk3Var;
        }

        public Companion() {
        }
    }

    static {
        sk3[] sk3VarArrM158047a = m158047a();
        f200874q = sk3VarArrM158047a;
        f200875r = EnumEntriesKt.m123683a(sk3VarArrM158047a);
        INSTANCE = new Companion(null);
        f200863f = new C46474g0("SocialShareStrategy", C41063f.m123530q("ACTIVITY", "DESTINATION_GUIDES", BookingServicingHeadsUpTrackingKt.BOOKING_SERVICING_HEADS_UP_SCREEN_PRODUCT_FLIGHTS, "FLIGHT_SEARCH", "PACKAGE_DETAILS", "PROPERTY", "PROPERTY_SEARCH", "REQUEST_TO_JOIN_TRIP", "TRIP_INVITE"));
    }

    public sk3(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ sk3[] m158047a() {
        return new sk3[]{f200864g, f200865h, f200866i, f200867j, f200868k, f200869l, f200870m, f200871n, f200872o, f200873p};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<sk3> m158049i() {
        return f200875r;
    }

    public static sk3 valueOf(String str) {
        return (sk3) Enum.valueOf(sk3.class, str);
    }

    public static sk3[] values() {
        return (sk3[]) f200874q.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
