package com.expedia.flights.results.detailsAndFares;

import androidx.view.C4089e1;
import com.expedia.bookings.data.SuggestionResultType;
import com.expedia.bookings.data.flights.FlightSearchParams;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.services.NonFatalLogger;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.flights.data.FlightsSearchQueryParams;
import com.expedia.flights.data.codeShare.CodeShareFlightsOfferData;
import com.expedia.flights.details.FlightsDetailsFragmentDataHandler;
import com.expedia.flights.detailsAndFares.p114vm.DetailsAndFaresViewModel;
import com.expedia.flights.detailsAndFares.utils.DetailsAndFaresExtensionsKt;
import com.expedia.flights.fdo.presentation.FlightDetailSideSheetViewModelImpl;
import com.expedia.flights.network.codeShare.domain.CodeShareFlightsSearchUseCase;
import com.expedia.flights.network.search.builder.FlightsSearchParamsBuilder;
import com.expedia.flights.network.search.builder.SearchQueryParamsBuilder;
import com.expedia.flights.network.search.builder.SearchQueryParamsBuilderType;
import com.expedia.flights.rateDetails.FlightsRateDetailsCachedData;
import com.expedia.flights.rateDetails.FlightsRateDetailsDataHandler;
import com.expedia.flights.rateDetails.JourneyDetails;
import com.expedia.flights.search.FlightsSearchHandler;
import com.expedia.flights.search.params.FlightSearchQueryParams;
import com.expedia.flights.search.params.FlightSearchTriggerSource;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.flights.shared.OfferType;
import com.expedia.flights.shared.navigation.FlightsNavigationSource;
import com.expedia.flights.shared.sharedViewModel.FlightsSharedViewModel;
import du3.C23268a;
import e52.AbstractC24049c;
import h52.C31383i;
import h52.FlightsDetailsAndFaresData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.InsuranceCriteriaInput;
import md0.ShoppingContextInput;
import md0.SideSheetQueryContextInput;
import md0.q91;
import org.jetbrains.annotations.NotNull;
import p415lq.FlightsJourneyDetailsInformation;
import p415lq.MultiItemSelectProducts;
import p714wr.FlightsBoundNavigationAction;
import p714wr.FlightsDetailsAndFaresContent;
import p714wr.FlightsDetailsAndFaresPresentation;
import p714wr.FlightsFaresInformation;
import p714wr.FlightsJourneyAvailableFares;
import p714wr.FlightsNavigateToDetailsAction;
import p714wr.FlightsStandardOffer;
import uz2.AbstractC76863d;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: DetailsAndFaresResultsVM.kt */
@Metadata(m122959d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001f\b\u0007\u0018\u00002\u00020\u0001B3\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0001\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001b\u0010\u001aJ\u0017\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b!\u0010\"J\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020#H\u0002¢\u0006\u0004\b\u0011\u0010$J\u0017\u0010'\u001a\u00020\u00102\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b'\u0010(J5\u00100\u001a\u00020\u00102\u0006\u0010*\u001a\u00020)2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020,0+2\u000e\u0010/\u001a\n\u0012\u0004\u0012\u00020.\u0018\u00010+H\u0002¢\u0006\u0004\b0\u00101J\u0017\u00104\u001a\u0002032\u0006\u00102\u001a\u00020\u0013H\u0002¢\u0006\u0004\b4\u00105J/\u00109\u001a\u00020\u00102\u0006\u00106\u001a\u00020)2\u0006\u00108\u001a\u0002072\u000e\u0010/\u001a\n\u0012\u0004\u0012\u00020.\u0018\u00010+H\u0002¢\u0006\u0004\b9\u0010:J\u0017\u0010<\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020;H\u0016¢\u0006\u0004\b<\u0010=J\u0017\u0010@\u001a\u00020\u00102\u0006\u0010?\u001a\u00020>H\u0016¢\u0006\u0004\b@\u0010AJ\u0019\u0010B\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0013H\u0007¢\u0006\u0004\bB\u0010\u001fJ\u0017\u0010D\u001a\u00020\u00102\b\u0010C\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\bD\u0010\u0016J'\u0010E\u001a\u00020\u00102\u0006\u0010*\u001a\u00020)2\u0010\b\u0002\u0010/\u001a\n\u0012\u0004\u0012\u00020.\u0018\u00010+¢\u0006\u0004\bE\u0010FJ\u001d\u0010H\u001a\u00020\u00102\u0006\u0010G\u001a\u0002072\u0006\u00108\u001a\u000207¢\u0006\u0004\bH\u0010IJ/\u0010J\u001a\u00020\u00102\u0006\u0010*\u001a\u00020)2\u000e\u0010/\u001a\n\u0012\u0004\u0012\u00020.\u0018\u00010+2\u0006\u00102\u001a\u00020\u0013H\u0007¢\u0006\u0004\bJ\u0010KR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010LR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010MR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010NR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010OR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010PR\u001d\u0010U\u001a\u0004\u0018\u00010\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010TR\u0016\u0010?\u001a\u00020>8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b?\u0010VR\u0018\u0010W\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010XR\u001b\u0010\\\u001a\u00020\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bY\u0010R\u001a\u0004\bZ\u0010[¨\u0006]"}, m122960d2 = {"Lcom/expedia/flights/results/detailsAndFares/DetailsAndFaresResultsVM;", "Lcom/expedia/flights/detailsAndFares/vm/DetailsAndFaresViewModel;", "Lcom/expedia/flights/shared/sharedViewModel/FlightsSharedViewModel;", "flightsSharedViewModel", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnlEvaluator", "Lcom/expedia/flights/network/codeShare/domain/CodeShareFlightsSearchUseCase;", "codeShareFlightsSearchUseCase", "Lcom/expedia/flights/network/search/builder/SearchQueryParamsBuilder;", "searchQueryParamsBuilder", "Lcom/expedia/bookings/services/NonFatalLogger;", "logger", "<init>", "(Lcom/expedia/flights/shared/sharedViewModel/FlightsSharedViewModel;Lcom/expedia/bookings/tnl/TnLEvaluator;Lcom/expedia/flights/network/codeShare/domain/CodeShareFlightsSearchUseCase;Lcom/expedia/flights/network/search/builder/SearchQueryParamsBuilder;Lcom/expedia/bookings/services/NonFatalLogger;)V", "Llq/eg;", "multiItemSelectProducts", "", "navigateToRateDetails", "(Llq/eg;)V", "", "jcid", "setAncillariesCachedData", "(Ljava/lang/String;)V", "Le52/c$b;", "action", "handleGoToNextJourney", "(Le52/c$b;)V", "initiateNextLegFlightSearch", "selectedJcid", "", "matchesLastGreedyCallJcid", "(Ljava/lang/String;)Z", "Lcom/expedia/flights/shared/OfferType;", "getOfferType", "()Lcom/expedia/flights/shared/OfferType;", "Le52/c$f;", "(Le52/c$f;)V", "Lwr/h4;", "flightsAction", "doPreemptiveSearchForNextLeg", "(Lwr/h4;)V", "Lwr/k6;", "data", "", "Lcom/expedia/flights/data/codeShare/CodeShareFlightsOfferData;", "codeShareOffers", "Lwr/cf$b;", "airline", "updateCodeShareOfferData", "(Lwr/k6;Ljava/util/List;Ljava/util/List;)V", "journeyIdentifier", "Lcom/expedia/flights/data/FlightsSearchQueryParams;", "getFlightsSearchQueryParams", "(Ljava/lang/String;)Lcom/expedia/flights/data/FlightsSearchQueryParams;", "presentationData", "", FlightsConstants.LEG_NUMBER, "setJourneyDetails", "(Lwr/k6;ILjava/util/List;)V", "Le52/c;", "onSelectedFare", "(Le52/c;)V", "Lcom/expedia/flights/shared/navigation/FlightsNavigationSource;", "navigationSource", "setNavigationSource", "(Lcom/expedia/flights/shared/navigation/FlightsNavigationSource;)V", "shouldFireCallForNextLeg", "latestJcid", "setLatestJcid", "resetCodeShareData", "(Lwr/k6;Ljava/util/List;)V", FlightDetailSideSheetViewModelImpl.FLIGHT_DETAIL_SELECTED_INDEX, "codeShareOfferSelection", "(II)V", "getCodeShareOfferData", "(Lwr/k6;Ljava/util/List;Ljava/lang/String;)V", "Lcom/expedia/flights/shared/sharedViewModel/FlightsSharedViewModel;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "Lcom/expedia/flights/network/codeShare/domain/CodeShareFlightsSearchUseCase;", "Lcom/expedia/flights/network/search/builder/SearchQueryParamsBuilder;", "Lcom/expedia/bookings/services/NonFatalLogger;", "cachedPackageSessionID$delegate", "Lkotlin/Lazy;", "getCachedPackageSessionID", "()Ljava/lang/String;", "cachedPackageSessionID", "Lcom/expedia/flights/shared/navigation/FlightsNavigationSource;", "lastGreedyCallJcid", "Ljava/lang/String;", "shouldShowFlightsInfoSite$delegate", "getShouldShowFlightsInfoSite", "()Z", "shouldShowFlightsInfoSite", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class DetailsAndFaresResultsVM extends DetailsAndFaresViewModel {
    public static final int $stable = 8;

    /* renamed from: cachedPackageSessionID$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy cachedPackageSessionID;

    @NotNull
    private final CodeShareFlightsSearchUseCase codeShareFlightsSearchUseCase;

    @NotNull
    private final FlightsSharedViewModel flightsSharedViewModel;
    private String lastGreedyCallJcid;

    @NotNull
    private final NonFatalLogger logger;
    private FlightsNavigationSource navigationSource;

    @NotNull
    private final SearchQueryParamsBuilder searchQueryParamsBuilder;

    /* renamed from: shouldShowFlightsInfoSite$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy shouldShowFlightsInfoSite;

    @NotNull
    private final TnLEvaluator tnlEvaluator;

    /* compiled from: DetailsAndFaresResultsVM.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.flights.results.detailsAndFares.DetailsAndFaresResultsVM$getCodeShareOfferData$1", m123675f = "DetailsAndFaresResultsVM.kt", m123676l = {263, 268}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.flights.results.detailsAndFares.DetailsAndFaresResultsVM$getCodeShareOfferData$1 */
    public static final class C148901 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<FlightsStandardOffer.Airline> $airline;
        final /* synthetic */ FlightsDetailsAndFaresPresentation $data;
        final /* synthetic */ String $journeyIdentifier;
        int label;

        /* compiled from: DetailsAndFaresResultsVM.kt */
        @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"Luz2/d;", "", "Lcom/expedia/flights/data/codeShare/CodeShareFlightsOfferData;", "it", "", "<anonymous>", "(Luz2/d;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.expedia.flights.results.detailsAndFares.DetailsAndFaresResultsVM$getCodeShareOfferData$1$1", m123675f = "DetailsAndFaresResultsVM.kt", m123676l = {}, m123677m = "invokeSuspend")
        /* renamed from: com.expedia.flights.results.detailsAndFares.DetailsAndFaresResultsVM$getCodeShareOfferData$1$1, reason: invalid class name */
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<AbstractC76863d<? extends List<? extends CodeShareFlightsOfferData>>, Continuation<? super Unit>, Object> {
            final /* synthetic */ List<FlightsStandardOffer.Airline> $airline;
            final /* synthetic */ FlightsDetailsAndFaresPresentation $data;
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ DetailsAndFaresResultsVM this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(DetailsAndFaresResultsVM detailsAndFaresResultsVM, FlightsDetailsAndFaresPresentation flightsDetailsAndFaresPresentation, List<FlightsStandardOffer.Airline> list, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = detailsAndFaresResultsVM;
                this.$data = flightsDetailsAndFaresPresentation;
                this.$airline = list;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$data, this.$airline, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(AbstractC76863d<? extends List<? extends CodeShareFlightsOfferData>> abstractC76863d, Continuation<? super Unit> continuation) {
                return invoke2((AbstractC76863d<? extends List<CodeShareFlightsOfferData>>) abstractC76863d, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws Throwable {
                C23268a.m68194g();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                AbstractC76863d abstractC76863d = (AbstractC76863d) this.L$0;
                if (abstractC76863d instanceof AbstractC76863d.Success) {
                    this.this$0.updateCodeShareOfferData(this.$data, (List) ((AbstractC76863d.Success) abstractC76863d).mo240752a(), this.$airline);
                }
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(AbstractC76863d<? extends List<CodeShareFlightsOfferData>> abstractC76863d, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(abstractC76863d, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C148901(String str, FlightsDetailsAndFaresPresentation flightsDetailsAndFaresPresentation, List<FlightsStandardOffer.Airline> list, Continuation<? super C148901> continuation) {
            super(2, continuation);
            this.$journeyIdentifier = str;
            this.$data = flightsDetailsAndFaresPresentation;
            this.$airline = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DetailsAndFaresResultsVM.this.new C148901(this.$journeyIdentifier, this.$data, this.$airline, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:17:0x007b, code lost:
        
            if (aw3.C5608k.m25696k((aw3.InterfaceC5604i) r8, r1, r7) == r0) goto L18;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r7.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.m122984b(r8)
                goto L7e
            L12:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L1a:
                kotlin.ResultKt.m122984b(r8)
                goto L67
            L1e:
                kotlin.ResultKt.m122984b(r8)
                com.expedia.flights.results.detailsAndFares.DetailsAndFaresResultsVM r8 = com.expedia.flights.results.detailsAndFares.DetailsAndFaresResultsVM.this
                java.lang.String r1 = r7.$journeyIdentifier
                com.expedia.flights.data.FlightsSearchQueryParams r8 = com.expedia.flights.results.detailsAndFares.DetailsAndFaresResultsVM.access$getFlightsSearchQueryParams(r8, r1)
                com.expedia.flights.results.detailsAndFares.DetailsAndFaresResultsVM r1 = com.expedia.flights.results.detailsAndFares.DetailsAndFaresResultsVM.this
                com.expedia.flights.shared.sharedViewModel.FlightsSharedViewModel r1 = com.expedia.flights.results.detailsAndFares.DetailsAndFaresResultsVM.access$getFlightsSharedViewModel$p(r1)
                com.expedia.flights.search.FlightsSearchHandler r1 = r1.getSearchHandler()
                com.expedia.flights.search.params.FlightSearchQueryParams r4 = r1.getFlightSearchQueryParams()
                int r4 = r4.getLegNumber()
                com.expedia.flights.search.params.FlightSearchQueryParams r5 = r1.getFlightSearchQueryParams()
                com.expedia.bookings.data.flights.FlightSearchParams r5 = r5.getSearchParams()
                com.expedia.bookings.data.flights.FlightSearchParams$TripType r5 = r5.getTripType()
                if (r5 != 0) goto L4b
                com.expedia.bookings.data.flights.FlightSearchParams$TripType r5 = com.expedia.bookings.data.flights.FlightSearchParams.TripType.UNKNOWN
            L4b:
                java.lang.String r1 = r1.getPageHeaderValueForSearch(r4, r5)
                com.expedia.flights.results.detailsAndFares.DetailsAndFaresResultsVM r4 = com.expedia.flights.results.detailsAndFares.DetailsAndFaresResultsVM.this
                com.expedia.flights.network.codeShare.domain.CodeShareFlightsSearchUseCase r4 = com.expedia.flights.results.detailsAndFares.DetailsAndFaresResultsVM.access$getCodeShareFlightsSearchUseCase$p(r4)
                kotlin.Pair r5 = new kotlin.Pair
                to.a r8 = com.expedia.flights.data.FlightsSearchQueryParamsKt.toAndroidCodeShareFlightsSearchQuery(r8)
                r5.<init>(r8, r1)
                r7.label = r3
                java.lang.Object r8 = r4.doWork(r5, r7)
                if (r8 != r0) goto L67
                goto L7d
            L67:
                aw3.i r8 = (aw3.InterfaceC5604i) r8
                com.expedia.flights.results.detailsAndFares.DetailsAndFaresResultsVM$getCodeShareOfferData$1$1 r1 = new com.expedia.flights.results.detailsAndFares.DetailsAndFaresResultsVM$getCodeShareOfferData$1$1
                com.expedia.flights.results.detailsAndFares.DetailsAndFaresResultsVM r3 = com.expedia.flights.results.detailsAndFares.DetailsAndFaresResultsVM.this
                wr.k6 r4 = r7.$data
                java.util.List<wr.cf$b> r5 = r7.$airline
                r6 = 0
                r1.<init>(r3, r4, r5, r6)
                r7.label = r2
                java.lang.Object r7 = aw3.C5608k.m25696k(r8, r1, r7)
                if (r7 != r0) goto L7e
            L7d:
                return r0
            L7e:
                kotlin.Unit r7 = kotlin.Unit.f159932a
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.expedia.flights.results.detailsAndFares.DetailsAndFaresResultsVM.C148901.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C148901) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public DetailsAndFaresResultsVM(@NotNull FlightsSharedViewModel flightsSharedViewModel, @NotNull TnLEvaluator tnlEvaluator, @NotNull CodeShareFlightsSearchUseCase codeShareFlightsSearchUseCase, @FlightsSearchParamsBuilder(searchQueryParamsBuilder = SearchQueryParamsBuilderType.CodeShare) @NotNull SearchQueryParamsBuilder searchQueryParamsBuilder, @NotNull NonFatalLogger logger) {
        Intrinsics.checkNotNullParameter(flightsSharedViewModel, "flightsSharedViewModel");
        Intrinsics.checkNotNullParameter(tnlEvaluator, "tnlEvaluator");
        Intrinsics.checkNotNullParameter(codeShareFlightsSearchUseCase, "codeShareFlightsSearchUseCase");
        Intrinsics.checkNotNullParameter(searchQueryParamsBuilder, "searchQueryParamsBuilder");
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.flightsSharedViewModel = flightsSharedViewModel;
        this.tnlEvaluator = tnlEvaluator;
        this.codeShareFlightsSearchUseCase = codeShareFlightsSearchUseCase;
        this.searchQueryParamsBuilder = searchQueryParamsBuilder;
        this.logger = logger;
        this.cachedPackageSessionID = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.flights.results.detailsAndFares.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return DetailsAndFaresResultsVM.cachedPackageSessionID_delegate$lambda$0(this.f52158d);
            }
        });
        this.shouldShowFlightsInfoSite = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.flights.results.detailsAndFares.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(DetailsAndFaresResultsVM.shouldShowFlightsInfoSite_delegate$lambda$1(this.f52159d));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String cachedPackageSessionID_delegate$lambda$0(DetailsAndFaresResultsVM detailsAndFaresResultsVM) {
        return detailsAndFaresResultsVM.flightsSharedViewModel.getSearchHandler().getSessionId(detailsAndFaresResultsVM.getCurrentLegNumber());
    }

    private final void doPreemptiveSearchForNextLeg(FlightsBoundNavigationAction flightsAction) throws Throwable {
        FlightsSearchHandler.doFlightSearch$default(this.flightsSharedViewModel.getSearchHandler(), getCurrentLegNumber() + 1, flightsAction.getFlightsBoundNavigationJcid(), flightsAction.getStepIndicatorJcid(), (List) null, FlightSearchTriggerSource.INITIAL_SEARCH, flightsAction.getMipt(), (InsuranceCriteriaInput) null, this.flightsSharedViewModel.getSearchHandler().getObid(), 64, (Object) null);
    }

    private final String getCachedPackageSessionID() {
        return (String) this.cachedPackageSessionID.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final FlightsSearchQueryParams getFlightsSearchQueryParams(String journeyIdentifier) {
        SearchQueryParamsBuilder searchQueryParamsBuilder = this.searchQueryParamsBuilder;
        FlightSearchQueryParams flightSearchQueryParams = this.flightsSharedViewModel.getSearchHandler().getFlightSearchQueryParams();
        ShoppingContextInput shoppingContextInput = this.flightsSharedViewModel.getSearchHandler().getShoppingContextInput(getCurrentLegNumber());
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        return SearchQueryParamsBuilder.build$default(searchQueryParamsBuilder, flightSearchQueryParams, shoppingContextInput, null, null, companion.m146518b(new SideSheetQueryContextInput(C41063f.m123527n(), null, journeyIdentifier, 2, null)), companion.m146518b(q91.f198252g), companion.m146518b(this.flightsSharedViewModel.getSearchHandler().getFlightSearchContextInput(getCurrentLegNumber())), 12, null);
    }

    private final OfferType getOfferType() {
        return getIsBargainFare() ? OfferType.BARGAIN_FARE_OFFER : OfferType.STANDARD_OFFER;
    }

    private final boolean getShouldShowFlightsInfoSite() {
        return ((Boolean) this.shouldShowFlightsInfoSite.getValue()).booleanValue();
    }

    private final void handleGoToNextJourney(AbstractC24049c.FlightsBoundNavigation action) throws Throwable {
        initiateNextLegFlightSearch(action);
        FlightsNavigationSource flightsNavigationSource = this.navigationSource;
        if (flightsNavigationSource == null) {
            Intrinsics.m123828w("navigationSource");
            flightsNavigationSource = null;
        }
        flightsNavigationSource.navigateFromDetailsDialogToResults(getCurrentLegNumber() + 1);
    }

    private final void initiateNextLegFlightSearch(AbstractC24049c.FlightsBoundNavigation action) throws Throwable {
        FlightsBoundNavigationAction flightsBoundNavigation;
        FlightsBoundNavigationAction flightsBoundNavigation2 = action.getFlightsBoundNavigation();
        if (shouldFireCallForNextLeg(flightsBoundNavigation2 != null ? flightsBoundNavigation2.getFlightsBoundNavigationJcid() : null) && (flightsBoundNavigation = action.getFlightsBoundNavigation()) != null) {
            doPreemptiveSearchForNextLeg(flightsBoundNavigation);
        }
        resetUserUpdatedInsuranceCriteria();
    }

    private final boolean matchesLastGreedyCallJcid(String selectedJcid) {
        return (Intrinsics.m123810e(this.lastGreedyCallJcid, selectedJcid) || this.lastGreedyCallJcid == null) ? false : true;
    }

    private final void navigateToRateDetails(MultiItemSelectProducts multiItemSelectProducts) {
        FlightSearchParams searchParams;
        String obid = this.flightsSharedViewModel.getSearchHandler().getObid();
        FlightsRateDetailsDataHandler flightsRateDetailsFragmentDataHandler = this.flightsSharedViewModel.getFlightsRateDetailsFragmentDataHandler();
        FlightsNavigationSource flightsNavigationSource = null;
        flightsRateDetailsFragmentDataHandler.setFlightsRateDetailsCachedData(new FlightsRateDetailsCachedData(this.flightsSharedViewModel.getSearchParams(), this.flightsSharedViewModel.getFlightsDetailsFragmentDataHandler().getSelectedFlightDetails(), (obid == null || (searchParams = this.flightsSharedViewModel.getSearchParams()) == null) ? null : Integer.valueOf(searchParams.getNumberOfLegs()), this.flightsSharedViewModel.getFlightsDetailsFragmentDataHandler().getJourneyDetails()));
        flightsRateDetailsFragmentDataHandler.setSelectedFare(multiItemSelectProducts);
        flightsRateDetailsFragmentDataHandler.setOfferType(getOfferType());
        flightsRateDetailsFragmentDataHandler.setOriginalBookingId(obid);
        flightsRateDetailsFragmentDataHandler.setFlightsSearchParams(null, null);
        FlightsNavigationSource flightsNavigationSource2 = this.navigationSource;
        if (flightsNavigationSource2 == null) {
            Intrinsics.m123828w("navigationSource");
        } else {
            flightsNavigationSource = flightsNavigationSource2;
        }
        flightsNavigationSource.navigateFromResultsToRateDetails(getCachedPackageSessionID());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void resetCodeShareData$default(DetailsAndFaresResultsVM detailsAndFaresResultsVM, FlightsDetailsAndFaresPresentation flightsDetailsAndFaresPresentation, List list, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            list = null;
        }
        detailsAndFaresResultsVM.resetCodeShareData(flightsDetailsAndFaresPresentation, list);
    }

    private final void setAncillariesCachedData(String jcid) {
        FlightsDetailsAndFaresPresentation flightsDetailsAndFaresPresentation;
        JourneyDetails journeyDetails;
        FlightsDetailsAndFaresData value = getPresentationData().getValue();
        if (value == null || (flightsDetailsAndFaresPresentation = DetailsAndFaresExtensionsKt.toFlightsDetailsAndFaresPresentation(value)) == null || (journeyDetails = (JourneyDetails) ArraysKt___ArraysKt.m123255f0(this.flightsSharedViewModel.getFlightsDetailsFragmentDataHandler().getJourneyDetails(), getCurrentLegNumber())) == null) {
            return;
        }
        FlightsFaresInformation flightsFaresInformation = DetailsAndFaresExtensionsKt.getFlightsFaresInformation(flightsDetailsAndFaresPresentation);
        Integer numValueOf = flightsFaresInformation != null ? Integer.valueOf(DetailsAndFaresExtensionsKt.getFareIndexFromJcid(flightsFaresInformation, jcid)) : null;
        this.flightsSharedViewModel.getFlightsDetailsFragmentDataHandler().setJourneyDetails(getCurrentLegNumber(), JourneyDetails.copy$default(journeyDetails, null, null, null, null, numValueOf != null ? flightsFaresInformation.m255402c().get(numValueOf.intValue()).getFlightsFareInformationCard().getAmenities() : null, null, 47, null));
    }

    private final void setJourneyDetails(FlightsDetailsAndFaresPresentation presentationData, int legNumber, List<FlightsStandardOffer.Airline> airline) {
        String collapsedLabel;
        FlightsJourneyDetailsInformation.Expando expando;
        Iterator<T> it = presentationData.getFlightsDetailsAndFares().getFlightsDetailsAndFaresContent().m255616f().iterator();
        do {
            collapsedLabel = null;
            if (!it.hasNext()) {
                break;
            }
            FlightsJourneyDetailsInformation flightsJourneyDetailsInformation = ((FlightsDetailsAndFaresContent.Section) it.next()).getFlightsDetailsAndFaresSection().getFlightsJourneyDetailsInformation();
            if (flightsJourneyDetailsInformation != null && (expando = flightsJourneyDetailsInformation.getExpando()) != null) {
                collapsedLabel = expando.getCollapsedLabel();
            }
        } while (collapsedLabel == null);
        String str = collapsedLabel;
        FlightsDetailsAndFaresPresentation.PreloadedInfo preloadedInfo = presentationData.getPreloadedInfo();
        if (preloadedInfo != null) {
            FlightsDetailsFragmentDataHandler flightsDetailsFragmentDataHandler = this.flightsSharedViewModel.getFlightsDetailsFragmentDataHandler();
            String header = preloadedInfo.getHeader();
            String str2 = header == null ? "" : header;
            String journeyDate = preloadedInfo.getJourneyDate();
            String str3 = journeyDate == null ? "" : journeyDate;
            String durationAndStops = preloadedInfo.getDurationAndStops();
            String str4 = durationAndStops == null ? "" : durationAndStops;
            if (airline == null) {
                airline = C41063f.m123527n();
            }
            flightsDetailsFragmentDataHandler.setJourneyDetails(legNumber, new JourneyDetails(str2, str3, str4, airline, null, str));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean shouldShowFlightsInfoSite_delegate$lambda$1(DetailsAndFaresResultsVM detailsAndFaresResultsVM) {
        return detailsAndFaresResultsVM.tnlEvaluator.isVariant(TnLMVTValue.FLIGHTS_FIS_STEPPED_EXPERIENCE_FEATURE_GATE, true) && detailsAndFaresResultsVM.tnlEvaluator.isVariant(TnLMVTValue.FLIGHTS_FIS_STEPPED_EXPERIENCE_TEST, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateCodeShareOfferData(FlightsDetailsAndFaresPresentation data, List<CodeShareFlightsOfferData> codeShareOffers, List<FlightsStandardOffer.Airline> airline) throws Throwable {
        FlightsDetailsAndFaresData flightsDetailsAndFaresDataM93495d;
        FlightsBoundNavigationAction flightsBoundNavigationAction;
        List<String> codeShareOfferIds = DetailsAndFaresExtensionsKt.getCodeShareOfferIds(data);
        List<CodeShareFlightsOfferData> list = codeShareOffers;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((CodeShareFlightsOfferData) it.next()).getJourneyContinuationId());
        }
        if (!Intrinsics.m123810e(arrayList, codeShareOfferIds)) {
            if (getSelectedCodeShareIndex() != 0) {
                setJourneyDetails(data, getCurrentLegNumber(), airline);
            }
            setDetailAndFareWithoutCodeShare(data, airline);
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        for (CodeShareFlightsOfferData codeShareFlightsOfferData : codeShareOffers) {
            arrayList2.add(C31383i.m93495d(codeShareFlightsOfferData.getFlightsDetailsAndFares(), codeShareFlightsOfferData.getAirlines(), getSelectedCodeShareIndex(), false, 4, null));
        }
        setDetailsAndFaresPresentations(arrayList2);
        List<FlightsDetailsAndFaresData> detailsAndFaresPresentations = getDetailsAndFaresPresentations();
        if (detailsAndFaresPresentations == null || (flightsDetailsAndFaresDataM93495d = (FlightsDetailsAndFaresData) CollectionsKt.m123365x0(detailsAndFaresPresentations, getSelectedCodeShareIndex())) == null) {
            flightsDetailsAndFaresDataM93495d = C31383i.m93495d(data, airline, 0, false, 2, null);
        }
        FlightsDetailsAndFaresData flightsDetailsAndFaresData = flightsDetailsAndFaresDataM93495d;
        setDetailAndPresentation(FlightsDetailsAndFaresData.m93481b(flightsDetailsAndFaresData, null, null, null, null, null, null, null, null, getSelectedCodeShareIndex(), SuggestionResultType.REGION, null));
        if (getSelectedCodeShareIndex() != 0) {
            FlightsDetailsAndFaresPresentation flightsDetailsAndFaresPresentation = DetailsAndFaresExtensionsKt.toFlightsDetailsAndFaresPresentation(flightsDetailsAndFaresData);
            if (flightsDetailsAndFaresPresentation != null) {
                setJourneyDetails(flightsDetailsAndFaresPresentation, getCurrentLegNumber(), flightsDetailsAndFaresData.m93483c());
            } else {
                flightsDetailsAndFaresPresentation = null;
            }
            if (flightsDetailsAndFaresPresentation == null || (flightsBoundNavigationAction = DetailsAndFaresExtensionsKt.getFlightsBoundNavigationAction(flightsDetailsAndFaresPresentation)) == null) {
                return;
            }
            doPreemptiveSearchForNextLeg(flightsBoundNavigationAction);
        }
    }

    public final void codeShareOfferSelection(int selectedIndex, int legNumber) throws Throwable {
        FlightsDetailsAndFaresData flightsDetailsAndFaresData;
        FlightsBoundNavigationAction flightsBoundNavigationAction;
        setSelectedCodeShareIndex(selectedIndex);
        List<FlightsDetailsAndFaresData> detailsAndFaresPresentations = getDetailsAndFaresPresentations();
        if (detailsAndFaresPresentations == null || (flightsDetailsAndFaresData = (FlightsDetailsAndFaresData) CollectionsKt.m123365x0(detailsAndFaresPresentations, selectedIndex)) == null) {
            return;
        }
        setDetailAndPresentation(FlightsDetailsAndFaresData.m93481b(flightsDetailsAndFaresData, null, null, null, null, null, null, null, null, selectedIndex, SuggestionResultType.REGION, null));
        FlightsDetailsAndFaresPresentation flightsDetailsAndFaresPresentation = DetailsAndFaresExtensionsKt.toFlightsDetailsAndFaresPresentation(flightsDetailsAndFaresData);
        if (flightsDetailsAndFaresPresentation != null) {
            setJourneyDetails(flightsDetailsAndFaresPresentation, legNumber, flightsDetailsAndFaresData.m93483c());
        } else {
            flightsDetailsAndFaresPresentation = null;
        }
        if (flightsDetailsAndFaresPresentation == null || (flightsBoundNavigationAction = DetailsAndFaresExtensionsKt.getFlightsBoundNavigationAction(flightsDetailsAndFaresPresentation)) == null) {
            return;
        }
        doPreemptiveSearchForNextLeg(flightsBoundNavigationAction);
    }

    public final void getCodeShareOfferData(@NotNull FlightsDetailsAndFaresPresentation data, List<FlightsStandardOffer.Airline> airline, @NotNull String journeyIdentifier) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(journeyIdentifier, "journeyIdentifier");
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C148901(journeyIdentifier, data, airline, null), 3, null);
    }

    @Override // com.expedia.flights.detailsAndFares.p114vm.DetailsAndFaresViewModel
    public void onSelectedFare(@NotNull AbstractC24049c action) throws Throwable {
        Intrinsics.checkNotNullParameter(action, "action");
        FlightsNavigationSource flightsNavigationSource = null;
        FlightsNavigationSource flightsNavigationSource2 = null;
        if (action instanceof AbstractC24049c.FlightsNavigateToDetails) {
            if (!this.flightsSharedViewModel.getSearchHandler().isPackagesPath()) {
                AbstractC24049c.FlightsNavigateToDetails flightsNavigateToDetails = (AbstractC24049c.FlightsNavigateToDetails) action;
                FlightsNavigateToDetailsAction flightsNavigateToDetails2 = flightsNavigateToDetails.getFlightsNavigateToDetails();
                setAncillariesCachedData(String.valueOf(flightsNavigateToDetails2 != null ? flightsNavigateToDetails2.getJcid() : null));
                navigateToRateDetails(flightsNavigateToDetails);
                return;
            }
            this.logger.log("Invalid action received in packages flow. Resetting journey to search");
            FlightsNavigationSource flightsNavigationSource3 = this.navigationSource;
            if (flightsNavigationSource3 == null) {
                Intrinsics.m123828w("navigationSource");
            } else {
                flightsNavigationSource2 = flightsNavigationSource3;
            }
            flightsNavigationSource2.navigateToSearch();
            return;
        }
        if (action instanceof AbstractC24049c.FlightsBoundNavigation) {
            AbstractC24049c.FlightsBoundNavigation flightsBoundNavigation = (AbstractC24049c.FlightsBoundNavigation) action;
            FlightsBoundNavigationAction flightsBoundNavigation2 = flightsBoundNavigation.getFlightsBoundNavigation();
            setAncillariesCachedData(String.valueOf(flightsBoundNavigation2 != null ? flightsBoundNavigation2.getFlightsBoundNavigationJcid() : null));
            handleGoToNextJourney(flightsBoundNavigation);
            return;
        }
        if (action instanceof AbstractC24049c.MultiItemSelectProducts) {
            navigateToRateDetails(((AbstractC24049c.MultiItemSelectProducts) action).getMultiItemSelectProducts());
            return;
        }
        FlightsNavigationSource flightsNavigationSource4 = this.navigationSource;
        if (flightsNavigationSource4 == null) {
            Intrinsics.m123828w("navigationSource");
        } else {
            flightsNavigationSource = flightsNavigationSource4;
        }
        flightsNavigationSource.navigateToSearch();
    }

    public final void resetCodeShareData(@NotNull FlightsDetailsAndFaresPresentation data, List<FlightsStandardOffer.Airline> airline) {
        Intrinsics.checkNotNullParameter(data, "data");
        setSelectedCodeShareIndex(0);
        setDetailsAndFaresPresentations(null);
        String journeyIdOfFirstCodeShareOffer = DetailsAndFaresExtensionsKt.getJourneyIdOfFirstCodeShareOffer(data);
        if (journeyIdOfFirstCodeShareOffer != null) {
            getCodeShareOfferData(data, airline, journeyIdOfFirstCodeShareOffer);
        }
    }

    public final void setLatestJcid(String latestJcid) {
        if (latestJcid != null) {
            this.lastGreedyCallJcid = latestJcid;
        }
    }

    @Override // com.expedia.flights.detailsAndFares.p114vm.DetailsAndFaresViewModel
    public void setNavigationSource(@NotNull FlightsNavigationSource navigationSource) {
        Intrinsics.checkNotNullParameter(navigationSource, "navigationSource");
        this.navigationSource = navigationSource;
    }

    public final boolean shouldFireCallForNextLeg(String selectedJcid) {
        FlightsDetailsAndFaresPresentation flightsDetailsAndFaresPresentation;
        FlightsFaresInformation flightsFaresInformation;
        if (selectedJcid == null || !getMapOfUserUpdatedInsuranceCriteria$flights_release().isEmpty() || matchesLastGreedyCallJcid(selectedJcid)) {
            return true;
        }
        FlightsDetailsAndFaresData value = getPresentationData().getValue();
        Integer numValueOf = (value == null || (flightsDetailsAndFaresPresentation = DetailsAndFaresExtensionsKt.toFlightsDetailsAndFaresPresentation(value)) == null || (flightsFaresInformation = DetailsAndFaresExtensionsKt.getFlightsFaresInformation(flightsDetailsAndFaresPresentation)) == null) ? null : Integer.valueOf(DetailsAndFaresExtensionsKt.getFareIndexFromJcid(flightsFaresInformation, selectedJcid));
        return (numValueOf == null || numValueOf.intValue() == 0) ? false : true;
    }

    private final void navigateToRateDetails(AbstractC24049c.FlightsNavigateToDetails action) {
        String obid;
        if (getPresentationData().getValue() != null) {
            FlightsRateDetailsDataHandler flightsRateDetailsFragmentDataHandler = this.flightsSharedViewModel.getFlightsRateDetailsFragmentDataHandler();
            FlightSearchParams searchParams = this.flightsSharedViewModel.getSearchParams();
            FlightsJourneyAvailableFares[] selectedFlightDetails = this.flightsSharedViewModel.getFlightsDetailsFragmentDataHandler().getSelectedFlightDetails();
            FlightSearchParams searchParams2 = this.flightsSharedViewModel.getSearchParams();
            flightsRateDetailsFragmentDataHandler.setFlightsRateDetailsCachedData(new FlightsRateDetailsCachedData(searchParams, selectedFlightDetails, Integer.valueOf(searchParams2 != null ? searchParams2.getNumberOfLegs() : getCurrentLegNumber() + 1), this.flightsSharedViewModel.getFlightsDetailsFragmentDataHandler().getJourneyDetails()));
            FlightsNavigateToDetailsAction flightsNavigateToDetails = action.getFlightsNavigateToDetails();
            FlightsNavigationSource flightsNavigationSource = null;
            String jcid = flightsNavigateToDetails != null ? flightsNavigateToDetails.getJcid() : null;
            if (jcid == null) {
                jcid = "";
            }
            FlightsNavigateToDetailsAction flightsNavigateToDetails2 = action.getFlightsNavigateToDetails();
            String flightsDetailsStepIndicatorJcid = flightsNavigateToDetails2 != null ? flightsNavigateToDetails2.getFlightsDetailsStepIndicatorJcid() : null;
            String str = flightsDetailsStepIndicatorJcid != null ? flightsDetailsStepIndicatorJcid : "";
            FlightsNavigateToDetailsAction flightsNavigateToDetails3 = action.getFlightsNavigateToDetails();
            flightsRateDetailsFragmentDataHandler.setSelectedFare(jcid, str, flightsNavigateToDetails3 != null ? flightsNavigateToDetails3.getObid() : null);
            flightsRateDetailsFragmentDataHandler.setOfferType(getOfferType());
            if (getShouldShowFlightsInfoSite() && ((obid = this.flightsSharedViewModel.getSearchHandler().getObid()) == null || obid.length() == 0)) {
                FlightsNavigationSource flightsNavigationSource2 = this.navigationSource;
                if (flightsNavigationSource2 == null) {
                    Intrinsics.m123828w("navigationSource");
                } else {
                    flightsNavigationSource = flightsNavigationSource2;
                }
                flightsNavigationSource.navigateToFlightsInfoSiteFragment();
            } else {
                FlightsNavigationSource flightsNavigationSource3 = this.navigationSource;
                if (flightsNavigationSource3 == null) {
                    Intrinsics.m123828w("navigationSource");
                    flightsNavigationSource3 = null;
                }
                FlightsNavigationSource.DefaultImpls.navigateFromResultsToRateDetails$default(flightsNavigationSource3, null, 1, null);
            }
            resetUserUpdatedInsuranceCriteria();
        }
    }
}
