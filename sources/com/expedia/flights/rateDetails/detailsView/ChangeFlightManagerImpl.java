package com.expedia.flights.rateDetails.detailsView;

import com.expedia.flights.details.tracking.FlightsDetailsViewTracking;
import com.expedia.flights.network.extensions.FlightsSearchGraphQLExtensionsKt;
import com.expedia.flights.shared.FlightsConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41068k;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p415lq.FlightsAction;
import p714wr.FlightsStandardFareSelectedJourneyDetails;
import vt3.C78331a;
import vt3.C78332b;
import zs3.InterfaceC88517g;

/* compiled from: ChangeFlightManagerImpl.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B5\b\u0007\u0012\u0012\b\u0001\u0010\u0005\u001a\f\u0012\b\u0012\u00060\u0003j\u0002`\u00040\u0002\u0012\u000e\b\u0001\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\n\u0010\r\u001a\u00060\u0003j\u0002`\u0004H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0011\u001a\u00020\u000e2\n\u0010\r\u001a\u00060\u0003j\u0002`\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\u0010J\u001b\u0010\u0012\u001a\u00020\u000e2\n\u0010\r\u001a\u00060\u0003j\u0002`\u0004H\u0016¢\u0006\u0004\b\u0012\u0010\u0010J\u001b\u0010\u0014\u001a\u00020\u00132\n\u0010\r\u001a\u00060\u0003j\u0002`\u0004H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001b\u0010\u0016\u001a\u00020\u00132\n\u0010\r\u001a\u00060\u0003j\u0002`\u0004H\u0016¢\u0006\u0004\b\u0016\u0010\u0015J\u001b\u0010\u0017\u001a\u00020\u00132\n\u0010\r\u001a\u00060\u0003j\u0002`\u0004H\u0016¢\u0006\u0004\b\u0017\u0010\u0015R!\u0010\u0005\u001a\f\u0012\b\u0012\u00060\u0003j\u0002`\u00040\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u001cR\u0016\u0010\u001d\u001a\u00020\u00078\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, m122960d2 = {"Lcom/expedia/flights/rateDetails/detailsView/ChangeFlightManagerImpl;", "Lcom/expedia/flights/rateDetails/detailsView/ChangeFlightManager;", "Lvt3/b;", "", "Lcom/expedia/flights/results/LegNumber;", "changeFlightPopUpPrimaryButtonClick", "Lvt3/a;", "Lwr/ee$f;", "changeFlightsPopUpDataSubject", "Lcom/expedia/flights/details/tracking/FlightsDetailsViewTracking;", "rateDetailsTracking", "<init>", "(Lvt3/b;Lvt3/a;Lcom/expedia/flights/details/tracking/FlightsDetailsViewTracking;)V", FlightsConstants.LEG_NUMBER, "", "getBodyText", "(I)Ljava/lang/String;", "getPrimaryButtonText", "getSecondaryButtonText", "", "handlePrimaryButtonClick", "(I)V", "handleSecondaryButtonClick", "trackChangeFlightDisplay", "Lvt3/b;", "getChangeFlightPopUpPrimaryButtonClick", "()Lvt3/b;", "Lvt3/a;", "Lcom/expedia/flights/details/tracking/FlightsDetailsViewTracking;", "changeFlight", "Lwr/ee$f;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class ChangeFlightManagerImpl implements ChangeFlightManager {
    public static final int $stable = 8;
    private FlightsStandardFareSelectedJourneyDetails.ChangeFlightDialog changeFlight;

    @NotNull
    private final C78332b<Integer> changeFlightPopUpPrimaryButtonClick;

    @NotNull
    private final C78331a<FlightsStandardFareSelectedJourneyDetails.ChangeFlightDialog> changeFlightsPopUpDataSubject;

    @NotNull
    private final FlightsDetailsViewTracking rateDetailsTracking;

    public ChangeFlightManagerImpl(@NotNull C78332b<Integer> changeFlightPopUpPrimaryButtonClick, @NotNull C78331a<FlightsStandardFareSelectedJourneyDetails.ChangeFlightDialog> changeFlightsPopUpDataSubject, @NotNull FlightsDetailsViewTracking rateDetailsTracking) {
        Intrinsics.checkNotNullParameter(changeFlightPopUpPrimaryButtonClick, "changeFlightPopUpPrimaryButtonClick");
        Intrinsics.checkNotNullParameter(changeFlightsPopUpDataSubject, "changeFlightsPopUpDataSubject");
        Intrinsics.checkNotNullParameter(rateDetailsTracking, "rateDetailsTracking");
        this.changeFlightPopUpPrimaryButtonClick = changeFlightPopUpPrimaryButtonClick;
        this.changeFlightsPopUpDataSubject = changeFlightsPopUpDataSubject;
        this.rateDetailsTracking = rateDetailsTracking;
        changeFlightsPopUpDataSubject.subscribe(new InterfaceC88517g() { // from class: com.expedia.flights.rateDetails.detailsView.ChangeFlightManagerImpl.1
            @Override // zs3.InterfaceC88517g
            public final void accept(FlightsStandardFareSelectedJourneyDetails.ChangeFlightDialog fVar) {
                ChangeFlightManagerImpl.this.changeFlight = fVar;
            }
        });
    }

    @Override // com.expedia.flights.rateDetails.detailsView.ChangeFlightManager
    public String getBodyText(int legNumber) {
        FlightsStandardFareSelectedJourneyDetails.ChangeFlightDialog fVar = this.changeFlight;
        if (fVar == null) {
            Intrinsics.m123828w("changeFlight");
            fVar = null;
        }
        return fVar.getMessage();
    }

    @NotNull
    public final C78332b<Integer> getChangeFlightPopUpPrimaryButtonClick() {
        return this.changeFlightPopUpPrimaryButtonClick;
    }

    @Override // com.expedia.flights.rateDetails.detailsView.ChangeFlightManager
    @NotNull
    public String getPrimaryButtonText(int legNumber) {
        FlightsStandardFareSelectedJourneyDetails.ChangeFlightDialog fVar = this.changeFlight;
        if (fVar == null) {
            Intrinsics.m123828w("changeFlight");
            fVar = null;
        }
        return ((FlightsStandardFareSelectedJourneyDetails.Action) CollectionsKt.m123361v0(fVar.m254085a())).getFlightsAction().getDisplayAction();
    }

    @Override // com.expedia.flights.rateDetails.detailsView.ChangeFlightManager
    @NotNull
    public String getSecondaryButtonText(int legNumber) {
        FlightsStandardFareSelectedJourneyDetails.ChangeFlightDialog fVar = this.changeFlight;
        if (fVar == null) {
            Intrinsics.m123828w("changeFlight");
            fVar = null;
        }
        return ((FlightsStandardFareSelectedJourneyDetails.Action) CollectionsKt.m123304G0(fVar.m254085a())).getFlightsAction().getDisplayAction();
    }

    @Override // com.expedia.flights.rateDetails.detailsView.ChangeFlightManager
    public void handlePrimaryButtonClick(int legNumber) {
        this.changeFlightPopUpPrimaryButtonClick.onNext(Integer.valueOf(legNumber));
        FlightsStandardFareSelectedJourneyDetails.ChangeFlightDialog fVar = this.changeFlight;
        if (fVar == null) {
            Intrinsics.m123828w("changeFlight");
            fVar = null;
        }
        FlightsAction flightsActionM254075a = ((FlightsStandardFareSelectedJourneyDetails.Action) CollectionsKt.m123361v0(fVar.m254085a())).getFlightsAction();
        FlightsDetailsViewTracking flightsDetailsViewTracking = this.rateDetailsTracking;
        List<FlightsAction.AnalyticsList> listM141397b = flightsActionM254075a.m141397b();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listM141397b.iterator();
        while (it.hasNext()) {
            C41068k.m123544E(arrayList, FlightsSearchGraphQLExtensionsKt.toAnalytics(((FlightsAction.AnalyticsList) it.next()).getFlightsAnalytics()));
        }
        flightsDetailsViewTracking.trackClickEvent(arrayList);
    }

    @Override // com.expedia.flights.rateDetails.detailsView.ChangeFlightManager
    public void handleSecondaryButtonClick(int legNumber) {
        FlightsStandardFareSelectedJourneyDetails.ChangeFlightDialog fVar = this.changeFlight;
        if (fVar == null) {
            Intrinsics.m123828w("changeFlight");
            fVar = null;
        }
        FlightsAction flightsActionM254075a = ((FlightsStandardFareSelectedJourneyDetails.Action) CollectionsKt.m123304G0(fVar.m254085a())).getFlightsAction();
        FlightsDetailsViewTracking flightsDetailsViewTracking = this.rateDetailsTracking;
        List<FlightsAction.AnalyticsList> listM141397b = flightsActionM254075a.m141397b();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listM141397b.iterator();
        while (it.hasNext()) {
            C41068k.m123544E(arrayList, FlightsSearchGraphQLExtensionsKt.toAnalytics(((FlightsAction.AnalyticsList) it.next()).getFlightsAnalytics()));
        }
        flightsDetailsViewTracking.trackClickEvent(arrayList);
    }

    @Override // com.expedia.flights.rateDetails.detailsView.ChangeFlightManager
    public void trackChangeFlightDisplay(int legNumber) {
        FlightsStandardFareSelectedJourneyDetails.ChangeFlightDialog fVar = this.changeFlight;
        if (fVar == null) {
            Intrinsics.m123828w("changeFlight");
            fVar = null;
        }
        FlightsStandardFareSelectedJourneyDetails.DisplayedAnalytics hVarM254086b = fVar.getDisplayedAnalytics();
        if (hVarM254086b != null) {
            this.rateDetailsTracking.trackImpressionEvent(FlightsSearchGraphQLExtensionsKt.toAnalytics(hVarM254086b.getFlightsAnalytics()));
        }
    }
}
