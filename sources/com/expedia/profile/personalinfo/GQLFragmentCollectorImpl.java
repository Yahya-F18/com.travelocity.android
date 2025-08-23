package com.expedia.profile.personalinfo;

import aw3.InterfaceC5597e0;
import aw3.InterfaceC5604i;
import com.expedia.bookings.androidcommon.utils.coroutines.CoroutineHelper;
import com.expedia.bookings.data.sdui.element.SDUIElement;
import com.expedia.bookings.data.sdui.transformer.FragmentsToElementsResolver;
import com.expedia.bookings.data.sdui.transformer.SDUIElementConsumer;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.profile.utils.ProfileErrorHandler;
import com.expedia.profile.utils.ScreenLoaderFlowProvider;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import xv3.AbstractC84087k0;
import xv3.C84086k;
import xv3.InterfaceC84046b2;
import xv3.InterfaceC84103o0;

/* compiled from: GQLFragmentCollector.kt */
@Metadata(m122959d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001BE\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\b\u0001\u0010\u000b\u001a\u00020\n\u0012\b\b\u0001\u0010\f\u001a\u00020\n\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0018\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0082@¢\u0006\u0004\b\u0014\u0010\u0015J9\u0010\u001c\u001a\u00020\u00132(\u0010\u001b\u001a$\b\u0001\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00190\u00180\u0017\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u0016H\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001fR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010 R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010!R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\"R\u0014\u0010\f\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\"R\u0018\u0010$\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020'0&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006*"}, m122960d2 = {"Lcom/expedia/profile/personalinfo/GQLFragmentCollectorImpl;", "Lcom/expedia/profile/personalinfo/GQLFragmentCollector;", "Lcom/expedia/bookings/data/sdui/transformer/SDUIElementConsumer;", "elementConsumer", "Lcom/expedia/bookings/data/sdui/transformer/FragmentsToElementsResolver;", "transformer", "Lcom/expedia/profile/utils/ProfileErrorHandler;", "errorHandler", "Lcom/expedia/bookings/androidcommon/utils/coroutines/CoroutineHelper;", "coroutineHelper", "Lxv3/k0;", "ioCoroutineDispatcher", "mainCoroutineDispatcher", "Lcom/expedia/profile/utils/ScreenLoaderFlowProvider;", "loaderFlowProvider", "<init>", "(Lcom/expedia/bookings/data/sdui/transformer/SDUIElementConsumer;Lcom/expedia/bookings/data/sdui/transformer/FragmentsToElementsResolver;Lcom/expedia/profile/utils/ProfileErrorHandler;Lcom/expedia/bookings/androidcommon/utils/coroutines/CoroutineHelper;Lxv3/k0;Lxv3/k0;Lcom/expedia/profile/utils/ScreenLoaderFlowProvider;)V", "Lma/m0;", "fragment", "", "transformFragment", "(Lma/m0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "Law3/i;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "", "call", "collect", "(Lkotlin/jvm/functions/Function1;)V", "Lcom/expedia/bookings/data/sdui/transformer/SDUIElementConsumer;", "Lcom/expedia/bookings/data/sdui/transformer/FragmentsToElementsResolver;", "Lcom/expedia/profile/utils/ProfileErrorHandler;", "Lcom/expedia/bookings/androidcommon/utils/coroutines/CoroutineHelper;", "Lxv3/k0;", "Lxv3/b2;", "currentJob", "Lxv3/b2;", "Law3/e0;", "", "loadingFlow", "Law3/e0;", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class GQLFragmentCollectorImpl implements GQLFragmentCollector {
    public static final int $stable = 8;

    @NotNull
    private final CoroutineHelper coroutineHelper;
    private InterfaceC84046b2 currentJob;

    @NotNull
    private final SDUIElementConsumer elementConsumer;

    @NotNull
    private final ProfileErrorHandler errorHandler;

    @NotNull
    private final AbstractC84087k0 ioCoroutineDispatcher;

    @NotNull
    private final InterfaceC5597e0<Boolean> loadingFlow;

    @NotNull
    private final AbstractC84087k0 mainCoroutineDispatcher;

    @NotNull
    private final FragmentsToElementsResolver transformer;

    /* compiled from: GQLFragmentCollector.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.profile.personalinfo.GQLFragmentCollectorImpl$collect$1", m123675f = "GQLFragmentCollector.kt", m123676l = {39, 40}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.profile.personalinfo.GQLFragmentCollectorImpl$collect$1 */
    public static final class C177101 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function1<Continuation<? super InterfaceC5604i<? extends EGResult<? extends InterfaceC46486m0>>>, Object> $call;
        int label;

        /* compiled from: GQLFragmentCollector.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.expedia.profile.personalinfo.GQLFragmentCollectorImpl$collect$1$1", m123675f = "GQLFragmentCollector.kt", m123676l = {60}, m123677m = "invokeSuspend")
        /* renamed from: com.expedia.profile.personalinfo.GQLFragmentCollectorImpl$collect$1$1, reason: invalid class name */
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
            final /* synthetic */ Function1<Continuation<? super InterfaceC5604i<? extends EGResult<? extends InterfaceC46486m0>>>, Object> $call;
            int label;
            final /* synthetic */ GQLFragmentCollectorImpl this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public AnonymousClass1(Function1<? super Continuation<? super InterfaceC5604i<? extends EGResult<? extends InterfaceC46486m0>>>, ? extends Object> function1, GQLFragmentCollectorImpl gQLFragmentCollectorImpl, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$call = function1;
                this.this$0 = gQLFragmentCollectorImpl;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX WARN: Code restructure failed: missing block: B:20:0x006c, code lost:
            
                if (((aw3.InterfaceC5604i) r8).collect(r2, r0) == r1) goto L21;
             */
            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public static final java.lang.Object invokeSuspend$doCollect(kotlin.jvm.functions.Function1<? super kotlin.coroutines.Continuation<? super aw3.InterfaceC5604i<? extends com.expedia.bookings.platformfeatures.result.EGResult<? extends ma.InterfaceC46486m0>>>, ? extends java.lang.Object> r5, com.expedia.profile.personalinfo.GQLFragmentCollectorImpl r6, kotlin.jvm.internal.Ref.IntRef r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
                /*
                    boolean r0 = r8 instanceof com.expedia.profile.personalinfo.GQLFragmentCollectorImpl$collect$1$1$doCollect$1
                    if (r0 == 0) goto L13
                    r0 = r8
                    com.expedia.profile.personalinfo.GQLFragmentCollectorImpl$collect$1$1$doCollect$1 r0 = (com.expedia.profile.personalinfo.GQLFragmentCollectorImpl$collect$1$1$doCollect$1) r0
                    int r1 = r0.label
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.label = r1
                    goto L18
                L13:
                    com.expedia.profile.personalinfo.GQLFragmentCollectorImpl$collect$1$1$doCollect$1 r0 = new com.expedia.profile.personalinfo.GQLFragmentCollectorImpl$collect$1$1$doCollect$1
                    r0.<init>(r8)
                L18:
                    java.lang.Object r8 = r0.result
                    java.lang.Object r1 = du3.C23268a.m68194g()
                    int r2 = r0.label
                    r3 = 2
                    r4 = 1
                    if (r2 == 0) goto L46
                    if (r2 == r4) goto L34
                    if (r2 != r3) goto L2c
                    kotlin.ResultKt.m122984b(r8)
                    goto L6f
                L2c:
                    java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                    java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                    r5.<init>(r6)
                    throw r5
                L34:
                    java.lang.Object r5 = r0.L$2
                    r7 = r5
                    kotlin.jvm.internal.Ref$IntRef r7 = (kotlin.jvm.internal.Ref.IntRef) r7
                    java.lang.Object r5 = r0.L$1
                    r6 = r5
                    com.expedia.profile.personalinfo.GQLFragmentCollectorImpl r6 = (com.expedia.profile.personalinfo.GQLFragmentCollectorImpl) r6
                    java.lang.Object r5 = r0.L$0
                    kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
                    kotlin.ResultKt.m122984b(r8)
                    goto L58
                L46:
                    kotlin.ResultKt.m122984b(r8)
                    r0.L$0 = r5
                    r0.L$1 = r6
                    r0.L$2 = r7
                    r0.label = r4
                    java.lang.Object r8 = r5.invoke(r0)
                    if (r8 != r1) goto L58
                    goto L6e
                L58:
                    aw3.i r8 = (aw3.InterfaceC5604i) r8
                    com.expedia.profile.personalinfo.GQLFragmentCollectorImpl$collect$1$1$doCollect$2 r2 = new com.expedia.profile.personalinfo.GQLFragmentCollectorImpl$collect$1$1$doCollect$2
                    r2.<init>(r6, r7, r5)
                    r5 = 0
                    r0.L$0 = r5
                    r0.L$1 = r5
                    r0.L$2 = r5
                    r0.label = r3
                    java.lang.Object r5 = r8.collect(r2, r0)
                    if (r5 != r1) goto L6f
                L6e:
                    return r1
                L6f:
                    kotlin.Unit r5 = kotlin.Unit.f159932a
                    return r5
                */
                throw new UnsupportedOperationException("Method not decompiled: com.expedia.profile.personalinfo.GQLFragmentCollectorImpl.C177101.AnonymousClass1.invokeSuspend$doCollect(kotlin.jvm.functions.Function1, com.expedia.profile.personalinfo.GQLFragmentCollectorImpl, kotlin.jvm.internal.Ref$IntRef, kotlin.coroutines.Continuation):java.lang.Object");
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.$call, this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.label;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    Ref.IntRef intRef = new Ref.IntRef();
                    Function1<Continuation<? super InterfaceC5604i<? extends EGResult<? extends InterfaceC46486m0>>>, Object> function1 = this.$call;
                    GQLFragmentCollectorImpl gQLFragmentCollectorImpl = this.this$0;
                    this.label = 1;
                    if (invokeSuspend$doCollect(function1, gQLFragmentCollectorImpl, intRef, this) == objM68194g) {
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
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C177101(Function1<? super Continuation<? super InterfaceC5604i<? extends EGResult<? extends InterfaceC46486m0>>>, ? extends Object> function1, Continuation<? super C177101> continuation) {
            super(2, continuation);
            this.$call = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return GQLFragmentCollectorImpl.this.new C177101(this.$call, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x004a, code lost:
        
            if (xv3.C84078i.m264606g(r7, r1, r6) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r6.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.m122984b(r7)
                goto L4d
            L12:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L1a:
                kotlin.ResultKt.m122984b(r7)
                goto L34
            L1e:
                kotlin.ResultKt.m122984b(r7)
                com.expedia.profile.personalinfo.GQLFragmentCollectorImpl r7 = com.expedia.profile.personalinfo.GQLFragmentCollectorImpl.this
                aw3.e0 r7 = com.expedia.profile.personalinfo.GQLFragmentCollectorImpl.access$getLoadingFlow$p(r7)
                java.lang.Boolean r1 = kotlin.coroutines.jvm.internal.Boxing.m123669a(r3)
                r6.label = r3
                java.lang.Object r7 = r7.emit(r1, r6)
                if (r7 != r0) goto L34
                goto L4c
            L34:
                com.expedia.profile.personalinfo.GQLFragmentCollectorImpl r7 = com.expedia.profile.personalinfo.GQLFragmentCollectorImpl.this
                xv3.k0 r7 = com.expedia.profile.personalinfo.GQLFragmentCollectorImpl.access$getIoCoroutineDispatcher$p(r7)
                com.expedia.profile.personalinfo.GQLFragmentCollectorImpl$collect$1$1 r1 = new com.expedia.profile.personalinfo.GQLFragmentCollectorImpl$collect$1$1
                kotlin.jvm.functions.Function1<kotlin.coroutines.Continuation<? super aw3.i<? extends com.expedia.bookings.platformfeatures.result.EGResult<? extends ma.m0>>>, java.lang.Object> r3 = r6.$call
                com.expedia.profile.personalinfo.GQLFragmentCollectorImpl r4 = com.expedia.profile.personalinfo.GQLFragmentCollectorImpl.this
                r5 = 0
                r1.<init>(r3, r4, r5)
                r6.label = r2
                java.lang.Object r6 = xv3.C84078i.m264606g(r7, r1, r6)
                if (r6 != r0) goto L4d
            L4c:
                return r0
            L4d:
                kotlin.Unit r6 = kotlin.Unit.f159932a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.expedia.profile.personalinfo.GQLFragmentCollectorImpl.C177101.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C177101) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public GQLFragmentCollectorImpl(@NotNull SDUIElementConsumer elementConsumer, @NotNull FragmentsToElementsResolver transformer, @NotNull ProfileErrorHandler errorHandler, @NotNull CoroutineHelper coroutineHelper, @NotNull AbstractC84087k0 ioCoroutineDispatcher, @NotNull AbstractC84087k0 mainCoroutineDispatcher, @NotNull ScreenLoaderFlowProvider loaderFlowProvider) {
        Intrinsics.checkNotNullParameter(elementConsumer, "elementConsumer");
        Intrinsics.checkNotNullParameter(transformer, "transformer");
        Intrinsics.checkNotNullParameter(errorHandler, "errorHandler");
        Intrinsics.checkNotNullParameter(coroutineHelper, "coroutineHelper");
        Intrinsics.checkNotNullParameter(ioCoroutineDispatcher, "ioCoroutineDispatcher");
        Intrinsics.checkNotNullParameter(mainCoroutineDispatcher, "mainCoroutineDispatcher");
        Intrinsics.checkNotNullParameter(loaderFlowProvider, "loaderFlowProvider");
        this.elementConsumer = elementConsumer;
        this.transformer = transformer;
        this.errorHandler = errorHandler;
        this.coroutineHelper = coroutineHelper;
        this.ioCoroutineDispatcher = ioCoroutineDispatcher;
        this.mainCoroutineDispatcher = mainCoroutineDispatcher;
        this.loadingFlow = loaderFlowProvider.getFlow();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object transformFragment(InterfaceC46486m0 interfaceC46486m0, Continuation<? super Unit> continuation) {
        SDUIElement sDUIElementTransform = this.transformer.transform(interfaceC46486m0);
        if (sDUIElementTransform == null) {
            return Unit.f159932a;
        }
        Object objHandle = this.elementConsumer.handle(sDUIElementTransform, continuation);
        return objHandle == C23268a.m68194g() ? objHandle : Unit.f159932a;
    }

    @Override // com.expedia.profile.personalinfo.GQLFragmentCollector
    public void collect(@NotNull Function1<? super Continuation<? super InterfaceC5604i<? extends EGResult<? extends InterfaceC46486m0>>>, ? extends Object> call) {
        Intrinsics.checkNotNullParameter(call, "call");
        this.coroutineHelper.cancelJob(this.currentJob);
        this.currentJob = C84086k.m264625d(CoroutineHelper.DefaultImpls.getCoroutineScope$default(this.coroutineHelper, this.mainCoroutineDispatcher, null, 2, null), null, null, new C177101(call, null), 3, null);
    }
}
