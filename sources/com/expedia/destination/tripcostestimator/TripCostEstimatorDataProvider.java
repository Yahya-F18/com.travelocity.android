package com.expedia.destination.tripcostestimator;

import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5617o0;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.bookings.services.destination.TripCostEstimatorQueryParams;
import com.expedia.bookings.services.repo.RefreshableEGResultRepo;
import com.expedia.cars.utils.Navigation;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p709wm.DestinationTripCostEstimatorQuery;
import uz2.AbstractC76863d;
import xv3.AbstractC84087k0;
import xv3.C84107p0;

/* compiled from: TripCostEstimatorDataProvider.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B,\b\u0007\u0012\u0019\b\u0001\u0010\u0006\u001a\u0013\u0012\t\u0012\u00070\u0003¢\u0006\u0002\b\u0004\u0012\u0004\u0012\u00020\u00050\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\r0\f2\u0006\u0010\u000b\u001a\u00020\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u0003¢\u0006\u0004\b\u0011\u0010\u0012R%\u0010\u0006\u001a\u0013\u0012\t\u0012\u00070\u0003¢\u0006\u0002\b\u0004\u0012\u0004\u0012\u00020\u00050\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0013R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/destination/tripcostestimator/TripCostEstimatorDataProvider;", "", "Lcom/expedia/bookings/services/repo/RefreshableEGResultRepo;", "Lcom/expedia/bookings/services/destination/TripCostEstimatorQueryParams;", "Lkotlin/jvm/JvmSuppressWildcards;", "Lwm/j$d;", "tripCostEstimatorRepo", "Lxv3/k0;", "ioDispatcher", "<init>", "(Lcom/expedia/bookings/services/repo/RefreshableEGResultRepo;Lxv3/k0;)V", Navigation.CAR_SEARCH_PARAMS, "Law3/s0;", "Luz2/d;", "fetchData", "(Lcom/expedia/bookings/services/destination/TripCostEstimatorQueryParams;)Law3/s0;", "", "refreshData", "(Lcom/expedia/bookings/services/destination/TripCostEstimatorQueryParams;)V", "Lcom/expedia/bookings/services/repo/RefreshableEGResultRepo;", "Lxv3/k0;", "destination_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class TripCostEstimatorDataProvider {
    public static final int $stable = 8;

    @NotNull
    private final AbstractC84087k0 ioDispatcher;

    @NotNull
    private final RefreshableEGResultRepo<TripCostEstimatorQueryParams, DestinationTripCostEstimatorQuery.Data> tripCostEstimatorRepo;

    public TripCostEstimatorDataProvider(@NotNull RefreshableEGResultRepo<TripCostEstimatorQueryParams, DestinationTripCostEstimatorQuery.Data> tripCostEstimatorRepo, @NotNull AbstractC84087k0 ioDispatcher) {
        Intrinsics.checkNotNullParameter(tripCostEstimatorRepo, "tripCostEstimatorRepo");
        Intrinsics.checkNotNullParameter(ioDispatcher, "ioDispatcher");
        this.tripCostEstimatorRepo = tripCostEstimatorRepo;
        this.ioDispatcher = ioDispatcher;
    }

    @NotNull
    public final InterfaceC5625s0<AbstractC76863d<DestinationTripCostEstimatorQuery.Data>> fetchData(@NotNull TripCostEstimatorQueryParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        final InterfaceC5604i<EGResult<DestinationTripCostEstimatorQuery.Data>> interfaceC5604iLoad = this.tripCostEstimatorRepo.load(params);
        return C5608k.m25683d0(new InterfaceC5604i<AbstractC76863d<? extends DestinationTripCostEstimatorQuery.Data>>() { // from class: com.expedia.destination.tripcostestimator.TripCostEstimatorDataProvider$fetchData$$inlined$map$1

            /* compiled from: Emitters.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: com.expedia.destination.tripcostestimator.TripCostEstimatorDataProvider$fetchData$$inlined$map$1$2 */
            public static final class C143912<T> implements InterfaceC5606j {
                final /* synthetic */ InterfaceC5606j $this_unsafeFlow;

                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "com.expedia.destination.tripcostestimator.TripCostEstimatorDataProvider$fetchData$$inlined$map$1$2", m123675f = "TripCostEstimatorDataProvider.kt", m123676l = {50}, m123677m = "emit")
                /* renamed from: com.expedia.destination.tripcostestimator.TripCostEstimatorDataProvider$fetchData$$inlined$map$1$2$1, reason: invalid class name */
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
                        return C143912.this.emit(null, this);
                    }
                }

                public C143912(InterfaceC5606j interfaceC5606j) {
                    this.$this_unsafeFlow = interfaceC5606j;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // aw3.InterfaceC5606j
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                    /*
                        r4 = this;
                        boolean r0 = r6 instanceof com.expedia.destination.tripcostestimator.TripCostEstimatorDataProvider$fetchData$$inlined$map$1.C143912.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r6
                        com.expedia.destination.tripcostestimator.TripCostEstimatorDataProvider$fetchData$$inlined$map$1$2$1 r0 = (com.expedia.destination.tripcostestimator.TripCostEstimatorDataProvider$fetchData$$inlined$map$1.C143912.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.expedia.destination.tripcostestimator.TripCostEstimatorDataProvider$fetchData$$inlined$map$1$2$1 r0 = new com.expedia.destination.tripcostestimator.TripCostEstimatorDataProvider$fetchData$$inlined$map$1$2$1
                        r0.<init>(r6)
                    L18:
                        java.lang.Object r6 = r0.result
                        java.lang.Object r1 = du3.C23268a.m68194g()
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.m122984b(r6)
                        goto L45
                    L29:
                        java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                        java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                        r4.<init>(r5)
                        throw r4
                    L31:
                        kotlin.ResultKt.m122984b(r6)
                        aw3.j r4 = r4.$this_unsafeFlow
                        com.expedia.bookings.platformfeatures.result.EGResult r5 = (com.expedia.bookings.platformfeatures.result.EGResult) r5
                        uz2.d r5 = com.expedia.bookings.utils.EGResultExtensionsKt.toSharedUIEGResult(r5)
                        r0.label = r3
                        java.lang.Object r4 = r4.emit(r5, r0)
                        if (r4 != r1) goto L45
                        return r1
                    L45:
                        kotlin.Unit r4 = kotlin.Unit.f159932a
                        return r4
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.expedia.destination.tripcostestimator.TripCostEstimatorDataProvider$fetchData$$inlined$map$1.C143912.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // aw3.InterfaceC5604i
            public Object collect(InterfaceC5606j<? super AbstractC76863d<? extends DestinationTripCostEstimatorQuery.Data>> interfaceC5606j, Continuation continuation) {
                Object objCollect = interfaceC5604iLoad.collect(new C143912(interfaceC5606j), continuation);
                return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
            }
        }, C84107p0.m264714a(this.ioDispatcher), InterfaceC5617o0.Companion.m25746b(InterfaceC5617o0.INSTANCE, 5000L, 0L, 2, null), new AbstractC76863d.Loading(null, null, 2, null));
    }

    public final void refreshData(@NotNull TripCostEstimatorQueryParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.tripCostEstimatorRepo.refresh(params, true);
    }
}
