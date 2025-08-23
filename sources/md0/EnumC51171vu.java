package md0;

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
/* compiled from: CampaignProductType.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\bj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, m122960d2 = {"Lmd0/vu;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "i", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "j", "k", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.vu */
/* loaded from: classes17.dex */
public final class EnumC51171vu {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f205039f;

    /* renamed from: g */
    public static final EnumC51171vu f205040g = new EnumC51171vu("ACTIVITY", 0, "ACTIVITY");

    /* renamed from: h */
    public static final EnumC51171vu f205041h = new EnumC51171vu(BookingServicingHeadsUpTrackingKt.BOOKING_SERVICING_HEADS_UP_SCREEN_PRODUCT_FLIGHTS, 1, BookingServicingHeadsUpTrackingKt.BOOKING_SERVICING_HEADS_UP_SCREEN_PRODUCT_FLIGHTS);

    /* renamed from: i */
    public static final EnumC51171vu f205042i = new EnumC51171vu("HOTEL", 2, "HOTEL");

    /* renamed from: j */
    public static final EnumC51171vu f205043j = new EnumC51171vu(PackagesConstants.UDP_LOB, 3, PackagesConstants.UDP_LOB);

    /* renamed from: k */
    public static final EnumC51171vu f205044k = new EnumC51171vu("UNKNOWN__", 4, "UNKNOWN__");

    /* renamed from: l */
    public static final /* synthetic */ EnumC51171vu[] f205045l;

    /* renamed from: m */
    public static final /* synthetic */ EnumEntries f205046m;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: CampaignProductType.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lmd0/vu$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/vu;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lmd0/vu;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.vu$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final EnumC51171vu m161390a(@NotNull String rawValue) {
            EnumC51171vu next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<EnumC51171vu> it = EnumC51171vu.m161388b().iterator();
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
            EnumC51171vu enumC51171vu = next;
            return enumC51171vu == null ? EnumC51171vu.f205044k : enumC51171vu;
        }

        public Companion() {
        }
    }

    static {
        EnumC51171vu[] enumC51171vuArrM161387a = m161387a();
        f205045l = enumC51171vuArrM161387a;
        f205046m = EnumEntriesKt.m123683a(enumC51171vuArrM161387a);
        INSTANCE = new Companion(null);
        f205039f = new C46474g0("CampaignProductType", C41063f.m123530q("ACTIVITY", BookingServicingHeadsUpTrackingKt.BOOKING_SERVICING_HEADS_UP_SCREEN_PRODUCT_FLIGHTS, "HOTEL", PackagesConstants.UDP_LOB));
    }

    public EnumC51171vu(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC51171vu[] m161387a() {
        return new EnumC51171vu[]{f205040g, f205041h, f205042i, f205043j, f205044k};
    }

    @NotNull
    /* renamed from: b */
    public static EnumEntries<EnumC51171vu> m161388b() {
        return f205046m;
    }

    public static EnumC51171vu valueOf(String str) {
        return (EnumC51171vu) Enum.valueOf(EnumC51171vu.class, str);
    }

    public static EnumC51171vu[] values() {
        return (EnumC51171vu[]) f205045l.clone();
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
