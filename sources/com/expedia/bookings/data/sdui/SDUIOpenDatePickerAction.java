package com.expedia.bookings.data.sdui;

import com.expedia.bookings.data.sdui.element.SDUIDatePicker;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SharedActions.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/SDUIOpenDatePickerAction;", "Lcom/expedia/bookings/data/sdui/SDUISearchFormAction;", "datePicker", "Lcom/expedia/bookings/data/sdui/element/SDUIDatePicker;", "analytics", "Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "<init>", "(Lcom/expedia/bookings/data/sdui/element/SDUIDatePicker;Lcom/expedia/bookings/data/sdui/SDUIAnalytics;)V", "getDatePicker", "()Lcom/expedia/bookings/data/sdui/element/SDUIDatePicker;", "getAnalytics", "()Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class SDUIOpenDatePickerAction implements SDUISearchFormAction {
    private final SDUIAnalytics analytics;

    @NotNull
    private final SDUIDatePicker datePicker;

    public SDUIOpenDatePickerAction(@NotNull SDUIDatePicker datePicker, SDUIAnalytics sDUIAnalytics) {
        Intrinsics.checkNotNullParameter(datePicker, "datePicker");
        this.datePicker = datePicker;
        this.analytics = sDUIAnalytics;
    }

    public static /* synthetic */ SDUIOpenDatePickerAction copy$default(SDUIOpenDatePickerAction sDUIOpenDatePickerAction, SDUIDatePicker sDUIDatePicker, SDUIAnalytics sDUIAnalytics, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            sDUIDatePicker = sDUIOpenDatePickerAction.datePicker;
        }
        if ((i14 & 2) != 0) {
            sDUIAnalytics = sDUIOpenDatePickerAction.analytics;
        }
        return sDUIOpenDatePickerAction.copy(sDUIDatePicker, sDUIAnalytics);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final SDUIDatePicker getDatePicker() {
        return this.datePicker;
    }

    /* renamed from: component2, reason: from getter */
    public final SDUIAnalytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    public final SDUIOpenDatePickerAction copy(@NotNull SDUIDatePicker datePicker, SDUIAnalytics analytics) {
        Intrinsics.checkNotNullParameter(datePicker, "datePicker");
        return new SDUIOpenDatePickerAction(datePicker, analytics);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SDUIOpenDatePickerAction)) {
            return false;
        }
        SDUIOpenDatePickerAction sDUIOpenDatePickerAction = (SDUIOpenDatePickerAction) other;
        return Intrinsics.m123810e(this.datePicker, sDUIOpenDatePickerAction.datePicker) && Intrinsics.m123810e(this.analytics, sDUIOpenDatePickerAction.analytics);
    }

    @Override // com.expedia.bookings.data.sdui.SDUIAction
    public SDUIAnalytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    public final SDUIDatePicker getDatePicker() {
        return this.datePicker;
    }

    public int hashCode() {
        int iHashCode = this.datePicker.hashCode() * 31;
        SDUIAnalytics sDUIAnalytics = this.analytics;
        return iHashCode + (sDUIAnalytics == null ? 0 : sDUIAnalytics.hashCode());
    }

    @NotNull
    public String toString() {
        return "SDUIOpenDatePickerAction(datePicker=" + this.datePicker + ", analytics=" + this.analytics + ")";
    }
}
