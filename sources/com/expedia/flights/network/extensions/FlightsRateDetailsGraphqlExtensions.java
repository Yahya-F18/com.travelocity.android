package com.expedia.flights.network.extensions;

import com.expedia.flights.detailsAndFares.utils.DetailsAndFaresExtensionsKt;
import com.expedia.flights.detailsAndFares.utils.SustainabilityExtensionsKt;
import com.expedia.flights.network.data.FlightDetailsCard;
import com.expedia.flights.rateDetails.JourneyDetails;
import com.expedia.flights.rateDetails.brandPolicies.BrandPoliciesData;
import com.p063eg.shareduicomponents.flights.flightDetails.mapper.Toolbar;
import ge.EgdsDialogToolbar;
import ge.EgdsFullScreenDialog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.b21;
import md0.p01;
import org.jetbrains.annotations.NotNull;
import p415lq.BaggageInformation;
import p415lq.FlightsAction;
import p415lq.FlightsInformationResponse;
import p415lq.FlightsPlacard;
import p415lq.FlightsPriceSummary;
import p415lq.FlightsTextSection;
import p714wr.FareDetailsFragment;
import p714wr.FlightDetailsDialogFragment;
import p714wr.FlightJourneyDetailsFragment;
import p714wr.FlightsBargainFareSelectedJourneyDetails;
import p714wr.FlightsCategorizedList;
import p714wr.FlightsCategorizedListSection;
import p714wr.FlightsDetailsAndFaresPresentation;
import p714wr.FlightsExperienceActionLinkFragment;
import p714wr.FlightsExperienceDialogTriggerFragment;
import p714wr.FlightsFareInformationCard;
import p714wr.FlightsJourneySummaryJourneyInformationFragment;
import p714wr.FlightsStandardFareSelectedJourneyDetails;
import p714wr.FlightsToggle;
import q22.PreLoadAncillaryCardSection;

