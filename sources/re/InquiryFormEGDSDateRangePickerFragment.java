package re;

import com.expedia.bookings.androidcommon.mojo.adapters.extension.share.MJExtensionShareKt;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ke.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.am0;
import org.jetbrains.annotations.NotNull;

/* compiled from: InquiryFormEGDSDateRangePickerFragment.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u001b\b\u0087\b\u0018\u00002\u00020\u0001:\u0002%\u001dBW\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u000f2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001b\u0010 R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b\u001e\u0010#R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b$\u0010\u001c\u001a\u0004\b%\u0010\u0014R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b&\u0010\u001c\u001a\u0004\b'\u0010\u0014R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b'\u0010\u001c\u001a\u0004\b(\u0010\u0014R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b$\u0010+R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b!\u0010.R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b&\u00101¨\u00062"}, m122960d2 = {"Lre/mx;", "Lma/m0;", "", MJExtensionShareKt.SHARE_TRIP_BUTTON_TEXT, "Lmd0/am0;", "firstDayOfWeek", "", "maxNumberOfDaysSelected", "dateFormat", "startDatePlaceholderText", "endDatePlaceholderText", "Lre/mx$b;", "selectedStartDate", "Lre/mx$a;", "selectedEndDate", "", "showClearDatesButton", "<init>", "(Ljava/lang/String;Lmd0/am0;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lre/mx$b;Lre/mx$a;Ljava/lang/Boolean;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", "Lmd0/am0;", "()Lmd0/am0;", PhoneLaunchActivity.TAG, "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "g", "b", "h", "i", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "j", "Lre/mx$b;", "()Lre/mx$b;", "k", "Lre/mx$a;", "()Lre/mx$a;", "l", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "inquiry_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: re.mx, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class InquiryFormEGDSDateRangePickerFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String buttonText;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final am0 firstDayOfWeek;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final Integer maxNumberOfDaysSelected;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final String dateFormat;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final String startDatePlaceholderText;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final String endDatePlaceholderText;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final SelectedStartDate selectedStartDate;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final SelectedEndDate selectedEndDate;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final Boolean showClearDatesButton;

    /* compiled from: InquiryFormEGDSDateRangePickerFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/mx$a;", "", "", "__typename", "Lke/z;", "date", "<init>", "(Ljava/lang/String;Lke/z;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/z;", "()Lke/z;", "inquiry_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.mx$a, reason: from toString */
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

    /* compiled from: InquiryFormEGDSDateRangePickerFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/mx$b;", "", "", "__typename", "Lke/z;", "date", "<init>", "(Ljava/lang/String;Lke/z;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/z;", "()Lke/z;", "inquiry_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.mx$b, reason: from toString */
    public static final /* data */ class SelectedStartDate {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Date date;

        public SelectedStartDate(@NotNull String __typename, @NotNull Date date) {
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
            if (!(other instanceof SelectedStartDate)) {
                return false;
            }
            SelectedStartDate selectedStartDate = (SelectedStartDate) other;
            return Intrinsics.m123810e(this.__typename, selectedStartDate.__typename) && Intrinsics.m123810e(this.date, selectedStartDate.date);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.date.hashCode();
        }

        @NotNull
        public String toString() {
            return "SelectedStartDate(__typename=" + this.__typename + ", date=" + this.date + ")";
        }
    }

    public InquiryFormEGDSDateRangePickerFragment(@NotNull String buttonText, @NotNull am0 firstDayOfWeek, Integer num, @NotNull String dateFormat, @NotNull String startDatePlaceholderText, @NotNull String endDatePlaceholderText, SelectedStartDate selectedStartDate, SelectedEndDate selectedEndDate, Boolean bool) {
        Intrinsics.checkNotNullParameter(buttonText, "buttonText");
        Intrinsics.checkNotNullParameter(firstDayOfWeek, "firstDayOfWeek");
        Intrinsics.checkNotNullParameter(dateFormat, "dateFormat");
        Intrinsics.checkNotNullParameter(startDatePlaceholderText, "startDatePlaceholderText");
        Intrinsics.checkNotNullParameter(endDatePlaceholderText, "endDatePlaceholderText");
        this.buttonText = buttonText;
        this.firstDayOfWeek = firstDayOfWeek;
        this.maxNumberOfDaysSelected = num;
        this.dateFormat = dateFormat;
        this.startDatePlaceholderText = startDatePlaceholderText;
        this.endDatePlaceholderText = endDatePlaceholderText;
        this.selectedStartDate = selectedStartDate;
        this.selectedEndDate = selectedEndDate;
        this.showClearDatesButton = bool;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getButtonText() {
        return this.buttonText;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getDateFormat() {
        return this.dateFormat;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getEndDatePlaceholderText() {
        return this.endDatePlaceholderText;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final am0 getFirstDayOfWeek() {
        return this.firstDayOfWeek;
    }

    /* renamed from: e, reason: from getter */
    public final Integer getMaxNumberOfDaysSelected() {
        return this.maxNumberOfDaysSelected;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InquiryFormEGDSDateRangePickerFragment)) {
            return false;
        }
        InquiryFormEGDSDateRangePickerFragment inquiryFormEGDSDateRangePickerFragment = (InquiryFormEGDSDateRangePickerFragment) other;
        return Intrinsics.m123810e(this.buttonText, inquiryFormEGDSDateRangePickerFragment.buttonText) && this.firstDayOfWeek == inquiryFormEGDSDateRangePickerFragment.firstDayOfWeek && Intrinsics.m123810e(this.maxNumberOfDaysSelected, inquiryFormEGDSDateRangePickerFragment.maxNumberOfDaysSelected) && Intrinsics.m123810e(this.dateFormat, inquiryFormEGDSDateRangePickerFragment.dateFormat) && Intrinsics.m123810e(this.startDatePlaceholderText, inquiryFormEGDSDateRangePickerFragment.startDatePlaceholderText) && Intrinsics.m123810e(this.endDatePlaceholderText, inquiryFormEGDSDateRangePickerFragment.endDatePlaceholderText) && Intrinsics.m123810e(this.selectedStartDate, inquiryFormEGDSDateRangePickerFragment.selectedStartDate) && Intrinsics.m123810e(this.selectedEndDate, inquiryFormEGDSDateRangePickerFragment.selectedEndDate) && Intrinsics.m123810e(this.showClearDatesButton, inquiryFormEGDSDateRangePickerFragment.showClearDatesButton);
    }

    /* renamed from: f, reason: from getter */
    public final SelectedEndDate getSelectedEndDate() {
        return this.selectedEndDate;
    }

    /* renamed from: g, reason: from getter */
    public final SelectedStartDate getSelectedStartDate() {
        return this.selectedStartDate;
    }

    /* renamed from: h, reason: from getter */
    public final Boolean getShowClearDatesButton() {
        return this.showClearDatesButton;
    }

    public int hashCode() {
        int iHashCode = ((this.buttonText.hashCode() * 31) + this.firstDayOfWeek.hashCode()) * 31;
        Integer num = this.maxNumberOfDaysSelected;
        int iHashCode2 = (((((((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + this.dateFormat.hashCode()) * 31) + this.startDatePlaceholderText.hashCode()) * 31) + this.endDatePlaceholderText.hashCode()) * 31;
        SelectedStartDate selectedStartDate = this.selectedStartDate;
        int iHashCode3 = (iHashCode2 + (selectedStartDate == null ? 0 : selectedStartDate.hashCode())) * 31;
        SelectedEndDate selectedEndDate = this.selectedEndDate;
        int iHashCode4 = (iHashCode3 + (selectedEndDate == null ? 0 : selectedEndDate.hashCode())) * 31;
        Boolean bool = this.showClearDatesButton;
        return iHashCode4 + (bool != null ? bool.hashCode() : 0);
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final String getStartDatePlaceholderText() {
        return this.startDatePlaceholderText;
    }

    @NotNull
    public String toString() {
        return "InquiryFormEGDSDateRangePickerFragment(buttonText=" + this.buttonText + ", firstDayOfWeek=" + this.firstDayOfWeek + ", maxNumberOfDaysSelected=" + this.maxNumberOfDaysSelected + ", dateFormat=" + this.dateFormat + ", startDatePlaceholderText=" + this.startDatePlaceholderText + ", endDatePlaceholderText=" + this.endDatePlaceholderText + ", selectedStartDate=" + this.selectedStartDate + ", selectedEndDate=" + this.selectedEndDate + ", showClearDatesButton=" + this.showClearDatesButton + ")";
    }
}
