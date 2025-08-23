package com.expedia.flights.fdo.data;

import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.services.graphql.GraphqlClient;
import com.expedia.bookingservicing.common.tracking.TrackingConstantsKt;
import com.expedia.flights.C14424R;
import com.expedia.flights.data.FlightsSearchQueryParams;
import com.expedia.flights.fdo.domain.FlightDetailSideSheetRepository;
import com.expedia.flights.fdo.domain.FlightsDetailSearchParams;
import com.expedia.flights.network.search.builder.SearchQueryParamsBuilder;
import com.expedia.flights.results.Pagination;
import com.expedia.flights.search.params.FlightSearchQueryParams;
import du3.C23268a;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.PaginationInput;
import md0.SideSheetQueryContextInput;
import md0.q91;
import org.jetbrains.annotations.NotNull;
import p245fp.FlightsDetailsFSRQuery;
import p32.CTAButtonData;
import p32.ErrorData;
import q32.AbstractC61916c;
import q32.C61914a;

/* compiled from: FlightDetailSideSheetRepositoryImpl.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\n\u001a\u00020\t*\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000e\u001a\u00020\r*\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001e\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0010\u001a\u00020\bH\u0096@¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0016R\u001b\u0010\u001c\u001a\u00020\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, m122960d2 = {"Lcom/expedia/flights/fdo/data/FlightDetailSideSheetRepositoryImpl;", "Lcom/expedia/flights/fdo/domain/FlightDetailSideSheetRepository;", "Lcom/expedia/bookings/services/graphql/GraphqlClient;", "graphqlClient", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "<init>", "(Lcom/expedia/bookings/services/graphql/GraphqlClient;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;)V", "Lcom/expedia/flights/fdo/domain/FlightsDetailSearchParams;", "Lcom/expedia/flights/data/FlightsSearchQueryParams;", "toFlightSearchQueryParams", "(Lcom/expedia/flights/fdo/domain/FlightsDetailSearchParams;)Lcom/expedia/flights/data/FlightsSearchQueryParams;", "Lcom/expedia/flights/results/Pagination;", "Lmd0/fm2;", "toPaginationInput", "(Lcom/expedia/flights/results/Pagination;)Lmd0/fm2;", "detailParams", "Law3/i;", "Lq32/c;", "fetchDetails", "(Lcom/expedia/flights/fdo/domain/FlightsDetailSearchParams;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/expedia/bookings/services/graphql/GraphqlClient;", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "Lq32/a;", "flightDetailsFSRMapper$delegate", "Lkotlin/Lazy;", "getFlightDetailsFSRMapper", "()Lq32/a;", "flightDetailsFSRMapper", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class FlightDetailSideSheetRepositoryImpl implements FlightDetailSideSheetRepository {
    public static final int $stable = 8;

    /* renamed from: flightDetailsFSRMapper$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy flightDetailsFSRMapper;

    @NotNull
    private final GraphqlClient graphqlClient;

    @NotNull
    private final StringSource stringSource;

    /* compiled from: FlightDetailSideSheetRepositoryImpl.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Law3/j;", "Lq32/c;", "", "<anonymous>", "(Law3/j;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.flights.fdo.data.FlightDetailSideSheetRepositoryImpl$fetchDetails$2", m123675f = "FlightDetailSideSheetRepositoryImpl.kt", m123676l = {55, TrackingConstantsKt.BOOKING_SERVICING_CANCEL_SCREEN_CONFIRM_FUNNEL_LOC_FLIGHT}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: com.expedia.flights.fdo.data.FlightDetailSideSheetRepositoryImpl$fetchDetails$2 */
    public static final class C144542 extends SuspendLambda implements Function2<InterfaceC5606j<? super AbstractC61916c>, Continuation<? super Unit>, Object> {
        final /* synthetic */ FlightsDetailsFSRQuery $query;
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: FlightDetailSideSheetRepositoryImpl.kt */
        @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"Law3/j;", "Lq32/c;", "", "it", "", "<anonymous>", "(Law3/j;Ljava/lang/Throwable;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.expedia.flights.fdo.data.FlightDetailSideSheetRepositoryImpl$fetchDetails$2$2", m123675f = "FlightDetailSideSheetRepositoryImpl.kt", m123676l = {59}, m123677m = "invokeSuspend")
        /* renamed from: com.expedia.flights.fdo.data.FlightDetailSideSheetRepositoryImpl$fetchDetails$2$2, reason: invalid class name */
        public static final class AnonymousClass2 extends SuspendLambda implements Function3<InterfaceC5606j<? super AbstractC61916c>, Throwable, Continuation<? super Unit>, Object> {
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ FlightDetailSideSheetRepositoryImpl this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(FlightDetailSideSheetRepositoryImpl flightDetailSideSheetRepositoryImpl, Continuation<? super AnonymousClass2> continuation) {
                super(3, continuation);
                this.this$0 = flightDetailSideSheetRepositoryImpl;
            }

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(InterfaceC5606j<? super AbstractC61916c> interfaceC5606j, Throwable th4, Continuation<? super Unit> continuation) {
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, continuation);
                anonymousClass2.L$0 = interfaceC5606j;
                return anonymousClass2.invokeSuspend(Unit.f159932a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.label;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    InterfaceC5606j interfaceC5606j = (InterfaceC5606j) this.L$0;
                    AbstractC61916c.FlightsJourneyDetailError flightsJourneyDetailError = new AbstractC61916c.FlightsJourneyDetailError(new ErrorData(0, this.this$0.stringSource.fetch(C14424R.string.no_internet_connection), this.this$0.stringSource.fetch(C14424R.string.no_internet_error_message), new CTAButtonData(this.this$0.stringSource.fetch(C14424R.string.try_again), null, null, null, 14, null), 1, null));
                    this.label = 1;
                    if (interfaceC5606j.emit(flightsJourneyDetailError, this) == objM68194g) {
                        return objM68194g;
                    }
                } else {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m122984b(obj);
                }
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C144542(FlightsDetailsFSRQuery flightsDetailsFSRQuery, Continuation<? super C144542> continuation) {
            super(2, continuation);
            this.$query = flightsDetailsFSRQuery;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C144542 c144542 = FlightDetailSideSheetRepositoryImpl.this.new C144542(this.$query, continuation);
            c144542.L$0 = obj;
            return c144542;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC5606j<? super AbstractC61916c> interfaceC5606j, Continuation<? super Unit> continuation) {
            return ((C144542) create(interfaceC5606j, continuation)).invokeSuspend(Unit.f159932a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0066, code lost:
        
            if (r10.collect(r3, r9) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                r9 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r9.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L22
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.m122984b(r10)
                goto L69
            L12:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r10)
                throw r9
            L1a:
                java.lang.Object r1 = r9.L$0
                aw3.j r1 = (aw3.InterfaceC5606j) r1
                kotlin.ResultKt.m122984b(r10)
                goto L37
            L22:
                kotlin.ResultKt.m122984b(r10)
                java.lang.Object r10 = r9.L$0
                r1 = r10
                aw3.j r1 = (aw3.InterfaceC5606j) r1
                q32.c$a r10 = q32.AbstractC61916c.a.f246195a
                r9.L$0 = r1
                r9.label = r3
                java.lang.Object r10 = r1.emit(r10, r9)
                if (r10 != r0) goto L37
                goto L68
            L37:
                com.expedia.flights.fdo.data.FlightDetailSideSheetRepositoryImpl r10 = com.expedia.flights.fdo.data.FlightDetailSideSheetRepositoryImpl.this
                com.expedia.bookings.services.graphql.GraphqlClient r3 = com.expedia.flights.fdo.data.FlightDetailSideSheetRepositoryImpl.access$getGraphqlClient$p(r10)
                fp.b r4 = r9.$query
                r7 = 6
                r8 = 0
                r5 = 0
                r6 = 0
                aw3.i r10 = com.expedia.bookings.services.graphql.GraphqlClient.DefaultImpls.query$default(r3, r4, r5, r6, r7, r8)
                com.expedia.flights.fdo.data.FlightDetailSideSheetRepositoryImpl r3 = com.expedia.flights.fdo.data.FlightDetailSideSheetRepositoryImpl.this
                com.expedia.flights.fdo.data.FlightDetailSideSheetRepositoryImpl$fetchDetails$2$invokeSuspend$$inlined$map$1 r4 = new com.expedia.flights.fdo.data.FlightDetailSideSheetRepositoryImpl$fetchDetails$2$invokeSuspend$$inlined$map$1
                r4.<init>()
                com.expedia.flights.fdo.data.FlightDetailSideSheetRepositoryImpl$fetchDetails$2$2 r10 = new com.expedia.flights.fdo.data.FlightDetailSideSheetRepositoryImpl$fetchDetails$2$2
                com.expedia.flights.fdo.data.FlightDetailSideSheetRepositoryImpl r3 = com.expedia.flights.fdo.data.FlightDetailSideSheetRepositoryImpl.this
                r10.<init>(r3, r5)
                aw3.i r10 = aw3.C5608k.m25688g(r4, r10)
                com.expedia.flights.fdo.data.FlightDetailSideSheetRepositoryImpl$fetchDetails$2$3 r3 = new com.expedia.flights.fdo.data.FlightDetailSideSheetRepositoryImpl$fetchDetails$2$3
                r3.<init>()
                r9.L$0 = r5
                r9.label = r2
                java.lang.Object r9 = r10.collect(r3, r9)
                if (r9 != r0) goto L69
            L68:
                return r0
            L69:
                kotlin.Unit r9 = kotlin.Unit.f159932a
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: com.expedia.flights.fdo.data.FlightDetailSideSheetRepositoryImpl.C144542.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public FlightDetailSideSheetRepositoryImpl(@NotNull GraphqlClient graphqlClient, @NotNull StringSource stringSource) {
        Intrinsics.checkNotNullParameter(graphqlClient, "graphqlClient");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        this.graphqlClient = graphqlClient;
        this.stringSource = stringSource;
        this.flightDetailsFSRMapper = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.flights.fdo.data.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FlightDetailSideSheetRepositoryImpl.flightDetailsFSRMapper_delegate$lambda$0();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C61914a flightDetailsFSRMapper_delegate$lambda$0() {
        return new C61914a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final C61914a getFlightDetailsFSRMapper() {
        return (C61914a) this.flightDetailsFSRMapper.getValue();
    }

    private final FlightsSearchQueryParams toFlightSearchQueryParams(FlightsDetailSearchParams flightsDetailSearchParams) {
        AbstractC46506w0 abstractC46506w0M146517a;
        if (flightsDetailSearchParams.getJourneyIdentifier() == null || (abstractC46506w0M146517a = AbstractC46506w0.INSTANCE.m146518b(new SideSheetQueryContextInput(C41063f.m123527n(), null, flightsDetailSearchParams.getJourneyIdentifier(), 2, null))) == null) {
            abstractC46506w0M146517a = AbstractC46506w0.INSTANCE.m146517a();
        }
        AbstractC46506w0 abstractC46506w0 = abstractC46506w0M146517a;
        SearchQueryParamsBuilder searchQueryParamsBuilder = flightsDetailSearchParams.getSearchQueryParamsBuilder();
        FlightSearchQueryParams flightSearchQueryParams = flightsDetailSearchParams.getFlightSearchQueryParams();
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        return SearchQueryParamsBuilder.build$default(searchQueryParamsBuilder, flightSearchQueryParams, flightsDetailSearchParams.getShoppingContext(), companion.m146519c(toPaginationInput(flightsDetailSearchParams.getDetailConfig())), null, abstractC46506w0, companion.m146518b(q91.f198253h), companion.m146519c(flightsDetailSearchParams.getFlightsSearchContextInput()), 8, null);
    }

    private final PaginationInput toPaginationInput(Pagination pagination) {
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        return new PaginationInput(companion.m146519c(pagination != null ? pagination.getSize() : null), companion.m146519c(pagination != null ? pagination.getStartingIndex() : null));
    }

    @Override // com.expedia.flights.fdo.domain.FlightDetailSideSheetRepository
    public Object fetchDetails(@NotNull FlightsDetailSearchParams flightsDetailSearchParams, @NotNull Continuation<? super InterfaceC5604i<? extends AbstractC61916c>> continuation) {
        FlightsSearchQueryParams flightSearchQueryParams = toFlightSearchQueryParams(flightsDetailSearchParams);
        return C5608k.m25659J(new C144542(new FlightsDetailsFSRQuery(flightSearchQueryParams.getContext(), flightSearchQueryParams.getFlightsSearchContext(), flightSearchQueryParams.getJourneyCriteria(), flightSearchQueryParams.getQueryState(), flightSearchQueryParams.getSearchFiltersList(), flightSearchQueryParams.getSearchPreferences(), flightSearchQueryParams.getSortOption(), flightSearchQueryParams.getTravelerDetails(), flightSearchQueryParams.getFaresSeparationType(), flightSearchQueryParams.getFlightsSearchComponentCriteria(), flightSearchQueryParams.getShoppingContext(), flightSearchQueryParams.getSideSheetQueryContext(), flightSearchQueryParams.getFlightsSearchExperienceType(), flightSearchQueryParams.getSearchPagination(), flightSearchQueryParams.getShoppingSearchCriteria()), null));
    }
}
