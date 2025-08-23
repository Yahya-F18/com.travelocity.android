package com.expedia.bookings.data.sdui.element;

import com.expedia.bookings.androidcommon.mojo.adapters.extension.share.MJExtensionShareKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SDUIDatePicker.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001f\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001Ba\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010%\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0018J\u0010\u0010&\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0018J\u0010\u0010'\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0018J\u0010\u0010(\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0018J\t\u0010)\u001a\u00020\rHÆ\u0003J\t\u0010*\u001a\u00020\u000fHÆ\u0003J|\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000fHÆ\u0001¢\u0006\u0002\u0010,J\u0013\u0010-\u001a\u00020\u000f2\b\u0010.\u001a\u0004\u0018\u00010/HÖ\u0003J\t\u00100\u001a\u00020\rHÖ\u0001J\t\u00101\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0096\u0004¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u0017\u0010\u0018R\u0015\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u001a\u0010\u0018R\u0018\u0010\n\u001a\u0004\u0018\u00010\bX\u0096\u0004¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u001b\u0010\u0018R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\bX\u0096\u0004¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u001c\u0010\u0018R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 ¨\u00062"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/element/SDUIDateRangePicker;", "Lcom/expedia/bookings/data/sdui/element/SDUIDatePicker;", "startDatePlaceholderText", "", "endDatePlaceholderText", MJExtensionShareKt.SHARE_TRIP_BUTTON_TEXT, "footer", "selectedStartDate", "", "selectedEndDate", "validDaysLowerBoundInclusive", "validDaysUpperBoundInclusive", "maxNumberOfDaysSelected", "", "sameDaySelectionAllowed", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;IZ)V", "getStartDatePlaceholderText", "()Ljava/lang/String;", "getEndDatePlaceholderText", "getButtonText", "getFooter", "getSelectedStartDate", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getSelectedEndDate", "getValidDaysLowerBoundInclusive", "getValidDaysUpperBoundInclusive", "getMaxNumberOfDaysSelected", "()I", "getSameDaySelectionAllowed", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;IZ)Lcom/expedia/bookings/data/sdui/element/SDUIDateRangePicker;", "equals", "other", "", "hashCode", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class SDUIDateRangePicker extends SDUIDatePicker {

    @NotNull
    private final String buttonText;

    @NotNull
    private final String endDatePlaceholderText;
    private final String footer;
    private final int maxNumberOfDaysSelected;
    private final boolean sameDaySelectionAllowed;
    private final Long selectedEndDate;
    private final Long selectedStartDate;

    @NotNull
    private final String startDatePlaceholderText;
    private final Long validDaysLowerBoundInclusive;
    private final Long validDaysUpperBoundInclusive;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SDUIDateRangePicker(@NotNull String startDatePlaceholderText, @NotNull String endDatePlaceholderText, @NotNull String buttonText, String str, Long l14, Long l15, Long l16, Long l17, int i14, boolean z14) {
        super(null);
        Intrinsics.checkNotNullParameter(startDatePlaceholderText, "startDatePlaceholderText");
        Intrinsics.checkNotNullParameter(endDatePlaceholderText, "endDatePlaceholderText");
        Intrinsics.checkNotNullParameter(buttonText, "buttonText");
        this.startDatePlaceholderText = startDatePlaceholderText;
        this.endDatePlaceholderText = endDatePlaceholderText;
        this.buttonText = buttonText;
        this.footer = str;
        this.selectedStartDate = l14;
        this.selectedEndDate = l15;
        this.validDaysLowerBoundInclusive = l16;
        this.validDaysUpperBoundInclusive = l17;
        this.maxNumberOfDaysSelected = i14;
        this.sameDaySelectionAllowed = z14;
    }

    public static /* synthetic */ SDUIDateRangePicker copy$default(SDUIDateRangePicker sDUIDateRangePicker, String str, String str2, String str3, String str4, Long l14, Long l15, Long l16, Long l17, int i14, boolean z14, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            str = sDUIDateRangePicker.startDatePlaceholderText;
        }
        if ((i15 & 2) != 0) {
            str2 = sDUIDateRangePicker.endDatePlaceholderText;
        }
        if ((i15 & 4) != 0) {
            str3 = sDUIDateRangePicker.buttonText;
        }
        if ((i15 & 8) != 0) {
            str4 = sDUIDateRangePicker.footer;
        }
        if ((i15 & 16) != 0) {
            l14 = sDUIDateRangePicker.selectedStartDate;
        }
        if ((i15 & 32) != 0) {
            l15 = sDUIDateRangePicker.selectedEndDate;
        }
        if ((i15 & 64) != 0) {
            l16 = sDUIDateRangePicker.validDaysLowerBoundInclusive;
        }
        if ((i15 & 128) != 0) {
            l17 = sDUIDateRangePicker.validDaysUpperBoundInclusive;
        }
        if ((i15 & 256) != 0) {
            i14 = sDUIDateRangePicker.maxNumberOfDaysSelected;
        }
        if ((i15 & 512) != 0) {
            z14 = sDUIDateRangePicker.sameDaySelectionAllowed;
        }
        int i16 = i14;
        boolean z15 = z14;
        Long l18 = l16;
        Long l19 = l17;
        Long l24 = l14;
        Long l25 = l15;
        return sDUIDateRangePicker.copy(str, str2, str3, str4, l24, l25, l18, l19, i16, z15);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getStartDatePlaceholderText() {
        return this.startDatePlaceholderText;
    }

    /* renamed from: component10, reason: from getter */
    public final boolean getSameDaySelectionAllowed() {
        return this.sameDaySelectionAllowed;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getEndDatePlaceholderText() {
        return this.endDatePlaceholderText;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getButtonText() {
        return this.buttonText;
    }

    /* renamed from: component4, reason: from getter */
    public final String getFooter() {
        return this.footer;
    }

    /* renamed from: component5, reason: from getter */
    public final Long getSelectedStartDate() {
        return this.selectedStartDate;
    }

    /* renamed from: component6, reason: from getter */
    public final Long getSelectedEndDate() {
        return this.selectedEndDate;
    }

    /* renamed from: component7, reason: from getter */
    public final Long getValidDaysLowerBoundInclusive() {
        return this.validDaysLowerBoundInclusive;
    }

    /* renamed from: component8, reason: from getter */
    public final Long getValidDaysUpperBoundInclusive() {
        return this.validDaysUpperBoundInclusive;
    }

    /* renamed from: component9, reason: from getter */
    public final int getMaxNumberOfDaysSelected() {
        return this.maxNumberOfDaysSelected;
    }

    @NotNull
    public final SDUIDateRangePicker copy(@NotNull String startDatePlaceholderText, @NotNull String endDatePlaceholderText, @NotNull String buttonText, String footer, Long selectedStartDate, Long selectedEndDate, Long validDaysLowerBoundInclusive, Long validDaysUpperBoundInclusive, int maxNumberOfDaysSelected, boolean sameDaySelectionAllowed) {
        Intrinsics.checkNotNullParameter(startDatePlaceholderText, "startDatePlaceholderText");
        Intrinsics.checkNotNullParameter(endDatePlaceholderText, "endDatePlaceholderText");
        Intrinsics.checkNotNullParameter(buttonText, "buttonText");
        return new SDUIDateRangePicker(startDatePlaceholderText, endDatePlaceholderText, buttonText, footer, selectedStartDate, selectedEndDate, validDaysLowerBoundInclusive, validDaysUpperBoundInclusive, maxNumberOfDaysSelected, sameDaySelectionAllowed);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SDUIDateRangePicker)) {
            return false;
        }
        SDUIDateRangePicker sDUIDateRangePicker = (SDUIDateRangePicker) other;
        return Intrinsics.m123810e(this.startDatePlaceholderText, sDUIDateRangePicker.startDatePlaceholderText) && Intrinsics.m123810e(this.endDatePlaceholderText, sDUIDateRangePicker.endDatePlaceholderText) && Intrinsics.m123810e(this.buttonText, sDUIDateRangePicker.buttonText) && Intrinsics.m123810e(this.footer, sDUIDateRangePicker.footer) && Intrinsics.m123810e(this.selectedStartDate, sDUIDateRangePicker.selectedStartDate) && Intrinsics.m123810e(this.selectedEndDate, sDUIDateRangePicker.selectedEndDate) && Intrinsics.m123810e(this.validDaysLowerBoundInclusive, sDUIDateRangePicker.validDaysLowerBoundInclusive) && Intrinsics.m123810e(this.validDaysUpperBoundInclusive, sDUIDateRangePicker.validDaysUpperBoundInclusive) && this.maxNumberOfDaysSelected == sDUIDateRangePicker.maxNumberOfDaysSelected && this.sameDaySelectionAllowed == sDUIDateRangePicker.sameDaySelectionAllowed;
    }

    @Override // com.expedia.bookings.data.sdui.element.SDUIDatePicker
    @NotNull
    public String getButtonText() {
        return this.buttonText;
    }

    @NotNull
    public final String getEndDatePlaceholderText() {
        return this.endDatePlaceholderText;
    }

    @Override // com.expedia.bookings.data.sdui.element.SDUIDatePicker
    public String getFooter() {
        return this.footer;
    }

    public final int getMaxNumberOfDaysSelected() {
        return this.maxNumberOfDaysSelected;
    }

    public final boolean getSameDaySelectionAllowed() {
        return this.sameDaySelectionAllowed;
    }

    public final Long getSelectedEndDate() {
        return this.selectedEndDate;
    }

    @Override // com.expedia.bookings.data.sdui.element.SDUIDatePicker
    public Long getSelectedStartDate() {
        return this.selectedStartDate;
    }

    @Override // com.expedia.bookings.data.sdui.element.SDUIDatePicker
    @NotNull
    public String getStartDatePlaceholderText() {
        return this.startDatePlaceholderText;
    }

    @Override // com.expedia.bookings.data.sdui.element.SDUIDatePicker
    public Long getValidDaysLowerBoundInclusive() {
        return this.validDaysLowerBoundInclusive;
    }

    @Override // com.expedia.bookings.data.sdui.element.SDUIDatePicker
    public Long getValidDaysUpperBoundInclusive() {
        return this.validDaysUpperBoundInclusive;
    }

    public int hashCode() {
        int iHashCode = ((((this.startDatePlaceholderText.hashCode() * 31) + this.endDatePlaceholderText.hashCode()) * 31) + this.buttonText.hashCode()) * 31;
        String str = this.footer;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Long l14 = this.selectedStartDate;
        int iHashCode3 = (iHashCode2 + (l14 == null ? 0 : l14.hashCode())) * 31;
        Long l15 = this.selectedEndDate;
        int iHashCode4 = (iHashCode3 + (l15 == null ? 0 : l15.hashCode())) * 31;
        Long l16 = this.validDaysLowerBoundInclusive;
        int iHashCode5 = (iHashCode4 + (l16 == null ? 0 : l16.hashCode())) * 31;
        Long l17 = this.validDaysUpperBoundInclusive;
        return ((((iHashCode5 + (l17 != null ? l17.hashCode() : 0)) * 31) + Integer.hashCode(this.maxNumberOfDaysSelected)) * 31) + Boolean.hashCode(this.sameDaySelectionAllowed);
    }

    @NotNull
    public String toString() {
        return "SDUIDateRangePicker(startDatePlaceholderText=" + this.startDatePlaceholderText + ", endDatePlaceholderText=" + this.endDatePlaceholderText + ", buttonText=" + this.buttonText + ", footer=" + this.footer + ", selectedStartDate=" + this.selectedStartDate + ", selectedEndDate=" + this.selectedEndDate + ", validDaysLowerBoundInclusive=" + this.validDaysLowerBoundInclusive + ", validDaysUpperBoundInclusive=" + this.validDaysUpperBoundInclusive + ", maxNumberOfDaysSelected=" + this.maxNumberOfDaysSelected + ", sameDaySelectionAllowed=" + this.sameDaySelectionAllowed + ")";
    }
}
