package com.expedia.flights.flightsInfoSite.domain;

import com.expedia.account.presenter.Presenter;
import com.expedia.flights.search.FlightsSearchHandler;
import com.expedia.flights.search.params.FlightSearchTriggerSource;
import com.expedia.flights.shared.sharedViewModel.FlightsSharedViewModel;
import com.google.android.gms.maps.model.PinConfig;
import e52.AbstractC24049c;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import md0.InsuranceCriteriaInput;
import org.jetbrains.annotations.NotNull;
import p415lq.FlightsAction;
import p415lq.FlightsJourneySearchCriteria;

/* compiled from: FlightsInfoSiteChangeFlightsHelper.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u0017\u0010\f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\nJ \u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\r2\u0006\u0010\u0007\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/flights/flightsInfoSite/domain/FlightsInfoSiteChangeFlightsHelper;", "", "Lcom/expedia/flights/shared/sharedViewModel/FlightsSharedViewModel;", "flightsSharedViewModel", "<init>", "(Lcom/expedia/flights/shared/sharedViewModel/FlightsSharedViewModel;)V", "Le52/c$h;", "action", "", "handleMetaDeepLinkChange", "(Le52/c$h;)V", "handleRegularChange", "makeFlightsSearchCall", "Law3/e0;", "Lcom/expedia/flights/flightsInfoSite/presentation/FlightsNavigationActions;", "handleJourneySummaryChangeFlight", "(Le52/c$h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/expedia/flights/shared/sharedViewModel/FlightsSharedViewModel;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class FlightsInfoSiteChangeFlightsHelper {
    public static final int $stable = 8;

    @NotNull
    private final FlightsSharedViewModel flightsSharedViewModel;

    /* compiled from: FlightsInfoSiteChangeFlightsHelper.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.flights.flightsInfoSite.domain.FlightsInfoSiteChangeFlightsHelper", m123675f = "FlightsInfoSiteChangeFlightsHelper.kt", m123676l = {21, PinConfig.BITMAP_WIDTH_DP, 30, Presenter.FLAG_SKIP_ANIMATION_TIME}, m123677m = "handleJourneySummaryChangeFlight")
    /* renamed from: com.expedia.flights.flightsInfoSite.domain.FlightsInfoSiteChangeFlightsHelper$handleJourneySummaryChangeFlight$1 */
    public static final class C144791 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C144791(Continuation<? super C144791> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FlightsInfoSiteChangeFlightsHelper.this.handleJourneySummaryChangeFlight(null, this);
        }
    }

    public FlightsInfoSiteChangeFlightsHelper(@NotNull FlightsSharedViewModel flightsSharedViewModel) {
        Intrinsics.checkNotNullParameter(flightsSharedViewModel, "flightsSharedViewModel");
        this.flightsSharedViewModel = flightsSharedViewModel;
    }

    private final void handleMetaDeepLinkChange(AbstractC24049c.FlightsNavigateToSearchResults action) throws Throwable {
        this.flightsSharedViewModel.getFlightsRateDetailsFragmentDataHandler().setFlightMetaParams(null);
        if (action.getFlightsNavigateToSearchResults() != null) {
            makeFlightsSearchCall(action);
        }
    }

    private final void handleRegularChange(AbstractC24049c.FlightsNavigateToSearchResults action) throws Throwable {
        if (action.getFlightsNavigateToSearchResults() != null) {
            makeFlightsSearchCall(action);
        }
    }

    private final void makeFlightsSearchCall(AbstractC24049c.FlightsNavigateToSearchResults action) throws Throwable {
        FlightsAction.StepIndicator stepIndicator;
        FlightsAction.JourneySearchCriteria journeySearchCriteria;
        FlightsJourneySearchCriteria flightsJourneySearchCriteria;
        FlightsJourneySearchCriteria.FlightsSearchContext flightsSearchContext;
        FlightsSearchHandler searchHandler = this.flightsSharedViewModel.getSearchHandler();
        int legIndex = action.getLegIndex();
        FlightsAction flightsNavigateToSearchResults = action.getFlightsNavigateToSearchResults();
        String journeyContinuationId = null;
        String journeysContinuationId = (flightsNavigateToSearchResults == null || (journeySearchCriteria = flightsNavigateToSearchResults.getJourneySearchCriteria()) == null || (flightsJourneySearchCriteria = journeySearchCriteria.getFlightsJourneySearchCriteria()) == null || (flightsSearchContext = flightsJourneySearchCriteria.getFlightsSearchContext()) == null) ? null : flightsSearchContext.getJourneysContinuationId();
        FlightsAction flightsNavigateToSearchResults2 = action.getFlightsNavigateToSearchResults();
        if (flightsNavigateToSearchResults2 != null && (stepIndicator = flightsNavigateToSearchResults2.getStepIndicator()) != null) {
            journeyContinuationId = stepIndicator.getJourneyContinuationId();
        }
        FlightsSearchHandler.doFlightSearch$default(searchHandler, legIndex, journeysContinuationId, journeyContinuationId, (List) null, FlightSearchTriggerSource.INITIAL_SEARCH, (String) null, (InsuranceCriteriaInput) null, this.flightsSharedViewModel.getSearchHandler().getObid(), 64, (Object) null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x008c, code lost:
    
        if (r2.emit(r10, r0) == r1) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00e3, code lost:
    
        if (r2.emit(r10, r0) == r1) goto L43;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object handleJourneySummaryChangeFlight(@org.jetbrains.annotations.NotNull e52.AbstractC24049c.FlightsNavigateToSearchResults r9, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super aw3.InterfaceC5597e0<com.expedia.flights.flightsInfoSite.presentation.FlightsNavigationActions>> r10) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 234
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.flights.flightsInfoSite.domain.FlightsInfoSiteChangeFlightsHelper.handleJourneySummaryChangeFlight(e52.c$h, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
