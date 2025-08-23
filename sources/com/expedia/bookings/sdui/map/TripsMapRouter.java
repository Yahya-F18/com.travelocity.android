package com.expedia.bookings.sdui.map;

import android.view.View;
import com.salesforce.marketingcloud.storage.p158db.C20311h;
import io.ably.lib.transport.Defaults;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsMapRouter.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J \u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH&¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/sdui/map/TripsMapRouter;", "", "navigateUp", "", Defaults.ABLY_VERSION_PARAM, "Landroid/view/View;", "findDirections", C20311h.a.f69492b, "", C20311h.a.f69493c, "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface TripsMapRouter {
    void findDirections(@NotNull View v14, float latitude, float longitude);

    void navigateUp(@NotNull View v14);
}
