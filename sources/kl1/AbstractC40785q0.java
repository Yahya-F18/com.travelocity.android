package kl1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import j10.EGDSOpenDatePickerActionFragment;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: BookingServicingCardElement.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, m122960d2 = {"Lkl1/q0;", "", "<init>", "()V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", "Lkl1/q0$a;", "Lkl1/q0$b;", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kl1.q0 */
/* loaded from: classes18.dex */
public abstract class AbstractC40785q0 {

    /* compiled from: BookingServicingCardElement.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\nR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0017\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Lkl1/q0$a;", "Lkl1/q0;", "", "startDate", "endDate", "Lj10/q$b;", "datePicker", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lj10/q$b;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getStartDate", "b", "getEndDate", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lj10/q$b;", "getDatePicker", "()Lj10/q$b;", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kl1.q0$a, reason: from toString */
    public static final /* data */ class OnCheckAvailabilityButtonClicked extends AbstractC40785q0 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String startDate;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String endDate;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final EGDSOpenDatePickerActionFragment.DatePicker datePicker;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OnCheckAvailabilityButtonClicked(String str, String str2, @NotNull EGDSOpenDatePickerActionFragment.DatePicker datePicker) {
            super(null);
            Intrinsics.checkNotNullParameter(datePicker, "datePicker");
            this.startDate = str;
            this.endDate = str2;
            this.datePicker = datePicker;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnCheckAvailabilityButtonClicked)) {
                return false;
            }
            OnCheckAvailabilityButtonClicked onCheckAvailabilityButtonClicked = (OnCheckAvailabilityButtonClicked) other;
            return Intrinsics.m123810e(this.startDate, onCheckAvailabilityButtonClicked.startDate) && Intrinsics.m123810e(this.endDate, onCheckAvailabilityButtonClicked.endDate) && Intrinsics.m123810e(this.datePicker, onCheckAvailabilityButtonClicked.datePicker);
        }

        public int hashCode() {
            String str = this.startDate;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.endDate;
            return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.datePicker.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnCheckAvailabilityButtonClicked(startDate=" + this.startDate + ", endDate=" + this.endDate + ", datePicker=" + this.datePicker + ")";
        }
    }

    /* compiled from: BookingServicingCardElement.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\fR\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lkl1/q0$b;", "Lkl1/q0;", "", "adults", "", "children", "<init>", "(ILjava/util/List;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "getAdults", "b", "Ljava/util/List;", "getChildren", "()Ljava/util/List;", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kl1.q0$b, reason: from toString */
    public static final /* data */ class TravelerSelectorDoneButtonAction extends AbstractC40785q0 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final int adults;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Integer> children;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TravelerSelectorDoneButtonAction(int i14, @NotNull List<Integer> children) {
            super(null);
            Intrinsics.checkNotNullParameter(children, "children");
            this.adults = i14;
            this.children = children;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TravelerSelectorDoneButtonAction)) {
                return false;
            }
            TravelerSelectorDoneButtonAction travelerSelectorDoneButtonAction = (TravelerSelectorDoneButtonAction) other;
            return this.adults == travelerSelectorDoneButtonAction.adults && Intrinsics.m123810e(this.children, travelerSelectorDoneButtonAction.children);
        }

        public int hashCode() {
            return (Integer.hashCode(this.adults) * 31) + this.children.hashCode();
        }

        @NotNull
        public String toString() {
            return "TravelerSelectorDoneButtonAction(adults=" + this.adults + ", children=" + this.children + ")";
        }
    }

    public /* synthetic */ AbstractC40785q0(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public AbstractC40785q0() {
    }
}
