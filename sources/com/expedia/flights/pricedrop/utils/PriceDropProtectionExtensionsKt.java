package com.expedia.flights.pricedrop.utils;

import com.expedia.flights.pricedrop.data.PdrpSelectedState;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p415lq.ClientActionFragment;
import p415lq.FlightsFareChoiceInformation;
import p415lq.FlightsPMPJourneyFareFragment;
import p415lq.FlightsSwitchToggle;
import p415lq.InsuranceCriteriaFragment;
import p415lq.PriceMatchPromiseContentSection;
import p415lq.PriceMatchPromiseToggleCard;
import vt3.C78331a;

/* compiled from: PriceDropProtectionExtensions.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001f\u0010\t\u001a\u00020\b*\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Llq/c6$n;", "Llq/bg$a;", "toInsuranceCriteria", "(Llq/c6$n;)Llq/bg$a;", "Lvt3/a;", "Lcom/expedia/flights/pricedrop/data/PdrpSelectedState;", "", "isEnabled", "", "update", "(Lvt3/a;Z)V", "flights_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class PriceDropProtectionExtensionsKt {

    /* compiled from: PriceDropProtectionExtensions.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PdrpSelectedState.values().length];
            try {
                iArr[PdrpSelectedState.SELECTED_GLOBAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final InsuranceCriteriaFragment.InsuranceCriteria toInsuranceCriteria(@NotNull FlightsFareChoiceInformation.Fare fare) {
        FlightsPMPJourneyFareFragment.PriceMatchPromiseToggleCard priceMatchPromiseToggleCard;
        PriceMatchPromiseToggleCard priceMatchPromiseToggleCard2;
        PriceMatchPromiseToggleCard.ContentSection contentSection;
        PriceMatchPromiseContentSection priceMatchPromiseContentSection;
        PriceMatchPromiseContentSection.SwitchToggle switchToggle;
        FlightsSwitchToggle flightsSwitchToggle;
        FlightsSwitchToggle.ClientAction clientAction;
        ClientActionFragment clientActionFragment;
        InsuranceCriteriaFragment insuranceCriteriaFragment;
        Intrinsics.checkNotNullParameter(fare, "<this>");
        FlightsPMPJourneyFareFragment flightsPMPJourneyFareFragment = fare.getFlightsPMPJourneyFareFragment();
        if (flightsPMPJourneyFareFragment == null || (priceMatchPromiseToggleCard = flightsPMPJourneyFareFragment.getPriceMatchPromiseToggleCard()) == null || (priceMatchPromiseToggleCard2 = priceMatchPromiseToggleCard.getPriceMatchPromiseToggleCard()) == null || (contentSection = priceMatchPromiseToggleCard2.getContentSection()) == null || (priceMatchPromiseContentSection = contentSection.getPriceMatchPromiseContentSection()) == null || (switchToggle = priceMatchPromiseContentSection.getSwitchToggle()) == null || (flightsSwitchToggle = switchToggle.getFlightsSwitchToggle()) == null || (clientAction = flightsSwitchToggle.getClientAction()) == null || (clientActionFragment = clientAction.getClientActionFragment()) == null || (insuranceCriteriaFragment = clientActionFragment.getInsuranceCriteriaFragment()) == null) {
            return null;
        }
        return insuranceCriteriaFragment.getInsuranceCriteria();
    }

    public static final void update(@NotNull C78331a<PdrpSelectedState> c78331a, boolean z14) {
        Intrinsics.checkNotNullParameter(c78331a, "<this>");
        PdrpSelectedState pdrpSelectedStateM246049e = c78331a.m246049e();
        PdrpSelectedState pdrpSelectedState = (pdrpSelectedStateM246049e == null ? -1 : WhenMappings.$EnumSwitchMapping$0[pdrpSelectedStateM246049e.ordinal()]) == 1 ? PdrpSelectedState.SELECTED_GLOBAL : PdrpSelectedState.SELECTED_LOCAL;
        if (z14) {
            c78331a.onNext(pdrpSelectedState);
        } else {
            c78331a.onNext(PdrpSelectedState.NOT_SELECTED);
        }
    }
}
