package com.expedia.flights.rateDetails;

import com.expedia.flights.rateDetails.ancillary.FlightsAncillaryDataHandler;
import kotlin.Metadata;
import ma.AbstractC46506w0;
import md0.FlightsAncillaryCriteriaInput;
import md0.p01;

/* compiled from: FlightsRateDetailsViewModelImpl.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Lmd0/p01;", "ancillaryType", "Lcom/expedia/flights/rateDetails/ancillary/FlightsAncillaryDataHandler;", "ancillaryDataHandler", "Lmd0/b01;", "getAncillaryDataQueryParams", "(Lmd0/p01;Lcom/expedia/flights/rateDetails/ancillary/FlightsAncillaryDataHandler;)Lmd0/b01;", "flights_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class FlightsRateDetailsViewModelImplKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final FlightsAncillaryCriteriaInput getAncillaryDataQueryParams(p01 p01Var, FlightsAncillaryDataHandler flightsAncillaryDataHandler) {
        String journeyContinuationId = flightsAncillaryDataHandler.getJourneyContinuationId();
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        return new FlightsAncillaryCriteriaInput(null, companion.m146519c(flightsAncillaryDataHandler.getAncillaryId()), null, null, p01Var, null, null, journeyContinuationId, companion.m146519c(flightsAncillaryDataHandler.getSelectedOfferToken()), 109, null);
    }
}
