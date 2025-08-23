package com.expedia.cars.network.dropoffselection;

import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.bookings.services.graphql.GraphqlClient;
import com.expedia.cars.common.ReqResponseLoggingManager;
import com.expedia.cars.data.ServerResponse;
import com.expedia.cars.utils.APIHeaders;
import com.expedia.cars.utils.ReqResponseLog;
import du3.C23268a;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.C46469e;
import na.HttpHeader;
import org.jetbrains.annotations.NotNull;
import p579rl.CarDropOffSearchQuery;

/* compiled from: CarDropOffSearchNetworkSource.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0010R'\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u0012\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u001a"}, m122960d2 = {"Lcom/expedia/cars/network/dropoffselection/CarDropOffSearchNetworkSourceImpl;", "Lcom/expedia/cars/network/dropoffselection/CarDropOffSearchNetworkSource;", "Lcom/expedia/bookings/services/graphql/GraphqlClient;", "apolloClient", "Lcom/expedia/cars/common/ReqResponseLoggingManager;", "requestResponseLoggingManager", "<init>", "(Lcom/expedia/bookings/services/graphql/GraphqlClient;Lcom/expedia/cars/common/ReqResponseLoggingManager;)V", "Lrl/b;", ReqResponseLog.KEY_REQUEST, "Law3/i;", "Lcom/expedia/cars/data/ServerResponse;", "Lrl/b$i;", "fetchDropOffLocations", "(Lrl/b;)Law3/i;", "Lcom/expedia/bookings/services/graphql/GraphqlClient;", "Lcom/expedia/cars/common/ReqResponseLoggingManager;", "", "Lna/f;", "requestHeaders$delegate", "Lkotlin/Lazy;", "getRequestHeaders", "()Ljava/util/List;", "getRequestHeaders$annotations", "()V", "requestHeaders", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class CarDropOffSearchNetworkSourceImpl implements CarDropOffSearchNetworkSource {
    public static final int $stable = 8;

    @NotNull
    private final GraphqlClient apolloClient;

    /* renamed from: requestHeaders$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy requestHeaders;

    @NotNull
    private final ReqResponseLoggingManager requestResponseLoggingManager;

    /* compiled from: CarDropOffSearchNetworkSource.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lma/e;", "Lrl/b$i;", ReqResponseLog.KEY_RESPONSE, "", "<anonymous>", "(Lma/e;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.cars.network.dropoffselection.CarDropOffSearchNetworkSourceImpl$fetchDropOffLocations$1", m123675f = "CarDropOffSearchNetworkSource.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.cars.network.dropoffselection.CarDropOffSearchNetworkSourceImpl$fetchDropOffLocations$1 */
    public static final class C138451 extends SuspendLambda implements Function2<C46469e<CarDropOffSearchQuery.Data>, Continuation<? super Unit>, Object> {
        final /* synthetic */ CarDropOffSearchQuery $request;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C138451(CarDropOffSearchQuery c65664b, Continuation<? super C138451> continuation) {
            super(2, continuation);
            this.$request = c65664b;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C138451 c138451 = CarDropOffSearchNetworkSourceImpl.this.new C138451(this.$request, continuation);
            c138451.L$0 = obj;
            return c138451;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            CarDropOffSearchNetworkSourceImpl.this.requestResponseLoggingManager.log(this.$request, (C46469e) this.L$0);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(C46469e<CarDropOffSearchQuery.Data> c46469e, Continuation<? super Unit> continuation) {
            return ((C138451) create(c46469e, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public CarDropOffSearchNetworkSourceImpl(@NotNull GraphqlClient apolloClient, @NotNull ReqResponseLoggingManager requestResponseLoggingManager) {
        Intrinsics.checkNotNullParameter(apolloClient, "apolloClient");
        Intrinsics.checkNotNullParameter(requestResponseLoggingManager, "requestResponseLoggingManager");
        this.apolloClient = apolloClient;
        this.requestResponseLoggingManager = requestResponseLoggingManager;
        this.requestHeaders = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.cars.network.dropoffselection.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CarDropOffSearchNetworkSourceImpl.requestHeaders_delegate$lambda$0();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List requestHeaders_delegate$lambda$0() {
        return C41062e.m123518e(new HttpHeader("x-page-id", APIHeaders.VALUE_X_PAGE_ID_DROP_OFF_HEADER));
    }

    @Override // com.expedia.cars.network.dropoffselection.CarDropOffSearchNetworkSource
    @NotNull
    public InterfaceC5604i<ServerResponse<CarDropOffSearchQuery.Data>> fetchDropOffLocations(@NotNull CarDropOffSearchQuery request) {
        Intrinsics.checkNotNullParameter(request, "request");
        final InterfaceC5604i interfaceC5604iM25669T = C5608k.m25669T(GraphqlClient.DefaultImpls.query$default(this.apolloClient, request, getRequestHeaders(), null, 4, null), new C138451(request, null));
        return new InterfaceC5604i<ServerResponse<CarDropOffSearchQuery.Data>>() { // from class: com.expedia.cars.network.dropoffselection.CarDropOffSearchNetworkSourceImpl$fetchDropOffLocations$$inlined$map$1

            /* compiled from: Emitters.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: com.expedia.cars.network.dropoffselection.CarDropOffSearchNetworkSourceImpl$fetchDropOffLocations$$inlined$map$1$2, reason: invalid class name */
            public static final class AnonymousClass2<T> implements InterfaceC5606j {
                final /* synthetic */ InterfaceC5606j $this_unsafeFlow;

                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "com.expedia.cars.network.dropoffselection.CarDropOffSearchNetworkSourceImpl$fetchDropOffLocations$$inlined$map$1$2", m123675f = "CarDropOffSearchNetworkSource.kt", m123676l = {50}, m123677m = "emit")
                /* renamed from: com.expedia.cars.network.dropoffselection.CarDropOffSearchNetworkSourceImpl$fetchDropOffLocations$$inlined$map$1$2$1, reason: invalid class name */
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
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(InterfaceC5606j interfaceC5606j) {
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
                        boolean r0 = r6 instanceof com.expedia.cars.network.dropoffselection.C13844x752c1207.AnonymousClass2.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r6
                        com.expedia.cars.network.dropoffselection.CarDropOffSearchNetworkSourceImpl$fetchDropOffLocations$$inlined$map$1$2$1 r0 = (com.expedia.cars.network.dropoffselection.C13844x752c1207.AnonymousClass2.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.expedia.cars.network.dropoffselection.CarDropOffSearchNetworkSourceImpl$fetchDropOffLocations$$inlined$map$1$2$1 r0 = new com.expedia.cars.network.dropoffselection.CarDropOffSearchNetworkSourceImpl$fetchDropOffLocations$$inlined$map$1$2$1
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
                        ma.e r5 = (ma.C46469e) r5
                        com.expedia.cars.data.ServerResponse r5 = com.expedia.cars.network.extensions.ExtensionsKt.dataOrThrowExt(r5)
                        r0.label = r3
                        java.lang.Object r4 = r4.emit(r5, r0)
                        if (r4 != r1) goto L45
                        return r1
                    L45:
                        kotlin.Unit r4 = kotlin.Unit.f159932a
                        return r4
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.expedia.cars.network.dropoffselection.C13844x752c1207.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // aw3.InterfaceC5604i
            public Object collect(InterfaceC5606j<? super ServerResponse<CarDropOffSearchQuery.Data>> interfaceC5606j, Continuation continuation) {
                Object objCollect = interfaceC5604iM25669T.collect(new AnonymousClass2(interfaceC5606j), continuation);
                return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
            }
        };
    }

    @NotNull
    public final List<HttpHeader> getRequestHeaders() {
        return (List) this.requestHeaders.getValue();
    }

    public static /* synthetic */ void getRequestHeaders$annotations() {
    }
}
