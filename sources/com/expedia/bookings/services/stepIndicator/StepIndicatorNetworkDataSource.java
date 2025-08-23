package com.expedia.bookings.services.stepIndicator;

import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.bookings.services.Rx3ApolloSource;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.flights.shared.FlightsConstants;
import e30.AndroidMultiItemStepIndicatorQuery;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.C41062e;
import kotlin.jvm.internal.Intrinsics;
import la.C43323a;
import la.C43325c;
import ma.AbstractC46506w0;
import ma.C46469e;
import na.HttpHeader;
import org.jetbrains.annotations.NotNull;
import sa.C68114o;
import sa.EnumC68109j;
import ws3.AbstractC80849q;
import ws3.AbstractC80857y;
import zs3.InterfaceC88525o;

/* compiled from: StepIndicatorNetworkDataSource.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJs\u0010\u001b\u001a \u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020\r\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u00190\u00180\u00170\u00162\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00112\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00112\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00112\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0011¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001dR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001eR\u0014\u0010\u0006\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u001eR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001fR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010 ¨\u0006!"}, m122960d2 = {"Lcom/expedia/bookings/services/stepIndicator/StepIndicatorNetworkDataSource;", "", "Lla/c;", "apolloClient", "Lws3/y;", "observeOn", "subscribeOn", "Lcom/expedia/bookings/services/Rx3ApolloSource;", "rx3ApolloSource", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "contextInputProvider", "<init>", "(Lla/c;Lws3/y;Lws3/y;Lcom/expedia/bookings/services/Rx3ApolloSource;Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;)V", "", FlightsConstants.LEG_NUMBER, "", "pageHeader", "Lma/w0;", "jcid", "multiItemSessionId", "multiItemPriceToken", UrlParamsAndKeys.obidParam, "Lws3/q;", "Lkotlin/Pair;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "Lma/e;", "Le30/a$e;", "flightsStepIndicator", "(ILjava/lang/String;Lma/w0;Lma/w0;Lma/w0;Lma/w0;)Lws3/q;", "Lla/c;", "Lws3/y;", "Lcom/expedia/bookings/services/Rx3ApolloSource;", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class StepIndicatorNetworkDataSource {

    @NotNull
    private final C43325c apolloClient;

    @NotNull
    private final BexApiContextInputProvider contextInputProvider;

    @NotNull
    private final AbstractC80857y observeOn;

    @NotNull
    private final Rx3ApolloSource rx3ApolloSource;

    @NotNull
    private final AbstractC80857y subscribeOn;

    public StepIndicatorNetworkDataSource(@NotNull C43325c apolloClient, @NotNull AbstractC80857y observeOn, @NotNull AbstractC80857y subscribeOn, @NotNull Rx3ApolloSource rx3ApolloSource, @NotNull BexApiContextInputProvider contextInputProvider) {
        Intrinsics.checkNotNullParameter(apolloClient, "apolloClient");
        Intrinsics.checkNotNullParameter(observeOn, "observeOn");
        Intrinsics.checkNotNullParameter(subscribeOn, "subscribeOn");
        Intrinsics.checkNotNullParameter(rx3ApolloSource, "rx3ApolloSource");
        Intrinsics.checkNotNullParameter(contextInputProvider, "contextInputProvider");
        this.apolloClient = apolloClient;
        this.observeOn = observeOn;
        this.subscribeOn = subscribeOn;
        this.rx3ApolloSource = rx3ApolloSource;
        this.contextInputProvider = contextInputProvider;
    }

    @NotNull
    public final AbstractC80849q<Pair<Integer, EGResult<C46469e<AndroidMultiItemStepIndicatorQuery.Data>>>> flightsStepIndicator(final int legNumber, @NotNull String pageHeader, @NotNull AbstractC46506w0<String> jcid, @NotNull AbstractC46506w0<String> multiItemSessionId, @NotNull AbstractC46506w0<String> multiItemPriceToken, @NotNull AbstractC46506w0<String> originalBookingId) {
        Intrinsics.checkNotNullParameter(pageHeader, "pageHeader");
        Intrinsics.checkNotNullParameter(jcid, "jcid");
        Intrinsics.checkNotNullParameter(multiItemSessionId, "multiItemSessionId");
        Intrinsics.checkNotNullParameter(multiItemPriceToken, "multiItemPriceToken");
        Intrinsics.checkNotNullParameter(originalBookingId, "originalBookingId");
        AbstractC80849q<Pair<Integer, EGResult<C46469e<AndroidMultiItemStepIndicatorQuery.Data>>>> abstractC80849qOnErrorReturn = this.rx3ApolloSource.from((C43323a) C68114o.m213793f(this.apolloClient.m136657x(new AndroidMultiItemStepIndicatorQuery(this.contextInputProvider.getContextInput(), jcid, multiItemPriceToken, multiItemSessionId, originalBookingId)).m136640i(C41062e.m123518e(new HttpHeader("x-page-id", pageHeader))), EnumC68109j.f272421g)).observeOn(this.observeOn).subscribeOn(this.subscribeOn).map(new InterfaceC88525o() { // from class: com.expedia.bookings.services.stepIndicator.StepIndicatorNetworkDataSource.flightsStepIndicator.1
            @Override // zs3.InterfaceC88525o
            public final Pair<Integer, EGResult<C46469e<AndroidMultiItemStepIndicatorQuery.Data>>> apply(C46469e<AndroidMultiItemStepIndicatorQuery.Data> responseData) {
                Intrinsics.checkNotNullParameter(responseData, "responseData");
                return new Pair<>(Integer.valueOf(legNumber), new EGResult.Success(responseData));
            }
        }).onErrorReturn(new InterfaceC88525o() { // from class: com.expedia.bookings.services.stepIndicator.StepIndicatorNetworkDataSource.flightsStepIndicator.2
            @Override // zs3.InterfaceC88525o
            public final Pair<Integer, EGResult<C46469e<AndroidMultiItemStepIndicatorQuery.Data>>> apply(Throwable error) {
                Intrinsics.checkNotNullParameter(error, "error");
                return new Pair<>(Integer.valueOf(legNumber), new EGResult.Error(null, error));
            }
        });
        Intrinsics.checkNotNullExpressionValue(abstractC80849qOnErrorReturn, "onErrorReturn(...)");
        return abstractC80849qOnErrorReturn;
    }
}
