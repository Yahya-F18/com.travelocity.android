package com.expedia.bookings.nextclick;

import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.apollographql.apollo.exception.ApolloException;
import com.expedia.bookings.extensions.ApolloExtensionsKt;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.bookings.services.graphql.GraphqlClient;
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
import ma.Error;
import org.jetbrains.annotations.NotNull;
import uz2.AbstractC76863d;
import yt.PropertyTypesOffersQuery;

/* compiled from: PropertyTypesOffersRepo.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J9\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\b0\u000f2\b\u0010\t\u001a\u0004\u0018\u00010\b2\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J$\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u000f0\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0096@¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/bookings/nextclick/PropertyTypesOffersRepoImpl;", "Lcom/expedia/bookings/nextclick/PropertyTypesOffersRepo;", "Lcom/expedia/bookings/services/graphql/GraphqlClient;", "apolloClient", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "contextInputProvider", "<init>", "(Lcom/expedia/bookings/services/graphql/GraphqlClient;Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;)V", "Lyt/b$b;", "result", "", "Lma/h0;", "errors", "Lcom/apollographql/apollo/exception/ApolloException;", "exception", "Luz2/d;", "handleResponse", "(Lyt/b$b;Ljava/util/List;Lcom/apollographql/apollo/exception/ApolloException;)Luz2/d;", "", "propertyType", "Law3/i;", "getPropertyTypesOffers", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/expedia/bookings/services/graphql/GraphqlClient;", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class PropertyTypesOffersRepoImpl implements PropertyTypesOffersRepo {
    public static final int $stable = 8;

    @NotNull
    private final GraphqlClient apolloClient;

    @NotNull
    private final BexApiContextInputProvider contextInputProvider;

    /* compiled from: PropertyTypesOffersRepo.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m122960d2 = {"Law3/j;", "Luz2/d;", "Lyt/b$b;", "", "it", "", "<anonymous>", "(Law3/j;Ljava/lang/Throwable;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.nextclick.PropertyTypesOffersRepoImpl$getPropertyTypesOffers$3", m123675f = "PropertyTypesOffersRepo.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.nextclick.PropertyTypesOffersRepoImpl$getPropertyTypesOffers$3 */
    public static final class C120263 extends SuspendLambda implements Function3<InterfaceC5606j<? super AbstractC76863d<? extends PropertyTypesOffersQuery.Data>>, Throwable, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        public C120263(Continuation<? super C120263> continuation) {
            super(3, continuation);
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(InterfaceC5606j<? super AbstractC76863d<PropertyTypesOffersQuery.Data>> interfaceC5606j, Throwable th4, Continuation<? super Unit> continuation) {
            C120263 c120263 = new C120263(continuation);
            c120263.L$0 = th4;
            return c120263.invokeSuspend(Unit.f159932a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            new AbstractC76863d.Error(null, (Throwable) this.L$0, null, null, C41077t.m123590j(), 12, null);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(InterfaceC5606j<? super AbstractC76863d<? extends PropertyTypesOffersQuery.Data>> interfaceC5606j, Throwable th4, Continuation<? super Unit> continuation) {
            return invoke2((InterfaceC5606j<? super AbstractC76863d<PropertyTypesOffersQuery.Data>>) interfaceC5606j, th4, continuation);
        }
    }

    public PropertyTypesOffersRepoImpl(@NotNull GraphqlClient apolloClient, @NotNull BexApiContextInputProvider contextInputProvider) {
        Intrinsics.checkNotNullParameter(apolloClient, "apolloClient");
        Intrinsics.checkNotNullParameter(contextInputProvider, "contextInputProvider");
        this.apolloClient = apolloClient;
        this.contextInputProvider = contextInputProvider;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AbstractC76863d<PropertyTypesOffersQuery.Data> handleResponse(PropertyTypesOffersQuery.Data result, List<Error> errors, ApolloException exception) {
        if (result != null) {
            return result.getPropertyTypesOffers() != null ? new AbstractC76863d.Success(result, false, null, null, C41077t.m123590j(), 14, null) : new AbstractC76863d.Error(null, ApolloExtensionsKt.toIOException(errors), null, null, C41077t.m123590j(), 12, null);
        }
        Throwable iOException = exception;
        if (exception == null) {
            iOException = ApolloExtensionsKt.toIOException(errors);
        }
        return new AbstractC76863d.Error(null, iOException, null, null, C41077t.m123590j(), 12, null);
    }

    @Override // com.expedia.bookings.nextclick.PropertyTypesOffersRepo
    public Object getPropertyTypesOffers(@NotNull String str, @NotNull Continuation<? super InterfaceC5604i<? extends AbstractC76863d<PropertyTypesOffersQuery.Data>>> continuation) {
        final InterfaceC5604i interfaceC5604iQuery$default = GraphqlClient.DefaultImpls.query$default(this.apolloClient, new PropertyTypesOffersQuery(this.contextInputProvider.createContextInput(C41063f.m123527n()), str), null, null, 6, null);
        return C5608k.m25688g(new InterfaceC5604i<AbstractC76863d<? extends PropertyTypesOffersQuery.Data>>() { // from class: com.expedia.bookings.nextclick.PropertyTypesOffersRepoImpl$getPropertyTypesOffers$$inlined$map$1

            /* compiled from: Emitters.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: com.expedia.bookings.nextclick.PropertyTypesOffersRepoImpl$getPropertyTypesOffers$$inlined$map$1$2, reason: invalid class name */
            public static final class AnonymousClass2<T> implements InterfaceC5606j {
                final /* synthetic */ InterfaceC5606j $this_unsafeFlow;
                final /* synthetic */ PropertyTypesOffersRepoImpl this$0;

                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "com.expedia.bookings.nextclick.PropertyTypesOffersRepoImpl$getPropertyTypesOffers$$inlined$map$1$2", m123675f = "PropertyTypesOffersRepo.kt", m123676l = {50}, m123677m = "emit")
                /* renamed from: com.expedia.bookings.nextclick.PropertyTypesOffersRepoImpl$getPropertyTypesOffers$$inlined$map$1$2$1, reason: invalid class name */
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

                public AnonymousClass2(InterfaceC5606j interfaceC5606j, PropertyTypesOffersRepoImpl propertyTypesOffersRepoImpl) {
                    this.$this_unsafeFlow = interfaceC5606j;
                    this.this$0 = propertyTypesOffersRepoImpl;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // aw3.InterfaceC5606j
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation r7) {
                    /*
                        r5 = this;
                        boolean r0 = r7 instanceof com.expedia.bookings.nextclick.C12025x41e16c54.AnonymousClass2.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r7
                        com.expedia.bookings.nextclick.PropertyTypesOffersRepoImpl$getPropertyTypesOffers$$inlined$map$1$2$1 r0 = (com.expedia.bookings.nextclick.C12025x41e16c54.AnonymousClass2.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.expedia.bookings.nextclick.PropertyTypesOffersRepoImpl$getPropertyTypesOffers$$inlined$map$1$2$1 r0 = new com.expedia.bookings.nextclick.PropertyTypesOffersRepoImpl$getPropertyTypesOffers$$inlined$map$1$2$1
                        r0.<init>(r7)
                    L18:
                        java.lang.Object r7 = r0.result
                        java.lang.Object r1 = du3.C23268a.m68194g()
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.m122984b(r7)
                        goto L4f
                    L29:
                        java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                        java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                        r5.<init>(r6)
                        throw r5
                    L31:
                        kotlin.ResultKt.m122984b(r7)
                        aw3.j r7 = r5.$this_unsafeFlow
                        ma.e r6 = (ma.C46469e) r6
                        com.expedia.bookings.nextclick.PropertyTypesOffersRepoImpl r5 = r5.this$0
                        D extends ma.u0$a r2 = r6.data
                        yt.b$b r2 = (yt.PropertyTypesOffersQuery.Data) r2
                        java.util.List<ma.h0> r4 = r6.errors
                        com.apollographql.apollo.exception.ApolloException r6 = r6.exception
                        uz2.d r5 = com.expedia.bookings.nextclick.PropertyTypesOffersRepoImpl.access$handleResponse(r5, r2, r4, r6)
                        r0.label = r3
                        java.lang.Object r5 = r7.emit(r5, r0)
                        if (r5 != r1) goto L4f
                        return r1
                    L4f:
                        kotlin.Unit r5 = kotlin.Unit.f159932a
                        return r5
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.nextclick.C12025x41e16c54.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // aw3.InterfaceC5604i
            public Object collect(InterfaceC5606j<? super AbstractC76863d<? extends PropertyTypesOffersQuery.Data>> interfaceC5606j, Continuation continuation2) {
                Object objCollect = interfaceC5604iQuery$default.collect(new AnonymousClass2(interfaceC5606j, this), continuation2);
                return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
            }
        }, new C120263(null));
    }
}
