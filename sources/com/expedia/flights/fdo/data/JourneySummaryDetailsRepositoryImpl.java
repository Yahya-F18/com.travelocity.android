package com.expedia.flights.fdo.data;

import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.account.presenter.Presenter;
import com.expedia.bookings.fragment.PendingPointsDialogFragment;
import com.expedia.bookings.services.graphql.GraphqlClient;
import com.expedia.cars.utils.Navigation;
import com.expedia.flights.fdo.domain.FlightsDetailQueryParams;
import com.expedia.flights.fdo.domain.JourneySummaryDetailsRepository;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p245fp.FlightDetailsFISQuery;
import q32.AbstractC61916c;
import q32.C61915b;

/* compiled from: JourneySummaryDetailsRepositoryImpl.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001e\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\t\u001a\u00020\bH\u0096@¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/flights/fdo/data/JourneySummaryDetailsRepositoryImpl;", "Lcom/expedia/flights/fdo/domain/JourneySummaryDetailsRepository;", "Lcom/expedia/bookings/services/graphql/GraphqlClient;", "graphqlClient", "Lq32/b;", "flightDetailsFISSMapper", "<init>", "(Lcom/expedia/bookings/services/graphql/GraphqlClient;Lq32/b;)V", "Lcom/expedia/flights/fdo/domain/FlightsDetailQueryParams;", Navigation.CAR_SEARCH_PARAMS, "Law3/i;", "Lq32/c;", "getFlightDetails", "(Lcom/expedia/flights/fdo/domain/FlightsDetailQueryParams;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/expedia/bookings/services/graphql/GraphqlClient;", "Lq32/b;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class JourneySummaryDetailsRepositoryImpl implements JourneySummaryDetailsRepository {
    public static final int $stable = 8;

    @NotNull
    private final C61915b flightDetailsFISSMapper;

    @NotNull
    private final GraphqlClient graphqlClient;

    /* compiled from: JourneySummaryDetailsRepositoryImpl.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Law3/j;", "Lq32/c;", "", "<anonymous>", "(Law3/j;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.flights.fdo.data.JourneySummaryDetailsRepositoryImpl$getFlightDetails$2", m123675f = "JourneySummaryDetailsRepositoryImpl.kt", m123676l = {30, PendingPointsDialogFragment.HOTEL_DAYS}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: com.expedia.flights.fdo.data.JourneySummaryDetailsRepositoryImpl$getFlightDetails$2 */
    public static final class C144562 extends SuspendLambda implements Function2<InterfaceC5606j<? super AbstractC61916c>, Continuation<? super Unit>, Object> {
        final /* synthetic */ FlightDetailsFISQuery $query;
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: JourneySummaryDetailsRepositoryImpl.kt */
        @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"Law3/j;", "Lq32/c;", "", "it", "", "<anonymous>", "(Law3/j;Ljava/lang/Throwable;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.expedia.flights.fdo.data.JourneySummaryDetailsRepositoryImpl$getFlightDetails$2$2", m123675f = "JourneySummaryDetailsRepositoryImpl.kt", m123676l = {Presenter.FLAG_SKIP_ANIMATION_TIME}, m123677m = "invokeSuspend")
        /* renamed from: com.expedia.flights.fdo.data.JourneySummaryDetailsRepositoryImpl$getFlightDetails$2$2, reason: invalid class name */
        public static final class AnonymousClass2 extends SuspendLambda implements Function3<InterfaceC5606j<? super AbstractC61916c>, Throwable, Continuation<? super Unit>, Object> {
            private /* synthetic */ Object L$0;
            /* synthetic */ Object L$1;
            int label;

            public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
                super(3, continuation);
            }

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(InterfaceC5606j<? super AbstractC61916c> interfaceC5606j, Throwable th4, Continuation<? super Unit> continuation) {
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(continuation);
                anonymousClass2.L$0 = interfaceC5606j;
                anonymousClass2.L$1 = th4;
                return anonymousClass2.invokeSuspend(Unit.f159932a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.label;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    InterfaceC5606j interfaceC5606j = (InterfaceC5606j) this.L$0;
                    AbstractC61916c.FlightsJourneyDetailFailure flightsJourneyDetailFailure = new AbstractC61916c.FlightsJourneyDetailFailure(new Throwable(((Throwable) this.L$1).getMessage()));
                    this.L$0 = null;
                    this.label = 1;
                    if (interfaceC5606j.emit(flightsJourneyDetailFailure, this) == objM68194g) {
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
        public C144562(FlightDetailsFISQuery c27702a, Continuation<? super C144562> continuation) {
            super(2, continuation);
            this.$query = c27702a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C144562 c144562 = JourneySummaryDetailsRepositoryImpl.this.new C144562(this.$query, continuation);
            c144562.L$0 = obj;
            return c144562;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC5606j<? super AbstractC61916c> interfaceC5606j, Continuation<? super Unit> continuation) {
            return ((C144562) create(interfaceC5606j, continuation)).invokeSuspend(Unit.f159932a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0065, code lost:
        
            if (r10.collect(r4, r9) == r0) goto L15;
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
                goto L68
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
                goto L67
            L37:
                com.expedia.flights.fdo.data.JourneySummaryDetailsRepositoryImpl r10 = com.expedia.flights.fdo.data.JourneySummaryDetailsRepositoryImpl.this
                com.expedia.bookings.services.graphql.GraphqlClient r3 = com.expedia.flights.fdo.data.JourneySummaryDetailsRepositoryImpl.access$getGraphqlClient$p(r10)
                fp.a r4 = r9.$query
                r7 = 6
                r8 = 0
                r5 = 0
                r6 = 0
                aw3.i r10 = com.expedia.bookings.services.graphql.GraphqlClient.DefaultImpls.query$default(r3, r4, r5, r6, r7, r8)
                com.expedia.flights.fdo.data.JourneySummaryDetailsRepositoryImpl r3 = com.expedia.flights.fdo.data.JourneySummaryDetailsRepositoryImpl.this
                com.expedia.flights.fdo.data.JourneySummaryDetailsRepositoryImpl$getFlightDetails$2$invokeSuspend$$inlined$map$1 r4 = new com.expedia.flights.fdo.data.JourneySummaryDetailsRepositoryImpl$getFlightDetails$2$invokeSuspend$$inlined$map$1
                r4.<init>()
                com.expedia.flights.fdo.data.JourneySummaryDetailsRepositoryImpl$getFlightDetails$2$2 r10 = new com.expedia.flights.fdo.data.JourneySummaryDetailsRepositoryImpl$getFlightDetails$2$2
                r3 = 0
                r10.<init>(r3)
                aw3.i r10 = aw3.C5608k.m25688g(r4, r10)
                com.expedia.flights.fdo.data.JourneySummaryDetailsRepositoryImpl$getFlightDetails$2$3 r4 = new com.expedia.flights.fdo.data.JourneySummaryDetailsRepositoryImpl$getFlightDetails$2$3
                r4.<init>()
                r9.L$0 = r3
                r9.label = r2
                java.lang.Object r9 = r10.collect(r4, r9)
                if (r9 != r0) goto L68
            L67:
                return r0
            L68:
                kotlin.Unit r9 = kotlin.Unit.f159932a
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: com.expedia.flights.fdo.data.JourneySummaryDetailsRepositoryImpl.C144562.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public JourneySummaryDetailsRepositoryImpl(@NotNull GraphqlClient graphqlClient, @NotNull C61915b flightDetailsFISSMapper) {
        Intrinsics.checkNotNullParameter(graphqlClient, "graphqlClient");
        Intrinsics.checkNotNullParameter(flightDetailsFISSMapper, "flightDetailsFISSMapper");
        this.graphqlClient = graphqlClient;
        this.flightDetailsFISSMapper = flightDetailsFISSMapper;
    }

    @Override // com.expedia.flights.fdo.domain.JourneySummaryDetailsRepository
    public Object getFlightDetails(@NotNull FlightsDetailQueryParams flightsDetailQueryParams, @NotNull Continuation<? super InterfaceC5604i<? extends AbstractC61916c>> continuation) {
        return C5608k.m25659J(new C144562(new FlightDetailsFISQuery(flightsDetailQueryParams.getContext(), flightsDetailQueryParams.getFlightsDetailComponentsCriteria(), flightsDetailQueryParams.getFlightsDetailCriteria(), flightsDetailQueryParams.getShoppingContext(), flightsDetailQueryParams.getInsuranceCriteria()), null));
    }
}
