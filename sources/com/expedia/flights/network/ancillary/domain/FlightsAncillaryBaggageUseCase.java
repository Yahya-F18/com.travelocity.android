package com.expedia.flights.network.ancillary.domain;

import aw3.InterfaceC5604i;
import com.expedia.bookings.utils.SuspendingWorkInteractor;
import com.expedia.cars.utils.Navigation;
import com.expedia.flights.network.ancillary.FlightsAncillaryDetailsRepository;
import cr.BaggageAncillaryDetailsLoadedQuery;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import uz2.AbstractC76863d;
import xv3.AbstractC84087k0;
import xv3.C84078i;
import xv3.InterfaceC84103o0;

/* compiled from: FlightsAncillaryBaggageUseCase.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001B\u001b\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ&\u0010\r\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\f0\u000b2\u0006\u0010\n\u001a\u00020\u0002H\u0096@¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000fR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/flights/network/ancillary/domain/FlightsAncillaryBaggageUseCase;", "Lcom/expedia/bookings/utils/SuspendingWorkInteractor;", "Lcr/b;", "Lcr/b$e;", "Lcom/expedia/flights/network/ancillary/FlightsAncillaryDetailsRepository;", "flightsAncillaryDetailsRepository", "Lxv3/k0;", "ioCoroutineDispatcher", "<init>", "(Lcom/expedia/flights/network/ancillary/FlightsAncillaryDetailsRepository;Lxv3/k0;)V", Navigation.CAR_SEARCH_PARAMS, "Law3/i;", "Luz2/d;", "doWork", "(Lcr/b;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/expedia/flights/network/ancillary/FlightsAncillaryDetailsRepository;", "Lxv3/k0;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class FlightsAncillaryBaggageUseCase extends SuspendingWorkInteractor<BaggageAncillaryDetailsLoadedQuery, BaggageAncillaryDetailsLoadedQuery.Data> {
    public static final int $stable = 8;

    @NotNull
    private final FlightsAncillaryDetailsRepository flightsAncillaryDetailsRepository;

    @NotNull
    private final AbstractC84087k0 ioCoroutineDispatcher;

    /* compiled from: FlightsAncillaryBaggageUseCase.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lxv3/o0;", "Law3/i;", "Luz2/d;", "Lcr/b$e;", "<anonymous>", "(Lxv3/o0;)Law3/i;"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.flights.network.ancillary.domain.FlightsAncillaryBaggageUseCase$doWork$2", m123675f = "FlightsAncillaryBaggageUseCase.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.flights.network.ancillary.domain.FlightsAncillaryBaggageUseCase$doWork$2 */
    public static final class C145692 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super InterfaceC5604i<? extends AbstractC76863d<? extends BaggageAncillaryDetailsLoadedQuery.Data>>>, Object> {
        final /* synthetic */ BaggageAncillaryDetailsLoadedQuery $params;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C145692(BaggageAncillaryDetailsLoadedQuery baggageAncillaryDetailsLoadedQuery, Continuation<? super C145692> continuation) {
            super(2, continuation);
            this.$params = baggageAncillaryDetailsLoadedQuery;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FlightsAncillaryBaggageUseCase.this.new C145692(this.$params, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super InterfaceC5604i<? extends AbstractC76863d<? extends BaggageAncillaryDetailsLoadedQuery.Data>>> continuation) {
            return invoke2(interfaceC84103o0, (Continuation<? super InterfaceC5604i<? extends AbstractC76863d<BaggageAncillaryDetailsLoadedQuery.Data>>>) continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            return FlightsAncillaryBaggageUseCase.this.flightsAncillaryDetailsRepository.getBaggageAncillaryDetailsLoadedQueryData(this.$params);
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(InterfaceC84103o0 interfaceC84103o0, Continuation<? super InterfaceC5604i<? extends AbstractC76863d<BaggageAncillaryDetailsLoadedQuery.Data>>> continuation) {
            return ((C145692) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public FlightsAncillaryBaggageUseCase(@NotNull FlightsAncillaryDetailsRepository flightsAncillaryDetailsRepository, @NotNull AbstractC84087k0 ioCoroutineDispatcher) {
        Intrinsics.checkNotNullParameter(flightsAncillaryDetailsRepository, "flightsAncillaryDetailsRepository");
        Intrinsics.checkNotNullParameter(ioCoroutineDispatcher, "ioCoroutineDispatcher");
        this.flightsAncillaryDetailsRepository = flightsAncillaryDetailsRepository;
        this.ioCoroutineDispatcher = ioCoroutineDispatcher;
    }

    @Override // com.expedia.bookings.utils.SuspendingWorkInteractor
    public /* bridge */ /* synthetic */ Object doWork(BaggageAncillaryDetailsLoadedQuery baggageAncillaryDetailsLoadedQuery, Continuation<? super InterfaceC5604i<? extends AbstractC76863d<? extends BaggageAncillaryDetailsLoadedQuery.Data>>> continuation) {
        return doWork2(baggageAncillaryDetailsLoadedQuery, (Continuation<? super InterfaceC5604i<? extends AbstractC76863d<BaggageAncillaryDetailsLoadedQuery.Data>>>) continuation);
    }

    /* renamed from: doWork, reason: avoid collision after fix types in other method */
    public Object doWork2(@NotNull BaggageAncillaryDetailsLoadedQuery baggageAncillaryDetailsLoadedQuery, @NotNull Continuation<? super InterfaceC5604i<? extends AbstractC76863d<BaggageAncillaryDetailsLoadedQuery.Data>>> continuation) {
        return C84078i.m264606g(this.ioCoroutineDispatcher, new C145692(baggageAncillaryDetailsLoadedQuery, null), continuation);
    }
}