/* compiled from: FlightsRateDetailsGraphqlExtensions.kt */
@Metadata(m122959d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005*\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0005*\u00020\u0004¢\u0006\u0004\b\n\u0010\bJ\u0019\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0005*\u00020\u0004¢\u0006\u0004\b\u000b\u0010\bJ\u0013\u0010\f\u001a\u0004\u0018\u00010\t*\u00020\u0004¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e*\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u0011J\u0011\u0010\u0013\u001a\u00020\u0012*\u00020\u0004¢\u0006\u0004\b\u0013\u0010\u0014J#\u0010\u001a\u001a\u0004\u0018\u00010\u0019*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u00152\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u001a\u0010\u001bJ\u0013\u0010\u001d\u001a\u0004\u0018\u00010\u001c*\u00020\u0004¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010!\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\u0005*\u00020\u001f¢\u0006\u0004\b!\u0010\"J\u0013\u0010$\u001a\u0004\u0018\u00010#*\u00020\u0004¢\u0006\u0004\b$\u0010%J\u0019\u0010)\u001a\u00020(*\u00020\u00042\u0006\u0010'\u001a\u00020&¢\u0006\u0004\b)\u0010*J\u0019\u0010+\u001a\u00020\u000f*\u00020\u00042\u0006\u0010'\u001a\u00020&¢\u0006\u0004\b+\u0010,¨\u0006-"}, m122960d2 = {"Lcom/expedia/flights/network/extensions/FlightsRateDetailsGraphqlExtensions;", "", "<init>", "()V", "Llq/t7;", "", "Lcom/expedia/flights/network/data/FlightDetailsCard;", "toDetailsCardData", "(Llq/t7;)Ljava/util/List;", "Llq/pc;", "toBannerData", "toMessagingCardsData", "toFlightsPlacardInfo", "(Llq/t7;)Llq/pc;", "Lkotlin/Pair;", "", "toSplitTicketMessagingInfo", "(Llq/t7;)Lkotlin/Pair;", "Lcom/expedia/flights/rateDetails/brandPolicies/BrandPoliciesData;", "toBrandPoliciesData", "(Llq/t7;)Lcom/expedia/flights/rateDetails/brandPolicies/BrandPoliciesData;", "", "Lcom/expedia/flights/rateDetails/JourneyDetails;", "Lmd0/p01;", "type", "Lq22/p;", "toPreLoadedAncillaryInfo", "([Lcom/expedia/flights/rateDetails/JourneyDetails;Lmd0/p01;)Lq22/p;", "Llq/t7$k;", "toPriceDropProtectionCard", "(Llq/t7;)Llq/t7$k;", "Llq/t7$l;", "Llq/hd$p;", "toAncillaryDialogData", "(Llq/t7$l;)Ljava/util/List;", "Llq/hd$q;", "toFlightsLoadedPriceSummary", "(Llq/t7;)Llq/hd$q;", "", "legIndex", "Lcom/eg/shareduicomponents/flights/flightDetails/mapper/Toolbar;", "toFlightDetailToolbarData", "(Llq/t7;I)Lcom/eg/shareduicomponents/flights/flightDetails/mapper/Toolbar;", "toFlightDetailSelectedId", "(Llq/t7;I)Ljava/lang/String;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class FlightsRateDetailsGraphqlExtensions {
    public static final int $stable = 0;

    @NotNull
    public static final FlightsRateDetailsGraphqlExtensions INSTANCE = new FlightsRateDetailsGraphqlExtensions();

    private FlightsRateDetailsGraphqlExtensions() {
    }

    public final List<FlightsPriceSummary.FlightsAncillaryAlertDialogList> toAncillaryDialogData(@NotNull FlightsInformationResponse.PriceSummary priceSummary) {
        Intrinsics.checkNotNullParameter(priceSummary, "<this>");
        FlightsPriceSummary.OnFlightsLoadedPriceSummary onFlightsLoadedPriceSummary = priceSummary.getFlightsPriceSummary().getOnFlightsLoadedPriceSummary();
        if (onFlightsLoadedPriceSummary != null) {
            return onFlightsLoadedPriceSummary.m140863f();
        }
        return null;
    }

    public final List<FlightsPlacard> toBannerData(@NotNull FlightsInformationResponse flightsInformationResponse) {
        Intrinsics.checkNotNullParameter(flightsInformationResponse, "<this>");
        List<FlightsInformationResponse.Banner> listM141736a = flightsInformationResponse.m141736a();
        if (listM141736a == null) {
            return null;
        }
        List<FlightsInformationResponse.Banner> list = listM141736a;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((FlightsInformationResponse.Banner) it.next()).getFlightsPlacard());
        }
        return arrayList;
    }

    @NotNull
    public final BrandPoliciesData toBrandPoliciesData(@NotNull FlightsInformationResponse flightsInformationResponse) {
        Pair pair;
        FlightsTextSection flightsTextSection;
        List<FlightsTextSection.Message> listM141791b;
        FlightsToggle flightsToggle;
        FlightsToggle.CollapseActionable collapseActionable;
        FlightsToggle flightsToggle2;
        FlightsToggle.ExpandActionable expandActionable;
        Intrinsics.checkNotNullParameter(flightsInformationResponse, "<this>");
        FlightsInformationResponse.BrandPolicies brandPolicies = flightsInformationResponse.getBrandPolicies();
        ArrayList arrayList = null;
        if (brandPolicies != null) {
            FlightsTextSection.DisplayAction displayAction = brandPolicies.getFlightsTextSection().getDisplayAction();
            String action = (displayAction == null || (flightsToggle2 = displayAction.getFlightsToggle()) == null || (expandActionable = flightsToggle2.getExpandActionable()) == null) ? null : expandActionable.getAction();
            if (action == null) {
                action = "";
            }
            FlightsTextSection.DisplayAction displayAction2 = brandPolicies.getFlightsTextSection().getDisplayAction();
            String action2 = (displayAction2 == null || (flightsToggle = displayAction2.getFlightsToggle()) == null || (collapseActionable = flightsToggle.getCollapseActionable()) == null) ? null : collapseActionable.getAction();
            pair = new Pair(action, action2 != null ? action2 : "");
        } else {
            pair = null;
        }
        FlightsInformationResponse.BrandPolicies brandPolicies2 = flightsInformationResponse.getBrandPolicies();
        if (brandPolicies2 != null && (flightsTextSection = brandPolicies2.getFlightsTextSection()) != null && (listM141791b = flightsTextSection.m141791b()) != null) {
            List<FlightsTextSection.Message> list = listM141791b;
            arrayList = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((FlightsTextSection.Message) it.next()).getCompleteText());
            }
        }
        return new BrandPoliciesData(pair, arrayList);
    }

    @NotNull
    public final List<FlightDetailsCard> toDetailsCardData(@NotNull FlightsInformationResponse flightsInformationResponse) {
        ArrayList arrayList;
        List<FlightsBargainFareSelectedJourneyDetails.OnViewedAnalyticsList> listM255596d;
        FlightsAction flightsAction;
        FlightsBargainFareSelectedJourneyDetails.ChangeFlight changeFlight;
        FlightsStandardFareSelectedJourneyDetails.FareDetails fareDetails;
        FareDetailsFragment fareDetailsFragment;
        FareDetailsFragment.DefaultBaggageInformation defaultBaggageInformation;
        BaggageInformation baggageInformation;
        FlightsStandardFareSelectedJourneyDetails.FareDetails fareDetails2;
        FareDetailsFragment fareDetailsFragment2;
        FareDetailsFragment.DefaultBaggageInformation defaultBaggageInformation2;
        BaggageInformation baggageInformation2;
        FlightsStandardFareSelectedJourneyDetails.FareDetails fareDetails3;
        FareDetailsFragment fareDetailsFragment3;
        FareDetailsFragment.DefaultBaggageInformation defaultBaggageInformation3;
        BaggageInformation baggageInformation3;
        FlightsStandardFareSelectedJourneyDetails.ChangeFlight changeFlight2;
        FlightsStandardFareSelectedJourneyDetails.FareDetails fareDetails4;
        FareDetailsFragment fareDetailsFragment4;
        List<FlightsStandardFareSelectedJourneyDetails.JourneyHighlight> listM254070h;
        FlightsStandardFareSelectedJourneyDetails.JourneyHighlight journeyHighlight;
        List<FlightsStandardFareSelectedJourneyDetails.OnViewedAnalyticsList> listM254071i;
        List<FlightsStandardFareSelectedJourneyDetails.Badge> listM254063a;
        Intrinsics.checkNotNullParameter(flightsInformationResponse, "<this>");
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        List<FlightsInformationResponse.FlightsSelectedJourneyDetail> listM141739d = flightsInformationResponse.m141739d();
        if (listM141739d != null) {
            List<FlightsInformationResponse.FlightsSelectedJourneyDetail> list = listM141739d;
            ArrayList arrayList6 = new ArrayList(C41064g.m123540y(list, 10));
            int i14 = 0;
            for (Object obj : list) {
                int i15 = i14 + 1;
                if (i14 < 0) {
                    C41063f.m123537x();
                }
                FlightsInformationResponse.FlightsSelectedJourneyDetail flightsSelectedJourneyDetail = (FlightsInformationResponse.FlightsSelectedJourneyDetail) obj;
                FlightsStandardFareSelectedJourneyDetails flightsStandardFareSelectedJourneyDetails = flightsSelectedJourneyDetail.getFlightsStandardFareSelectedJourneyDetails();
                FlightsBargainFareSelectedJourneyDetails flightsBargainFareSelectedJourneyDetails = flightsSelectedJourneyDetail.getFlightsBargainFareSelectedJourneyDetails();
                arrayList3.add(((flightsStandardFareSelectedJourneyDetails == null || (listM254063a = flightsStandardFareSelectedJourneyDetails.m254063a()) == null || listM254063a.size() != 0) && flightsStandardFareSelectedJourneyDetails != null) ? flightsStandardFareSelectedJourneyDetails.m254063a() : null);
                FlightsStandardFareSelectedJourneyDetails flightsStandardFareSelectedJourneyDetails2 = flightsSelectedJourneyDetail.getFlightsStandardFareSelectedJourneyDetails();
                arrayList4.add(flightsStandardFareSelectedJourneyDetails2 != null ? flightsStandardFareSelectedJourneyDetails2.getUpsellFareUpdatedMessage() : null);
                FlightsStandardFareSelectedJourneyDetails flightsStandardFareSelectedJourneyDetails3 = flightsSelectedJourneyDetail.getFlightsStandardFareSelectedJourneyDetails();
                if (flightsStandardFareSelectedJourneyDetails3 != null && (listM254071i = flightsStandardFareSelectedJourneyDetails3.m254071i()) != null) {
                    List<FlightsStandardFareSelectedJourneyDetails.OnViewedAnalyticsList> list2 = listM254071i;
                    arrayList = new ArrayList(C41064g.m123540y(list2, 10));
                    Iterator<T> it = list2.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((FlightsStandardFareSelectedJourneyDetails.OnViewedAnalyticsList) it.next()).getClientSideAnalyticsList());
                    }
                } else if (flightsBargainFareSelectedJourneyDetails == null || (listM255596d = flightsBargainFareSelectedJourneyDetails.m255596d()) == null) {
                    arrayList = null;
                } else {
                    List<FlightsBargainFareSelectedJourneyDetails.OnViewedAnalyticsList> list3 = listM255596d;
                    arrayList = new ArrayList(C41064g.m123540y(list3, 10));
                    Iterator<T> it4 = list3.iterator();
                    while (it4.hasNext()) {
                        arrayList.add(((FlightsBargainFareSelectedJourneyDetails.OnViewedAnalyticsList) it4.next()).getClientSideAnalyticsList());
                    }
                }
                arrayList5.add(arrayList);
                FlightsStandardFareSelectedJourneyDetails flightsStandardFareSelectedJourneyDetails4 = flightsSelectedJourneyDetail.getFlightsStandardFareSelectedJourneyDetails();
                FlightsDetailsAndFaresPresentation flightsDetailsAndFaresPresentation = DetailsAndFaresExtensionsKt.getFlightsDetailsAndFaresPresentation(flightsInformationResponse, i14);
                FlightsStandardFareSelectedJourneyDetails.FlightsJourneyInformation flightsSustainabilityInfo = SustainabilityExtensionsKt.getFlightsSustainabilityInfo(flightsInformationResponse, i14);
                FlightsExperienceActionLinkFragment flightDetailsLink = FlightsRateDetailsGraphqlExtensionsKt.getFlightDetailsLink(flightsSelectedJourneyDetail);
                FlightsStandardFareSelectedJourneyDetails.FlightsJourneyHeaders flightsJourneyHeaders = (flightsStandardFareSelectedJourneyDetails4 == null || (listM254070h = flightsStandardFareSelectedJourneyDetails4.m254070h()) == null || (journeyHighlight = listM254070h.get(0)) == null) ? null : journeyHighlight.getFlightsJourneyHeaders();
                FareDetailsFragment.FareSummary fareSummary = (flightsStandardFareSelectedJourneyDetails4 == null || (fareDetails4 = flightsStandardFareSelectedJourneyDetails4.getFareDetails()) == null || (fareDetailsFragment4 = fareDetails4.getFareDetailsFragment()) == null) ? null : fareDetailsFragment4.getFareSummary();
                if (flightsStandardFareSelectedJourneyDetails4 != null && (changeFlight2 = flightsStandardFareSelectedJourneyDetails4.getChangeFlight()) != null && (flightsAction = changeFlight2.getFlightsAction()) != null) {
                    flightsAction = flightsAction;
                } else if (flightsBargainFareSelectedJourneyDetails == null || (changeFlight = flightsBargainFareSelectedJourneyDetails.getChangeFlight()) == null) {
                    flightsAction = null;
                } else {
                    FlightsAction flightsAction2 = changeFlight.getFlightsAction();
                    flightsAction = flightsAction2;
                }
                arrayList6.add(Boolean.valueOf(arrayList2.add(new FlightDetailsCard(flightsJourneyHeaders, fareSummary, flightsAction, (flightsStandardFareSelectedJourneyDetails4 == null || (fareDetails3 = flightsStandardFareSelectedJourneyDetails4.getFareDetails()) == null || (fareDetailsFragment3 = fareDetails3.getFareDetailsFragment()) == null || (defaultBaggageInformation3 = fareDetailsFragment3.getDefaultBaggageInformation()) == null || (baggageInformation3 = defaultBaggageInformation3.getBaggageInformation()) == null) ? null : baggageInformation3.m140187a(), (flightsStandardFareSelectedJourneyDetails4 == null || (fareDetails2 = flightsStandardFareSelectedJourneyDetails4.getFareDetails()) == null || (fareDetailsFragment2 = fareDetails2.getFareDetailsFragment()) == null || (defaultBaggageInformation2 = fareDetailsFragment2.getDefaultBaggageInformation()) == null || (baggageInformation2 = defaultBaggageInformation2.getBaggageInformation()) == null) ? null : baggageInformation2.m140188b(), flightsStandardFareSelectedJourneyDetails4 != null ? flightsStandardFareSelectedJourneyDetails4.getChangeFlightDialog() : null, (flightsStandardFareSelectedJourneyDetails4 == null || (fareDetails = flightsStandardFareSelectedJourneyDetails4.getFareDetails()) == null || (fareDetailsFragment = fareDetails.getFareDetailsFragment()) == null || (defaultBaggageInformation = fareDetailsFragment.getDefaultBaggageInformation()) == null || (baggageInformation = defaultBaggageInformation.getBaggageInformation()) == null) ? null : baggageInformation.getLabel(), flightsDetailsAndFaresPresentation, flightsSustainabilityInfo, (List) CollectionsKt.m123365x0(arrayList3, i14), (FlightsStandardFareSelectedJourneyDetails.UpsellFareUpdatedMessage) CollectionsKt.m123365x0(arrayList4, i14), (List) CollectionsKt.m123365x0(arrayList5, i14), flightDetailsLink))));
                i14 = i15;
            }
        }
        return arrayList2;
    }

    @NotNull
    public final String toFlightDetailSelectedId(@NotNull FlightsInformationResponse flightsInformationResponse, int i14) {
        FlightsInformationResponse.FlightsSelectedJourneyDetail flightsSelectedJourneyDetail;
        FlightsStandardFareSelectedJourneyDetails flightsStandardFareSelectedJourneyDetails;
        FlightsStandardFareSelectedJourneyDetails.FlightsJourneyInformation flightsJourneyInformation;
        FlightsJourneySummaryJourneyInformationFragment flightsJourneySummaryJourneyInformationFragment;
        FlightsJourneySummaryJourneyInformationFragment.FlightJourneyDetails flightJourneyDetails;
        FlightJourneyDetailsFragment flightJourneyDetailsFragment;
        FlightJourneyDetailsFragment.Trigger trigger;
        FlightsExperienceDialogTriggerFragment flightsExperienceDialogTriggerFragment;
        Intrinsics.checkNotNullParameter(flightsInformationResponse, "<this>");
        List<FlightsInformationResponse.FlightsSelectedJourneyDetail> listM141739d = flightsInformationResponse.m141739d();
        String dynamicDialogId = (listM141739d == null || (flightsSelectedJourneyDetail = listM141739d.get(i14)) == null || (flightsStandardFareSelectedJourneyDetails = flightsSelectedJourneyDetail.getFlightsStandardFareSelectedJourneyDetails()) == null || (flightsJourneyInformation = flightsStandardFareSelectedJourneyDetails.getFlightsJourneyInformation()) == null || (flightsJourneySummaryJourneyInformationFragment = flightsJourneyInformation.getFlightsJourneySummaryJourneyInformationFragment()) == null || (flightJourneyDetails = flightsJourneySummaryJourneyInformationFragment.getFlightJourneyDetails()) == null || (flightJourneyDetailsFragment = flightJourneyDetails.getFlightJourneyDetailsFragment()) == null || (trigger = flightJourneyDetailsFragment.getTrigger()) == null || (flightsExperienceDialogTriggerFragment = trigger.getFlightsExperienceDialogTriggerFragment()) == null) ? null : flightsExperienceDialogTriggerFragment.getDynamicDialogId();
        return dynamicDialogId == null ? "" : dynamicDialogId;
    }

    @NotNull
    public final Toolbar toFlightDetailToolbarData(@NotNull FlightsInformationResponse flightsInformationResponse, int i14) {
        EgdsFullScreenDialog.CloseAnalytics closeAnalytics;
        EgdsFullScreenDialog.Toolbar toolbar;
        EgdsDialogToolbar egdsDialogToolbar;
        EgdsFullScreenDialog.Toolbar toolbar2;
        EgdsDialogToolbar egdsDialogToolbar2;
        FlightsInformationResponse.FlightsSelectedJourneyDetail flightsSelectedJourneyDetail;
        FlightsStandardFareSelectedJourneyDetails flightsStandardFareSelectedJourneyDetails;
        FlightsStandardFareSelectedJourneyDetails.FlightsJourneyInformation flightsJourneyInformation;
        FlightsJourneySummaryJourneyInformationFragment flightsJourneySummaryJourneyInformationFragment;
        FlightsJourneySummaryJourneyInformationFragment.FlightJourneyDetails flightJourneyDetails;
        FlightJourneyDetailsFragment flightJourneyDetailsFragment;
        FlightJourneyDetailsFragment.Dialog dialog;
        FlightDetailsDialogFragment flightDetailsDialogFragment;
        FlightDetailsDialogFragment.Dialog dialog2;
        Intrinsics.checkNotNullParameter(flightsInformationResponse, "<this>");
        List<FlightsInformationResponse.FlightsSelectedJourneyDetail> listM141739d = flightsInformationResponse.m141739d();
        ClientSideAnalytics clientSideAnalytics = null;
        EgdsFullScreenDialog egdsFullScreenDialog = (listM141739d == null || (flightsSelectedJourneyDetail = listM141739d.get(i14)) == null || (flightsStandardFareSelectedJourneyDetails = flightsSelectedJourneyDetail.getFlightsStandardFareSelectedJourneyDetails()) == null || (flightsJourneyInformation = flightsStandardFareSelectedJourneyDetails.getFlightsJourneyInformation()) == null || (flightsJourneySummaryJourneyInformationFragment = flightsJourneyInformation.getFlightsJourneySummaryJourneyInformationFragment()) == null || (flightJourneyDetails = flightsJourneySummaryJourneyInformationFragment.getFlightJourneyDetails()) == null || (flightJourneyDetailsFragment = flightJourneyDetails.getFlightJourneyDetailsFragment()) == null || (dialog = flightJourneyDetailsFragment.getDialog()) == null || (flightDetailsDialogFragment = dialog.getFlightDetailsDialogFragment()) == null || (dialog2 = flightDetailsDialogFragment.getDialog()) == null) ? null : dialog2.getEgdsFullScreenDialog();
        String title = (egdsFullScreenDialog == null || (toolbar2 = egdsFullScreenDialog.getToolbar()) == null || (egdsDialogToolbar2 = toolbar2.getEgdsDialogToolbar()) == null) ? null : egdsDialogToolbar2.getTitle();
        if (title == null) {
            title = "";
        }
        String closeText = (egdsFullScreenDialog == null || (toolbar = egdsFullScreenDialog.getToolbar()) == null || (egdsDialogToolbar = toolbar.getEgdsDialogToolbar()) == null) ? null : egdsDialogToolbar.getCloseText();
        if (egdsFullScreenDialog != null && (closeAnalytics = egdsFullScreenDialog.getCloseAnalytics()) != null) {
            clientSideAnalytics = closeAnalytics.getClientSideAnalytics();
        }
        return new Toolbar(title, closeText, clientSideAnalytics);
    }

    public final FlightsPriceSummary.OnFlightsLoadedPriceSummary toFlightsLoadedPriceSummary(@NotNull FlightsInformationResponse flightsInformationResponse) {
        FlightsPriceSummary flightsPriceSummary;
        Intrinsics.checkNotNullParameter(flightsInformationResponse, "<this>");
        FlightsInformationResponse.PriceSummary priceSummary = flightsInformationResponse.getPriceSummary();
        if (priceSummary == null || (flightsPriceSummary = priceSummary.getFlightsPriceSummary()) == null) {
            return null;
        }
        return flightsPriceSummary.getOnFlightsLoadedPriceSummary();
    }

    public final FlightsPlacard toFlightsPlacardInfo(@NotNull FlightsInformationResponse flightsInformationResponse) {
        Intrinsics.checkNotNullParameter(flightsInformationResponse, "<this>");
        FlightsInformationResponse.FreeCancellation freeCancellation = flightsInformationResponse.getFreeCancellation();
        if (freeCancellation != null) {
            return freeCancellation.getFlightsPlacard();
        }
        return null;
    }

    public final List<FlightsPlacard> toMessagingCardsData(@NotNull FlightsInformationResponse flightsInformationResponse) {
        Intrinsics.checkNotNullParameter(flightsInformationResponse, "<this>");
        List<FlightsInformationResponse.MessagingCard> listM141742g = flightsInformationResponse.m141742g();
        if (listM141742g == null) {
            return null;
        }
        List<FlightsInformationResponse.MessagingCard> list = listM141742g;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((FlightsInformationResponse.MessagingCard) it.next()).getFlightsPlacard());
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final PreLoadAncillaryCardSection toPreLoadedAncillaryInfo(@NotNull JourneyDetails[] journeyDetailsArr, @NotNull p01 type) {
        FlightsFareInformationCard.Amenities amenities;
        FlightsCategorizedList flightsCategorizedList;
        List<FlightsCategorizedList.Section> listM254861b;
        Intrinsics.checkNotNullParameter(journeyDetailsArr, "<this>");
        Intrinsics.checkNotNullParameter(type, "type");
        ArrayList arrayList = new ArrayList();
        int length = journeyDetailsArr.length;
        int i14 = 0;
        int i15 = 0;
        while (true) {
            FlightsCategorizedList.Section section = null;
            if (i15 >= length) {
                break;
            }
            JourneyDetails journeyDetails = journeyDetailsArr[i15];
            if (journeyDetails != null && (amenities = journeyDetails.getAmenities()) != null && (flightsCategorizedList = amenities.getFlightsCategorizedList()) != null && (listM254861b = flightsCategorizedList.m254861b()) != null) {
                Iterator<T> it = listM254861b.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (((FlightsCategorizedList.Section) next).getFlightsCategorizedListSection().getCategory() == (type == p01.f197417j ? b21.f188300i : b21.f188298g)) {
                        section = next;
                        break;
                    }
                }
                section = section;
            }
            if (section != null) {
                arrayList.add(section);
            }
            i15++;
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        String heading = ((FlightsCategorizedList.Section) CollectionsKt.m123361v0(arrayList)).getFlightsCategorizedListSection().getHeading();
        if (heading == null) {
            heading = "";
        }
        ArrayList arrayList2 = new ArrayList(C41064g.m123540y(arrayList, 10));
        for (Object obj : arrayList) {
            int i16 = i14 + 1;
            if (i14 < 0) {
                C41063f.m123537x();
            }
            FlightsCategorizedListSection flightsCategorizedListSection = ((FlightsCategorizedList.Section) obj).getFlightsCategorizedListSection();
            JourneyDetails journeyDetails2 = journeyDetailsArr[i14];
            arrayList2.add(FlightsCategorizedListSection.m253640b(flightsCategorizedListSection, null, null, null, journeyDetails2 != null ? journeyDetails2.getHeader() : null, null, null, null, 119, null));
            i14 = i16;
        }
        return new PreLoadAncillaryCardSection(heading, arrayList2);
    }

    public final FlightsInformationResponse.PlacementCard toPriceDropProtectionCard(@NotNull FlightsInformationResponse flightsInformationResponse) {
        Intrinsics.checkNotNullParameter(flightsInformationResponse, "<this>");
        FlightsInformationResponse.FlightsInformationPriceMatchPromise flightsInformationPriceMatchPromise = flightsInformationResponse.getFlightsInformationPriceMatchPromise();
        if (flightsInformationPriceMatchPromise != null) {
            return flightsInformationPriceMatchPromise.getPlacementCard();
        }
        return null;
    }

    public final Pair<String, String> toSplitTicketMessagingInfo(@NotNull FlightsInformationResponse flightsInformationResponse) {
        FlightsPlacard flightsPlacard;
        Intrinsics.checkNotNullParameter(flightsInformationResponse, "<this>");
        FlightsInformationResponse.SeparateTicketBanner separateTicketBanner = flightsInformationResponse.getSeparateTicketBanner();
        if (separateTicketBanner == null || (flightsPlacard = separateTicketBanner.getFlightsPlacard()) == null) {
            return null;
        }
        String heading = flightsPlacard.getFlightsPlacardFields().getHeading();
        if (heading == null) {
            heading = "";
        }
        return new Pair<>(heading, flightsPlacard.getFlightsPlacardFields().getMessage());
    }
}
