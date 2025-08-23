package com.expedia.bookings.sdui.factory;

import android.content.Context;
import android.view.View;
import au3.C5427b;
import com.expedia.bookings.androidcommon.navigation.TripsAction;
import com.expedia.bookings.data.sdui.SDUIUri;
import com.expedia.bookings.data.sdui.trips.SDUITripItemEventRecommendation;
import com.expedia.bookings.sdui.TripItemEventRecommendationViewModel;
import com.expedia.bookings.sdui.triplist.TripsActionHandler;
import com.expedia.bookings.sdui.triplist.TripsActionHandlerKt;
import fu2.Action;
import j23.AbstractC36062d;
import kotlin.C33745n0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vx3.C78546a;

/* compiled from: TripItemEventRecommendationFactory.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J%\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/sdui/factory/TripItemEventRecommendationFactoryImpl;", "Lcom/expedia/bookings/sdui/factory/TripItemEventRecommendationFactory;", "Lcom/expedia/bookings/sdui/triplist/TripsActionHandler;", "tripsActionHandler", "<init>", "(Lcom/expedia/bookings/sdui/triplist/TripsActionHandler;)V", "Landroid/content/Context;", "context", "Lfu2/a;", "action", "Landroid/view/View;", "view", "", "openUrl", "(Landroid/content/Context;Lfu2/a;Landroid/view/View;)V", "Lcom/expedia/bookings/data/sdui/trips/SDUITripItemEventRecommendation;", "card", "Lj23/d$x;", "create", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripItemEventRecommendation;)Lj23/d$x;", "Lcom/expedia/bookings/sdui/triplist/TripsActionHandler;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class TripItemEventRecommendationFactoryImpl implements TripItemEventRecommendationFactory {
    public static final int $stable = 8;

    @NotNull
    private final TripsActionHandler tripsActionHandler;

    public TripItemEventRecommendationFactoryImpl(@NotNull TripsActionHandler tripsActionHandler) {
        Intrinsics.checkNotNullParameter(tripsActionHandler, "tripsActionHandler");
        this.tripsActionHandler = tripsActionHandler;
    }

    @Override // com.expedia.bookings.sdui.factory.TripItemEventRecommendationFactory
    @NotNull
    public AbstractC36062d.EGTripItemEventRecommendation create(@NotNull SDUITripItemEventRecommendation card) {
        Intrinsics.checkNotNullParameter(card, "card");
        return new AbstractC36062d.EGTripItemEventRecommendation(new TripItemEventRecommendationViewModel(card.getTripItemId(), card.getTripViewId(), new TripItemEventRecommendationFactoryImpl$create$1$1(this)));
    }

    public final void openUrl(@NotNull Context context, @NotNull Action action, @NotNull View view) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(view, "view");
        try {
            this.tripsActionHandler.navigate(new TripsAction.UILink(new SDUIUri.Http(action.getUrl(), ""), false), C33745n0.m100229a(view), context);
        } catch (IllegalStateException e14) {
            C78546a.INSTANCE.m246645k(TripsActionHandlerKt.TRIPS_ACTION_HANDLER_LOGGER).mo246638c(C5427b.m25158c(e14), new Object[0]);
        }
    }
}
