package com.expedia.bookings.sdui.bottomSheet;

import aw3.InterfaceC5605i0;
import com.expedia.bookings.androidcommon.navigation.TripsAction;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsDrawerActionObserver.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/sdui/bottomSheet/TripsDrawerActionObserver;", "", "Lcom/expedia/bookings/androidcommon/navigation/TripsAction;", "action", "", "emit", "(Lcom/expedia/bookings/androidcommon/navigation/TripsAction;)V", "Law3/i0;", "getAction", "()Law3/i0;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface TripsDrawerActionObserver {
    void emit(@NotNull TripsAction action);

    @NotNull
    InterfaceC5605i0<TripsAction> getAction();
}
