package com.expedia.flights.pricedrop.data;

import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.flights.network.extensions.FlightsSearchGraphQLExtensionsKt;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import nu.InsurtechDialogTriggerAction;
import nu.InsurtechExperienceDialogTrigger;
import org.jetbrains.annotations.NotNull;
import p415lq.ClientActionFragment;
import p415lq.FlightsActionLinkFragment;
import p415lq.FlightsDialogTriggerFragment;
import p415lq.FlightsInformationResponse;
import p415lq.FlightsPMPJourneyFareFragment;
import p415lq.FlightsSwitchToggle;
import p415lq.InsuranceCriteriaFragment;
import p415lq.PriceDropProtectionPresentation;
import p415lq.PriceMatchPromiseContentSection;
import p415lq.PriceMatchPromiseHeadingSection;
import p415lq.PriceMatchPromiseToggleCard;
import p415lq.UIGraphicFragment;

/* compiled from: PriceDropProtectionCardMapper.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\b\u001a\u0004\u0018\u00010\u0005*\u0004\u0018\u00010\u0004H\u0000¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\f\u001a\u0004\u0018\u00010\t*\u0004\u0018\u00010\u0004H\u0000¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u0010\u001a\u0004\u0018\u00010\r*\u0004\u0018\u00010\u0004H\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0014\u001a\u0004\u0018\u00010\u0011*\u0004\u0018\u00010\u0004H\u0000¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\b\u001a\u0004\u0018\u00010\u0005*\u0004\u0018\u00010\u0015H\u0000¢\u0006\u0004\b\u0006\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/flights/pricedrop/data/PriceDropProtectionCardMapper;", "", "<init>", "()V", "Llq/t7$k;", "Lcom/expedia/flights/pricedrop/data/PriceDropProtectionToggleCard;", "toPriceDropProtectionCard$flights_release", "(Llq/t7$k;)Lcom/expedia/flights/pricedrop/data/PriceDropProtectionToggleCard;", "toPriceDropProtectionCard", "Llq/bg$a;", "toInsuranceCriteria$flights_release", "(Llq/t7$k;)Llq/bg$a;", "toInsuranceCriteria", "", "toJcidWithoutInsurance$flights_release", "(Llq/t7$k;)Ljava/lang/String;", "toJcidWithoutInsurance", "Lcom/expedia/flights/pricedrop/data/PriceDropProtectionMessagingCard;", "toMessagingCard$flights_release", "(Llq/t7$k;)Lcom/expedia/flights/pricedrop/data/PriceDropProtectionMessagingCard;", "toMessagingCard", "Llq/fc$c;", "(Llq/fc$c;)Lcom/expedia/flights/pricedrop/data/PriceDropProtectionToggleCard;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class PriceDropProtectionCardMapper {
    public static final int $stable = 0;

    @NotNull
    public static final PriceDropProtectionCardMapper INSTANCE = new PriceDropProtectionCardMapper();

    private PriceDropProtectionCardMapper() {
    }

    public final InsuranceCriteriaFragment.InsuranceCriteria toInsuranceCriteria$flights_release(FlightsInformationResponse.PlacementCard placementCard) {
        PriceDropProtectionPresentation priceDropProtectionPresentation;
        PriceDropProtectionPresentation.OnPriceMatchPromiseToggleableCard onPriceMatchPromiseToggleableCard;
        PriceDropProtectionPresentation.ContentSection contentSection;
        PriceMatchPromiseContentSection priceMatchPromiseContentSection;
        PriceMatchPromiseContentSection.AttachSwitchToggle attachSwitchToggle;
        FlightsSwitchToggle flightsSwitchToggle;
        FlightsSwitchToggle.ClientAction clientAction;
        ClientActionFragment clientActionFragment;
        InsuranceCriteriaFragment insuranceCriteriaFragment;
        if (placementCard == null || (priceDropProtectionPresentation = placementCard.getPriceDropProtectionPresentation()) == null || (onPriceMatchPromiseToggleableCard = priceDropProtectionPresentation.getOnPriceMatchPromiseToggleableCard()) == null || (contentSection = onPriceMatchPromiseToggleableCard.getContentSection()) == null || (priceMatchPromiseContentSection = contentSection.getPriceMatchPromiseContentSection()) == null || (attachSwitchToggle = priceMatchPromiseContentSection.getAttachSwitchToggle()) == null || (flightsSwitchToggle = attachSwitchToggle.getFlightsSwitchToggle()) == null || (clientAction = flightsSwitchToggle.getClientAction()) == null || (clientActionFragment = clientAction.getClientActionFragment()) == null || (insuranceCriteriaFragment = clientActionFragment.getInsuranceCriteriaFragment()) == null) {
            return null;
        }
        return insuranceCriteriaFragment.getInsuranceCriteria();
    }

    public final String toJcidWithoutInsurance$flights_release(FlightsInformationResponse.PlacementCard placementCard) {
        PriceDropProtectionPresentation priceDropProtectionPresentation;
        PriceDropProtectionPresentation.OnPriceMatchPromiseToggleableCard onPriceMatchPromiseToggleableCard;
        PriceDropProtectionPresentation.ContentSection contentSection;
        PriceMatchPromiseContentSection priceMatchPromiseContentSection;
        PriceMatchPromiseContentSection.AttachSwitchToggle attachSwitchToggle;
        FlightsSwitchToggle flightsSwitchToggle;
        FlightsSwitchToggle.ClientAction clientAction;
        ClientActionFragment clientActionFragment;
        InsuranceCriteriaFragment insuranceCriteriaFragment;
        if (placementCard == null || (priceDropProtectionPresentation = placementCard.getPriceDropProtectionPresentation()) == null || (onPriceMatchPromiseToggleableCard = priceDropProtectionPresentation.getOnPriceMatchPromiseToggleableCard()) == null || (contentSection = onPriceMatchPromiseToggleableCard.getContentSection()) == null || (priceMatchPromiseContentSection = contentSection.getPriceMatchPromiseContentSection()) == null || (attachSwitchToggle = priceMatchPromiseContentSection.getAttachSwitchToggle()) == null || (flightsSwitchToggle = attachSwitchToggle.getFlightsSwitchToggle()) == null || (clientAction = flightsSwitchToggle.getClientAction()) == null || (clientActionFragment = clientAction.getClientActionFragment()) == null || (insuranceCriteriaFragment = clientActionFragment.getInsuranceCriteriaFragment()) == null) {
            return null;
        }
        return insuranceCriteriaFragment.getJcidWithoutInsurance();
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x00bf A[PHI: r14
  0x00bf: PHI (r14v20 java.lang.String) = (r14v5 java.lang.String), (r14v21 java.lang.String) binds: [B:63:0x00cf, B:55:0x00bc] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.expedia.flights.pricedrop.data.PriceDropProtectionMessagingCard toMessagingCard$flights_release(p415lq.FlightsInformationResponse.PlacementCard r14) {
        /*
            Method dump skipped, instructions count: 298
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.flights.pricedrop.data.PriceDropProtectionCardMapper.toMessagingCard$flights_release(lq.t7$k):com.expedia.flights.pricedrop.data.PriceDropProtectionMessagingCard");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final PriceDropProtectionToggleCard toPriceDropProtectionCard$flights_release(FlightsInformationResponse.PlacementCard placementCard) {
        PriceDropProtectionPresentation.HeadingSection headingSection;
        PriceDropProtectionPresentation.OnPriceMatchPromiseToggleableCard onPriceMatchPromiseToggleableCard;
        PriceDropProtectionPresentation.ContentSection contentSection;
        String primary;
        String str;
        List<Pair<String, String>> list;
        FlightsActionLinkFragment.Analytics analytics;
        ClientSideAnalytics clientSideAnalytics;
        InsurtechExperienceDialogTrigger.ClientAction clientAction;
        InsurtechDialogTriggerAction insurtechDialogTriggerAction;
        InsurtechDialogTriggerAction.Analytics analytics2;
        ClientSideAnalytics clientSideAnalytics2;
        List<PriceDropProtectionPresentation.OnDisplayAnalytic> listM141901c;
        PriceDropProtectionPresentation.OnDisplayAnalytic onDisplayAnalytic;
        ClientSideAnalytics clientSideAnalytics3;
        ClientSideAnalytics clientSideAnalytics4;
        ClientSideAnalytics clientSideAnalytics5;
        UIGraphicFragment uIGraphicFragment;
        UIGraphicFragment.OnIcon onIcon;
        Icon icon;
        if (placementCard == 0) {
            return (PriceDropProtectionToggleCard) placementCard;
        }
        PriceDropProtectionPresentation.OnPriceMatchPromiseToggleableCard onPriceMatchPromiseToggleableCard2 = placementCard.getPriceDropProtectionPresentation().getOnPriceMatchPromiseToggleableCard();
        if (onPriceMatchPromiseToggleableCard2 == null || (headingSection = onPriceMatchPromiseToggleableCard2.getHeadingSection()) == null || (onPriceMatchPromiseToggleableCard = placementCard.getPriceDropProtectionPresentation().getOnPriceMatchPromiseToggleableCard()) == null || (contentSection = onPriceMatchPromiseToggleableCard.getContentSection()) == null) {
            return null;
        }
        FlightsDialogTriggerFragment.Trigger trigger = contentSection.getPriceMatchPromiseContentSection().getInfoTrigger().getFlightsDialogTriggerFragment().getTrigger();
        PriceMatchPromiseContentSection.InfoDialogTrigger infoDialogTrigger = contentSection.getPriceMatchPromiseContentSection().getInfoDialogTrigger();
        InsurtechExperienceDialogTrigger insurtechExperienceDialogTrigger = infoDialogTrigger != null ? infoDialogTrigger.getInsurtechExperienceDialogTrigger() : null;
        String strValueOf = String.valueOf(headingSection.getPriceMatchPromiseHeadingSection().getTitle());
        PriceMatchPromiseHeadingSection.Graphic graphic = headingSection.getPriceMatchPromiseHeadingSection().getGraphic();
        String token = (graphic == null || (uIGraphicFragment = graphic.getUIGraphicFragment()) == null || (onIcon = uIGraphicFragment.getOnIcon()) == null || (icon = onIcon.getIcon()) == null) ? null : icon.getToken();
        if (token == null) {
            token = "";
        }
        String description = contentSection.getPriceMatchPromiseContentSection().getDescription();
        String strValueOf2 = String.valueOf(contentSection.getPriceMatchPromiseContentSection().getPrice());
        if (insurtechExperienceDialogTrigger == null || (primary = insurtechExperienceDialogTrigger.getPrimary()) == null) {
            FlightsActionLinkFragment flightsActionLinkFragment = trigger.getFlightsActionLinkFragment();
            primary = flightsActionLinkFragment != null ? flightsActionLinkFragment.getPrimary() : null;
            if (primary == null) {
                primary = "";
            }
        }
        if (insurtechExperienceDialogTrigger == null || (accessibility = insurtechExperienceDialogTrigger.getAccessibility()) == null) {
            FlightsActionLinkFragment flightsActionLinkFragment2 = trigger.getFlightsActionLinkFragment();
            if (flightsActionLinkFragment2 != null) {
                String accessibility = flightsActionLinkFragment2.getAccessibility();
                str = accessibility;
            } else {
                str = null;
            }
        } else {
            str = accessibility;
        }
        boolean enabled = contentSection.getPriceMatchPromiseContentSection().getSwitchToggle().getFlightsSwitchToggle().getEnabled();
        boolean checked = contentSection.getPriceMatchPromiseContentSection().getSwitchToggle().getFlightsSwitchToggle().getChecked();
        String uncheckedAccessibilityLabel = contentSection.getPriceMatchPromiseContentSection().getSwitchToggle().getFlightsSwitchToggle().getUncheckedAccessibilityLabel();
        String checkedAccessibilityLabel = contentSection.getPriceMatchPromiseContentSection().getSwitchToggle().getFlightsSwitchToggle().getCheckedAccessibilityLabel();
        FlightsSwitchToggle.CheckedAnalytics checkedAnalytics = contentSection.getPriceMatchPromiseContentSection().getSwitchToggle().getFlightsSwitchToggle().getCheckedAnalytics();
        List<Pair<String, String>> analytics3 = (checkedAnalytics == null || (clientSideAnalytics5 = checkedAnalytics.getClientSideAnalytics()) == null) ? null : FlightsSearchGraphQLExtensionsKt.toAnalytics(clientSideAnalytics5);
        FlightsSwitchToggle.UncheckedAnalytics uncheckedAnalytics = contentSection.getPriceMatchPromiseContentSection().getSwitchToggle().getFlightsSwitchToggle().getUncheckedAnalytics();
        List<Pair<String, String>> analytics4 = (uncheckedAnalytics == null || (clientSideAnalytics4 = uncheckedAnalytics.getClientSideAnalytics()) == null) ? null : FlightsSearchGraphQLExtensionsKt.toAnalytics(clientSideAnalytics4);
        PriceDropProtectionPresentation.OnPriceMatchPromiseToggleableCard onPriceMatchPromiseToggleableCard3 = placementCard.getPriceDropProtectionPresentation().getOnPriceMatchPromiseToggleableCard();
        List<Pair<String, String>> analytics5 = (onPriceMatchPromiseToggleableCard3 == null || (listM141901c = onPriceMatchPromiseToggleableCard3.m141901c()) == null || (onDisplayAnalytic = (PriceDropProtectionPresentation.OnDisplayAnalytic) CollectionsKt.firstOrNull(listM141901c)) == null || (clientSideAnalytics3 = onDisplayAnalytic.getClientSideAnalytics()) == null) ? null : FlightsSearchGraphQLExtensionsKt.toAnalytics(clientSideAnalytics3);
        if (insurtechExperienceDialogTrigger == null || (clientAction = insurtechExperienceDialogTrigger.getClientAction()) == null || (insurtechDialogTriggerAction = clientAction.getInsurtechDialogTriggerAction()) == null || (analytics2 = insurtechDialogTriggerAction.getAnalytics()) == null || (clientSideAnalytics2 = analytics2.getClientSideAnalytics()) == null || (analytics = FlightsSearchGraphQLExtensionsKt.toAnalytics(clientSideAnalytics2)) == null) {
            FlightsActionLinkFragment flightsActionLinkFragment3 = trigger.getFlightsActionLinkFragment();
            if (flightsActionLinkFragment3 == null || (analytics = flightsActionLinkFragment3.getAnalytics()) == null || (clientSideAnalytics = analytics.getClientSideAnalytics()) == null) {
                list = null;
            } else {
                List<Pair<String, String>> analytics6 = FlightsSearchGraphQLExtensionsKt.toAnalytics(clientSideAnalytics);
                list = analytics6;
            }
        } else {
            list = analytics6;
        }
        InsuranceCriteriaFragment insuranceCriteriaFragment = contentSection.getPriceMatchPromiseContentSection().getSwitchToggle().getFlightsSwitchToggle().getClientAction().getClientActionFragment().getInsuranceCriteriaFragment();
        String checkedAccessibilityAnnouncement = insuranceCriteriaFragment != null ? insuranceCriteriaFragment.getCheckedAccessibilityAnnouncement() : null;
        InsuranceCriteriaFragment insuranceCriteriaFragment2 = contentSection.getPriceMatchPromiseContentSection().getSwitchToggle().getFlightsSwitchToggle().getClientAction().getClientActionFragment().getInsuranceCriteriaFragment();
        return new PriceDropProtectionToggleCard(strValueOf, token, description, strValueOf2, primary, str, enabled, checked, uncheckedAccessibilityLabel, checkedAccessibilityLabel, analytics3, analytics4, analytics5, list, checkedAccessibilityAnnouncement, insuranceCriteriaFragment2 != null ? insuranceCriteriaFragment2.getUncheckedAccessibilityAnnouncement() : null, insurtechExperienceDialogTrigger != null ? insurtechExperienceDialogTrigger.getInsurtechDialogId() : null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final PriceDropProtectionToggleCard toPriceDropProtectionCard$flights_release(FlightsPMPJourneyFareFragment.PriceMatchPromiseToggleCard priceMatchPromiseToggleCard) {
        String primary;
        String str;
        List<Pair<String, String>> list;
        FlightsActionLinkFragment.Analytics analytics;
        ClientSideAnalytics clientSideAnalytics;
        InsurtechExperienceDialogTrigger.ClientAction clientAction;
        InsurtechDialogTriggerAction insurtechDialogTriggerAction;
        InsurtechDialogTriggerAction.Analytics analytics2;
        ClientSideAnalytics clientSideAnalytics2;
        ClientSideAnalytics clientSideAnalytics3;
        ClientSideAnalytics clientSideAnalytics4;
        ClientSideAnalytics clientSideAnalytics5;
        UIGraphicFragment uIGraphicFragment;
        UIGraphicFragment.OnIcon onIcon;
        Icon icon;
        if (priceMatchPromiseToggleCard == 0) {
            return (PriceDropProtectionToggleCard) priceMatchPromiseToggleCard;
        }
        PriceMatchPromiseToggleCard.HeadingSection headingSection = priceMatchPromiseToggleCard.getPriceMatchPromiseToggleCard().getHeadingSection();
        PriceMatchPromiseToggleCard.ContentSection contentSection = priceMatchPromiseToggleCard.getPriceMatchPromiseToggleCard().getContentSection();
        FlightsDialogTriggerFragment.Trigger trigger = contentSection.getPriceMatchPromiseContentSection().getInfoTrigger().getFlightsDialogTriggerFragment().getTrigger();
        PriceMatchPromiseContentSection.InfoDialogTrigger infoDialogTrigger = contentSection.getPriceMatchPromiseContentSection().getInfoDialogTrigger();
        InsurtechExperienceDialogTrigger insurtechExperienceDialogTrigger = infoDialogTrigger != null ? infoDialogTrigger.getInsurtechExperienceDialogTrigger() : null;
        String strValueOf = String.valueOf(headingSection.getPriceMatchPromiseHeadingSection().getTitle());
        PriceMatchPromiseHeadingSection.Graphic graphic = headingSection.getPriceMatchPromiseHeadingSection().getGraphic();
        String token = (graphic == null || (uIGraphicFragment = graphic.getUIGraphicFragment()) == null || (onIcon = uIGraphicFragment.getOnIcon()) == null || (icon = onIcon.getIcon()) == null) ? null : icon.getToken();
        if (token == null) {
            token = "";
        }
        String description = contentSection.getPriceMatchPromiseContentSection().getDescription();
        String strValueOf2 = String.valueOf(headingSection.getPriceMatchPromiseHeadingSection().getPrice());
        if (insurtechExperienceDialogTrigger == null || (primary = insurtechExperienceDialogTrigger.getPrimary()) == null) {
            FlightsActionLinkFragment flightsActionLinkFragment = trigger.getFlightsActionLinkFragment();
            primary = flightsActionLinkFragment != null ? flightsActionLinkFragment.getPrimary() : null;
            if (primary == null) {
                primary = "";
            }
        }
        if (insurtechExperienceDialogTrigger == null || (accessibility = insurtechExperienceDialogTrigger.getAccessibility()) == null) {
            FlightsActionLinkFragment flightsActionLinkFragment2 = trigger.getFlightsActionLinkFragment();
            if (flightsActionLinkFragment2 != null) {
                String accessibility = flightsActionLinkFragment2.getAccessibility();
                str = accessibility;
            } else {
                str = null;
            }
        } else {
            str = accessibility;
        }
        boolean enabled = contentSection.getPriceMatchPromiseContentSection().getSwitchToggle().getFlightsSwitchToggle().getEnabled();
        boolean checked = contentSection.getPriceMatchPromiseContentSection().getSwitchToggle().getFlightsSwitchToggle().getChecked();
        String uncheckedAccessibilityLabel = contentSection.getPriceMatchPromiseContentSection().getSwitchToggle().getFlightsSwitchToggle().getUncheckedAccessibilityLabel();
        String checkedAccessibilityLabel = contentSection.getPriceMatchPromiseContentSection().getSwitchToggle().getFlightsSwitchToggle().getCheckedAccessibilityLabel();
        FlightsSwitchToggle.CheckedAnalytics checkedAnalytics = contentSection.getPriceMatchPromiseContentSection().getSwitchToggle().getFlightsSwitchToggle().getCheckedAnalytics();
        List<Pair<String, String>> analytics3 = (checkedAnalytics == null || (clientSideAnalytics5 = checkedAnalytics.getClientSideAnalytics()) == null) ? null : FlightsSearchGraphQLExtensionsKt.toAnalytics(clientSideAnalytics5);
        FlightsSwitchToggle.UncheckedAnalytics uncheckedAnalytics = contentSection.getPriceMatchPromiseContentSection().getSwitchToggle().getFlightsSwitchToggle().getUncheckedAnalytics();
        List<Pair<String, String>> analytics4 = (uncheckedAnalytics == null || (clientSideAnalytics4 = uncheckedAnalytics.getClientSideAnalytics()) == null) ? null : FlightsSearchGraphQLExtensionsKt.toAnalytics(clientSideAnalytics4);
        PriceMatchPromiseToggleCard.OnDisplayAnalytic onDisplayAnalytic = (PriceMatchPromiseToggleCard.OnDisplayAnalytic) CollectionsKt.firstOrNull(priceMatchPromiseToggleCard.getPriceMatchPromiseToggleCard().m141302c());
        List<Pair<String, String>> analytics5 = (onDisplayAnalytic == null || (clientSideAnalytics3 = onDisplayAnalytic.getClientSideAnalytics()) == null) ? null : FlightsSearchGraphQLExtensionsKt.toAnalytics(clientSideAnalytics3);
        if (insurtechExperienceDialogTrigger == null || (clientAction = insurtechExperienceDialogTrigger.getClientAction()) == null || (insurtechDialogTriggerAction = clientAction.getInsurtechDialogTriggerAction()) == null || (analytics2 = insurtechDialogTriggerAction.getAnalytics()) == null || (clientSideAnalytics2 = analytics2.getClientSideAnalytics()) == null || (analytics = FlightsSearchGraphQLExtensionsKt.toAnalytics(clientSideAnalytics2)) == null) {
            FlightsActionLinkFragment flightsActionLinkFragment3 = trigger.getFlightsActionLinkFragment();
            if (flightsActionLinkFragment3 == null || (analytics = flightsActionLinkFragment3.getAnalytics()) == null || (clientSideAnalytics = analytics.getClientSideAnalytics()) == null) {
                list = null;
            } else {
                List<Pair<String, String>> analytics6 = FlightsSearchGraphQLExtensionsKt.toAnalytics(clientSideAnalytics);
                list = analytics6;
            }
        } else {
            list = analytics6;
        }
        InsuranceCriteriaFragment insuranceCriteriaFragment = contentSection.getPriceMatchPromiseContentSection().getSwitchToggle().getFlightsSwitchToggle().getClientAction().getClientActionFragment().getInsuranceCriteriaFragment();
        String checkedAccessibilityAnnouncement = insuranceCriteriaFragment != null ? insuranceCriteriaFragment.getCheckedAccessibilityAnnouncement() : null;
        InsuranceCriteriaFragment insuranceCriteriaFragment2 = contentSection.getPriceMatchPromiseContentSection().getSwitchToggle().getFlightsSwitchToggle().getClientAction().getClientActionFragment().getInsuranceCriteriaFragment();
        return new PriceDropProtectionToggleCard(strValueOf, token, description, strValueOf2, primary, str, enabled, checked, uncheckedAccessibilityLabel, checkedAccessibilityLabel, analytics3, analytics4, analytics5, list, checkedAccessibilityAnnouncement, insuranceCriteriaFragment2 != null ? insuranceCriteriaFragment2.getUncheckedAccessibilityAnnouncement() : null, insurtechExperienceDialogTrigger != null ? insurtechExperienceDialogTrigger.getInsurtechDialogId() : null);
    }
}
