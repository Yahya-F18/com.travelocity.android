package o22;

import as.FlightsSeatAncillaryJourneyFooterFragment;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import er.FlightsBaggageAncillaryFooterFragment;
import java.util.ArrayList;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import o22.AbstractC56850a;
import org.jetbrains.annotations.NotNull;
import p415lq.ClientActionFragment;
import p415lq.FlightsClickActionFragment;
import p415lq.FlightsDialogCloseActionFragment;
import p415lq.FlightsRedirectOrDialogFragment;
import p415lq.FlightsResourceLinkActionFragment;
import p415lq.FlightsSearchCriteriaChangeAction;
import p415lq.FlightsSelectionActionFragment;
import p415lq.InsuranceCriteriaFragment;
import p415lq.MultiItemSelectProducts;
import p714wr.EGDSSpannableTextFragment;
import p714wr.EGDSStylizedTextFragment;
import p714wr.FlightsBoundNavigationAction;
import p714wr.FlightsNavigateToDetailsAction;

/* compiled from: AncillaryDetailsFooterData.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0013\u0010\n\u001a\u00020\t*\u00020\bH\u0000¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Las/b2;", "Lo22/a$b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Las/b2;)Lo22/a$b;", "Ler/u;", "Lo22/a$a;", "b", "(Ler/u;)Lo22/a$a;", "Ler/u$d;", "Llq/j;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ler/u$d;)Llq/j;", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: o22.b */
/* loaded from: classes19.dex */
public final class C56851b {
    @NotNull
    /* renamed from: a */
    public static final ClientActionFragment m177284a(@NotNull FlightsBaggageAncillaryFooterFragment.JourneyFooter journeyFooter) {
        Intrinsics.checkNotNullParameter(journeyFooter, "<this>");
        List<ClientActionFragment.AnalyticsList> listM140951b = journeyFooter.getButtonAction().getFlightsActionButtonFragment().getClientAction().getClientActionFragment().m140951b();
        List<FlightsBaggageAncillaryFooterFragment.Analytic> listM75698a = journeyFooter.m75698a();
        List<ClientActionFragment.AnalyticsList> listM123527n = null;
        if (listM75698a != null) {
            List<FlightsBaggageAncillaryFooterFragment.Analytic> list = listM75698a;
            ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
            for (FlightsBaggageAncillaryFooterFragment.Analytic analytic : list) {
                arrayList.add(new ClientActionFragment.AnalyticsList("", new ClientSideAnalytics(analytic.getClientSideAnalyticsFragment().getLinkName(), analytic.getClientSideAnalyticsFragment().getReferrerId(), null)));
            }
            listM123527n = arrayList;
        }
        String str = journeyFooter.getButtonAction().getFlightsActionButtonFragment().getClientAction().getClientActionFragment().get__typename();
        String accessibility = journeyFooter.getButtonAction().getFlightsActionButtonFragment().getClientAction().getClientActionFragment().getAccessibility();
        FlightsResourceLinkActionFragment flightsResourceLinkActionFragment = journeyFooter.getButtonAction().getFlightsActionButtonFragment().getClientAction().getClientActionFragment().getFlightsResourceLinkActionFragment();
        FlightsRedirectOrDialogFragment flightsRedirectOrDialogFragment = journeyFooter.getButtonAction().getFlightsActionButtonFragment().getClientAction().getClientActionFragment().getFlightsRedirectOrDialogFragment();
        FlightsSelectionActionFragment flightsSelectionActionFragment = journeyFooter.getButtonAction().getFlightsActionButtonFragment().getClientAction().getClientActionFragment().getFlightsSelectionActionFragment();
        InsuranceCriteriaFragment insuranceCriteriaFragment = journeyFooter.getButtonAction().getFlightsActionButtonFragment().getClientAction().getClientActionFragment().getInsuranceCriteriaFragment();
        FlightsSearchCriteriaChangeAction flightsSearchCriteriaChangeAction = journeyFooter.getButtonAction().getFlightsActionButtonFragment().getClientAction().getClientActionFragment().getFlightsSearchCriteriaChangeAction();
        FlightsNavigateToDetailsAction flightsNavigateToDetailsAction = journeyFooter.getButtonAction().getFlightsActionButtonFragment().getClientAction().getClientActionFragment().getFlightsNavigateToDetailsAction();
        FlightsBoundNavigationAction flightsBoundNavigationAction = journeyFooter.getButtonAction().getFlightsActionButtonFragment().getClientAction().getClientActionFragment().getFlightsBoundNavigationAction();
        FlightsClickActionFragment flightsClickActionFragment = journeyFooter.getButtonAction().getFlightsActionButtonFragment().getClientAction().getClientActionFragment().getFlightsClickActionFragment();
        FlightsDialogCloseActionFragment flightsDialogCloseActionFragment = journeyFooter.getButtonAction().getFlightsActionButtonFragment().getClientAction().getClientActionFragment().getFlightsDialogCloseActionFragment();
        MultiItemSelectProducts multiItemSelectProducts = journeyFooter.getButtonAction().getFlightsActionButtonFragment().getClientAction().getClientActionFragment().getMultiItemSelectProducts();
        List<ClientActionFragment.AnalyticsList> list2 = listM140951b;
        if (list2.isEmpty()) {
            if (listM123527n == null) {
                listM123527n = C41063f.m123527n();
            }
            list2 = listM123527n;
        }
        return new ClientActionFragment(str, accessibility, list2, flightsResourceLinkActionFragment, flightsRedirectOrDialogFragment, flightsSelectionActionFragment, insuranceCriteriaFragment, flightsSearchCriteriaChangeAction, flightsNavigateToDetailsAction, flightsBoundNavigationAction, flightsClickActionFragment, flightsDialogCloseActionFragment, multiItemSelectProducts);
    }

