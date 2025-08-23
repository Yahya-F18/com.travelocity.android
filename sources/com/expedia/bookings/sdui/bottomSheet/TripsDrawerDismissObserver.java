package com.expedia.bookings.sdui.bottomSheet;

import com.expedia.bookings.androidcommon.navigation.TripsAction;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;

/* compiled from: TripsDrawerDismissObserver.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0015\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0003H&¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/sdui/bottomSheet/TripsDrawerDismissObserver;", "", "Lvt3/b;", "Lcom/expedia/bookings/androidcommon/navigation/TripsAction;", "watch", "()Lvt3/b;", "action", "", "emit", "(Lcom/expedia/bookings/androidcommon/navigation/TripsAction;)V", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface TripsDrawerDismissObserver {
    void emit(@NotNull TripsAction action);

    @NotNull
    C78332b<TripsAction> watch();
}
