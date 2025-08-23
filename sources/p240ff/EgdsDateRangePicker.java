package p240ff;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ke.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: EgdsDateRangePicker.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u0012\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0016B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u0014\u0010!¨\u0006\""}, m122960d2 = {"Lff/f;", "Lma/m0;", "", "endDatePlaceholderText", "", "maxNumberOfDaysSelected", "", "sameDaySelectionAllowed", "Lff/f$a;", "selectedEndDate", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;ZLff/f$a;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", "Ljava/lang/Integer;", "b", "()Ljava/lang/Integer;", PhoneLaunchActivity.TAG, "Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Z", "g", "Lff/f$a;", "()Lff/f$a;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ff.f, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class EgdsDateRangePicker implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String endDatePlaceholderText;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final Integer maxNumberOfDaysSelected;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final boolean sameDaySelectionAllowed;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final SelectedEndDate selectedEndDate;

    /* compiled from: EgdsDateRangePicker.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lff/f$a;", "", "", "__typename", "Lke/z;", "date", "<init>", "(Ljava/lang/String;Lke/z;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/z;", "()Lke/z;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ff.f$a, reason: from toString */
    public static final /* data */ class SelectedEndDate {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Date date;

        public SelectedEndDate(@NotNull String __typename, @NotNull Date date) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(date, "date");
            this.__typename = __typename;
            this.date = date;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Date getDate() {
            return this.date;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SelectedEndDate)) {
                return false;
            }
            SelectedEndDate selectedEndDate = (SelectedEndDate) other;
            return Intrinsics.m123810e(this.__typename, selectedEndDate.__typename) && Intrinsics.m123810e(this.date, selectedEndDate.date);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.date.hashCode();
        }

        @NotNull
        public String toString() {
            return "SelectedEndDate(__typename=" + this.__typename + ", date=" + this.date + ")";
        }
    }

    public EgdsDateRangePicker(@NotNull String endDatePlaceholderText, Integer num, boolean z14, SelectedEndDate selectedEndDate) {
        Intrinsics.checkNotNullParameter(endDatePlaceholderText, "endDatePlaceholderText");
        this.endDatePlaceholderText = endDatePlaceholderText;
        this.maxNumberOfDaysSelected = num;
        this.sameDaySelectionAllowed = z14;
        this.selectedEndDate = selectedEndDate;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getEndDatePlaceholderText() {
        return this.endDatePlaceholderText;
    }

    /* renamed from: b, reason: from getter */
    public final Integer getMaxNumberOfDaysSelected() {
        return this.maxNumberOfDaysSelected;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getSameDaySelectionAllowed() {
        return this.sameDaySelectionAllowed;
    }

    /* renamed from: d, reason: from getter */
    public final SelectedEndDate getSelectedEndDate() {
        return this.selectedEndDate;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EgdsDateRangePicker)) {
            return false;
        }
        EgdsDateRangePicker egdsDateRangePicker = (EgdsDateRangePicker) other;
        return Intrinsics.m123810e(this.endDatePlaceholderText, egdsDateRangePicker.endDatePlaceholderText) && Intrinsics.m123810e(this.maxNumberOfDaysSelected, egdsDateRangePicker.maxNumberOfDaysSelected) && this.sameDaySelectionAllowed == egdsDateRangePicker.sameDaySelectionAllowed && Intrinsics.m123810e(this.selectedEndDate, egdsDateRangePicker.selectedEndDate);
    }

    public int hashCode() {
        int iHashCode = this.endDatePlaceholderText.hashCode() * 31;
        Integer num = this.maxNumberOfDaysSelected;
        int iHashCode2 = (((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + Boolean.hashCode(this.sameDaySelectionAllowed)) * 31;
        SelectedEndDate selectedEndDate = this.selectedEndDate;
        return iHashCode2 + (selectedEndDate != null ? selectedEndDate.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "EgdsDateRangePicker(endDatePlaceholderText=" + this.endDatePlaceholderText + ", maxNumberOfDaysSelected=" + this.maxNumberOfDaysSelected + ", sameDaySelectionAllowed=" + this.sameDaySelectionAllowed + ", selectedEndDate=" + this.selectedEndDate + ")";
    }
}