    @NotNull
    /* renamed from: b */
    public static final AbstractC56850a.BaggageAncillaryDetailsFooterData m177285b(@NotNull FlightsBaggageAncillaryFooterFragment flightsBaggageAncillaryFooterFragment) {
        Intrinsics.checkNotNullParameter(flightsBaggageAncillaryFooterFragment, "<this>");
        ArrayList arrayList = new ArrayList();
        for (FlightsBaggageAncillaryFooterFragment.JourneyFooter journeyFooter : flightsBaggageAncillaryFooterFragment.m75690b()) {
            arrayList.add(new JourneyFooterButton(m177284a(journeyFooter), journeyFooter.getButtonAction().getFlightsActionButtonFragment().getPrimary(), journeyFooter.getButtonAction().getFlightsActionButtonFragment().getClientAction().getClientActionFragment().getAccessibility(), journeyFooter.getButtonAction().getFlightsActionButtonFragment().getFlightsButtonStyle(), journeyFooter.getButtonAction().getFlightsActionButtonFragment().getDisabled()));
        }
        return new AbstractC56850a.BaggageAncillaryDetailsFooterData("", flightsBaggageAncillaryFooterFragment.getGlobalFooter().getLabel(), flightsBaggageAncillaryFooterFragment.getGlobalFooter().getSelectedMessage(), new EGDSPriceLockup(flightsBaggageAncillaryFooterFragment.getGlobalFooter().getTotalPrice(), null, null, null, C41063f.m123527n(), null, C41063f.m123527n(), null), arrayList, true);
    }

    @NotNull
    /* renamed from: c */
    public static final AbstractC56850a.SeatAncillaryDetailsFooterData m177286c(@NotNull FlightsSeatAncillaryJourneyFooterFragment flightsSeatAncillaryJourneyFooterFragment) {
        Intrinsics.checkNotNullParameter(flightsSeatAncillaryJourneyFooterFragment, "<this>");
        String accessibilityMessage = flightsSeatAncillaryJourneyFooterFragment.getSelectedSeatsSummary().getAccessibilityMessage();
        EGDSSpannableTextFragment eGDSSpannableTextFragment = flightsSeatAncillaryJourneyFooterFragment.getSelectedSeatsSummary().getLabel().getEGDSTextFragment().getEGDSSpannableTextFragment();
        String text = eGDSSpannableTextFragment != null ? eGDSSpannableTextFragment.getText() : null;
        EGDSStylizedTextFragment eGDSStylizedTextFragment = flightsSeatAncillaryJourneyFooterFragment.getSelectedSeatsSummary().getMessage().getEGDSTextFragment().getEGDSStylizedTextFragment();
        return new AbstractC56850a.SeatAncillaryDetailsFooterData(accessibilityMessage, text, eGDSStylizedTextFragment != null ? eGDSStylizedTextFragment.getText() : null, new EGDSPriceLockup(flightsSeatAncillaryJourneyFooterFragment.getSelectedSeatsSummary().getTotalPrice().getEGDSPriceLockupFragment().getLockupPrice(), flightsSeatAncillaryJourneyFooterFragment.getSelectedSeatsSummary().getTotalPrice().getEGDSPriceLockupFragment().getLeadingCaption(), flightsSeatAncillaryJourneyFooterFragment.getSelectedSeatsSummary().getTotalPrice().getEGDSPriceLockupFragment().getAccessibilityPrice(), flightsSeatAncillaryJourneyFooterFragment.getSelectedSeatsSummary().getTotalPrice().getEGDSPriceLockupFragment().getLockupFormattedPoints(), flightsSeatAncillaryJourneyFooterFragment.getSelectedSeatsSummary().getTotalPrice().getEGDSPriceLockupFragment().m24644f(), flightsSeatAncillaryJourneyFooterFragment.getSelectedSeatsSummary().getTotalPrice().getEGDSPriceLockupFragment().getPriceSubtextBold(), flightsSeatAncillaryJourneyFooterFragment.getSelectedSeatsSummary().getTotalPrice().getEGDSPriceLockupFragment().m24645g(), flightsSeatAncillaryJourneyFooterFragment.getSelectedSeatsSummary().getTotalPrice().getEGDSPriceLockupFragment().getStrikeThroughPrice()), new JourneyFooterButton(flightsSeatAncillaryJourneyFooterFragment.getButtonAction().getFlightsActionButtonFragment().getClientAction().getClientActionFragment(), flightsSeatAncillaryJourneyFooterFragment.getButtonAction().getFlightsActionButtonFragment().getPrimary(), flightsSeatAncillaryJourneyFooterFragment.getButtonAction().getFlightsActionButtonFragment().getClientAction().getClientActionFragment().getAccessibility(), flightsSeatAncillaryJourneyFooterFragment.getButtonAction().getFlightsActionButtonFragment().getFlightsButtonStyle(), flightsSeatAncillaryJourneyFooterFragment.getButtonAction().getFlightsActionButtonFragment().getDisabled()), false, 32, null);
    }
}
