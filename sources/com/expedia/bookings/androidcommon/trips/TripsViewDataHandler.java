package com.expedia.bookings.androidcommon.trips;

import android.view.View;
import kb2.TripsViewData;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import t50.TripsUIToast;

/* compiled from: TripsViewDataHandler.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J)\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/trips/TripsViewDataHandler;", "", "Landroid/view/View;", "view", "anchorView", "Lkb2/k2;", "tripsViewData", "", "handle", "(Landroid/view/View;Landroid/view/View;Lkb2/k2;)V", "Lt50/r4;", "tripsUIToast", "convertToTripsViewToast", "(Lt50/r4;)Lkb2/k2;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface TripsViewDataHandler {
    @NotNull
    TripsViewData convertToTripsViewToast(@NotNull TripsUIToast tripsUIToast);

    void handle(@NotNull View view, View anchorView, @NotNull TripsViewData tripsViewData);
}
