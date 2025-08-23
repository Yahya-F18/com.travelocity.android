package com.expedia.bookings.sdui.triplist;

import android.content.Context;
import android.view.View;
import com.expedia.bookings.androidcommon.navigation.TripsAction;
import com.expedia.bookings.data.sdui.SDUIAnalytics;
import kotlin.C33747p;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsActionHandler.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J3\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH&¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH&¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/bookings/sdui/triplist/TripsActionHandler;", "", "Landroid/view/View;", "view", "Lcom/expedia/bookings/androidcommon/navigation/TripsAction;", "action", "Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "analytics", "", "enabledForOfflineView", "", "onClick", "(Landroid/view/View;Lcom/expedia/bookings/androidcommon/navigation/TripsAction;Lcom/expedia/bookings/data/sdui/SDUIAnalytics;Ljava/lang/Boolean;)V", "Li7/p;", "navController", "Landroid/content/Context;", "context", "navigate", "(Lcom/expedia/bookings/androidcommon/navigation/TripsAction;Li7/p;Landroid/content/Context;)V", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface TripsActionHandler {
    void navigate(@NotNull TripsAction action, @NotNull C33747p navController, @NotNull Context context);

    void onClick(@NotNull View view, @NotNull TripsAction action, SDUIAnalytics analytics, Boolean enabledForOfflineView);
}
