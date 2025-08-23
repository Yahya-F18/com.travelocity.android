package com.expedia.bookings.data.sdui.element;

import com.expedia.bookings.androidcommon.mojo.adapters.extension.share.MJExtensionShareKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SDUIDatePicker.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0011J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0011J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0011JR\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u001cJ\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0096\u0004¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0018\u0010\b\u001a\u0004\u0018\u00010\u0007X\u0096\u0004¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0013\u0010\u0011R\u0018\u0010\t\u001a\u0004\u0018\u00010\u0007X\u0096\u0004¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0014\u0010\u0011¨\u0006$"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/element/SDUISingleDatePicker;", "Lcom/expedia/bookings/data/sdui/element/SDUIDatePicker;", "startDatePlaceholderText", "", MJExtensionShareKt.SHARE_TRIP_BUTTON_TEXT, "footer", "selectedStartDate", "", "validDaysLowerBoundInclusive", "validDaysUpperBoundInclusive", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;)V", "getStartDatePlaceholderText", "()Ljava/lang/String;", "getButtonText", "getFooter", "getSelectedStartDate", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getValidDaysLowerBoundInclusive", "getValidDaysUpperBoundInclusive", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;)Lcom/expedia/bookings/data/sdui/element/SDUISingleDatePicker;", "equals", "", "other", "", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class SDUISingleDatePicker extends SDUIDatePicker {

    @NotNull
    private final String buttonText;
    private final String footer;
    private final Long selectedStartDate;

    @NotNull
    private final String startDatePlaceholderText;
    private final Long validDaysLowerBoundInclusive;
    private final Long validDaysUpperBoundInclusive;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SDUISingleDatePicker(@NotNull String startDatePlaceholderText, @NotNull String buttonText, String str, Long l14, Long l15, Long l16) {
        super(null);
        Intrinsics.checkNotNullParameter(startDatePlaceholderText, "startDatePlaceholderText");
        Intrinsics.checkNotNullParameter(buttonText, "buttonText");
        this.startDatePlaceholderText = startDatePlaceholderText;
        this.buttonText = buttonText;
        this.footer = str;
        this.selectedStartDate = l14;
        this.validDaysLowerBoundInclusive = l15;
        this.validDaysUpperBoundInclusive = l16;
    }

    public static /* synthetic */ SDUISingleDatePicker copy$default(SDUISingleDatePicker sDUISingleDatePicker, String str, String str2, String str3, Long l14, Long l15, Long l16, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = sDUISingleDatePicker.startDatePlaceholderText;
        }
        if ((i14 & 2) != 0) {
            str2 = sDUISingleDatePicker.buttonText;
        }
        if ((i14 & 4) != 0) {
            str3 = sDUISingleDatePicker.footer;
        }
        if ((i14 & 8) != 0) {
            l14 = sDUISingleDatePicker.selectedStartDate;
        }
        if ((i14 & 16) != 0) {
            l15 = sDUISingleDatePicker.validDaysLowerBoundInclusive;
        }
        if ((i14 & 32) != 0) {
            l16 = sDUISingleDatePicker.validDaysUpperBoundInclusive;
        }
        Long l17 = l15;
        Long l18 = l16;
        return sDUISingleDatePicker.copy(str, str2, str3, l14, l17, l18);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getStartDatePlaceholderText() {
        return this.startDatePlaceholderText;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getButtonText() {
        return this.buttonText;
    }

    /* renamed from: component3, reason: from getter */
    public final String getFooter() {
        return this.footer;
    }

    /* renamed from: component4, reason: from getter */
    public final Long getSelectedStartDate() {
        return this.selectedStartDate;
    }

    /* renamed from: component5, reason: from getter */
    public final Long getValidDaysLowerBoundInclusive() {
        return this.validDaysLowerBoundInclusive;
    }

    /* renamed from: component6, reason: from getter */
    public final Long getValidDaysUpperBoundInclusive() {
        return this.validDaysUpperBoundInclusive;
    }

    @NotNull
    public final SDUISingleDatePicker copy(@NotNull String startDatePlaceholderText, @NotNull String buttonText, String footer, Long selectedStartDate, Long validDaysLowerBoundInclusive, Long validDaysUpperBoundInclusive) {
        Intrinsics.checkNotNullParameter(startDatePlaceholderText, "startDatePlaceholderText");
        Intrinsics.checkNotNullParameter(buttonText, "buttonText");
        return new SDUISingleDatePicker(startDatePlaceholderText, buttonText, footer, selectedStartDate, validDaysLowerBoundInclusive, validDaysUpperBoundInclusive);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SDUISingleDatePicker)) {
            return false;
        }
        SDUISingleDatePicker sDUISingleDatePicker = (SDUISingleDatePicker) other;
        return Intrinsics.m123810e(this.startDatePlaceholderText, sDUISingleDatePicker.startDatePlaceholderText) && Intrinsics.m123810e(this.buttonText, sDUISingleDatePicker.buttonText) && Intrinsics.m123810e(this.footer, sDUISingleDatePicker.footer) && Intrinsics.m123810e(this.selectedStartDate, sDUISingleDatePicker.selectedStartDate) && Intrinsics.m123810e(this.validDaysLowerBoundInclusive, sDUISingleDatePicker.validDaysLowerBoundInclusive) && Intrinsics.m123810e(this.validDaysUpperBoundInclusive, sDUISingleDatePicker.validDaysUpperBoundInclusive);
    }

    @Override // com.expedia.bookings.data.sdui.element.SDUIDatePicker
    @NotNull
    public String getButtonText() {
        return this.buttonText;
    }

    @Override // com.expedia.bookings.data.sdui.element.SDUIDatePicker
    public String getFooter() {
        return this.footer;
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
        int iHashCode = ((this.startDatePlaceholderText.hashCode() * 31) + this.buttonText.hashCode()) * 31;
        String str = this.footer;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Long l14 = this.selectedStartDate;
        int iHashCode3 = (iHashCode2 + (l14 == null ? 0 : l14.hashCode())) * 31;
        Long l15 = this.validDaysLowerBoundInclusive;
        int iHashCode4 = (iHashCode3 + (l15 == null ? 0 : l15.hashCode())) * 31;
        Long l16 = this.validDaysUpperBoundInclusive;
        return iHashCode4 + (l16 != null ? l16.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SDUISingleDatePicker(startDatePlaceholderText=" + this.startDatePlaceholderText + ", buttonText=" + this.buttonText + ", footer=" + this.footer + ", selectedStartDate=" + this.selectedStartDate + ", validDaysLowerBoundInclusive=" + this.validDaysLowerBoundInclusive + ", validDaysUpperBoundInclusive=" + this.validDaysUpperBoundInclusive + ")";
    }
}
