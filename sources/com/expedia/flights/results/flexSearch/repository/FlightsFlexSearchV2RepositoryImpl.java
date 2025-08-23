package com.expedia.flights.results.flexSearch.repository;

import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.flights.results.flexSearch.domain.datamodels.request.FlightsFlexSearchV2Request;
import com.google.android.gms.common.ConnectionResult;
import du3.C23268a;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.C46469e;
import ma.Error;
import org.jetbrains.annotations.NotNull;
import p026ap.FlightsFlexibleDiscoverySearchQuery;
import xv3.AbstractC84087k0;
import xv3.C84060e1;
import xv3.C84078i;
import xv3.InterfaceC84103o0;

/* compiled from: FlightsFlexSearchV2RepositoryImpl.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001e\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\t\u001a\u00020\bH\u0096@¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/flights/results/flexSearch/repository/FlightsFlexSearchV2RepositoryImpl;", "Lcom/expedia/flights/results/flexSearch/repository/FlightsFlexSearchV2Repository;", "Lcom/expedia/flights/results/flexSearch/repository/FlightsFlexSearchV2NetworkDataSource;", "networkDataSource", "Lxv3/k0;", "dispatcher", "<init>", "(Lcom/expedia/flights/results/flexSearch/repository/FlightsFlexSearchV2NetworkDataSource;Lxv3/k0;)V", "Lcom/expedia/flights/results/flexSearch/domain/datamodels/request/FlightsFlexSearchV2Request;", "requestParams", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "Lap/a$c;", "fetchFlexGridData", "(Lcom/expedia/flights/results/flexSearch/domain/datamodels/request/FlightsFlexSearchV2Request;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/expedia/flights/results/flexSearch/repository/FlightsFlexSearchV2NetworkDataSource;", "Lxv3/k0;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class FlightsFlexSearchV2RepositoryImpl implements FlightsFlexSearchV2Repository {
    public static final int $stable = 8;

    @NotNull
    private final AbstractC84087k0 dispatcher;

    @NotNull
    private final FlightsFlexSearchV2NetworkDataSource networkDataSource;

    /* compiled from: FlightsFlexSearchV2RepositoryImpl.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lxv3/o0;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "Lap/a$c;", "<anonymous>", "(Lxv3/o0;)Lcom/expedia/bookings/platformfeatures/result/EGResult;"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.flights.results.flexSearch.repository.FlightsFlexSearchV2RepositoryImpl$fetchFlexGridData$2", m123675f = "FlightsFlexSearchV2RepositoryImpl.kt", m123676l = {ConnectionResult.API_DISABLED}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.flights.results.flexSearch.repository.FlightsFlexSearchV2RepositoryImpl$fetchFlexGridData$2 */
    public static final class C149062 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super EGResult<? extends FlightsFlexibleDiscoverySearchQuery.Data>>, Object> {
        final /* synthetic */ FlightsFlexibleDiscoverySearchQuery $query;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C149062(FlightsFlexibleDiscoverySearchQuery flightsFlexibleDiscoverySearchQuery, Continuation<? super C149062> continuation) {
            super(2, continuation);
            this.$query = flightsFlexibleDiscoverySearchQuery;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FlightsFlexSearchV2RepositoryImpl.this.new C149062(this.$query, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super EGResult<? extends FlightsFlexibleDiscoverySearchQuery.Data>> continuation) {
            return invoke2(interfaceC84103o0, (Continuation<? super EGResult<FlightsFlexibleDiscoverySearchQuery.Data>>) continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            try {
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    FlightsFlexSearchV2NetworkDataSource flightsFlexSearchV2NetworkDataSource = FlightsFlexSearchV2RepositoryImpl.this.networkDataSource;
                    FlightsFlexibleDiscoverySearchQuery flightsFlexibleDiscoverySearchQuery = this.$query;
                    this.label = 1;
                    obj = flightsFlexSearchV2NetworkDataSource.fetchFlexGridData(flightsFlexibleDiscoverySearchQuery, this);
                    if (obj == objM68194g) {
                        return objM68194g;
                    }
                } else {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m122984b(obj);
                }
                C46469e c46469e = (C46469e) obj;
                FlightsFlexibleDiscoverySearchQuery.Data data = (FlightsFlexibleDiscoverySearchQuery.Data) c46469e.data;
                if (data != null) {
                    return new EGResult.Success(data);
                }
                List<Error> list = c46469e.errors;
                return new EGResult.Error(null, new Throwable(String.valueOf(list != null ? (Error) CollectionsKt.m123365x0(list, 0) : null)));
            } catch (Exception e14) {
                return new EGResult.Error(null, new Throwable(e14));
            }
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(InterfaceC84103o0 interfaceC84103o0, Continuation<? super EGResult<FlightsFlexibleDiscoverySearchQuery.Data>> continuation) {
            return ((C149062) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public FlightsFlexSearchV2RepositoryImpl(@NotNull FlightsFlexSearchV2NetworkDataSource networkDataSource, @NotNull AbstractC84087k0 dispatcher) {
        Intrinsics.checkNotNullParameter(networkDataSource, "networkDataSource");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        this.networkDataSource = networkDataSource;
        this.dispatcher = dispatcher;
    }

    @Override // com.expedia.flights.results.flexSearch.repository.FlightsFlexSearchV2Repository
    public Object fetchFlexGridData(@NotNull FlightsFlexSearchV2Request flightsFlexSearchV2Request, @NotNull Continuation<? super EGResult<FlightsFlexibleDiscoverySearchQuery.Data>> continuation) {
        return C84078i.m264606g(this.dispatcher, new C149062(new FlightsFlexibleDiscoverySearchQuery(flightsFlexSearchV2Request.getContext(), flightsFlexSearchV2Request.getJourneyCriteria(), flightsFlexSearchV2Request.getFlightsSearchContext(), flightsFlexSearchV2Request.getSearchPreferences()), null), continuation);
    }

    public /* synthetic */ FlightsFlexSearchV2RepositoryImpl(FlightsFlexSearchV2NetworkDataSource flightsFlexSearchV2NetworkDataSource, AbstractC84087k0 abstractC84087k0, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(flightsFlexSearchV2NetworkDataSource, (i14 & 2) != 0 ? C84060e1.m264495b() : abstractC84087k0);
    }
}
