package il1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: BookingServicingStepperData.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J*\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u000e\"\u0004\b\u0015\u0010\u0016R(\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Lil1/d;", "", "", "adults", "", "children", "<init>", "(ILjava/util/List;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(ILjava/util/List;)Lil1/d;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "setAdults", "(I)V", "b", "Ljava/util/List;", "d", "()Ljava/util/List;", "setChildren", "(Ljava/util/List;)V", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: il1.d, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class BookingServicingTravelerStepInputData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public int adults;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public List<Integer> children;

    /* JADX WARN: Multi-variable type inference failed */
    public BookingServicingTravelerStepInputData() {
        this(0, null, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public static /* synthetic */ BookingServicingTravelerStepInputData m104349b(BookingServicingTravelerStepInputData bookingServicingTravelerStepInputData, int i14, List list, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            i14 = bookingServicingTravelerStepInputData.adults;
        }
        if ((i15 & 2) != 0) {
            list = bookingServicingTravelerStepInputData.children;
        }
        return bookingServicingTravelerStepInputData.m104350a(i14, list);
    }

    @NotNull
    /* renamed from: a */
    public final BookingServicingTravelerStepInputData m104350a(int adults, @NotNull List<Integer> children) {
        Intrinsics.checkNotNullParameter(children, "children");
        return new BookingServicingTravelerStepInputData(adults, children);
    }

    /* renamed from: c, reason: from getter */
    public final int getAdults() {
        return this.adults;
    }

    @NotNull
    /* renamed from: d */
    public final List<Integer> m104352d() {
        return this.children;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BookingServicingTravelerStepInputData)) {
            return false;
        }
        BookingServicingTravelerStepInputData bookingServicingTravelerStepInputData = (BookingServicingTravelerStepInputData) other;
        return this.adults == bookingServicingTravelerStepInputData.adults && Intrinsics.m123810e(this.children, bookingServicingTravelerStepInputData.children);
    }

    public int hashCode() {
        return (Integer.hashCode(this.adults) * 31) + this.children.hashCode();
    }

    @NotNull
    public String toString() {
        return "BookingServicingTravelerStepInputData(adults=" + this.adults + ", children=" + this.children + ")";
    }

    public BookingServicingTravelerStepInputData(int i14, @NotNull List<Integer> children) {
        Intrinsics.checkNotNullParameter(children, "children");
        this.adults = i14;
        this.children = children;
    }

    public /* synthetic */ BookingServicingTravelerStepInputData(int i14, List list, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this((i15 & 1) != 0 ? 1 : i14, (i15 & 2) != 0 ? C41063f.m123527n() : list);
    }
}
