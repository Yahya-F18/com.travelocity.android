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
/* compiled from: MishopUIProductType.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\b¨\u0006\u0011"}, m122960d2 = {"Lmd0/xb2;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "k", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class xb2 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f206016f;

    /* renamed from: g */
    public static final xb2 f206017g = new xb2("ACTIVITY", 0, "ACTIVITY");

    /* renamed from: h */
    public static final xb2 f206018h = new xb2("CAR", 1, "CAR");

    /* renamed from: i */
    public static final xb2 f206019i = new xb2(BookingServicingHeadsUpTrackingKt.BOOKING_SERVICING_HEADS_UP_SCREEN_PRODUCT_FLIGHTS, 2, BookingServicingHeadsUpTrackingKt.BOOKING_SERVICING_HEADS_UP_SCREEN_PRODUCT_FLIGHTS);

    /* renamed from: j */
    public static final xb2 f206020j = new xb2("GROUND_TRANSFER", 3, "GROUND_TRANSFER");

    /* renamed from: k */
    public static final xb2 f206021k = new xb2("PROPERTY", 4, "PROPERTY");

    /* renamed from: l */
    public static final xb2 f206022l = new xb2("UNKNOWN__", 5, "UNKNOWN__");

    /* renamed from: m */
    public static final /* synthetic */ xb2[] f206023m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f206024n;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: MishopUIProductType.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/xb2$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/xb2;", "b", "(Ljava/lang/String;)Lmd0/xb2;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.xb2$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m162219a() {
            return xb2.f206016f;
        }

        @NotNull
        /* renamed from: b */
        public final xb2 m162220b(@NotNull String rawValue) {
            xb2 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<xb2> it = xb2.m162217i().iterator();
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
            xb2 xb2Var = next;
            return xb2Var == null ? xb2.f206022l : xb2Var;
        }

        public Companion() {
        }
    }

    static {
        xb2[] xb2VarArrM162215a = m162215a();
        f206023m = xb2VarArrM162215a;
        f206024n = EnumEntriesKt.m123683a(xb2VarArrM162215a);
        INSTANCE = new Companion(null);
        f206016f = new C46474g0("MishopUIProductType", C41063f.m123530q("ACTIVITY", "CAR", BookingServicingHeadsUpTrackingKt.BOOKING_SERVICING_HEADS_UP_SCREEN_PRODUCT_FLIGHTS, "GROUND_TRANSFER", "PROPERTY"));
    }

    public xb2(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ xb2[] m162215a() {
        return new xb2[]{f206017g, f206018h, f206019i, f206020j, f206021k, f206022l};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<xb2> m162217i() {
        return f206024n;
    }

    public static xb2 valueOf(String str) {
        return (xb2) Enum.valueOf(xb2.class, str);
    }

    public static xb2[] values() {
        return (xb2[]) f206023m.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
