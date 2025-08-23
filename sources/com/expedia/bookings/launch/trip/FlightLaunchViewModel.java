package com.expedia.bookings.launch.trip;

import com.expedia.bookings.C9869R;
import com.expedia.bookings.androidcommon.navigation.TripsNavigationEventProducer;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.itin.flight.details.summary.segment.FlightItinSegmentSummaryViewModelImpl;
import com.expedia.bookings.itin.tripstore.data.ItinTime;
import com.expedia.bookings.itin.tripstore.data.TripFolderLOB;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import xs3.InterfaceC83962c;
import zs3.InterfaceC88517g;

/* compiled from: FlightLaunchViewModel.kt */
@Metadata(m122959d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÂ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0004HÂ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0006HÂ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\bHÂ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\nHÂ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001f\u0010\u001eJB\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\nHÆ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\"\u0010#J\u0010\u0010%\u001a\u00020$HÖ\u0001¢\u0006\u0004\b%\u0010&J\u001a\u0010*\u001a\u00020)2\b\u0010(\u001a\u0004\u0018\u00010'HÖ\u0003¢\u0006\u0004\b*\u0010+R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010,R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010-R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010.R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010/R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u00100R$\u00102\u001a\u0004\u0018\u0001018\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\u0016\u00109\u001a\u0002088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R \u0010=\u001a\b\u0012\u0004\u0012\u00020<0;8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@¨\u0006A"}, m122960d2 = {"Lcom/expedia/bookings/launch/trip/FlightLaunchViewModel;", "Lcom/expedia/bookings/launch/trip/TripLaunchViewModel;", "Lcom/expedia/bookings/launch/trip/FlightCardModel;", "model", "Lcom/expedia/bookings/launch/trip/TripLaunchTracking;", "tracking", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "Lcom/expedia/bookings/itin/flight/details/summary/segment/FlightItinSegmentSummaryViewModelImpl;", "flightItinSegmentSummaryViewModel", "Lcom/expedia/bookings/androidcommon/navigation/TripsNavigationEventProducer;", "navEventProducer", "<init>", "(Lcom/expedia/bookings/launch/trip/FlightCardModel;Lcom/expedia/bookings/launch/trip/TripLaunchTracking;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/itin/flight/details/summary/segment/FlightItinSegmentSummaryViewModelImpl;Lcom/expedia/bookings/androidcommon/navigation/TripsNavigationEventProducer;)V", "", "localTime", "", "setDepartureTimeToSubtitle", "(Ljava/lang/String;)V", "component1", "()Lcom/expedia/bookings/launch/trip/FlightCardModel;", "component2", "()Lcom/expedia/bookings/launch/trip/TripLaunchTracking;", "component3", "()Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "component4", "()Lcom/expedia/bookings/itin/flight/details/summary/segment/FlightItinSegmentSummaryViewModelImpl;", "component5", "()Lcom/expedia/bookings/androidcommon/navigation/TripsNavigationEventProducer;", "updateViews", "()V", "handleClick", "copy", "(Lcom/expedia/bookings/launch/trip/FlightCardModel;Lcom/expedia/bookings/launch/trip/TripLaunchTracking;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/itin/flight/details/summary/segment/FlightItinSegmentSummaryViewModelImpl;Lcom/expedia/bookings/androidcommon/navigation/TripsNavigationEventProducer;)Lcom/expedia/bookings/launch/trip/FlightLaunchViewModel;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/expedia/bookings/launch/trip/FlightCardModel;", "Lcom/expedia/bookings/launch/trip/TripLaunchTracking;", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "Lcom/expedia/bookings/itin/flight/details/summary/segment/FlightItinSegmentSummaryViewModelImpl;", "Lcom/expedia/bookings/androidcommon/navigation/TripsNavigationEventProducer;", "Lxs3/c;", "subscription", "Lxs3/c;", "getSubscription", "()Lxs3/c;", "setSubscription", "(Lxs3/c;)V", "Lcom/expedia/bookings/itin/flight/details/summary/segment/FlightItinSegmentSummaryViewModelImpl$FlightStatus;", "flightStatus", "Lcom/expedia/bookings/itin/flight/details/summary/segment/FlightItinSegmentSummaryViewModelImpl$FlightStatus;", "", "Lcom/expedia/bookings/itin/tripstore/data/TripFolderLOB;", "sortedLobs", "Ljava/util/List;", "getSortedLobs", "()Ljava/util/List;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class FlightLaunchViewModel extends TripLaunchViewModel {
    public static final int $stable = 8;

    @NotNull
    private final FlightItinSegmentSummaryViewModelImpl flightItinSegmentSummaryViewModel;

    @NotNull
    private FlightItinSegmentSummaryViewModelImpl.FlightStatus flightStatus;

    @NotNull
    private final FlightCardModel model;

    @NotNull
    private final TripsNavigationEventProducer navEventProducer;

    @NotNull
    private final List<TripFolderLOB> sortedLobs;

    @NotNull
    private final StringSource stringSource;
    private InterfaceC83962c subscription;

    @NotNull
    private final TripLaunchTracking tracking;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlightLaunchViewModel(@NotNull FlightCardModel model, @NotNull TripLaunchTracking tracking, @NotNull StringSource stringSource, @NotNull FlightItinSegmentSummaryViewModelImpl flightItinSegmentSummaryViewModel, @NotNull TripsNavigationEventProducer navEventProducer) {
        super(model.getTripCardModel());
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(flightItinSegmentSummaryViewModel, "flightItinSegmentSummaryViewModel");
        Intrinsics.checkNotNullParameter(navEventProducer, "navEventProducer");
        this.model = model;
        this.tracking = tracking;
        this.stringSource = stringSource;
        this.flightItinSegmentSummaryViewModel = flightItinSegmentSummaryViewModel;
        this.navEventProducer = navEventProducer;
        this.flightStatus = FlightItinSegmentSummaryViewModelImpl.FlightStatus.NO_DATA;
        this.sortedLobs = C41062e.m123518e(TripFolderLOB.AIR);
        this.subscription = flightItinSegmentSummaryViewModel.getUpdateFlightStatusViewsSubject().subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.launch.trip.FlightLaunchViewModel.1
            @Override // zs3.InterfaceC88517g
            public final void accept(FlightItinSegmentSummaryViewModelImpl.FlightStatsParams flightStatsParams) {
                FlightLaunchViewModel.this.getBadgeDataSubject().onNext(new BadgeData(flightStatsParams.getFlightStatus().getBadgeStatus(), flightStatsParams.getFlightStatusText(), flightStatsParams.getFlightStatusTextContDesc()));
                String newDepartureTimeText = flightStatsParams.getNewDepartureTimeText();
                if (newDepartureTimeText != null && (!StringsKt.m130339n0(newDepartureTimeText))) {
                    FlightLaunchViewModel.this.setDepartureTimeToSubtitle(newDepartureTimeText);
                }
                FlightLaunchViewModel.this.flightStatus = flightStatsParams.getFlightStatus();
                if (FlightLaunchViewModel.this.flightStatus == FlightItinSegmentSummaryViewModelImpl.FlightStatus.CANCELLED) {
                    FlightLaunchViewModel.this.getSubtitleSubject().onNext("");
                    FlightLaunchViewModel.this.getSubtitleContDescSubject().onNext("");
                }
                InterfaceC83962c subscription = FlightLaunchViewModel.this.getSubscription();
                if (subscription != null) {
                    subscription.dispose();
                }
            }
        });
        ItinTime departureTime = model.getFlight().getDepartureTime();
        String localizedShortTime = departureTime != null ? departureTime.getLocalizedShortTime() : null;
        if (localizedShortTime == null || !(!StringsKt.m130339n0(localizedShortTime))) {
            return;
        }
        setDepartureTimeToSubtitle(localizedShortTime);
    }

    /* renamed from: component1, reason: from getter */
    private final FlightCardModel getModel() {
        return this.model;
    }

    /* renamed from: component2, reason: from getter */
    private final TripLaunchTracking getTracking() {
        return this.tracking;
    }

    /* renamed from: component3, reason: from getter */
    private final StringSource getStringSource() {
        return this.stringSource;
    }

    /* renamed from: component4, reason: from getter */
    private final FlightItinSegmentSummaryViewModelImpl getFlightItinSegmentSummaryViewModel() {
        return this.flightItinSegmentSummaryViewModel;
    }

    /* renamed from: component5, reason: from getter */
    private final TripsNavigationEventProducer getNavEventProducer() {
        return this.navEventProducer;
    }

    public static /* synthetic */ FlightLaunchViewModel copy$default(FlightLaunchViewModel flightLaunchViewModel, FlightCardModel flightCardModel, TripLaunchTracking tripLaunchTracking, StringSource stringSource, FlightItinSegmentSummaryViewModelImpl flightItinSegmentSummaryViewModelImpl, TripsNavigationEventProducer tripsNavigationEventProducer, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            flightCardModel = flightLaunchViewModel.model;
        }
        if ((i14 & 2) != 0) {
            tripLaunchTracking = flightLaunchViewModel.tracking;
        }
        if ((i14 & 4) != 0) {
            stringSource = flightLaunchViewModel.stringSource;
        }
        if ((i14 & 8) != 0) {
            flightItinSegmentSummaryViewModelImpl = flightLaunchViewModel.flightItinSegmentSummaryViewModel;
        }
        if ((i14 & 16) != 0) {
            tripsNavigationEventProducer = flightLaunchViewModel.navEventProducer;
        }
        TripsNavigationEventProducer tripsNavigationEventProducer2 = tripsNavigationEventProducer;
        StringSource stringSource2 = stringSource;
        return flightLaunchViewModel.copy(flightCardModel, tripLaunchTracking, stringSource2, flightItinSegmentSummaryViewModelImpl, tripsNavigationEventProducer2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setDepartureTimeToSubtitle(String localTime) {
        String strFetchWithFormat = this.stringSource.fetchWithFormat(C9869R.string.departs_at_TEMPLATE, localTime);
        getSubtitleSubject().onNext(strFetchWithFormat);
        getSubtitleContDescSubject().onNext(strFetchWithFormat);
    }

    @NotNull
    public final FlightLaunchViewModel copy(@NotNull FlightCardModel model, @NotNull TripLaunchTracking tracking, @NotNull StringSource stringSource, @NotNull FlightItinSegmentSummaryViewModelImpl flightItinSegmentSummaryViewModel, @NotNull TripsNavigationEventProducer navEventProducer) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(flightItinSegmentSummaryViewModel, "flightItinSegmentSummaryViewModel");
        Intrinsics.checkNotNullParameter(navEventProducer, "navEventProducer");
        return new FlightLaunchViewModel(model, tracking, stringSource, flightItinSegmentSummaryViewModel, navEventProducer);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightLaunchViewModel)) {
            return false;
        }
        FlightLaunchViewModel flightLaunchViewModel = (FlightLaunchViewModel) other;
        return Intrinsics.m123810e(this.model, flightLaunchViewModel.model) && Intrinsics.m123810e(this.tracking, flightLaunchViewModel.tracking) && Intrinsics.m123810e(this.stringSource, flightLaunchViewModel.stringSource) && Intrinsics.m123810e(this.flightItinSegmentSummaryViewModel, flightLaunchViewModel.flightItinSegmentSummaryViewModel) && Intrinsics.m123810e(this.navEventProducer, flightLaunchViewModel.navEventProducer);
    }

    @Override // com.expedia.bookings.launch.trip.TripLaunchViewModel
    @NotNull
    public List<TripFolderLOB> getSortedLobs() {
        return this.sortedLobs;
    }

    public final InterfaceC83962c getSubscription() {
        return this.subscription;
    }

    @Override // com.expedia.bookings.launch.trip.TripLaunchViewModel
    public void handleClick() {
        this.tracking.trackFlightCardClick(this.flightStatus);
        this.navEventProducer.launchTripOverview(this.model.getTripCardModel().getFolderId());
    }

    public int hashCode() {
        return (((((((this.model.hashCode() * 31) + this.tracking.hashCode()) * 31) + this.stringSource.hashCode()) * 31) + this.flightItinSegmentSummaryViewModel.hashCode()) * 31) + this.navEventProducer.hashCode();
    }

    public final void setSubscription(InterfaceC83962c interfaceC83962c) {
        this.subscription = interfaceC83962c;
    }

    @NotNull
    public String toString() {
        return "FlightLaunchViewModel(model=" + this.model + ", tracking=" + this.tracking + ", stringSource=" + this.stringSource + ", flightItinSegmentSummaryViewModel=" + this.flightItinSegmentSummaryViewModel + ", navEventProducer=" + this.navEventProducer + ")";
    }

    @Override // com.expedia.bookings.launch.trip.TripLaunchViewModel
    public void updateViews() {
        this.flightItinSegmentSummaryViewModel.getBindViewsSubject().onNext(this.flightItinSegmentSummaryViewModel.getSummaryWidgetParams(this.model.getFlight(), null));
    }
}
