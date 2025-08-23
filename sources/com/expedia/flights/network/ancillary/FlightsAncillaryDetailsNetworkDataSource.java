package com.expedia.flights.network.ancillary;

import android.annotation.SuppressLint;
import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.bookings.services.graphql.GraphqlClient;
import com.expedia.bookings.utils.Constants;
import cr.BaggageAncillaryDetailsLoadedQuery;
import du3.C23268a;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41077t;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import na.HttpHeader;
import org.jetbrains.annotations.NotNull;
import p786yr.AndroidSeatMapDetailsLoadedQuery;
import uz2.AbstractC76863d;

/* compiled from: FlightsAncillaryDetailsNetworkDataSource.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ%\u0010\u000f\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\r0\f2\u0006\u0010\u000b\u001a\u00020\nH\u0017¢\u0006\u0004\b\u000f\u0010\u0010J%\u0010\u0013\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\r0\f2\u0006\u0010\u000b\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/flights/network/ancillary/FlightsAncillaryDetailsNetworkDataSource;", "Lcom/expedia/flights/network/ancillary/FlightsAncillaryDetailsNetworkSource;", "Lcom/expedia/bookings/services/graphql/GraphqlClient;", "apolloClient", "<init>", "(Lcom/expedia/bookings/services/graphql/GraphqlClient;)V", "", "Lna/f;", "getHeadersForRateDetails", "()Ljava/util/List;", "Lyr/b;", "query", "Law3/i;", "Luz2/d;", "Lyr/b$c;", "fetchSeatMapDetails", "(Lyr/b;)Law3/i;", "Lcr/b;", "Lcr/b$e;", "fetchBaggageDetails", "(Lcr/b;)Law3/i;", "Lcom/expedia/bookings/services/graphql/GraphqlClient;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class FlightsAncillaryDetailsNetworkDataSource implements FlightsAncillaryDetailsNetworkSource {
    public static final int $stable = 8;

    @NotNull
    private final GraphqlClient apolloClient;

    /* compiled from: FlightsAncillaryDetailsNetworkDataSource.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005*\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m122960d2 = {"Law3/j;", "Luz2/d;", "Lyr/b$c;", "", "it", "", "<anonymous>", "(Law3/j;Ljava/lang/Throwable;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.flights.network.ancillary.FlightsAncillaryDetailsNetworkDataSource$fetchSeatMapDetails$2", m123675f = "FlightsAncillaryDetailsNetworkDataSource.kt", m123676l = {32}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.flights.network.ancillary.FlightsAncillaryDetailsNetworkDataSource$fetchSeatMapDetails$2 */
    public static final class C145682 extends SuspendLambda implements Function3<InterfaceC5606j<? super AbstractC76863d<? extends AndroidSeatMapDetailsLoadedQuery.Data>>, Throwable, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        public C145682(Continuation<? super C145682> continuation) {
            super(3, continuation);
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(InterfaceC5606j<? super AbstractC76863d<AndroidSeatMapDetailsLoadedQuery.Data>> interfaceC5606j, Throwable th4, Continuation<? super Unit> continuation) {
            C145682 c145682 = new C145682(continuation);
            c145682.L$0 = interfaceC5606j;
            c145682.L$1 = th4;
            return c145682.invokeSuspend(Unit.f159932a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5606j interfaceC5606j = (InterfaceC5606j) this.L$0;
                AbstractC76863d.Error error = new AbstractC76863d.Error(null, (Throwable) this.L$1, null, null, C41077t.m123590j(), 12, null);
                this.L$0 = null;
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
        public /* bridge */ /* synthetic */ Object invoke(InterfaceC5606j<? super AbstractC76863d<? extends AndroidSeatMapDetailsLoadedQuery.Data>> interfaceC5606j, Throwable th4, Continuation<? super Unit> continuation) {
            return invoke2((InterfaceC5606j<? super AbstractC76863d<AndroidSeatMapDetailsLoadedQuery.Data>>) interfaceC5606j, th4, continuation);
        }
    }

    public FlightsAncillaryDetailsNetworkDataSource(@NotNull GraphqlClient apolloClient) {
        Intrinsics.checkNotNullParameter(apolloClient, "apolloClient");
        this.apolloClient = apolloClient;
    }

    private final List<HttpHeader> getHeadersForRateDetails() {
        return C41063f.m123530q(new HttpHeader(Constants.SERVICE_HEADER_NAME, "flights"), new HttpHeader("x-page-id", Constants.FLIGHTS_RATE_DETAILS_CALL_PAGE_SITE_HEADER_VALUE));
    }

    @Override // com.expedia.flights.network.ancillary.FlightsAncillaryDetailsNetworkSource
    @NotNull
    public InterfaceC5604i<AbstractC76863d<BaggageAncillaryDetailsLoadedQuery.Data>> fetchBaggageDetails(@NotNull BaggageAncillaryDetailsLoadedQuery query) {
        Intrinsics.checkNotNullParameter(query, "query");
        final InterfaceC5604i interfaceC5604iQuery$default = GraphqlClient.DefaultImpls.query$default(this.apolloClient, query, getHeadersForRateDetails(), null, 4, null);
        return new InterfaceC5604i<AbstractC76863d<? extends BaggageAncillaryDetailsLoadedQuery.Data>>() { // from class: com.expedia.flights.network.ancillary.FlightsAncillaryDetailsNetworkDataSource$fetchBaggageDetails$$inlined$map$1

            /* compiled from: Emitters.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: com.expedia.flights.network.ancillary.FlightsAncillaryDetailsNetworkDataSource$fetchBaggageDetails$$inlined$map$1$2, reason: invalid class name */
            public static final class AnonymousClass2<T> implements InterfaceC5606j {
                final /* synthetic */ InterfaceC5606j $this_unsafeFlow;

                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "com.expedia.flights.network.ancillary.FlightsAncillaryDetailsNetworkDataSource$fetchBaggageDetails$$inlined$map$1$2", m123675f = "FlightsAncillaryDetailsNetworkDataSource.kt", m123676l = {50}, m123677m = "emit")
                /* renamed from: com.expedia.flights.network.ancillary.FlightsAncillaryDetailsNetworkDataSource$fetchBaggageDetails$$inlined$map$1$2$1, reason: invalid class name */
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

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // aw3.InterfaceC5606j
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r14, kotlin.coroutines.Continuation r15) {
                    /*
                        r13 = this;
                        boolean r0 = r15 instanceof com.expedia.flights.network.ancillary.C14566x21bfb7f5.AnonymousClass2.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r15
                        com.expedia.flights.network.ancillary.FlightsAncillaryDetailsNetworkDataSource$fetchBaggageDetails$$inlined$map$1$2$1 r0 = (com.expedia.flights.network.ancillary.C14566x21bfb7f5.AnonymousClass2.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.expedia.flights.network.ancillary.FlightsAncillaryDetailsNetworkDataSource$fetchBaggageDetails$$inlined$map$1$2$1 r0 = new com.expedia.flights.network.ancillary.FlightsAncillaryDetailsNetworkDataSource$fetchBaggageDetails$$inlined$map$1$2$1
                        r0.<init>(r15)
                    L18:
                        java.lang.Object r15 = r0.result
                        java.lang.Object r1 = du3.C23268a.m68194g()
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.m122984b(r15)
                        goto L6e
                    L29:
                        java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
                        java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
                        r13.<init>(r14)
                        throw r13
                    L31:
                        kotlin.ResultKt.m122984b(r15)
                        aw3.j r13 = r13.$this_unsafeFlow
                        ma.e r14 = (ma.C46469e) r14
                        D extends ma.u0$a r15 = r14.data
                        if (r15 == 0) goto L4e
                        uz2.d$c r4 = new uz2.d$c
                        D extends ma.u0$a r5 = r14.data
                        java.util.Map r9 = kotlin.collections.C41077t.m123590j()
                        r10 = 14
                        r11 = 0
                        r6 = 0
                        r7 = 0
                        r8 = 0
                        r4.<init>(r5, r6, r7, r8, r9, r10, r11)
                        goto L65
                    L4e:
                        uz2.d$a r5 = new uz2.d$a
                        java.lang.Throwable r7 = new java.lang.Throwable
                        java.lang.String r14 = "No data received"
                        r7.<init>(r14)
                        java.util.Map r10 = kotlin.collections.C41077t.m123590j()
                        r11 = 12
                        r12 = 0
                        r6 = 0
                        r8 = 0
                        r9 = 0
                        r5.<init>(r6, r7, r8, r9, r10, r11, r12)
                        r4 = r5
                    L65:
                        r0.label = r3
                        java.lang.Object r13 = r13.emit(r4, r0)
                        if (r13 != r1) goto L6e
                        return r1
                    L6e:
                        kotlin.Unit r13 = kotlin.Unit.f159932a
                        return r13
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.expedia.flights.network.ancillary.C14566x21bfb7f5.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // aw3.InterfaceC5604i
            public Object collect(InterfaceC5606j<? super AbstractC76863d<? extends BaggageAncillaryDetailsLoadedQuery.Data>> interfaceC5606j, Continuation continuation) {
                Object objCollect = interfaceC5604iQuery$default.collect(new AnonymousClass2(interfaceC5606j), continuation);
                return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
            }
        };
    }

    @Override // com.expedia.flights.network.ancillary.FlightsAncillaryDetailsNetworkSource
    @SuppressLint({"CheckResult"})
    @NotNull
    public InterfaceC5604i<AbstractC76863d<AndroidSeatMapDetailsLoadedQuery.Data>> fetchSeatMapDetails(@NotNull AndroidSeatMapDetailsLoadedQuery query) {
        Intrinsics.checkNotNullParameter(query, "query");
        final InterfaceC5604i interfaceC5604iQuery$default = GraphqlClient.DefaultImpls.query$default(this.apolloClient, query, getHeadersForRateDetails(), null, 4, null);
        return C5608k.m25688g(new InterfaceC5604i<AbstractC76863d<? extends AndroidSeatMapDetailsLoadedQuery.Data>>() { // from class: com.expedia.flights.network.ancillary.FlightsAncillaryDetailsNetworkDataSource$fetchSeatMapDetails$$inlined$map$1

            /* compiled from: Emitters.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: com.expedia.flights.network.ancillary.FlightsAncillaryDetailsNetworkDataSource$fetchSeatMapDetails$$inlined$map$1$2, reason: invalid class name */
            public static final class AnonymousClass2<T> implements InterfaceC5606j {
                final /* synthetic */ InterfaceC5606j $this_unsafeFlow;

                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "com.expedia.flights.network.ancillary.FlightsAncillaryDetailsNetworkDataSource$fetchSeatMapDetails$$inlined$map$1$2", m123675f = "FlightsAncillaryDetailsNetworkDataSource.kt", m123676l = {50}, m123677m = "emit")
                /* renamed from: com.expedia.flights.network.ancillary.FlightsAncillaryDetailsNetworkDataSource$fetchSeatMapDetails$$inlined$map$1$2$1, reason: invalid class name */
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

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // aw3.InterfaceC5606j
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r14, kotlin.coroutines.Continuation r15) {
                    /*
                        r13 = this;
                        boolean r0 = r15 instanceof com.expedia.flights.network.ancillary.C14567x57c70e8c.AnonymousClass2.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r15
                        com.expedia.flights.network.ancillary.FlightsAncillaryDetailsNetworkDataSource$fetchSeatMapDetails$$inlined$map$1$2$1 r0 = (com.expedia.flights.network.ancillary.C14567x57c70e8c.AnonymousClass2.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.expedia.flights.network.ancillary.FlightsAncillaryDetailsNetworkDataSource$fetchSeatMapDetails$$inlined$map$1$2$1 r0 = new com.expedia.flights.network.ancillary.FlightsAncillaryDetailsNetworkDataSource$fetchSeatMapDetails$$inlined$map$1$2$1
                        r0.<init>(r15)
                    L18:
                        java.lang.Object r15 = r0.result
                        java.lang.Object r1 = du3.C23268a.m68194g()
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.m122984b(r15)
                        goto L6e
                    L29:
                        java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
                        java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
                        r13.<init>(r14)
                        throw r13
                    L31:
                        kotlin.ResultKt.m122984b(r15)
                        aw3.j r13 = r13.$this_unsafeFlow
                        ma.e r14 = (ma.C46469e) r14
                        D extends ma.u0$a r15 = r14.data
                        if (r15 == 0) goto L4e
                        uz2.d$c r4 = new uz2.d$c
                        D extends ma.u0$a r5 = r14.data
                        java.util.Map r9 = kotlin.collections.C41077t.m123590j()
                        r10 = 14
                        r11 = 0
                        r6 = 0
                        r7 = 0
                        r8 = 0
                        r4.<init>(r5, r6, r7, r8, r9, r10, r11)
                        goto L65
                    L4e:
                        uz2.d$a r5 = new uz2.d$a
                        java.lang.Throwable r7 = new java.lang.Throwable
                        java.lang.String r14 = "No data received"
                        r7.<init>(r14)
                        java.util.Map r10 = kotlin.collections.C41077t.m123590j()
                        r11 = 12
                        r12 = 0
                        r6 = 0
                        r8 = 0
                        r9 = 0
                        r5.<init>(r6, r7, r8, r9, r10, r11, r12)
                        r4 = r5
                    L65:
                        r0.label = r3
                        java.lang.Object r13 = r13.emit(r4, r0)
                        if (r13 != r1) goto L6e
                        return r1
                    L6e:
                        kotlin.Unit r13 = kotlin.Unit.f159932a
                        return r13
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.expedia.flights.network.ancillary.C14567x57c70e8c.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // aw3.InterfaceC5604i
            public Object collect(InterfaceC5606j<? super AbstractC76863d<? extends AndroidSeatMapDetailsLoadedQuery.Data>> interfaceC5606j, Continuation continuation) {
                Object objCollect = interfaceC5604iQuery$default.collect(new AnonymousClass2(interfaceC5606j), continuation);
                return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
            }
        }, new C145682(null));
    }
}
