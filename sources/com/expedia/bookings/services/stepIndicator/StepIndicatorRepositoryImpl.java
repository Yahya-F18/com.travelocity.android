package com.expedia.bookings.services.stepIndicator;

import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.flights.shared.FlightsConstants;
import e30.AndroidMultiItemStepIndicatorQuery;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.C46469e;
import org.jetbrains.annotations.NotNull;
import ws3.AbstractC80849q;

/* compiled from: StepIndicatorRepositoryImpl.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005Ju\u0010\u0014\u001a \u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020\u0006\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00120\u00110\u00100\u000f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\n2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\nH\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/services/stepIndicator/StepIndicatorRepositoryImpl;", "Lcom/expedia/bookings/services/stepIndicator/StepIndicatorRepository;", "Lcom/expedia/bookings/services/stepIndicator/StepIndicatorNetworkDataSource;", "networkDataSource", "<init>", "(Lcom/expedia/bookings/services/stepIndicator/StepIndicatorNetworkDataSource;)V", "", FlightsConstants.LEG_NUMBER, "", "pageHeader", "Lma/w0;", "jcid", "multiItemSessionId", "multiItemPriceToken", UrlParamsAndKeys.obidParam, "Lws3/q;", "Lkotlin/Pair;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "Lma/e;", "Le30/a$e;", "stepIndicator", "(ILjava/lang/String;Lma/w0;Lma/w0;Lma/w0;Lma/w0;)Lws3/q;", "Lcom/expedia/bookings/services/stepIndicator/StepIndicatorNetworkDataSource;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class StepIndicatorRepositoryImpl implements StepIndicatorRepository {

    @NotNull
    private final StepIndicatorNetworkDataSource networkDataSource;

    public StepIndicatorRepositoryImpl(@NotNull StepIndicatorNetworkDataSource networkDataSource) {
        Intrinsics.checkNotNullParameter(networkDataSource, "networkDataSource");
        this.networkDataSource = networkDataSource;
    }

    @Override // com.expedia.bookings.services.stepIndicator.StepIndicatorRepository
    @NotNull
    public AbstractC80849q<Pair<Integer, EGResult<C46469e<AndroidMultiItemStepIndicatorQuery.Data>>>> stepIndicator(int legNumber, @NotNull String pageHeader, @NotNull AbstractC46506w0<String> jcid, @NotNull AbstractC46506w0<String> multiItemSessionId, @NotNull AbstractC46506w0<String> multiItemPriceToken, @NotNull AbstractC46506w0<String> originalBookingId) {
        Intrinsics.checkNotNullParameter(pageHeader, "pageHeader");
        Intrinsics.checkNotNullParameter(jcid, "jcid");
        Intrinsics.checkNotNullParameter(multiItemSessionId, "multiItemSessionId");
        Intrinsics.checkNotNullParameter(multiItemPriceToken, "multiItemPriceToken");
        Intrinsics.checkNotNullParameter(originalBookingId, "originalBookingId");
        return this.networkDataSource.flightsStepIndicator(legNumber, pageHeader, jcid, multiItemSessionId, multiItemPriceToken, originalBookingId);
    }
}
