package com.expedia.bookings.sdui.map;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.salesforce.marketingcloud.storage.p158db.C20311h;
import io.ably.lib.transport.Defaults;
import kotlin.C33745n0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsMapRouter.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J \u0010\n\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/bookings/sdui/map/TripsMapRouterImpl;", "Lcom/expedia/bookings/sdui/map/TripsMapRouter;", "intentFactory", "Lcom/expedia/bookings/sdui/map/ImplicitIntentFactory;", "<init>", "(Lcom/expedia/bookings/sdui/map/ImplicitIntentFactory;)V", "navigateUp", "", Defaults.ABLY_VERSION_PARAM, "Landroid/view/View;", "findDirections", C20311h.a.f69492b, "", C20311h.a.f69493c, "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class TripsMapRouterImpl implements TripsMapRouter {
    public static final int $stable = 8;

    @NotNull
    private final ImplicitIntentFactory intentFactory;

    public TripsMapRouterImpl(@NotNull ImplicitIntentFactory intentFactory) {
        Intrinsics.checkNotNullParameter(intentFactory, "intentFactory");
        this.intentFactory = intentFactory;
    }

    @Override // com.expedia.bookings.sdui.map.TripsMapRouter
    public void findDirections(@NotNull View v14, float latitude, float longitude) {
        Intrinsics.checkNotNullParameter(v14, "v");
        Context context = v14.getContext();
        ImplicitIntentFactory implicitIntentFactory = this.intentFactory;
        Intrinsics.m123812g(context);
        Intent intentCreateOpenMapCoordsQueryIntent = implicitIntentFactory.createOpenMapCoordsQueryIntent(context, latitude, longitude);
        if (intentCreateOpenMapCoordsQueryIntent.resolveActivity(context.getPackageManager()) != null) {
            context.startActivity(intentCreateOpenMapCoordsQueryIntent);
        }
    }

    @Override // com.expedia.bookings.sdui.map.TripsMapRouter
    public void navigateUp(@NotNull View v14) {
        Intrinsics.checkNotNullParameter(v14, "v");
        C33745n0.m100229a(v14).m100281d0();
    }
}
