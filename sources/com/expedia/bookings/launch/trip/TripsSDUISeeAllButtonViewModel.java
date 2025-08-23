package com.expedia.bookings.launch.trip;

import android.view.View;
import com.expedia.bookings.androidcommon.navigation.TripsAction;
import com.expedia.bookings.androidcommon.navigation.TripsNavigationEventProducer;
import io.ably.lib.transport.Defaults;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsSDUISeeAllButtonViewModel.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÂ\u0003J\t\u0010\u0014\u001a\u00020\u0007HÂ\u0003J\t\u0010\u0015\u001a\u00020\tHÂ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, m122960d2 = {"Lcom/expedia/bookings/launch/trip/TripsSDUISeeAllButtonViewModel;", "Lcom/expedia/bookings/launch/trip/TripsSeeAllButtonViewModel;", "buttonTitle", "", "tripLaunchTracking", "Lcom/expedia/bookings/launch/trip/TripLaunchTracking;", "navigationEventProducer", "Lcom/expedia/bookings/androidcommon/navigation/TripsNavigationEventProducer;", "action", "Lcom/expedia/bookings/androidcommon/navigation/TripsAction$DeepLinkAction;", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/launch/trip/TripLaunchTracking;Lcom/expedia/bookings/androidcommon/navigation/TripsNavigationEventProducer;Lcom/expedia/bookings/androidcommon/navigation/TripsAction$DeepLinkAction;)V", "getButtonTitle", "()Ljava/lang/String;", "onClick", "", Defaults.ABLY_VERSION_PARAM, "Landroid/view/View;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class TripsSDUISeeAllButtonViewModel implements TripsSeeAllButtonViewModel {
    public static final int $stable = 8;

    @NotNull
    private final TripsAction.DeepLinkAction action;

    @NotNull
    private final String buttonTitle;

    @NotNull
    private final TripsNavigationEventProducer navigationEventProducer;

    @NotNull
    private final TripLaunchTracking tripLaunchTracking;

    public TripsSDUISeeAllButtonViewModel(@NotNull String buttonTitle, @NotNull TripLaunchTracking tripLaunchTracking, @NotNull TripsNavigationEventProducer navigationEventProducer, @NotNull TripsAction.DeepLinkAction action) {
        Intrinsics.checkNotNullParameter(buttonTitle, "buttonTitle");
        Intrinsics.checkNotNullParameter(tripLaunchTracking, "tripLaunchTracking");
        Intrinsics.checkNotNullParameter(navigationEventProducer, "navigationEventProducer");
        Intrinsics.checkNotNullParameter(action, "action");
        this.buttonTitle = buttonTitle;
        this.tripLaunchTracking = tripLaunchTracking;
        this.navigationEventProducer = navigationEventProducer;
        this.action = action;
    }

    /* renamed from: component2, reason: from getter */
    private final TripLaunchTracking getTripLaunchTracking() {
        return this.tripLaunchTracking;
    }

    /* renamed from: component3, reason: from getter */
    private final TripsNavigationEventProducer getNavigationEventProducer() {
        return this.navigationEventProducer;
    }

    /* renamed from: component4, reason: from getter */
    private final TripsAction.DeepLinkAction getAction() {
        return this.action;
    }

    public static /* synthetic */ TripsSDUISeeAllButtonViewModel copy$default(TripsSDUISeeAllButtonViewModel tripsSDUISeeAllButtonViewModel, String str, TripLaunchTracking tripLaunchTracking, TripsNavigationEventProducer tripsNavigationEventProducer, TripsAction.DeepLinkAction deepLinkAction, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = tripsSDUISeeAllButtonViewModel.buttonTitle;
        }
        if ((i14 & 2) != 0) {
            tripLaunchTracking = tripsSDUISeeAllButtonViewModel.tripLaunchTracking;
        }
        if ((i14 & 4) != 0) {
            tripsNavigationEventProducer = tripsSDUISeeAllButtonViewModel.navigationEventProducer;
        }
        if ((i14 & 8) != 0) {
            deepLinkAction = tripsSDUISeeAllButtonViewModel.action;
        }
        return tripsSDUISeeAllButtonViewModel.copy(str, tripLaunchTracking, tripsNavigationEventProducer, deepLinkAction);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getButtonTitle() {
        return this.buttonTitle;
    }

    @NotNull
    public final TripsSDUISeeAllButtonViewModel copy(@NotNull String buttonTitle, @NotNull TripLaunchTracking tripLaunchTracking, @NotNull TripsNavigationEventProducer navigationEventProducer, @NotNull TripsAction.DeepLinkAction action) {
        Intrinsics.checkNotNullParameter(buttonTitle, "buttonTitle");
        Intrinsics.checkNotNullParameter(tripLaunchTracking, "tripLaunchTracking");
        Intrinsics.checkNotNullParameter(navigationEventProducer, "navigationEventProducer");
        Intrinsics.checkNotNullParameter(action, "action");
        return new TripsSDUISeeAllButtonViewModel(buttonTitle, tripLaunchTracking, navigationEventProducer, action);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsSDUISeeAllButtonViewModel)) {
            return false;
        }
        TripsSDUISeeAllButtonViewModel tripsSDUISeeAllButtonViewModel = (TripsSDUISeeAllButtonViewModel) other;
        return Intrinsics.m123810e(this.buttonTitle, tripsSDUISeeAllButtonViewModel.buttonTitle) && Intrinsics.m123810e(this.tripLaunchTracking, tripsSDUISeeAllButtonViewModel.tripLaunchTracking) && Intrinsics.m123810e(this.navigationEventProducer, tripsSDUISeeAllButtonViewModel.navigationEventProducer) && Intrinsics.m123810e(this.action, tripsSDUISeeAllButtonViewModel.action);
    }

    @Override // com.expedia.bookings.launch.trip.TripsSeeAllButtonViewModel
    @NotNull
    public String getButtonTitle() {
        return this.buttonTitle;
    }

    public int hashCode() {
        return (((((this.buttonTitle.hashCode() * 31) + this.tripLaunchTracking.hashCode()) * 31) + this.navigationEventProducer.hashCode()) * 31) + this.action.hashCode();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@NotNull View v14) {
        Intrinsics.checkNotNullParameter(v14, "v");
        this.tripLaunchTracking.trackSeeAllPossibleTripButtonClick();
        this.navigationEventProducer.navigate(this.action);
    }

    @NotNull
    public String toString() {
        return "TripsSDUISeeAllButtonViewModel(buttonTitle=" + this.buttonTitle + ", tripLaunchTracking=" + this.tripLaunchTracking + ", navigationEventProducer=" + this.navigationEventProducer + ", action=" + this.action + ")";
    }
}
