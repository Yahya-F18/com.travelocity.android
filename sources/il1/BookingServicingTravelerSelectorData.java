package il1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: BookingServicingStepperData.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001BI\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0010R\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0016\u001a\u0004\b\u001b\u0010\u0010R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0016\u001a\u0004\b\u001c\u0010\u0010R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u001d\u0010\u0010R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0016\u001a\u0004\b\u001a\u0010\u0010¨\u0006\u001e"}, m122960d2 = {"Lil1/c;", "", "", "adultCount", "", "childAges", "minAdultsPerRoom", "maxTravelerLimit", "minChildrenPerRoom", "maxChildrenPerRoom", "<init>", "(ILjava/util/List;IIII)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "b", "Ljava/util/List;", "()Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", "d", PhoneLaunchActivity.TAG, "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: il1.c, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class BookingServicingTravelerSelectorData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final int adultCount;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Integer> childAges;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final int minAdultsPerRoom;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final int maxTravelerLimit;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final int minChildrenPerRoom;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final int maxChildrenPerRoom;

    public BookingServicingTravelerSelectorData() {
        this(0, null, 0, 0, 0, 0, 63, null);
    }

    /* renamed from: a, reason: from getter */
    public final int getAdultCount() {
        return this.adultCount;
    }

    @NotNull
    /* renamed from: b */
    public final List<Integer> m104344b() {
        return this.childAges;
    }

    /* renamed from: c, reason: from getter */
    public final int getMaxChildrenPerRoom() {
        return this.maxChildrenPerRoom;
    }

    /* renamed from: d, reason: from getter */
    public final int getMaxTravelerLimit() {
        return this.maxTravelerLimit;
    }

    /* renamed from: e, reason: from getter */
    public final int getMinAdultsPerRoom() {
        return this.minAdultsPerRoom;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BookingServicingTravelerSelectorData)) {
            return false;
        }
        BookingServicingTravelerSelectorData bookingServicingTravelerSelectorData = (BookingServicingTravelerSelectorData) other;
        return this.adultCount == bookingServicingTravelerSelectorData.adultCount && Intrinsics.m123810e(this.childAges, bookingServicingTravelerSelectorData.childAges) && this.minAdultsPerRoom == bookingServicingTravelerSelectorData.minAdultsPerRoom && this.maxTravelerLimit == bookingServicingTravelerSelectorData.maxTravelerLimit && this.minChildrenPerRoom == bookingServicingTravelerSelectorData.minChildrenPerRoom && this.maxChildrenPerRoom == bookingServicingTravelerSelectorData.maxChildrenPerRoom;
    }

    /* renamed from: f, reason: from getter */
    public final int getMinChildrenPerRoom() {
        return this.minChildrenPerRoom;
    }

    public int hashCode() {
        return (((((((((Integer.hashCode(this.adultCount) * 31) + this.childAges.hashCode()) * 31) + Integer.hashCode(this.minAdultsPerRoom)) * 31) + Integer.hashCode(this.maxTravelerLimit)) * 31) + Integer.hashCode(this.minChildrenPerRoom)) * 31) + Integer.hashCode(this.maxChildrenPerRoom);
    }

    @NotNull
    public String toString() {
        return "BookingServicingTravelerSelectorData(adultCount=" + this.adultCount + ", childAges=" + this.childAges + ", minAdultsPerRoom=" + this.minAdultsPerRoom + ", maxTravelerLimit=" + this.maxTravelerLimit + ", minChildrenPerRoom=" + this.minChildrenPerRoom + ", maxChildrenPerRoom=" + this.maxChildrenPerRoom + ")";
    }

    public BookingServicingTravelerSelectorData(int i14, @NotNull List<Integer> childAges, int i15, int i16, int i17, int i18) {
        Intrinsics.checkNotNullParameter(childAges, "childAges");
        this.adultCount = i14;
        this.childAges = childAges;
        this.minAdultsPerRoom = i15;
        this.maxTravelerLimit = i16;
        this.minChildrenPerRoom = i17;
        this.maxChildrenPerRoom = i18;
    }

    public /* synthetic */ BookingServicingTravelerSelectorData(int i14, List list, int i15, int i16, int i17, int i18, int i19, DefaultConstructorMarker defaultConstructorMarker) {
        this((i19 & 1) != 0 ? 1 : i14, (i19 & 2) != 0 ? C41063f.m123527n() : list, (i19 & 4) != 0 ? 1 : i15, (i19 & 8) != 0 ? 14 : i16, (i19 & 16) != 0 ? 0 : i17, (i19 & 32) != 0 ? 6 : i18);
    }
}
