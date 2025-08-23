package com.expedia.bookings.sdui.bottomSheet;

import aw3.InterfaceC5604i;
import com.expedia.bookings.androidcommon.navigation.TripsAction;
import com.expedia.bookings.data.sdui.trips.SDUITripsView;
import com.expedia.bookings.platformfeatures.result.EGResult;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsDrawerActionHandler.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J#\u0010\u0006\u001a\u000e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0005\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\t\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Lcom/expedia/bookings/sdui/bottomSheet/TripsDrawerActionHandler;", "", "Lcom/expedia/bookings/androidcommon/navigation/TripsAction;", "action", "Law3/i;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "handle", "(Lcom/expedia/bookings/androidcommon/navigation/TripsAction;)Law3/i;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsView;", "handleObserved", "", "handleDismiss", "(Lcom/expedia/bookings/androidcommon/navigation/TripsAction;)Z", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface TripsDrawerActionHandler {
    InterfaceC5604i<EGResult<?>> handle(@NotNull TripsAction action);

    boolean handleDismiss(@NotNull TripsAction action);

    @NotNull
    InterfaceC5604i<EGResult<SDUITripsView>> handleObserved(@NotNull TripsAction action);
}
