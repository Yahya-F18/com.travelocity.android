package com.expedia.cars.network.search;

import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.account.presenter.Presenter;
import com.expedia.analytics.clickstream.ClickstreamConstants;
import com.expedia.bookings.services.graphql.GraphqlClient;
import com.expedia.cars.common.ReqResponseLoggingManager;
import com.expedia.cars.utils.ReqResponseLog;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41077t;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import uz2.AbstractC76863d;
import x20.BrandResultsListingCarsAdQuery;

/* compiled from: CarBRLNetworkDataSource.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J%\u0010\r\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000b0\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/cars/network/search/CarBRLNetworkDataSourceImpl;", "Lcom/expedia/cars/network/search/CarBRLNetworkDataSource;", "Lcom/expedia/bookings/services/graphql/GraphqlClient;", "apolloClient", "Lcom/expedia/cars/common/ReqResponseLoggingManager;", "reqResponseLoggingManager", "<init>", "(Lcom/expedia/bookings/services/graphql/GraphqlClient;Lcom/expedia/cars/common/ReqResponseLoggingManager;)V", "Lx20/b;", ReqResponseLog.KEY_REQUEST, "Law3/i;", "Luz2/d;", "Lx20/b$c;", ClickstreamConstants.SEARCH_CATEGORY, "(Lx20/b;)Law3/i;", "Lcom/expedia/bookings/services/graphql/GraphqlClient;", "Lcom/expedia/cars/common/ReqResponseLoggingManager;", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class CarBRLNetworkDataSourceImpl implements CarBRLNetworkDataSource {
    public static final int $stable = 8;

    @NotNull
    private final GraphqlClient apolloClient;

    @NotNull
    private final ReqResponseLoggingManager reqResponseLoggingManager;

    /* compiled from: CarBRLNetworkDataSource.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Law3/j;", "Luz2/d;", "Lx20/b$c;", "", "<anonymous>", "(Law3/j;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.cars.network.search.CarBRLNetworkDataSourceImpl$search$1", m123675f = "CarBRLNetworkDataSource.kt", m123676l = {24, 39}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: com.expedia.cars.network.search.CarBRLNetworkDataSourceImpl$search$1 */
    public static final class C138491 extends SuspendLambda implements Function2<InterfaceC5606j<? super AbstractC76863d<? extends BrandResultsListingCarsAdQuery.Data>>, Continuation<? super Unit>, Object> {
        final /* synthetic */ BrandResultsListingCarsAdQuery $request;
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: CarBRLNetworkDataSource.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005*\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m122960d2 = {"Law3/j;", "Luz2/d;", "Lx20/b$c;", "", "it", "", "<anonymous>", "(Law3/j;Ljava/lang/Throwable;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.expedia.cars.network.search.CarBRLNetworkDataSourceImpl$search$1$2", m123675f = "CarBRLNetworkDataSource.kt", m123676l = {Presenter.FLAG_SKIP_ANIMATION_TIME}, m123677m = "invokeSuspend")
        /* renamed from: com.expedia.cars.network.search.CarBRLNetworkDataSourceImpl$search$1$2, reason: invalid class name */
        public static final class AnonymousClass2 extends SuspendLambda implements Function3<InterfaceC5606j<? super AbstractC76863d<? extends BrandResultsListingCarsAdQuery.Data>>, Throwable, Continuation<? super Unit>, Object> {
            private /* synthetic */ Object L$0;
            int label;

            public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
                super(3, continuation);
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(InterfaceC5606j<? super AbstractC76863d<BrandResultsListingCarsAdQuery.Data>> interfaceC5606j, Throwable th4, Continuation<? super Unit> continuation) {
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(continuation);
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
                    AbstractC76863d.Error error = new AbstractC76863d.Error(null, new Throwable("No data received"), null, null, C41077t.m123590j(), 12, null);
                    this.label = 1;
                    if (interfaceC5606j.emit(error, this) == objM68194g) {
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

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(InterfaceC5606j<? super AbstractC76863d<? extends BrandResultsListingCarsAdQuery.Data>> interfaceC5606j, Throwable th4, Continuation<? super Unit> continuation) {
                return invoke2((InterfaceC5606j<? super AbstractC76863d<BrandResultsListingCarsAdQuery.Data>>) interfaceC5606j, th4, continuation);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C138491(BrandResultsListingCarsAdQuery brandResultsListingCarsAdQuery, Continuation<? super C138491> continuation) {
            super(2, continuation);
            this.$request = brandResultsListingCarsAdQuery;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C138491 c138491 = CarBRLNetworkDataSourceImpl.this.new C138491(this.$request, continuation);
            c138491.L$0 = obj;
            return c138491;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(InterfaceC5606j<? super AbstractC76863d<BrandResultsListingCarsAdQuery.Data>> interfaceC5606j, Continuation<? super Unit> continuation) {
            return ((C138491) create(interfaceC5606j, continuation)).invokeSuspend(Unit.f159932a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x006a, code lost:
        
            if (r12.collect(r2, r11) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                r11 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r11.label
                r2 = 1
                r3 = 2
                r4 = 0
                if (r1 == 0) goto L23
                if (r1 == r2) goto L1b
                if (r1 != r3) goto L13
                kotlin.ResultKt.m122984b(r12)
                goto L6d
            L13:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r12)
                throw r11
            L1b:
                java.lang.Object r1 = r11.L$0
                aw3.j r1 = (aw3.InterfaceC5606j) r1
                kotlin.ResultKt.m122984b(r12)
                goto L3b
            L23:
                kotlin.ResultKt.m122984b(r12)
                java.lang.Object r12 = r11.L$0
                r1 = r12
                aw3.j r1 = (aw3.InterfaceC5606j) r1
                uz2.d$b r12 = new uz2.d$b
                r12.<init>(r4, r4, r3, r4)
                r11.L$0 = r1
                r11.label = r2
                java.lang.Object r12 = r1.emit(r12, r11)
                if (r12 != r0) goto L3b
                goto L6c
            L3b:
                com.expedia.cars.network.search.CarBRLNetworkDataSourceImpl r12 = com.expedia.cars.network.search.CarBRLNetworkDataSourceImpl.this
                com.expedia.bookings.services.graphql.GraphqlClient r5 = com.expedia.cars.network.search.CarBRLNetworkDataSourceImpl.access$getApolloClient$p(r12)
                x20.b r6 = r11.$request
                r9 = 6
                r10 = 0
                r7 = 0
                r8 = 0
                aw3.i r12 = com.expedia.bookings.services.graphql.GraphqlClient.DefaultImpls.query$default(r5, r6, r7, r8, r9, r10)
                com.expedia.cars.network.search.CarBRLNetworkDataSourceImpl r2 = com.expedia.cars.network.search.CarBRLNetworkDataSourceImpl.this
                x20.b r5 = r11.$request
                com.expedia.cars.network.search.CarBRLNetworkDataSourceImpl$search$1$invokeSuspend$$inlined$map$1 r6 = new com.expedia.cars.network.search.CarBRLNetworkDataSourceImpl$search$1$invokeSuspend$$inlined$map$1
                r6.<init>()
                com.expedia.cars.network.search.CarBRLNetworkDataSourceImpl$search$1$2 r12 = new com.expedia.cars.network.search.CarBRLNetworkDataSourceImpl$search$1$2
                r12.<init>(r4)
                aw3.i r12 = aw3.C5608k.m25688g(r6, r12)
                com.expedia.cars.network.search.CarBRLNetworkDataSourceImpl$search$1$3 r2 = new com.expedia.cars.network.search.CarBRLNetworkDataSourceImpl$search$1$3
                r2.<init>()
                r11.L$0 = r4
                r11.label = r3
                java.lang.Object r11 = r12.collect(r2, r11)
                if (r11 != r0) goto L6d
            L6c:
                return r0
            L6d:
                kotlin.Unit r11 = kotlin.Unit.f159932a
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: com.expedia.cars.network.search.CarBRLNetworkDataSourceImpl.C138491.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(InterfaceC5606j<? super AbstractC76863d<? extends BrandResultsListingCarsAdQuery.Data>> interfaceC5606j, Continuation<? super Unit> continuation) {
            return invoke2((InterfaceC5606j<? super AbstractC76863d<BrandResultsListingCarsAdQuery.Data>>) interfaceC5606j, continuation);
        }
    }

    public CarBRLNetworkDataSourceImpl(@NotNull GraphqlClient apolloClient, @NotNull ReqResponseLoggingManager reqResponseLoggingManager) {
        Intrinsics.checkNotNullParameter(apolloClient, "apolloClient");
        Intrinsics.checkNotNullParameter(reqResponseLoggingManager, "reqResponseLoggingManager");
        this.apolloClient = apolloClient;
        this.reqResponseLoggingManager = reqResponseLoggingManager;
    }

    @Override // com.expedia.cars.network.search.CarBRLNetworkDataSource
    @NotNull
    public InterfaceC5604i<AbstractC76863d<BrandResultsListingCarsAdQuery.Data>> search(@NotNull BrandResultsListingCarsAdQuery request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return C5608k.m25659J(new C138491(request, null));
    }
}
