package com.expedia.bookings.data.sdui.element;

import com.expedia.bookings.androidcommon.mojo.adapters.extension.share.MJExtensionShareKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: SDUIDatePicker.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0012\u0010\u0004\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0012\u0010\b\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007R\u0014\u0010\n\u001a\u0004\u0018\u00010\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0007R\u0014\u0010\f\u001a\u0004\u0018\u00010\rX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u0004\u0018\u00010\rX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000fR\u0014\u0010\u0012\u001a\u0004\u0018\u00010\rX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u000f\u0082\u0001\u0002\u0014\u0015¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/element/SDUIDatePicker;", "Lcom/expedia/bookings/data/sdui/element/SDUIElement;", "<init>", "()V", "startDatePlaceholderText", "", "getStartDatePlaceholderText", "()Ljava/lang/String;", MJExtensionShareKt.SHARE_TRIP_BUTTON_TEXT, "getButtonText", "footer", "getFooter", "selectedStartDate", "", "getSelectedStartDate", "()Ljava/lang/Long;", "validDaysLowerBoundInclusive", "getValidDaysLowerBoundInclusive", "validDaysUpperBoundInclusive", "getValidDaysUpperBoundInclusive", "Lcom/expedia/bookings/data/sdui/element/SDUIDateRangePicker;", "Lcom/expedia/bookings/data/sdui/element/SDUISingleDatePicker;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public abstract class SDUIDatePicker implements SDUIElement {
    public /* synthetic */ SDUIDatePicker(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @NotNull
    public abstract String getButtonText();

    public abstract String getFooter();

    public abstract Long getSelectedStartDate();

    @NotNull
    public abstract String getStartDatePlaceholderText();

    public abstract Long getValidDaysLowerBoundInclusive();

    public abstract Long getValidDaysUpperBoundInclusive();

    private SDUIDatePicker() {
    }
}
