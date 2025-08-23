package com.expedia.bookings.androidcommon.travelStories;

import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.apollographql.apollo.exception.ApolloException;
import com.expedia.bookings.extensions.ApolloExtensionsKt;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.bookings.services.graphql.GraphqlClient;
import du3.C23268a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.C77060f0;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TravelStoryFullScreenVideoData;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41077t;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import ma.Error;
import md0.qc2;
import org.jetbrains.annotations.NotNull;
import p353jl.TravelStoryCarouselQuery;
import p353jl.TravelStoryVlogsQuery;
import uz2.AbstractC76863d;

/* compiled from: TravelStoriesRepo.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J?\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\n0\u000f2\b\u0010\t\u001a\u0004\u0018\u00010\b2\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0018\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u0013H\u0096@¢\u0006\u0004\b\u0015\u0010\u0016J*\u0010\u0019\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\n0\u000f0\u00132\u0006\u0010\u0018\u001a\u00020\u0017H\u0096@¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/travelStories/TravelStoriesRepoImpl;", "Lcom/expedia/bookings/androidcommon/travelStories/TravelStoriesRepo;", "Lcom/expedia/bookings/services/graphql/GraphqlClient;", "apolloClient", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "contextInputProvider", "<init>", "(Lcom/expedia/bookings/services/graphql/GraphqlClient;Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;)V", "Ljl/g$b;", "result", "", "Lma/h0;", "errors", "Lcom/apollographql/apollo/exception/ApolloException;", "exception", "Luz2/d;", "Lv12/o0;", "handleResponse", "(Ljl/g$b;Ljava/util/List;Lcom/apollographql/apollo/exception/ApolloException;)Luz2/d;", "Law3/i;", "Ljl/f$d;", "getTravelStoryCarouselData", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "videoId", "getTravelStoryFullScreenData", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/expedia/bookings/services/graphql/GraphqlClient;", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class TravelStoriesRepoImpl implements TravelStoriesRepo {
    public static final int $stable = 8;

    @NotNull
    private final GraphqlClient apolloClient;

    @NotNull
    private final BexApiContextInputProvider contextInputProvider;

    /* compiled from: TravelStoriesRepo.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"Law3/j;", "Ljl/f$d;", "", "it", "", "<anonymous>", "(Law3/j;Ljava/lang/Throwable;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.androidcommon.travelStories.TravelStoriesRepoImpl$getTravelStoryCarouselData$3", m123675f = "TravelStoriesRepo.kt", m123676l = {40}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.androidcommon.travelStories.TravelStoriesRepoImpl$getTravelStoryCarouselData$3 */
    public static final class C106123 extends SuspendLambda implements Function3<InterfaceC5606j<? super TravelStoryCarouselQuery.Data>, Throwable, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public C106123(Continuation<? super C106123> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(InterfaceC5606j<? super TravelStoryCarouselQuery.Data> interfaceC5606j, Throwable th4, Continuation<? super Unit> continuation) {
            C106123 c106123 = new C106123(continuation);
            c106123.L$0 = interfaceC5606j;
            return c106123.invokeSuspend(Unit.f159932a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5606j interfaceC5606j = (InterfaceC5606j) this.L$0;
                this.label = 1;
                if (interfaceC5606j.emit(null, this) == objM68194g) {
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

    /* compiled from: TravelStoriesRepo.kt */
    @Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006*\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u00010\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, m122960d2 = {"Law3/j;", "Luz2/d;", "", "Lv12/o0;", "", "it", "", "<anonymous>", "(Law3/j;Ljava/lang/Throwable;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.androidcommon.travelStories.TravelStoriesRepoImpl$getTravelStoryFullScreenData$3", m123675f = "TravelStoriesRepo.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.androidcommon.travelStories.TravelStoriesRepoImpl$getTravelStoryFullScreenData$3 */
    public static final class C106133 extends SuspendLambda implements Function3<InterfaceC5606j<? super AbstractC76863d<? extends List<? extends TravelStoryFullScreenVideoData>>>, Throwable, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        public C106133(Continuation<? super C106133> continuation) {
            super(3, continuation);
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(InterfaceC5606j<? super AbstractC76863d<? extends List<TravelStoryFullScreenVideoData>>> interfaceC5606j, Throwable th4, Continuation<? super Unit> continuation) {
            C106133 c106133 = new C106133(continuation);
            c106133.L$0 = th4;
            return c106133.invokeSuspend(Unit.f159932a);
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
        public /* bridge */ /* synthetic */ Object invoke(InterfaceC5606j<? super AbstractC76863d<? extends List<? extends TravelStoryFullScreenVideoData>>> interfaceC5606j, Throwable th4, Continuation<? super Unit> continuation) {
            return invoke2((InterfaceC5606j<? super AbstractC76863d<? extends List<TravelStoryFullScreenVideoData>>>) interfaceC5606j, th4, continuation);
        }
    }

    public TravelStoriesRepoImpl(@NotNull GraphqlClient apolloClient, @NotNull BexApiContextInputProvider contextInputProvider) {
        Intrinsics.checkNotNullParameter(apolloClient, "apolloClient");
        Intrinsics.checkNotNullParameter(contextInputProvider, "contextInputProvider");
        this.apolloClient = apolloClient;
        this.contextInputProvider = contextInputProvider;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AbstractC76863d<List<TravelStoryFullScreenVideoData>> handleResponse(TravelStoryVlogsQuery.Data result, List<Error> errors, ApolloException exception) {
        ArrayList arrayList;
        if (result == null) {
            Throwable iOException = exception;
            if (exception == null) {
                iOException = ApolloExtensionsKt.toIOException(errors);
            }
            return new AbstractC76863d.Error(null, iOException, null, null, C41077t.m123590j(), 12, null);
        }
        List<TravelStoryVlogsQuery.TravelStoryVlog> listM110757a = result.m110757a();
        if (listM110757a == null || listM110757a.isEmpty()) {
            return new AbstractC76863d.Error(null, ApolloExtensionsKt.toIOException(errors), null, null, C41077t.m123590j(), 12, null);
        }
        List<TravelStoryVlogsQuery.TravelStoryVlog> listM110757a2 = result.m110757a();
        if (listM110757a2 != null) {
            List<TravelStoryVlogsQuery.TravelStoryVlog> list = listM110757a2;
            arrayList = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(C77060f0.m241757c(((TravelStoryVlogsQuery.TravelStoryVlog) it.next()).getTravelStoryVlogFragment()));
            }
        } else {
            arrayList = null;
        }
        ArrayList arrayList2 = arrayList;
        return (arrayList2 == null || arrayList2.isEmpty()) ? new AbstractC76863d.Error(null, ApolloExtensionsKt.toIOException(errors), null, null, C41077t.m123590j(), 12, null) : new AbstractC76863d.Success(arrayList2, false, null, null, C41077t.m123590j(), 14, null);
    }

    @Override // com.expedia.bookings.androidcommon.travelStories.TravelStoriesRepo
    public Object getTravelStoryCarouselData(@NotNull Continuation<? super InterfaceC5604i<TravelStoryCarouselQuery.Data>> continuation) {
        final InterfaceC5604i interfaceC5604iQuery$default = GraphqlClient.DefaultImpls.query$default(this.apolloClient, new TravelStoryCarouselQuery(this.contextInputProvider.createContextInput(C41063f.m123527n()), AbstractC46506w0.INSTANCE.m146518b(qc2.f198315h)), null, null, 6, null);
        return C5608k.m25688g(new InterfaceC5604i<TravelStoryCarouselQuery.Data>() { // from class: com.expedia.bookings.androidcommon.travelStories.TravelStoriesRepoImpl$getTravelStoryCarouselData$$inlined$map$1

            /* compiled from: Emitters.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: com.expedia.bookings.androidcommon.travelStories.TravelStoriesRepoImpl$getTravelStoryCarouselData$$inlined$map$1$2 */
            public static final class C106102<T> implements InterfaceC5606j {
                final /* synthetic */ InterfaceC5606j $this_unsafeFlow;

                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "com.expedia.bookings.androidcommon.travelStories.TravelStoriesRepoImpl$getTravelStoryCarouselData$$inlined$map$1$2", m123675f = "TravelStoriesRepo.kt", m123676l = {50}, m123677m = "emit")
                /* renamed from: com.expedia.bookings.androidcommon.travelStories.TravelStoriesRepoImpl$getTravelStoryCarouselData$$inlined$map$1$2$1, reason: invalid class name */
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
                        return C106102.this.emit(null, this);
                    }
                }

                public C106102(InterfaceC5606j interfaceC5606j) {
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
                        boolean r0 = r6 instanceof com.expedia.bookings.androidcommon.travelStories.TravelStoriesRepoImpl$getTravelStoryCarouselData$$inlined$map$1.C106102.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r6
                        com.expedia.bookings.androidcommon.travelStories.TravelStoriesRepoImpl$getTravelStoryCarouselData$$inlined$map$1$2$1 r0 = (com.expedia.bookings.androidcommon.travelStories.TravelStoriesRepoImpl$getTravelStoryCarouselData$$inlined$map$1.C106102.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.expedia.bookings.androidcommon.travelStories.TravelStoriesRepoImpl$getTravelStoryCarouselData$$inlined$map$1$2$1 r0 = new com.expedia.bookings.androidcommon.travelStories.TravelStoriesRepoImpl$getTravelStoryCarouselData$$inlined$map$1$2$1
                        r0.<init>(r6)
                    L18:
                        java.lang.Object r6 = r0.result
                        java.lang.Object r1 = du3.C23268a.m68194g()
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.m122984b(r6)
                        goto L43
                    L29:
                        java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                        java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                        r4.<init>(r5)
                        throw r4
                    L31:
                        kotlin.ResultKt.m122984b(r6)
                        aw3.j r4 = r4.$this_unsafeFlow
                        ma.e r5 = (ma.C46469e) r5
                        D extends ma.u0$a r5 = r5.data
                        r0.label = r3
                        java.lang.Object r4 = r4.emit(r5, r0)
                        if (r4 != r1) goto L43
                        return r1
                    L43:
                        kotlin.Unit r4 = kotlin.Unit.f159932a
                        return r4
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.androidcommon.travelStories.TravelStoriesRepoImpl$getTravelStoryCarouselData$$inlined$map$1.C106102.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // aw3.InterfaceC5604i
            public Object collect(InterfaceC5606j<? super TravelStoryCarouselQuery.Data> interfaceC5606j, Continuation continuation2) {
                Object objCollect = interfaceC5604iQuery$default.collect(new C106102(interfaceC5606j), continuation2);
                return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
            }
        }, new C106123(null));
    }

    @Override // com.expedia.bookings.androidcommon.travelStories.TravelStoriesRepo
    public Object getTravelStoryFullScreenData(@NotNull String str, @NotNull Continuation<? super InterfaceC5604i<? extends AbstractC76863d<? extends List<TravelStoryFullScreenVideoData>>>> continuation) {
        final InterfaceC5604i interfaceC5604iQuery$default = GraphqlClient.DefaultImpls.query$default(this.apolloClient, new TravelStoryVlogsQuery(this.contextInputProvider.createContextInput(C41063f.m123527n()), str), null, null, 6, null);
        return C5608k.m25688g(new InterfaceC5604i<AbstractC76863d<? extends List<? extends TravelStoryFullScreenVideoData>>>() { // from class: com.expedia.bookings.androidcommon.travelStories.TravelStoriesRepoImpl$getTravelStoryFullScreenData$$inlined$map$1

            /* compiled from: Emitters.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: com.expedia.bookings.androidcommon.travelStories.TravelStoriesRepoImpl$getTravelStoryFullScreenData$$inlined$map$1$2, reason: invalid class name */
            public static final class AnonymousClass2<T> implements InterfaceC5606j {
                final /* synthetic */ InterfaceC5606j $this_unsafeFlow;
                final /* synthetic */ TravelStoriesRepoImpl this$0;

                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "com.expedia.bookings.androidcommon.travelStories.TravelStoriesRepoImpl$getTravelStoryFullScreenData$$inlined$map$1$2", m123675f = "TravelStoriesRepo.kt", m123676l = {50}, m123677m = "emit")
                /* renamed from: com.expedia.bookings.androidcommon.travelStories.TravelStoriesRepoImpl$getTravelStoryFullScreenData$$inlined$map$1$2$1, reason: invalid class name */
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

                public AnonymousClass2(InterfaceC5606j interfaceC5606j, TravelStoriesRepoImpl travelStoriesRepoImpl) {
                    this.$this_unsafeFlow = interfaceC5606j;
                    this.this$0 = travelStoriesRepoImpl;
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
                        boolean r0 = r7 instanceof com.expedia.bookings.androidcommon.travelStories.C10611xacfbde4d.AnonymousClass2.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r7
                        com.expedia.bookings.androidcommon.travelStories.TravelStoriesRepoImpl$getTravelStoryFullScreenData$$inlined$map$1$2$1 r0 = (com.expedia.bookings.androidcommon.travelStories.C10611xacfbde4d.AnonymousClass2.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.expedia.bookings.androidcommon.travelStories.TravelStoriesRepoImpl$getTravelStoryFullScreenData$$inlined$map$1$2$1 r0 = new com.expedia.bookings.androidcommon.travelStories.TravelStoriesRepoImpl$getTravelStoryFullScreenData$$inlined$map$1$2$1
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
                        com.expedia.bookings.androidcommon.travelStories.TravelStoriesRepoImpl r5 = r5.this$0
                        D extends ma.u0$a r2 = r6.data
                        jl.g$b r2 = (p353jl.TravelStoryVlogsQuery.Data) r2
                        java.util.List<ma.h0> r4 = r6.errors
                        com.apollographql.apollo.exception.ApolloException r6 = r6.exception
                        uz2.d r5 = com.expedia.bookings.androidcommon.travelStories.TravelStoriesRepoImpl.access$handleResponse(r5, r2, r4, r6)
                        r0.label = r3
                        java.lang.Object r5 = r7.emit(r5, r0)
                        if (r5 != r1) goto L4f
                        return r1
                    L4f:
                        kotlin.Unit r5 = kotlin.Unit.f159932a
                        return r5
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.androidcommon.travelStories.C10611xacfbde4d.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // aw3.InterfaceC5604i
            public Object collect(InterfaceC5606j<? super AbstractC76863d<? extends List<? extends TravelStoryFullScreenVideoData>>> interfaceC5606j, Continuation continuation2) {
                Object objCollect = interfaceC5604iQuery$default.collect(new AnonymousClass2(interfaceC5606j, this), continuation2);
                return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
            }
        }, new C106133(null));
    }
}
