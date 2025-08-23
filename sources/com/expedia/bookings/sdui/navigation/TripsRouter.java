package com.expedia.bookings.sdui.navigation;

import android.content.Context;
import com.expedia.bookings.androidcommon.navigation.TripsAction;
import kotlin.C33747p;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsRouter.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J/\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u000f\u0010\u000e¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/sdui/navigation/TripsRouter;", "", "Lcom/expedia/bookings/androidcommon/navigation/TripsAction;", "action", "Li7/p;", "navController", "Landroid/content/Context;", "context", "", "animateTransition", "", "navigate", "(Lcom/expedia/bookings/androidcommon/navigation/TripsAction;Li7/p;Landroid/content/Context;Z)V", "closeBottomMenuIfOpen", "(Li7/p;)V", "closeTripsDialogIfOpen", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface TripsRouter {
    void closeBottomMenuIfOpen(@NotNull C33747p navController);

    void closeTripsDialogIfOpen(@NotNull C33747p navController);

    void navigate(@NotNull TripsAction action, @NotNull C33747p navController, @NotNull Context context, boolean animateTransition);
}
