package com.expedia.flights.network.data;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p415lq.BaggageInformation;
import p415lq.ClientSideAnalyticsList;
import p415lq.FlightsAction;
import p714wr.FareDetailsFragment;
import p714wr.FlightsDetailsAndFaresPresentation;
import p714wr.FlightsExperienceActionLinkFragment;
import p714wr.FlightsStandardFareSelectedJourneyDetails;

/* compiled from: FlightDetailsCard.kt */
@Metadata(m122959d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u001a\b\u0087\b\u0018\u00002\u00020\u0001B\u00ad\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\b\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\u0010\b\u0002\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\b\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0012\u0010!\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b!\u0010\"J\u0012\u0010#\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b#\u0010$J\u0018\u0010%\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b%\u0010&J\u0018\u0010'\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b'\u0010&J\u0012\u0010(\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b(\u0010)J\u0012\u0010*\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0004\b*\u0010+J\u0012\u0010,\u001a\u0004\u0018\u00010\u0011HÆ\u0003¢\u0006\u0004\b,\u0010-J\u0012\u0010.\u001a\u0004\u0018\u00010\u0013HÆ\u0003¢\u0006\u0004\b.\u0010/J\u0018\u00100\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b0\u0010&J\u0012\u00101\u001a\u0004\u0018\u00010\u0017HÆ\u0003¢\u0006\u0004\b1\u00102J\u0018\u00103\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b3\u0010&J\u0012\u00104\u001a\u0004\u0018\u00010\u001bHÆ\u0003¢\u0006\u0004\b4\u00105JÄ\u0001\u00106\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\b2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0010\b\u0002\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\b2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÆ\u0001¢\u0006\u0004\b6\u00107J\u0010\u00108\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b8\u0010+J\u0010\u0010:\u001a\u000209HÖ\u0001¢\u0006\u0004\b:\u0010;J\u001a\u0010>\u001a\u00020=2\b\u0010<\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b>\u0010?R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010@\u001a\u0004\bA\u0010 R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010B\u001a\u0004\bC\u0010\"R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010D\u001a\u0004\bE\u0010$R\u001f\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\n\u0010F\u001a\u0004\bG\u0010&R\u001f\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\f\u0010F\u001a\u0004\bH\u0010&R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010I\u001a\u0004\bJ\u0010)R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010K\u001a\u0004\bL\u0010+R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010M\u001a\u0004\bN\u0010-R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010O\u001a\u0004\bP\u0010/R\u001f\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u0016\u0010F\u001a\u0004\bQ\u0010&R\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0006¢\u0006\f\n\u0004\b\u0018\u0010R\u001a\u0004\bS\u00102R\u001f\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001a\u0010F\u001a\u0004\bT\u0010&R\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010U\u001a\u0004\bV\u00105¨\u0006W"}, m122960d2 = {"Lcom/expedia/flights/network/data/FlightDetailsCard;", "", "Lwr/ee$j;", "journeyHeaders", "Lwr/j1$c;", "fareSummary", "Llq/p1;", "changeFlightData", "", "Llq/a$a;", "baggageFeeInfo", "Llq/a$b;", "defaultBaggageInfo", "Lwr/ee$f;", "changeFlightDialog", "", "defaultBaggageLabel", "Lwr/k6;", "detailsAndFares", "Lwr/ee$k;", "sustainabilityInfo", "Lwr/ee$c;", "newFlightBadge", "Lwr/ee$r;", "upSellFareInfo", "Llq/p;", "cardDisplayAnalytics", "Lwr/f7;", "flightDetailsLink", "<init>", "(Lwr/ee$j;Lwr/j1$c;Llq/p1;Ljava/util/List;Ljava/util/List;Lwr/ee$f;Ljava/lang/String;Lwr/k6;Lwr/ee$k;Ljava/util/List;Lwr/ee$r;Ljava/util/List;Lwr/f7;)V", "component1", "()Lwr/ee$j;", "component2", "()Lwr/j1$c;", "component3", "()Llq/p1;", "component4", "()Ljava/util/List;", "component5", "component6", "()Lwr/ee$f;", "component7", "()Ljava/lang/String;", "component8", "()Lwr/k6;", "component9", "()Lwr/ee$k;", "component10", "component11", "()Lwr/ee$r;", "component12", "component13", "()Lwr/f7;", "copy", "(Lwr/ee$j;Lwr/j1$c;Llq/p1;Ljava/util/List;Ljava/util/List;Lwr/ee$f;Ljava/lang/String;Lwr/k6;Lwr/ee$k;Ljava/util/List;Lwr/ee$r;Ljava/util/List;Lwr/f7;)Lcom/expedia/flights/network/data/FlightDetailsCard;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lwr/ee$j;", "getJourneyHeaders", "Lwr/j1$c;", "getFareSummary", "Llq/p1;", "getChangeFlightData", "Ljava/util/List;", "getBaggageFeeInfo", "getDefaultBaggageInfo", "Lwr/ee$f;", "getChangeFlightDialog", "Ljava/lang/String;", "getDefaultBaggageLabel", "Lwr/k6;", "getDetailsAndFares", "Lwr/ee$k;", "getSustainabilityInfo", "getNewFlightBadge", "Lwr/ee$r;", "getUpSellFareInfo", "getCardDisplayAnalytics", "Lwr/f7;", "getFlightDetailsLink", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class FlightDetailsCard {
    public static final int $stable = 8;
    private final List<BaggageInformation.BagFeesMoreInfo> baggageFeeInfo;
    private final List<ClientSideAnalyticsList> cardDisplayAnalytics;
    private final FlightsAction changeFlightData;
    private final FlightsStandardFareSelectedJourneyDetails.ChangeFlightDialog changeFlightDialog;
    private final List<BaggageInformation.Detail> defaultBaggageInfo;
    private final String defaultBaggageLabel;
    private final FlightsDetailsAndFaresPresentation detailsAndFares;
    private final FareDetailsFragment.FareSummary fareSummary;
    private final FlightsExperienceActionLinkFragment flightDetailsLink;
    private final FlightsStandardFareSelectedJourneyDetails.FlightsJourneyHeaders journeyHeaders;
    private final List<FlightsStandardFareSelectedJourneyDetails.Badge> newFlightBadge;
    private final FlightsStandardFareSelectedJourneyDetails.FlightsJourneyInformation sustainabilityInfo;
    private final FlightsStandardFareSelectedJourneyDetails.UpsellFareUpdatedMessage upSellFareInfo;

    public FlightDetailsCard(FlightsStandardFareSelectedJourneyDetails.FlightsJourneyHeaders jVar, FareDetailsFragment.FareSummary fareSummary, FlightsAction flightsAction, List<BaggageInformation.BagFeesMoreInfo> list, List<BaggageInformation.Detail> list2, FlightsStandardFareSelectedJourneyDetails.ChangeFlightDialog fVar, String str, FlightsDetailsAndFaresPresentation flightsDetailsAndFaresPresentation, FlightsStandardFareSelectedJourneyDetails.FlightsJourneyInformation kVar, List<FlightsStandardFareSelectedJourneyDetails.Badge> list3, FlightsStandardFareSelectedJourneyDetails.UpsellFareUpdatedMessage rVar, List<ClientSideAnalyticsList> list4, FlightsExperienceActionLinkFragment flightsExperienceActionLinkFragment) {
        this.journeyHeaders = jVar;
        this.fareSummary = fareSummary;
        this.changeFlightData = flightsAction;
        this.baggageFeeInfo = list;
        this.defaultBaggageInfo = list2;
        this.changeFlightDialog = fVar;
        this.defaultBaggageLabel = str;
        this.detailsAndFares = flightsDetailsAndFaresPresentation;
        this.sustainabilityInfo = kVar;
        this.newFlightBadge = list3;
        this.upSellFareInfo = rVar;
        this.cardDisplayAnalytics = list4;
        this.flightDetailsLink = flightsExperienceActionLinkFragment;
    }

    public static /* synthetic */ FlightDetailsCard copy$default(FlightDetailsCard flightDetailsCard, FlightsStandardFareSelectedJourneyDetails.FlightsJourneyHeaders jVar, FareDetailsFragment.FareSummary fareSummary, FlightsAction flightsAction, List list, List list2, FlightsStandardFareSelectedJourneyDetails.ChangeFlightDialog fVar, String str, FlightsDetailsAndFaresPresentation flightsDetailsAndFaresPresentation, FlightsStandardFareSelectedJourneyDetails.FlightsJourneyInformation kVar, List list3, FlightsStandardFareSelectedJourneyDetails.UpsellFareUpdatedMessage rVar, List list4, FlightsExperienceActionLinkFragment flightsExperienceActionLinkFragment, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            jVar = flightDetailsCard.journeyHeaders;
        }
        return flightDetailsCard.copy(jVar, (i14 & 2) != 0 ? flightDetailsCard.fareSummary : fareSummary, (i14 & 4) != 0 ? flightDetailsCard.changeFlightData : flightsAction, (i14 & 8) != 0 ? flightDetailsCard.baggageFeeInfo : list, (i14 & 16) != 0 ? flightDetailsCard.defaultBaggageInfo : list2, (i14 & 32) != 0 ? flightDetailsCard.changeFlightDialog : fVar, (i14 & 64) != 0 ? flightDetailsCard.defaultBaggageLabel : str, (i14 & 128) != 0 ? flightDetailsCard.detailsAndFares : flightsDetailsAndFaresPresentation, (i14 & 256) != 0 ? flightDetailsCard.sustainabilityInfo : kVar, (i14 & 512) != 0 ? flightDetailsCard.newFlightBadge : list3, (i14 & 1024) != 0 ? flightDetailsCard.upSellFareInfo : rVar, (i14 & 2048) != 0 ? flightDetailsCard.cardDisplayAnalytics : list4, (i14 & 4096) != 0 ? flightDetailsCard.flightDetailsLink : flightsExperienceActionLinkFragment);
    }

    /* renamed from: component1, reason: from getter */
    public final FlightsStandardFareSelectedJourneyDetails.FlightsJourneyHeaders getJourneyHeaders() {
        return this.journeyHeaders;
    }

    public final List<FlightsStandardFareSelectedJourneyDetails.Badge> component10() {
        return this.newFlightBadge;
    }

    /* renamed from: component11, reason: from getter */
    public final FlightsStandardFareSelectedJourneyDetails.UpsellFareUpdatedMessage getUpSellFareInfo() {
        return this.upSellFareInfo;
    }

    public final List<ClientSideAnalyticsList> component12() {
        return this.cardDisplayAnalytics;
    }

    /* renamed from: component13, reason: from getter */
    public final FlightsExperienceActionLinkFragment getFlightDetailsLink() {
        return this.flightDetailsLink;
    }

    /* renamed from: component2, reason: from getter */
    public final FareDetailsFragment.FareSummary getFareSummary() {
        return this.fareSummary;
    }

    /* renamed from: component3, reason: from getter */
    public final FlightsAction getChangeFlightData() {
        return this.changeFlightData;
    }

    public final List<BaggageInformation.BagFeesMoreInfo> component4() {
        return this.baggageFeeInfo;
    }

    public final List<BaggageInformation.Detail> component5() {
        return this.defaultBaggageInfo;
    }

    /* renamed from: component6, reason: from getter */
    public final FlightsStandardFareSelectedJourneyDetails.ChangeFlightDialog getChangeFlightDialog() {
        return this.changeFlightDialog;
    }

    /* renamed from: component7, reason: from getter */
    public final String getDefaultBaggageLabel() {
        return this.defaultBaggageLabel;
    }

    /* renamed from: component8, reason: from getter */
    public final FlightsDetailsAndFaresPresentation getDetailsAndFares() {
        return this.detailsAndFares;
    }

    /* renamed from: component9, reason: from getter */
    public final FlightsStandardFareSelectedJourneyDetails.FlightsJourneyInformation getSustainabilityInfo() {
        return this.sustainabilityInfo;
    }

    @NotNull
    public final FlightDetailsCard copy(FlightsStandardFareSelectedJourneyDetails.FlightsJourneyHeaders journeyHeaders, FareDetailsFragment.FareSummary fareSummary, FlightsAction changeFlightData, List<BaggageInformation.BagFeesMoreInfo> baggageFeeInfo, List<BaggageInformation.Detail> defaultBaggageInfo, FlightsStandardFareSelectedJourneyDetails.ChangeFlightDialog changeFlightDialog, String defaultBaggageLabel, FlightsDetailsAndFaresPresentation detailsAndFares, FlightsStandardFareSelectedJourneyDetails.FlightsJourneyInformation sustainabilityInfo, List<FlightsStandardFareSelectedJourneyDetails.Badge> newFlightBadge, FlightsStandardFareSelectedJourneyDetails.UpsellFareUpdatedMessage upSellFareInfo, List<ClientSideAnalyticsList> cardDisplayAnalytics, FlightsExperienceActionLinkFragment flightDetailsLink) {
        return new FlightDetailsCard(journeyHeaders, fareSummary, changeFlightData, baggageFeeInfo, defaultBaggageInfo, changeFlightDialog, defaultBaggageLabel, detailsAndFares, sustainabilityInfo, newFlightBadge, upSellFareInfo, cardDisplayAnalytics, flightDetailsLink);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightDetailsCard)) {
            return false;
        }
        FlightDetailsCard flightDetailsCard = (FlightDetailsCard) other;
        return Intrinsics.m123810e(this.journeyHeaders, flightDetailsCard.journeyHeaders) && Intrinsics.m123810e(this.fareSummary, flightDetailsCard.fareSummary) && Intrinsics.m123810e(this.changeFlightData, flightDetailsCard.changeFlightData) && Intrinsics.m123810e(this.baggageFeeInfo, flightDetailsCard.baggageFeeInfo) && Intrinsics.m123810e(this.defaultBaggageInfo, flightDetailsCard.defaultBaggageInfo) && Intrinsics.m123810e(this.changeFlightDialog, flightDetailsCard.changeFlightDialog) && Intrinsics.m123810e(this.defaultBaggageLabel, flightDetailsCard.defaultBaggageLabel) && Intrinsics.m123810e(this.detailsAndFares, flightDetailsCard.detailsAndFares) && Intrinsics.m123810e(this.sustainabilityInfo, flightDetailsCard.sustainabilityInfo) && Intrinsics.m123810e(this.newFlightBadge, flightDetailsCard.newFlightBadge) && Intrinsics.m123810e(this.upSellFareInfo, flightDetailsCard.upSellFareInfo) && Intrinsics.m123810e(this.cardDisplayAnalytics, flightDetailsCard.cardDisplayAnalytics) && Intrinsics.m123810e(this.flightDetailsLink, flightDetailsCard.flightDetailsLink);
    }

    public final List<BaggageInformation.BagFeesMoreInfo> getBaggageFeeInfo() {
        return this.baggageFeeInfo;
    }

    public final List<ClientSideAnalyticsList> getCardDisplayAnalytics() {
        return this.cardDisplayAnalytics;
    }

    public final FlightsAction getChangeFlightData() {
        return this.changeFlightData;
    }

    public final FlightsStandardFareSelectedJourneyDetails.ChangeFlightDialog getChangeFlightDialog() {
        return this.changeFlightDialog;
    }

    public final List<BaggageInformation.Detail> getDefaultBaggageInfo() {
        return this.defaultBaggageInfo;
    }

    public final String getDefaultBaggageLabel() {
        return this.defaultBaggageLabel;
    }

    public final FlightsDetailsAndFaresPresentation getDetailsAndFares() {
        return this.detailsAndFares;
    }

    public final FareDetailsFragment.FareSummary getFareSummary() {
        return this.fareSummary;
    }

    public final FlightsExperienceActionLinkFragment getFlightDetailsLink() {
        return this.flightDetailsLink;
    }

    public final FlightsStandardFareSelectedJourneyDetails.FlightsJourneyHeaders getJourneyHeaders() {
        return this.journeyHeaders;
    }

    public final List<FlightsStandardFareSelectedJourneyDetails.Badge> getNewFlightBadge() {
        return this.newFlightBadge;
    }

    public final FlightsStandardFareSelectedJourneyDetails.FlightsJourneyInformation getSustainabilityInfo() {
        return this.sustainabilityInfo;
    }

    public final FlightsStandardFareSelectedJourneyDetails.UpsellFareUpdatedMessage getUpSellFareInfo() {
        return this.upSellFareInfo;
    }

    public int hashCode() {
        FlightsStandardFareSelectedJourneyDetails.FlightsJourneyHeaders jVar = this.journeyHeaders;
        int iHashCode = (jVar == null ? 0 : jVar.hashCode()) * 31;
        FareDetailsFragment.FareSummary fareSummary = this.fareSummary;
        int iHashCode2 = (iHashCode + (fareSummary == null ? 0 : fareSummary.hashCode())) * 31;
        FlightsAction flightsAction = this.changeFlightData;
        int iHashCode3 = (iHashCode2 + (flightsAction == null ? 0 : flightsAction.hashCode())) * 31;
        List<BaggageInformation.BagFeesMoreInfo> list = this.baggageFeeInfo;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        List<BaggageInformation.Detail> list2 = this.defaultBaggageInfo;
        int iHashCode5 = (iHashCode4 + (list2 == null ? 0 : list2.hashCode())) * 31;
        FlightsStandardFareSelectedJourneyDetails.ChangeFlightDialog fVar = this.changeFlightDialog;
        int iHashCode6 = (iHashCode5 + (fVar == null ? 0 : fVar.hashCode())) * 31;
        String str = this.defaultBaggageLabel;
        int iHashCode7 = (iHashCode6 + (str == null ? 0 : str.hashCode())) * 31;
        FlightsDetailsAndFaresPresentation flightsDetailsAndFaresPresentation = this.detailsAndFares;
        int iHashCode8 = (iHashCode7 + (flightsDetailsAndFaresPresentation == null ? 0 : flightsDetailsAndFaresPresentation.hashCode())) * 31;
        FlightsStandardFareSelectedJourneyDetails.FlightsJourneyInformation kVar = this.sustainabilityInfo;
        int iHashCode9 = (iHashCode8 + (kVar == null ? 0 : kVar.hashCode())) * 31;
        List<FlightsStandardFareSelectedJourneyDetails.Badge> list3 = this.newFlightBadge;
        int iHashCode10 = (iHashCode9 + (list3 == null ? 0 : list3.hashCode())) * 31;
        FlightsStandardFareSelectedJourneyDetails.UpsellFareUpdatedMessage rVar = this.upSellFareInfo;
        int iHashCode11 = (iHashCode10 + (rVar == null ? 0 : rVar.hashCode())) * 31;
        List<ClientSideAnalyticsList> list4 = this.cardDisplayAnalytics;
        int iHashCode12 = (iHashCode11 + (list4 == null ? 0 : list4.hashCode())) * 31;
        FlightsExperienceActionLinkFragment flightsExperienceActionLinkFragment = this.flightDetailsLink;
        return iHashCode12 + (flightsExperienceActionLinkFragment != null ? flightsExperienceActionLinkFragment.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "FlightDetailsCard(journeyHeaders=" + this.journeyHeaders + ", fareSummary=" + this.fareSummary + ", changeFlightData=" + this.changeFlightData + ", baggageFeeInfo=" + this.baggageFeeInfo + ", defaultBaggageInfo=" + this.defaultBaggageInfo + ", changeFlightDialog=" + this.changeFlightDialog + ", defaultBaggageLabel=" + this.defaultBaggageLabel + ", detailsAndFares=" + this.detailsAndFares + ", sustainabilityInfo=" + this.sustainabilityInfo + ", newFlightBadge=" + this.newFlightBadge + ", upSellFareInfo=" + this.upSellFareInfo + ", cardDisplayAnalytics=" + this.cardDisplayAnalytics + ", flightDetailsLink=" + this.flightDetailsLink + ")";
    }

    public /* synthetic */ FlightDetailsCard(FlightsStandardFareSelectedJourneyDetails.FlightsJourneyHeaders jVar, FareDetailsFragment.FareSummary fareSummary, FlightsAction flightsAction, List list, List list2, FlightsStandardFareSelectedJourneyDetails.ChangeFlightDialog fVar, String str, FlightsDetailsAndFaresPresentation flightsDetailsAndFaresPresentation, FlightsStandardFareSelectedJourneyDetails.FlightsJourneyInformation kVar, List list3, FlightsStandardFareSelectedJourneyDetails.UpsellFareUpdatedMessage rVar, List list4, FlightsExperienceActionLinkFragment flightsExperienceActionLinkFragment, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(jVar, fareSummary, flightsAction, list, list2, fVar, str, (i14 & 128) != 0 ? null : flightsDetailsAndFaresPresentation, (i14 & 256) != 0 ? null : kVar, (i14 & 512) != 0 ? null : list3, (i14 & 1024) != 0 ? null : rVar, (i14 & 2048) != 0 ? null : list4, (i14 & 4096) != 0 ? null : flightsExperienceActionLinkFragment);
    }
}
