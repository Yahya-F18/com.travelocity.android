package com.expedia.flights.results.sponsoredContent;

import com.expedia.flights.results.common.ExpandoListingFlowData;
import com.expedia.flights.results.common.ListingActionFlowProvider;
import com.expedia.flights.results.common.ListingClickedFlowData;
import com.expedia.flights.results.tracking.FlightsResultsTracking;
import du3.C23268a;
import e52.AbstractC24049c;
import e52.C24082n;
import js2.AbstractC37958f;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p415lq.ClientActionFragment;
import p415lq.FlightsActionButtonFragment;
import p415lq.FlightsAnalytics;
import p415lq.FlightsDialogTriggerFragment;
import p714wr.FlightsOfferSponsoredUpsell;

/* compiled from: SponsoredContentActionHandler.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0018\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u0015H\u0086@¢\u0006\u0004\b\u0017\u0010\u0018J%\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001dR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001eR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001f¨\u0006 "}, m122960d2 = {"Lcom/expedia/flights/results/sponsoredContent/SponsoredContentActionHandler;", "", "Lcom/expedia/flights/results/common/ListingActionFlowProvider;", "listingActionFlowProvider", "Lcom/expedia/flights/results/tracking/FlightsResultsTracking;", "resultsTracking", "Lcom/expedia/flights/results/sponsoredContent/FlightsSponsoredFlowProvider;", "flightsSponsoredFlowProvider", "<init>", "(Lcom/expedia/flights/results/common/ListingActionFlowProvider;Lcom/expedia/flights/results/tracking/FlightsResultsTracking;Lcom/expedia/flights/results/sponsoredContent/FlightsSponsoredFlowProvider;)V", "", "layoutPosition", "", "offerId", "", "emitFULControlFlow", "(ILjava/lang/String;)V", "Llq/j;", "flightClientAction", "emitFULExpandoVariantFlow", "(ILlq/j;)V", "Ljs2/f;", "action", "handleSponsoredContentAction", "(Ljs2/f;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lwr/lb$f;", "sponsoredUpsellAction", "handleOnClickUpgrade", "(Lwr/lb$f;ILjava/lang/String;)V", "Lcom/expedia/flights/results/common/ListingActionFlowProvider;", "Lcom/expedia/flights/results/tracking/FlightsResultsTracking;", "Lcom/expedia/flights/results/sponsoredContent/FlightsSponsoredFlowProvider;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class SponsoredContentActionHandler {
    public static final int $stable = 8;

    @NotNull
    private final FlightsSponsoredFlowProvider flightsSponsoredFlowProvider;

    @NotNull
    private final ListingActionFlowProvider listingActionFlowProvider;

    @NotNull
    private final FlightsResultsTracking resultsTracking;

    public SponsoredContentActionHandler(@NotNull ListingActionFlowProvider listingActionFlowProvider, @NotNull FlightsResultsTracking resultsTracking, @NotNull FlightsSponsoredFlowProvider flightsSponsoredFlowProvider) {
        Intrinsics.checkNotNullParameter(listingActionFlowProvider, "listingActionFlowProvider");
        Intrinsics.checkNotNullParameter(resultsTracking, "resultsTracking");
        Intrinsics.checkNotNullParameter(flightsSponsoredFlowProvider, "flightsSponsoredFlowProvider");
        this.listingActionFlowProvider = listingActionFlowProvider;
        this.resultsTracking = resultsTracking;
        this.flightsSponsoredFlowProvider = flightsSponsoredFlowProvider;
    }

    private final void emitFULControlFlow(int layoutPosition, String offerId) {
        this.listingActionFlowProvider.getFlow().mo25601h(new ListingClickedFlowData(offerId, false, layoutPosition, true));
    }

    private final void emitFULExpandoVariantFlow(int layoutPosition, ClientActionFragment flightClientAction) {
        AbstractC24049c abstractC24049cM70972a = C24082n.f85037a.m70972a(flightClientAction);
        if (abstractC24049cM70972a != null) {
            this.listingActionFlowProvider.getExpandoVariantFlow().mo25601h(new ExpandoListingFlowData.OnFlightAction(abstractC24049cM70972a, layoutPosition, null, 4, null));
        }
    }

    public final void handleOnClickUpgrade(@NotNull FlightsOfferSponsoredUpsell.SponsoredUpsellAction sponsoredUpsellAction, int layoutPosition, @NotNull String offerId) {
        String dynamicDialogId;
        Intrinsics.checkNotNullParameter(sponsoredUpsellAction, "sponsoredUpsellAction");
        Intrinsics.checkNotNullParameter(offerId, "offerId");
        FlightsDialogTriggerFragment flightsDialogTriggerFragment = sponsoredUpsellAction.getFlightsDialogTriggerFragment();
        if (flightsDialogTriggerFragment != null && (dynamicDialogId = flightsDialogTriggerFragment.getDynamicDialogId()) != null) {
            if (dynamicDialogId.length() > 0) {
                emitFULControlFlow(layoutPosition, offerId);
            }
        } else {
            FlightsActionButtonFragment flightsActionButtonFragment = sponsoredUpsellAction.getFlightsActionButtonFragment();
            FlightsActionButtonFragment.ClientAction clientAction = flightsActionButtonFragment != null ? flightsActionButtonFragment.getClientAction() : null;
            if (clientAction != null) {
                emitFULExpandoVariantFlow(layoutPosition, clientAction.getClientActionFragment());
            }
        }
    }

    public final Object handleSponsoredContentAction(@NotNull AbstractC37958f abstractC37958f, @NotNull Continuation<? super Unit> continuation) {
        if (abstractC37958f instanceof AbstractC37958f.GamBeaconCallback) {
            Object objEmit = this.flightsSponsoredFlowProvider.getFlightsFslViewSharedFlow().emit(((AbstractC37958f.GamBeaconCallback) abstractC37958f).m113779a(), continuation);
            return objEmit == C23268a.m68194g() ? objEmit : Unit.f159932a;
        }
        if (abstractC37958f instanceof AbstractC37958f.AdImpressionCallback) {
            FlightsResultsTracking flightsResultsTracking = this.resultsTracking;
            AbstractC37958f.AdImpressionCallback adImpressionCallback = (AbstractC37958f.AdImpressionCallback) abstractC37958f;
            ClientSideAnalytics clientSideAnalytics = adImpressionCallback.getClientSideAnalytics();
            String referrerId = clientSideAnalytics != null ? clientSideAnalytics.getReferrerId() : null;
            if (referrerId == null) {
                referrerId = "";
            }
            ClientSideAnalytics clientSideAnalytics2 = adImpressionCallback.getClientSideAnalytics();
            String linkName = clientSideAnalytics2 != null ? clientSideAnalytics2.getLinkName() : null;
            flightsResultsTracking.trackImpression(new FlightsAnalytics(referrerId, linkName != null ? linkName : ""));
        }
        return Unit.f159932a;
    }
}
