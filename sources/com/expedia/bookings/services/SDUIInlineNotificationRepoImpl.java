package com.expedia.bookings.services;

import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.bookings.data.sdui.SDUIInlineNotification;
import com.expedia.bookings.data.sdui.SDUIInlineNotificationFactory;
import com.expedia.bookings.data.sdui.SDUIInlineNotificationQueryParams;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.cars.utils.Navigation;
import du3.C23268a;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.C46469e;
import org.jetbrains.annotations.NotNull;
import p809zf.InlineNotificationQuery;

/* compiled from: SDUIInlineNotificationRepo.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J%\u0010\r\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000b0\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0010R\"\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\f0\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/bookings/services/SDUIInlineNotificationRepoImpl;", "Lcom/expedia/bookings/services/SDUIInlineNotificationRepo;", "Lcom/expedia/bookings/services/InlineNotificationRemoteDataSource;", "remoteDataSource", "Lcom/expedia/bookings/data/sdui/SDUIInlineNotificationFactory;", "notificationFactory", "<init>", "(Lcom/expedia/bookings/services/InlineNotificationRemoteDataSource;Lcom/expedia/bookings/data/sdui/SDUIInlineNotificationFactory;)V", "Lcom/expedia/bookings/data/sdui/SDUIInlineNotificationQueryParams;", Navigation.CAR_SEARCH_PARAMS, "Law3/i;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "Lcom/expedia/bookings/data/sdui/SDUIInlineNotification;", "inlineNotification", "(Lcom/expedia/bookings/data/sdui/SDUIInlineNotificationQueryParams;)Law3/i;", "Lcom/expedia/bookings/services/InlineNotificationRemoteDataSource;", "Lcom/expedia/bookings/data/sdui/SDUIInlineNotificationFactory;", "", "cache", "Ljava/util/Map;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class SDUIInlineNotificationRepoImpl implements SDUIInlineNotificationRepo {

    @NotNull
    private final Map<SDUIInlineNotificationQueryParams, SDUIInlineNotification> cache;

    @NotNull
    private final SDUIInlineNotificationFactory notificationFactory;

    @NotNull
    private final InlineNotificationRemoteDataSource remoteDataSource;

    /* compiled from: SDUIInlineNotificationRepo.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005*\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m122960d2 = {"Law3/j;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "Lcom/expedia/bookings/data/sdui/SDUIInlineNotification;", "", "it", "", "<anonymous>", "(Law3/j;Ljava/lang/Throwable;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.services.SDUIInlineNotificationRepoImpl$inlineNotification$2", m123675f = "SDUIInlineNotificationRepo.kt", m123676l = {50}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.services.SDUIInlineNotificationRepoImpl$inlineNotification$2 */
    public static final class C125162 extends SuspendLambda implements Function3<InterfaceC5606j<? super EGResult<? extends SDUIInlineNotification>>, Throwable, Continuation<? super Unit>, Object> {
        final /* synthetic */ SDUIInlineNotificationQueryParams $params;
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C125162(SDUIInlineNotificationQueryParams sDUIInlineNotificationQueryParams, Continuation<? super C125162> continuation) {
            super(3, continuation);
            this.$params = sDUIInlineNotificationQueryParams;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(InterfaceC5606j<? super EGResult<SDUIInlineNotification>> interfaceC5606j, Throwable th4, Continuation<? super Unit> continuation) {
            C125162 c125162 = SDUIInlineNotificationRepoImpl.this.new C125162(this.$params, continuation);
            c125162.L$0 = interfaceC5606j;
            c125162.L$1 = th4;
            return c125162.invokeSuspend(Unit.f159932a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5606j interfaceC5606j = (InterfaceC5606j) this.L$0;
                Throwable th4 = (Throwable) this.L$1;
                SDUIInlineNotificationRepoImpl.this.cache.put(this.$params, null);
                EGResult.Error error = new EGResult.Error(null, th4);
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
        public /* bridge */ /* synthetic */ Object invoke(InterfaceC5606j<? super EGResult<? extends SDUIInlineNotification>> interfaceC5606j, Throwable th4, Continuation<? super Unit> continuation) {
            return invoke2((InterfaceC5606j<? super EGResult<SDUIInlineNotification>>) interfaceC5606j, th4, continuation);
        }
    }

    /* compiled from: SDUIInlineNotificationRepo.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Law3/j;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "Lcom/expedia/bookings/data/sdui/SDUIInlineNotification;", "", "<anonymous>", "(Law3/j;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.services.SDUIInlineNotificationRepoImpl$inlineNotification$3", m123675f = "SDUIInlineNotificationRepo.kt", m123676l = {52}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.services.SDUIInlineNotificationRepoImpl$inlineNotification$3 */
    public static final class C125173 extends SuspendLambda implements Function2<InterfaceC5606j<? super EGResult<? extends SDUIInlineNotification>>, Continuation<? super Unit>, Object> {
        final /* synthetic */ SDUIInlineNotification $cached;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C125173(SDUIInlineNotification sDUIInlineNotification, Continuation<? super C125173> continuation) {
            super(2, continuation);
            this.$cached = sDUIInlineNotification;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C125173 c125173 = new C125173(this.$cached, continuation);
            c125173.L$0 = obj;
            return c125173;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(InterfaceC5606j<? super EGResult<SDUIInlineNotification>> interfaceC5606j, Continuation<? super Unit> continuation) {
            return ((C125173) create(interfaceC5606j, continuation)).invokeSuspend(Unit.f159932a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5606j interfaceC5606j = (InterfaceC5606j) this.L$0;
                EGResult.Loading loading = new EGResult.Loading(this.$cached);
                this.label = 1;
                if (interfaceC5606j.emit(loading, this) == objM68194g) {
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

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(InterfaceC5606j<? super EGResult<? extends SDUIInlineNotification>> interfaceC5606j, Continuation<? super Unit> continuation) {
            return invoke2((InterfaceC5606j<? super EGResult<SDUIInlineNotification>>) interfaceC5606j, continuation);
        }
    }

    public SDUIInlineNotificationRepoImpl(@NotNull InlineNotificationRemoteDataSource remoteDataSource, @NotNull SDUIInlineNotificationFactory notificationFactory) {
        Intrinsics.checkNotNullParameter(remoteDataSource, "remoteDataSource");
        Intrinsics.checkNotNullParameter(notificationFactory, "notificationFactory");
        this.remoteDataSource = remoteDataSource;
        this.notificationFactory = notificationFactory;
        this.cache = new LinkedHashMap();
    }

    @Override // com.expedia.bookings.services.SDUIInlineNotificationRepo
    @NotNull
    public InterfaceC5604i<EGResult<SDUIInlineNotification>> inlineNotification(@NotNull final SDUIInlineNotificationQueryParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        SDUIInlineNotification sDUIInlineNotification = this.cache.get(params);
        final InterfaceC5604i<C46469e<InlineNotificationQuery.Data>> interfaceC5604iInlineNotification = this.remoteDataSource.inlineNotification(params.getFunnelLocation(), params.getLob(), params.getNotificationLocation(), params.getContext(), params.getOptionalPageId());
        return C5608k.m25671V(C5608k.m25688g(new InterfaceC5604i<EGResult<? extends SDUIInlineNotification>>() { // from class: com.expedia.bookings.services.SDUIInlineNotificationRepoImpl$inlineNotification$$inlined$map$1

            /* compiled from: Emitters.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: com.expedia.bookings.services.SDUIInlineNotificationRepoImpl$inlineNotification$$inlined$map$1$2 */
            public static final class C125152<T> implements InterfaceC5606j {
                final /* synthetic */ SDUIInlineNotificationQueryParams $params$inlined;
                final /* synthetic */ InterfaceC5606j $this_unsafeFlow;
                final /* synthetic */ SDUIInlineNotificationRepoImpl this$0;

                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "com.expedia.bookings.services.SDUIInlineNotificationRepoImpl$inlineNotification$$inlined$map$1$2", m123675f = "SDUIInlineNotificationRepo.kt", m123676l = {50}, m123677m = "emit")
                /* renamed from: com.expedia.bookings.services.SDUIInlineNotificationRepoImpl$inlineNotification$$inlined$map$1$2$1, reason: invalid class name */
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
                        return C125152.this.emit(null, this);
                    }
                }

                public C125152(InterfaceC5606j interfaceC5606j, SDUIInlineNotificationRepoImpl sDUIInlineNotificationRepoImpl, SDUIInlineNotificationQueryParams sDUIInlineNotificationQueryParams) {
                    this.$this_unsafeFlow = interfaceC5606j;
                    this.this$0 = sDUIInlineNotificationRepoImpl;
                    this.$params$inlined = sDUIInlineNotificationQueryParams;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // aw3.InterfaceC5606j
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r7, kotlin.coroutines.Continuation r8) {
                    /*
                        r6 = this;
                        boolean r0 = r8 instanceof com.expedia.bookings.services.SDUIInlineNotificationRepoImpl$inlineNotification$$inlined$map$1.C125152.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r8
                        com.expedia.bookings.services.SDUIInlineNotificationRepoImpl$inlineNotification$$inlined$map$1$2$1 r0 = (com.expedia.bookings.services.SDUIInlineNotificationRepoImpl$inlineNotification$$inlined$map$1.C125152.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.expedia.bookings.services.SDUIInlineNotificationRepoImpl$inlineNotification$$inlined$map$1$2$1 r0 = new com.expedia.bookings.services.SDUIInlineNotificationRepoImpl$inlineNotification$$inlined$map$1$2$1
                        r0.<init>(r8)
                    L18:
                        java.lang.Object r8 = r0.result
                        java.lang.Object r1 = du3.C23268a.m68194g()
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L32
                        if (r2 != r3) goto L2a
                        kotlin.ResultKt.m122984b(r8)
                        goto L9b
                    L2a:
                        java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                        java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                        r6.<init>(r7)
                        throw r6
                    L32:
                        kotlin.ResultKt.m122984b(r8)
                        aw3.j r8 = r6.$this_unsafeFlow
                        ma.e r7 = (ma.C46469e) r7
                        D extends ma.u0$a r2 = r7.data
                        zf.a$b r2 = (p809zf.InlineNotificationQuery.Data) r2
                        r4 = 0
                        if (r2 == 0) goto L57
                        zf.a$d r2 = r2.getNotification()
                        if (r2 == 0) goto L57
                        zf.a$c r2 = r2.getInlineNotification()
                        if (r2 == 0) goto L57
                        com.expedia.bookings.services.SDUIInlineNotificationRepoImpl r5 = r6.this$0
                        com.expedia.bookings.data.sdui.SDUIInlineNotificationFactory r5 = com.expedia.bookings.services.SDUIInlineNotificationRepoImpl.access$getNotificationFactory$p(r5)
                        com.expedia.bookings.data.sdui.SDUIInlineNotification r2 = r5.create(r2)
                        goto L58
                    L57:
                        r2 = r4
                    L58:
                        if (r2 != 0) goto L82
                        boolean r5 = r7.m146408a()
                        if (r5 != 0) goto L66
                        boolean r5 = com.expedia.util.ApolloResponseExtensionsKt.hasApolloException(r7)
                        if (r5 == 0) goto L82
                    L66:
                        com.expedia.bookings.services.SDUIInlineNotificationRepoImpl r2 = r6.this$0
                        java.util.Map r2 = com.expedia.bookings.services.SDUIInlineNotificationRepoImpl.access$getCache$p(r2)
                        com.expedia.bookings.data.sdui.SDUIInlineNotificationQueryParams r6 = r6.$params$inlined
                        r2.put(r6, r4)
                        com.expedia.bookings.platformfeatures.result.EGResult$Error r6 = new com.expedia.bookings.platformfeatures.result.EGResult$Error
                        com.apollographql.apollo.exception.ApolloException r2 = r7.exception
                        if (r2 == 0) goto L78
                        goto L7e
                    L78:
                        java.util.List<ma.h0> r7 = r7.errors
                        java.io.IOException r2 = com.expedia.bookings.extensions.ApolloExtensionsKt.toIOException(r7)
                    L7e:
                        r6.<init>(r4, r2)
                        goto L92
                    L82:
                        com.expedia.bookings.services.SDUIInlineNotificationRepoImpl r7 = r6.this$0
                        java.util.Map r7 = com.expedia.bookings.services.SDUIInlineNotificationRepoImpl.access$getCache$p(r7)
                        com.expedia.bookings.data.sdui.SDUIInlineNotificationQueryParams r6 = r6.$params$inlined
                        r7.put(r6, r2)
                        com.expedia.bookings.platformfeatures.result.EGResult$Success r6 = new com.expedia.bookings.platformfeatures.result.EGResult$Success
                        r6.<init>(r2)
                    L92:
                        r0.label = r3
                        java.lang.Object r6 = r8.emit(r6, r0)
                        if (r6 != r1) goto L9b
                        return r1
                    L9b:
                        kotlin.Unit r6 = kotlin.Unit.f159932a
                        return r6
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.services.SDUIInlineNotificationRepoImpl$inlineNotification$$inlined$map$1.C125152.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // aw3.InterfaceC5604i
            public Object collect(InterfaceC5606j<? super EGResult<? extends SDUIInlineNotification>> interfaceC5606j, Continuation continuation) {
                Object objCollect = interfaceC5604iInlineNotification.collect(new C125152(interfaceC5606j, this, params), continuation);
                return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
            }
        }, new C125162(params, null)), new C125173(sDUIInlineNotification, null));
    }
}
