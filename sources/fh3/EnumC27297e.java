package fh3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookingservicing.genericBooking.headsUp.tracking.BookingServicingHeadsUpTrackingKt;
import com.expedia.packages.data.PackagesConstants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: MerchandisingExtras.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lfh3/e;", "", "", "value", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "e", PhoneLaunchActivity.TAG, "g", "merchandising_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fh3.e */
/* loaded from: classes6.dex */
public final class EnumC27297e {

    /* renamed from: e */
    public static final EnumC27297e f100343e = new EnumC27297e(Constants.LODGING_LOB_SURVEY, 0, Constants.LODGING_LOB_SURVEY);

    /* renamed from: f */
    public static final EnumC27297e f100344f = new EnumC27297e(PackagesConstants.UDP_LOB, 1, PackagesConstants.UDP_LOB);

    /* renamed from: g */
    public static final EnumC27297e f100345g = new EnumC27297e(BookingServicingHeadsUpTrackingKt.BOOKING_SERVICING_HEADS_UP_SCREEN_PRODUCT_FLIGHTS, 2, BookingServicingHeadsUpTrackingKt.BOOKING_SERVICING_HEADS_UP_SCREEN_PRODUCT_FLIGHTS);

    /* renamed from: h */
    public static final /* synthetic */ EnumC27297e[] f100346h;

    /* renamed from: i */
    public static final /* synthetic */ EnumEntries f100347i;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String value;

    static {
        EnumC27297e[] enumC27297eArrM81163a = m81163a();
        f100346h = enumC27297eArrM81163a;
        f100347i = EnumEntriesKt.m123683a(enumC27297eArrM81163a);
    }

    public EnumC27297e(String str, int i14, String str2) {
        this.value = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC27297e[] m81163a() {
        return new EnumC27297e[]{f100343e, f100344f, f100345g};
    }

    public static EnumC27297e valueOf(String str) {
        return (EnumC27297e) Enum.valueOf(EnumC27297e.class, str);
    }

    public static EnumC27297e[] values() {
        return (EnumC27297e[]) f100346h.clone();
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getValue() {
        return this.value;
    }
}
