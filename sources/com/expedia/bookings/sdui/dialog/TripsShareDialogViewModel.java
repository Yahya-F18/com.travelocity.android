package com.expedia.bookings.sdui.dialog;

import com.expedia.bookings.androidcommon.trips.AbstractTripsShareDialogFragmentViewModel;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsShareDialogViewModel.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u0007H&¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/sdui/dialog/TripsShareDialogViewModel;", "Lcom/expedia/bookings/androidcommon/trips/AbstractTripsShareDialogFragmentViewModel;", "<init>", "()V", "loadIntent", "", "tripViewId", "", "filter", "refId", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public abstract class TripsShareDialogViewModel extends AbstractTripsShareDialogFragmentViewModel {
    public static final int $stable = 0;

    public abstract void loadIntent(@NotNull String tripViewId, String filter, String refId);
}
