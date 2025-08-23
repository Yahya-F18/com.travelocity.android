package com.expedia.cars.network.detail;

import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.cars.data.ServerResponse;
import com.expedia.cars.data.details.CarDetailMapper;
import com.expedia.cars.data.details.CarDetails;
import com.expedia.cars.domain.CarDetailsUseCase;
import com.expedia.cars.utils.Navigation;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.CarDetailContextInput;
import md0.ContextInput;
import md0.j63;
import org.jetbrains.annotations.NotNull;
import p579rl.CarDetailQuery;

/* compiled from: CarDetailRepositoryImpl.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ#\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0012R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/cars/network/detail/CarDetailRepositoryImpl;", "Lcom/expedia/cars/network/detail/CarDetailRepository;", "Lcom/expedia/cars/network/detail/CarDetailNetworkSource;", "carDetailNetworkSource", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "contextInputProvider", "Lcom/expedia/cars/data/details/CarDetailMapper;", "carDetailMapper", "<init>", "(Lcom/expedia/cars/network/detail/CarDetailNetworkSource;Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;Lcom/expedia/cars/data/details/CarDetailMapper;)V", "Lcom/expedia/cars/domain/CarDetailsUseCase$CarDetailsRequest;", Navigation.CAR_SEARCH_PARAMS, "Law3/i;", "Lcom/expedia/cars/data/ServerResponse;", "Lcom/expedia/cars/data/details/CarDetails;", "carDetails", "(Lcom/expedia/cars/domain/CarDetailsUseCase$CarDetailsRequest;)Law3/i;", "Lcom/expedia/cars/network/detail/CarDetailNetworkSource;", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "Lcom/expedia/cars/data/details/CarDetailMapper;", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class CarDetailRepositoryImpl implements CarDetailRepository {
    public static final int $stable = 8;

    @NotNull
    private final CarDetailMapper carDetailMapper;

    @NotNull
    private final CarDetailNetworkSource carDetailNetworkSource;

    @NotNull
    private final BexApiContextInputProvider contextInputProvider;

    public CarDetailRepositoryImpl(@NotNull CarDetailNetworkSource carDetailNetworkSource, @NotNull BexApiContextInputProvider contextInputProvider, @NotNull CarDetailMapper carDetailMapper) {
        Intrinsics.checkNotNullParameter(carDetailNetworkSource, "carDetailNetworkSource");
        Intrinsics.checkNotNullParameter(contextInputProvider, "contextInputProvider");
        Intrinsics.checkNotNullParameter(carDetailMapper, "carDetailMapper");
        this.carDetailNetworkSource = carDetailNetworkSource;
        this.contextInputProvider = contextInputProvider;
        this.carDetailMapper = carDetailMapper;
    }

    @Override // com.expedia.cars.network.detail.CarDetailRepository
    @NotNull
    public InterfaceC5604i<ServerResponse<CarDetails>> carDetails(@NotNull CarDetailsUseCase.CarDetailsRequest params) {
        Intrinsics.checkNotNullParameter(params, "params");
        CarDetailNetworkSource carDetailNetworkSource = this.carDetailNetworkSource;
        ContextInput contextInput = this.contextInputProvider.getContextInput();
        String carOfferToken = params.getCarOfferToken();
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        AbstractC46506w0 abstractC46506w0 = null;
        AbstractC46506w0 abstractC46506w02 = null;
        final InterfaceC5604i<ServerResponse<CarDetailQuery.Data>> interfaceC5604iFetchDetails = carDetailNetworkSource.fetchDetails(new CarDetailQuery(contextInput, new CarDetailContextInput(carOfferToken, companion.m146519c(params.getContinuationId()), companion.m146518b(params.getOptionAction()), companion.m146518b(params.getOptionToken()), companion.m146519c(params.getOriginalDeeplink()), abstractC46506w0, companion.m146519c(j63.INSTANCE.m152006b(params.getRewardPointSelection())), companion.m146519c(params.getSelectedAccessories()), 32, null), abstractC46506w02, 4, null));
        return new InterfaceC5604i<ServerResponse<CarDetails>>() { // from class: com.expedia.cars.network.detail.CarDetailRepositoryImpl$carDetails$$inlined$map$1

            /* compiled from: Emitters.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: com.expedia.cars.network.detail.CarDetailRepositoryImpl$carDetails$$inlined$map$1$2 */
            public static final class C138422<T> implements InterfaceC5606j {
                final /* synthetic */ InterfaceC5606j $this_unsafeFlow;
                final /* synthetic */ CarDetailRepositoryImpl this$0;

                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "com.expedia.cars.network.detail.CarDetailRepositoryImpl$carDetails$$inlined$map$1$2", m123675f = "CarDetailRepositoryImpl.kt", m123676l = {50}, m123677m = "emit")
                /* renamed from: com.expedia.cars.network.detail.CarDetailRepositoryImpl$carDetails$$inlined$map$1$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return C138422.this.emit(null, this);
                    }
                }

                public C138422(InterfaceC5606j interfaceC5606j, CarDetailRepositoryImpl carDetailRepositoryImpl) {
                    this.$this_unsafeFlow = interfaceC5606j;
                    this.this$0 = carDetailRepositoryImpl;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // aw3.InterfaceC5606j
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r11, kotlin.coroutines.Continuation r12) {
                    /*
                        r10 = this;
                        boolean r0 = r12 instanceof com.expedia.cars.network.detail.CarDetailRepositoryImpl$carDetails$$inlined$map$1.C138422.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r12
                        com.expedia.cars.network.detail.CarDetailRepositoryImpl$carDetails$$inlined$map$1$2$1 r0 = (com.expedia.cars.network.detail.CarDetailRepositoryImpl$carDetails$$inlined$map$1.C138422.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.expedia.cars.network.detail.CarDetailRepositoryImpl$carDetails$$inlined$map$1$2$1 r0 = new com.expedia.cars.network.detail.CarDetailRepositoryImpl$carDetails$$inlined$map$1$2$1
                        r0.<init>(r12)
                    L18:
                        java.lang.Object r12 = r0.result
                        java.lang.Object r1 = du3.C23268a.m68194g()
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.m122984b(r12)
                        goto L5d
                    L29:
                        java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                        java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                        r10.<init>(r11)
                        throw r10
                    L31:
                        kotlin.ResultKt.m122984b(r12)
                        aw3.j r12 = r10.$this_unsafeFlow
                        com.expedia.cars.data.ServerResponse r11 = (com.expedia.cars.data.ServerResponse) r11
                        com.expedia.cars.data.ServerResponse r4 = new com.expedia.cars.data.ServerResponse
                        com.expedia.cars.network.detail.CarDetailRepositoryImpl r10 = r10.this$0
                        com.expedia.cars.data.details.CarDetailMapper r10 = com.expedia.cars.network.detail.CarDetailRepositoryImpl.access$getCarDetailMapper$p(r10)
                        java.lang.Object r2 = r11.getData()
                        rl.a$t r2 = (p579rl.CarDetailQuery.Data) r2
                        com.expedia.cars.data.details.CarDetails r5 = r10.map(r2)
                        java.util.Map r6 = r11.getExtensionsMap()
                        r8 = 4
                        r9 = 0
                        r7 = 0
                        r4.<init>(r5, r6, r7, r8, r9)
                        r0.label = r3
                        java.lang.Object r10 = r12.emit(r4, r0)
                        if (r10 != r1) goto L5d
                        return r1
                    L5d:
                        kotlin.Unit r10 = kotlin.Unit.f159932a
                        return r10
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.expedia.cars.network.detail.CarDetailRepositoryImpl$carDetails$$inlined$map$1.C138422.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // aw3.InterfaceC5604i
            public Object collect(InterfaceC5606j<? super ServerResponse<CarDetails>> interfaceC5606j, Continuation continuation) {
                Object objCollect = interfaceC5604iFetchDetails.collect(new C138422(interfaceC5606j, this), continuation);
                return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
            }
        };
    }
}
