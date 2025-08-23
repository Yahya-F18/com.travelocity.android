package com.expedia.flights.detailsAndFares.utils;

import com.expedia.flights.shared.FlightsConstants;
import ge.EgdsBasicTab;
import ge.EgdsBasicTabs;
import gg.PackagesFlightsInformationResponse;
import h52.FlightsDetailsAndFaresData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p415lq.ClientActionFragment;
import p415lq.FareActionFragment;
import p415lq.FlightsActionButtonFragment;
import p415lq.FlightsInformationResponse;
import p415lq.FlightsSelectionActionFragment;
import p714wr.FareDetailsFragment;
import p714wr.FareJourneySummaryFragment;
import p714wr.FlightsBoundNavigationAction;
import p714wr.FlightsDetailsAndFaresContent;
import p714wr.FlightsDetailsAndFaresPresentation;
import p714wr.FlightsFareInformationCard;
import p714wr.FlightsFaresInformation;
import p714wr.FlightsNavigateToDetailsAction;
import p714wr.FlightsStandardFareSelectedJourneyDetails;
import q52.C61979a;

/* compiled from: DetailsAndFaresExtensions.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0005\u001a\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0004*\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0019\u0010\n\u001a\u00020\t*\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a\u001b\u0010\u000e\u001a\u00020\u0007*\u00020\u00002\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u001b\u0010\u0012\u001a\u0004\u0018\u00010\u0000*\u00020\u00102\u0006\u0010\u0011\u001a\u00020\t¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u001b\u0010\u0012\u001a\u0004\u0018\u00010\u0000*\u00020\u00142\u0006\u0010\u0011\u001a\u00020\t¢\u0006\u0004\b\u0012\u0010\u0015\u001a\u0019\u0010\u0018\u001a\u00020\u0017*\u00020\u00002\u0006\u0010\u0016\u001a\u00020\t¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u0000*\u00020\u0017¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u0011\u0010\u001c\u001a\u00020\t*\u00020\u0000¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u0019\u0010\u001f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u001e*\u00020\u0000¢\u0006\u0004\b\u001f\u0010 \u001a\u0013\u0010!\u001a\u0004\u0018\u00010\u0007*\u00020\u0000¢\u0006\u0004\b!\u0010\"¨\u0006#"}, m122960d2 = {"Lwr/k6;", "Lwr/h4;", "getFlightsBoundNavigationAction", "(Lwr/k6;)Lwr/h4;", "Lwr/w7;", "getFlightsFaresInformation", "(Lwr/k6;)Lwr/w7;", "", "jcid", "", "getFareIndexFromJcid", "(Lwr/w7;Ljava/lang/String;)I", "", "useDynamicDialogId", "getDialogIdString", "(Lwr/k6;Z)Ljava/lang/String;", "Llq/t7;", FlightsConstants.LEG_NUMBER, "getFlightsDetailsAndFaresPresentation", "(Llq/t7;I)Lwr/k6;", "Lgg/y;", "(Lgg/y;I)Lwr/k6;", "selectedCodeShareTab", "Lh52/h;", "toCodeShareLoadingDetailsAndFaresData", "(Lwr/k6;I)Lh52/h;", "toFlightsDetailsAndFaresPresentation", "(Lh52/h;)Lwr/k6;", "getCodeShareOfferCount", "(Lwr/k6;)I", "", "getCodeShareOfferIds", "(Lwr/k6;)Ljava/util/List;", "getJourneyIdOfFirstCodeShareOffer", "(Lwr/k6;)Ljava/lang/String;", "flights_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class DetailsAndFaresExtensionsKt {
    public static final int getCodeShareOfferCount(@NotNull FlightsDetailsAndFaresPresentation flightsDetailsAndFaresPresentation) {
        EgdsBasicTabs egdsBasicTabs;
        List<EgdsBasicTabs.Tab> listM87468b;
        Intrinsics.checkNotNullParameter(flightsDetailsAndFaresPresentation, "<this>");
        FlightsDetailsAndFaresPresentation.AirlineTabs airlineTabs = flightsDetailsAndFaresPresentation.getAirlineTabs();
        if (airlineTabs == null || (egdsBasicTabs = airlineTabs.getEgdsBasicTabs()) == null || (listM87468b = egdsBasicTabs.m87468b()) == null) {
            return 0;
        }
        return listM87468b.size();
    }

    @NotNull
    public static final List<String> getCodeShareOfferIds(@NotNull FlightsDetailsAndFaresPresentation flightsDetailsAndFaresPresentation) {
        EgdsBasicTabs egdsBasicTabs;
        List<EgdsBasicTabs.Tab> listM87468b;
        Intrinsics.checkNotNullParameter(flightsDetailsAndFaresPresentation, "<this>");
        FlightsDetailsAndFaresPresentation.AirlineTabs airlineTabs = flightsDetailsAndFaresPresentation.getAirlineTabs();
        ArrayList arrayList = null;
        if (airlineTabs != null && (egdsBasicTabs = airlineTabs.getEgdsBasicTabs()) != null && (listM87468b = egdsBasicTabs.m87468b()) != null) {
            List<EgdsBasicTabs.Tab> list = listM87468b;
            ArrayList arrayList2 = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                EgdsBasicTab egdsBasicTab = ((EgdsBasicTabs.Tab) it.next()).getEgdsBasicTab();
                arrayList2.add(egdsBasicTab != null ? egdsBasicTab.getTabId() : null);
            }
            arrayList = arrayList2;
        }
        return arrayList == null ? C41063f.m123527n() : arrayList;
    }

    @NotNull
    public static final String getDialogIdString(@NotNull FlightsDetailsAndFaresPresentation flightsDetailsAndFaresPresentation, boolean z14) {
        Intrinsics.checkNotNullParameter(flightsDetailsAndFaresPresentation, "<this>");
        if (!z14) {
            return flightsDetailsAndFaresPresentation.getTrigger().getOnFlightsDialogTrigger().getDialogId().getRawValue();
        }
        String dynamicDialogId = flightsDetailsAndFaresPresentation.getTrigger().getOnFlightsDialogTrigger().getDynamicDialogId();
        return dynamicDialogId == null ? flightsDetailsAndFaresPresentation.getTrigger().getOnFlightsDialogTrigger().getDialogId().getRawValue() : dynamicDialogId;
    }

    public static /* synthetic */ String getDialogIdString$default(FlightsDetailsAndFaresPresentation flightsDetailsAndFaresPresentation, boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = false;
        }
        return getDialogIdString(flightsDetailsAndFaresPresentation, z14);
    }

    public static final int getFareIndexFromJcid(@NotNull FlightsFaresInformation c80725w7, @NotNull String jcid) {
        Intrinsics.checkNotNullParameter(c80725w7, "<this>");
        Intrinsics.checkNotNullParameter(jcid, "jcid");
        int i14 = 0;
        for (Object obj : c80725w7.m255402c()) {
            int i15 = i14 + 1;
            if (i14 < 0) {
                C41063f.m123537x();
            }
            Iterator<T> it = ((FlightsFaresInformation.Fare) obj).getFlightsFareInformationCard().m254578b().iterator();
            while (it.hasNext()) {
                ClientActionFragment clientActionFragmentM193304b = C61979a.m193304b((FlightsFareInformationCard.Action) it.next());
                FlightsBoundNavigationAction flightsBoundNavigationAction = clientActionFragmentM193304b.getFlightsBoundNavigationAction();
                if (!Intrinsics.m123810e(flightsBoundNavigationAction != null ? flightsBoundNavigationAction.getFlightsBoundNavigationJcid() : null, jcid)) {
                    FlightsNavigateToDetailsAction flightsNavigateToDetailsAction = clientActionFragmentM193304b.getFlightsNavigateToDetailsAction();
                    if (!Intrinsics.m123810e(flightsNavigateToDetailsAction != null ? flightsNavigateToDetailsAction.getJcid() : null, jcid)) {
                        FlightsSelectionActionFragment flightsSelectionActionFragment = clientActionFragmentM193304b.getFlightsSelectionActionFragment();
                        if (Intrinsics.m123810e(flightsSelectionActionFragment != null ? flightsSelectionActionFragment.getValue() : null, jcid)) {
                        }
                    }
                }
                return i14;
            }
            i14 = i15;
        }
        return -1;
    }

    public static final FlightsBoundNavigationAction getFlightsBoundNavigationAction(@NotNull FlightsDetailsAndFaresPresentation flightsDetailsAndFaresPresentation) {
        List<FlightsFaresInformation.Fare> listM255402c;
        FlightsFaresInformation.Fare bVar;
        FlightsFareInformationCard c80494l7M255412a;
        List<FlightsFareInformationCard.Action> listM254578b;
        FlightsFareInformationCard.Action aVar;
        FareActionFragment c44691h1M254594a;
        FareActionFragment.Action aVarM140787a;
        FlightsActionButtonFragment flightsActionButtonFragmentM140791a;
        FlightsActionButtonFragment.ClientAction clientAction;
        ClientActionFragment clientActionFragment;
        Intrinsics.checkNotNullParameter(flightsDetailsAndFaresPresentation, "<this>");
        Iterator<FlightsDetailsAndFaresContent.Section> it = flightsDetailsAndFaresPresentation.getFlightsDetailsAndFares().getFlightsDetailsAndFaresContent().m255616f().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            FlightsDetailsAndFaresContent.Section next = it.next();
            if (next.getFlightsDetailsAndFaresSection().getFlightsFaresInformation() != null) {
                FlightsFaresInformation c80725w7M255322a = next.getFlightsDetailsAndFaresSection().getFlightsFaresInformation();
                if (c80725w7M255322a != null && (listM255402c = c80725w7M255322a.m255402c()) != null && (bVar = listM255402c.get(0)) != null && (c80494l7M255412a = bVar.getFlightsFareInformationCard()) != null && (listM254578b = c80494l7M255412a.m254578b()) != null && (aVar = listM254578b.get(0)) != null && (c44691h1M254594a = aVar.getFareActionFragment()) != null && (aVarM140787a = c44691h1M254594a.getAction()) != null && (flightsActionButtonFragmentM140791a = aVarM140787a.getFlightsActionButtonFragment()) != null && (clientAction = flightsActionButtonFragmentM140791a.getClientAction()) != null && (clientActionFragment = clientAction.getClientActionFragment()) != null) {
                    return clientActionFragment.getFlightsBoundNavigationAction();
                }
            }
        }
        return null;
    }

    public static final FlightsDetailsAndFaresPresentation getFlightsDetailsAndFaresPresentation(@NotNull FlightsInformationResponse c44930t7, int i14) {
        FlightsInformationResponse.FlightsSelectedJourneyDetail fVar;
        FlightsStandardFareSelectedJourneyDetails c80355eeM141757b;
        FlightsStandardFareSelectedJourneyDetails.FareDetails iVarM254067e;
        FareDetailsFragment c80446j1M254092a;
        FareDetailsFragment.FareSummary cVarM254404c;
        FareJourneySummaryFragment c80635s1M254409a;
        FareJourneySummaryFragment.DetailsAndFares dVarM255036c;
        Intrinsics.checkNotNullParameter(c44930t7, "<this>");
        List<FlightsInformationResponse.FlightsSelectedJourneyDetail> listM141739d = c44930t7.m141739d();
        if (listM141739d == null || (fVar = (FlightsInformationResponse.FlightsSelectedJourneyDetail) CollectionsKt.m123365x0(listM141739d, i14)) == null || (c80355eeM141757b = fVar.getFlightsStandardFareSelectedJourneyDetails()) == null || (iVarM254067e = c80355eeM141757b.getFareDetails()) == null || (c80446j1M254092a = iVarM254067e.getFareDetailsFragment()) == null || (cVarM254404c = c80446j1M254092a.getFareSummary()) == null || (c80635s1M254409a = cVarM254404c.getFareJourneySummaryFragment()) == null || (dVarM255036c = c80635s1M254409a.getDetailsAndFares()) == null) {
            return null;
        }
        return dVarM255036c.getFlightsDetailsAndFaresPresentation();
    }

    public static final FlightsFaresInformation getFlightsFaresInformation(@NotNull FlightsDetailsAndFaresPresentation flightsDetailsAndFaresPresentation) {
        Intrinsics.checkNotNullParameter(flightsDetailsAndFaresPresentation, "<this>");
        for (FlightsDetailsAndFaresContent.Section section : flightsDetailsAndFaresPresentation.getFlightsDetailsAndFares().getFlightsDetailsAndFaresContent().m255616f()) {
            if (section.getFlightsDetailsAndFaresSection().getFlightsFaresInformation() != null) {
                return section.getFlightsDetailsAndFaresSection().getFlightsFaresInformation();
            }
        }
        return null;
    }

    public static final String getJourneyIdOfFirstCodeShareOffer(@NotNull FlightsDetailsAndFaresPresentation flightsDetailsAndFaresPresentation) {
        EgdsBasicTabs egdsBasicTabs;
        List<EgdsBasicTabs.Tab> listM87468b;
        EgdsBasicTabs.Tab tab;
        EgdsBasicTab egdsBasicTab;
        Intrinsics.checkNotNullParameter(flightsDetailsAndFaresPresentation, "<this>");
        FlightsDetailsAndFaresPresentation.AirlineTabs airlineTabs = flightsDetailsAndFaresPresentation.getAirlineTabs();
        if (airlineTabs == null || (egdsBasicTabs = airlineTabs.getEgdsBasicTabs()) == null || (listM87468b = egdsBasicTabs.m87468b()) == null || (tab = (EgdsBasicTabs.Tab) CollectionsKt.m123365x0(listM87468b, 0)) == null || (egdsBasicTab = tab.getEgdsBasicTab()) == null) {
            return null;
        }
        return egdsBasicTab.getTabId();
    }

    @NotNull
    public static final FlightsDetailsAndFaresData toCodeShareLoadingDetailsAndFaresData(@NotNull FlightsDetailsAndFaresPresentation flightsDetailsAndFaresPresentation, int i14) {
        Intrinsics.checkNotNullParameter(flightsDetailsAndFaresPresentation, "<this>");
        return new FlightsDetailsAndFaresData(null, flightsDetailsAndFaresPresentation.getFlightsFaresWrapper(), flightsDetailsAndFaresPresentation.getFooter(), flightsDetailsAndFaresPresentation.getTrigger(), flightsDetailsAndFaresPresentation.getPreloadedInfo(), flightsDetailsAndFaresPresentation.getAirlineTabs(), flightsDetailsAndFaresPresentation.getSideSheetInformationText(), null, i14);
    }

    public static final FlightsDetailsAndFaresPresentation toFlightsDetailsAndFaresPresentation(@NotNull FlightsDetailsAndFaresData flightsDetailsAndFaresData) {
        Intrinsics.checkNotNullParameter(flightsDetailsAndFaresData, "<this>");
        FlightsDetailsAndFaresPresentation.FlightsDetailsAndFares flightsDetailsAndFares = flightsDetailsAndFaresData.getFlightsDetailsAndFares();
        if (flightsDetailsAndFares != null) {
            return new FlightsDetailsAndFaresPresentation(flightsDetailsAndFares, flightsDetailsAndFaresData.getFlightsFaresWrapper(), flightsDetailsAndFaresData.getFooter(), flightsDetailsAndFaresData.getTrigger(), flightsDetailsAndFaresData.getPreloadedInfo(), flightsDetailsAndFaresData.getAirlineTabs(), flightsDetailsAndFaresData.getSideSheetInformationText());
        }
        return null;
    }

    public static final FlightsDetailsAndFaresPresentation getFlightsDetailsAndFaresPresentation(@NotNull PackagesFlightsInformationResponse c29919y, int i14) {
        PackagesFlightsInformationResponse.FlightsSelectedJourneyDetail fVar;
        FlightsStandardFareSelectedJourneyDetails c80355eeM89257b;
        FlightsStandardFareSelectedJourneyDetails.FareDetails iVarM254067e;
        FareDetailsFragment c80446j1M254092a;
        FareDetailsFragment.FareSummary cVarM254404c;
        FareJourneySummaryFragment c80635s1M254409a;
        FareJourneySummaryFragment.DetailsAndFares dVarM255036c;
        Intrinsics.checkNotNullParameter(c29919y, "<this>");
        List<PackagesFlightsInformationResponse.FlightsSelectedJourneyDetail> listM89239d = c29919y.m89239d();
        if (listM89239d == null || (fVar = (PackagesFlightsInformationResponse.FlightsSelectedJourneyDetail) CollectionsKt.m123365x0(listM89239d, i14)) == null || (c80355eeM89257b = fVar.getFlightsStandardFareSelectedJourneyDetails()) == null || (iVarM254067e = c80355eeM89257b.getFareDetails()) == null || (c80446j1M254092a = iVarM254067e.getFareDetailsFragment()) == null || (cVarM254404c = c80446j1M254092a.getFareSummary()) == null || (c80635s1M254409a = cVarM254404c.getFareJourneySummaryFragment()) == null || (dVarM255036c = c80635s1M254409a.getDetailsAndFares()) == null) {
            return null;
        }
        return dVarM255036c.getFlightsDetailsAndFaresPresentation();
    }
}
