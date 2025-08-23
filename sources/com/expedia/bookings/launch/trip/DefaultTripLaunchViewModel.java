package com.expedia.bookings.launch.trip;

import com.expedia.bookings.androidcommon.navigation.TripsNavigationEventProducer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DefaultTripLaunchViewModel.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\n\u001a\u00020\u000bH\u0016J\t\u0010\f\u001a\u00020\u0003HÂ\u0003J\t\u0010\r\u001a\u00020\u0005HÂ\u0003J\t\u0010\u000e\u001a\u00020\u0007HÂ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/bookings/launch/trip/DefaultTripLaunchViewModel;", "Lcom/expedia/bookings/launch/trip/TripLaunchViewModel;", "model", "Lcom/expedia/bookings/launch/trip/TripCardModel;", "tracking", "Lcom/expedia/bookings/launch/trip/TripLaunchTracking;", "navEventProducer", "Lcom/expedia/bookings/androidcommon/navigation/TripsNavigationEventProducer;", "<init>", "(Lcom/expedia/bookings/launch/trip/TripCardModel;Lcom/expedia/bookings/launch/trip/TripLaunchTracking;Lcom/expedia/bookings/androidcommon/navigation/TripsNavigationEventProducer;)V", "handleClick", "", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class DefaultTripLaunchViewModel extends TripLaunchViewModel {
    public static final int $stable = 8;

    @NotNull
    private final TripCardModel model;

    @NotNull
    private final TripsNavigationEventProducer navEventProducer;

    @NotNull
    private final TripLaunchTracking tracking;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultTripLaunchViewModel(@NotNull TripCardModel model, @NotNull TripLaunchTracking tracking, @NotNull TripsNavigationEventProducer navEventProducer) {
        super(model);
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(navEventProducer, "navEventProducer");
        this.model = model;
        this.tracking = tracking;
        this.navEventProducer = navEventProducer;
    }

    /* renamed from: component1, reason: from getter */
    private final TripCardModel getModel() {
        return this.model;
    }

    /* renamed from: component2, reason: from getter */
    private final TripLaunchTracking getTracking() {
        return this.tracking;
    }

    /* renamed from: component3, reason: from getter */
    private final TripsNavigationEventProducer getNavEventProducer() {
        return this.navEventProducer;
    }

    public static /* synthetic */ DefaultTripLaunchViewModel copy$default(DefaultTripLaunchViewModel defaultTripLaunchViewModel, TripCardModel tripCardModel, TripLaunchTracking tripLaunchTracking, TripsNavigationEventProducer tripsNavigationEventProducer, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            tripCardModel = defaultTripLaunchViewModel.model;
        }
        if ((i14 & 2) != 0) {
            tripLaunchTracking = defaultTripLaunchViewModel.tracking;
        }
        if ((i14 & 4) != 0) {
            tripsNavigationEventProducer = defaultTripLaunchViewModel.navEventProducer;
        }
        return defaultTripLaunchViewModel.copy(tripCardModel, tripLaunchTracking, tripsNavigationEventProducer);
    }

    @NotNull
    public final DefaultTripLaunchViewModel copy(@NotNull TripCardModel model, @NotNull TripLaunchTracking tracking, @NotNull TripsNavigationEventProducer navEventProducer) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(navEventProducer, "navEventProducer");
        return new DefaultTripLaunchViewModel(model, tracking, navEventProducer);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DefaultTripLaunchViewModel)) {
            return false;
        }
        DefaultTripLaunchViewModel defaultTripLaunchViewModel = (DefaultTripLaunchViewModel) other;
        return Intrinsics.m123810e(this.model, defaultTripLaunchViewModel.model) && Intrinsics.m123810e(this.tracking, defaultTripLaunchViewModel.tracking) && Intrinsics.m123810e(this.navEventProducer, defaultTripLaunchViewModel.navEventProducer);
    }

    @Override // com.expedia.bookings.launch.trip.TripLaunchViewModel
    public void handleClick() {
        this.tracking.trackTripCardClick();
        this.navEventProducer.launchTripOverview(this.model.getFolderId());
    }

    public int hashCode() {
        return (((this.model.hashCode() * 31) + this.tracking.hashCode()) * 31) + this.navEventProducer.hashCode();
    }

    @NotNull
    public String toString() {
        return "DefaultTripLaunchViewModel(model=" + this.model + ", tracking=" + this.tracking + ", navEventProducer=" + this.navEventProducer + ")";
    }
}
