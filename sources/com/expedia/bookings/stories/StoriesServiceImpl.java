package com.expedia.bookings.stories;

import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.bookings.platformfeatures.result.EGResult;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: StoriesServiceImpl.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0082@¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\f\u0010\rJ\u001c\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u000eH\u0096@¢\u0006\u0004\b\u000f\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0010¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/bookings/stories/StoriesServiceImpl;", "Lcom/expedia/bookings/stories/StoriesService;", "Lcom/expedia/bookings/stories/StoriesApi;", "api", "<init>", "(Lcom/expedia/bookings/stories/StoriesApi;)V", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "Lcom/expedia/bookings/stories/StoriesCarousel;", "getResult", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "body", "", "validateData", "(Lcom/expedia/bookings/stories/StoriesCarousel;)V", "Law3/i;", "getStories", "Lcom/expedia/bookings/stories/StoriesApi;", "Companion", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class StoriesServiceImpl implements StoriesService {

    @NotNull
    private static final Companion Companion = new Companion(null);
    private static final int MAX_RETRY = 3;

    @NotNull
    private final StoriesApi api;

    /* compiled from: StoriesServiceImpl.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/bookings/stories/StoriesServiceImpl$Companion;", "", "<init>", "()V", "MAX_RETRY", "", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* compiled from: StoriesServiceImpl.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.bookings.stories.StoriesServiceImpl", m123675f = "StoriesServiceImpl.kt", m123676l = {25}, m123677m = "getResult")
    /* renamed from: com.expedia.bookings.stories.StoriesServiceImpl$getResult$1 */
    public static final class C127211 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C127211(Continuation<? super C127211> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return StoriesServiceImpl.this.getResult(this);
        }
    }

    /* compiled from: StoriesServiceImpl.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Law3/j;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "Lcom/expedia/bookings/stories/StoriesCarousel;", "", "<anonymous>", "(Law3/j;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.stories.StoriesServiceImpl$getStories$2", m123675f = "StoriesServiceImpl.kt", m123676l = {16, 17, 17}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.stories.StoriesServiceImpl$getStories$2 */
    public static final class C127222 extends SuspendLambda implements Function2<InterfaceC5606j<? super EGResult<? extends StoriesCarousel>>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public C127222(Continuation<? super C127222> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C127222 c127222 = StoriesServiceImpl.this.new C127222(continuation);
            c127222.L$0 = obj;
            return c127222;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(InterfaceC5606j<? super EGResult<StoriesCarousel>> interfaceC5606j, Continuation<? super Unit> continuation) {
            return ((C127222) create(interfaceC5606j, continuation)).invokeSuspend(Unit.f159932a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x005b, code lost:
        
            if (r1.emit(r7, r6) != r0) goto L22;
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
                r2 = 0
                r3 = 3
                r4 = 2
                r5 = 1
                if (r1 == 0) goto L2e
                if (r1 == r5) goto L26
                if (r1 == r4) goto L1e
                if (r1 != r3) goto L16
                kotlin.ResultKt.m122984b(r7)
                goto L5e
            L16:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L1e:
                java.lang.Object r1 = r6.L$0
                aw3.j r1 = (aw3.InterfaceC5606j) r1
                kotlin.ResultKt.m122984b(r7)
                goto L53
            L26:
                java.lang.Object r1 = r6.L$0
                aw3.j r1 = (aw3.InterfaceC5606j) r1
                kotlin.ResultKt.m122984b(r7)
                goto L46
            L2e:
                kotlin.ResultKt.m122984b(r7)
                java.lang.Object r7 = r6.L$0
                aw3.j r7 = (aw3.InterfaceC5606j) r7
                com.expedia.bookings.platformfeatures.result.EGResult$Loading r1 = new com.expedia.bookings.platformfeatures.result.EGResult$Loading
                r1.<init>(r2)
                r6.L$0 = r7
                r6.label = r5
                java.lang.Object r1 = r7.emit(r1, r6)
                if (r1 != r0) goto L45
                goto L5d
            L45:
                r1 = r7
            L46:
                com.expedia.bookings.stories.StoriesServiceImpl r7 = com.expedia.bookings.stories.StoriesServiceImpl.this
                r6.L$0 = r1
                r6.label = r4
                java.lang.Object r7 = com.expedia.bookings.stories.StoriesServiceImpl.access$getResult(r7, r6)
                if (r7 != r0) goto L53
                goto L5d
            L53:
                r6.L$0 = r2
                r6.label = r3
                java.lang.Object r6 = r1.emit(r7, r6)
                if (r6 != r0) goto L5e
            L5d:
                return r0
            L5e:
                kotlin.Unit r6 = kotlin.Unit.f159932a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.stories.StoriesServiceImpl.C127222.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(InterfaceC5606j<? super EGResult<? extends StoriesCarousel>> interfaceC5606j, Continuation<? super Unit> continuation) {
            return invoke2((InterfaceC5606j<? super EGResult<StoriesCarousel>>) interfaceC5606j, continuation);
        }
    }

    public StoriesServiceImpl(@NotNull StoriesApi api) {
        Intrinsics.checkNotNullParameter(api, "api");
        this.api = api;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:31:0x0080
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1178)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x004f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0060 -> B:25:0x0063). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getResult(kotlin.coroutines.Continuation<? super com.expedia.bookings.platformfeatures.result.EGResult<com.expedia.bookings.stories.StoriesCarousel>> r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof com.expedia.bookings.stories.StoriesServiceImpl.C127211
            if (r0 == 0) goto L13
            r0 = r8
            com.expedia.bookings.stories.StoriesServiceImpl$getResult$1 r0 = (com.expedia.bookings.stories.StoriesServiceImpl.C127211) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.expedia.bookings.stories.StoriesServiceImpl$getResult$1 r0 = new com.expedia.bookings.stories.StoriesServiceImpl$getResult$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3f
            if (r2 != r3) goto L37
            int r7 = r0.I$0
            java.lang.Object r2 = r0.L$1
            java.lang.Throwable r2 = (java.lang.Throwable) r2
            java.lang.Object r4 = r0.L$0
            com.expedia.bookings.stories.StoriesServiceImpl r4 = (com.expedia.bookings.stories.StoriesServiceImpl) r4
            kotlin.ResultKt.m122984b(r8)     // Catch: java.lang.Exception -> L33
            goto L63
        L33:
            r8 = move-exception
            r2 = r8
            r8 = r4
            goto L81
        L37:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L3f:
            kotlin.ResultKt.m122984b(r8)
            com.expedia.bookings.stories.CarouselError r8 = new com.expedia.bookings.stories.CarouselError
            java.lang.String r2 = "Failed after 3 retries."
            r8.<init>(r2)
            r2 = r8
            r8 = r7
            r7 = r3
        L4c:
            r4 = 3
            if (r7 > r4) goto L83
            com.expedia.bookings.stories.StoriesApi r4 = r8.api     // Catch: java.lang.Exception -> L80
            r0.L$0 = r8     // Catch: java.lang.Exception -> L80
            r0.L$1 = r2     // Catch: java.lang.Exception -> L80
            r0.I$0 = r7     // Catch: java.lang.Exception -> L80
            r0.label = r3     // Catch: java.lang.Exception -> L80
            java.lang.Object r4 = r4.getStories(r0)     // Catch: java.lang.Exception -> L80
            if (r4 != r1) goto L60
            return r1
        L60:
            r6 = r4
            r4 = r8
            r8 = r6
        L63:
            retrofit2.Response r8 = (retrofit2.Response) r8     // Catch: java.lang.Exception -> L33
            java.lang.Object r5 = r8.body()     // Catch: java.lang.Exception -> L33
            com.expedia.bookings.stories.StoriesCarousel r5 = (com.expedia.bookings.stories.StoriesCarousel) r5     // Catch: java.lang.Exception -> L33
            boolean r8 = r8.isSuccessful()     // Catch: java.lang.Exception -> L33
            if (r8 == 0) goto L7c
            if (r5 == 0) goto L7c
            r4.validateData(r5)     // Catch: java.lang.Exception -> L33
            com.expedia.bookings.platformfeatures.result.EGResult$Success r8 = new com.expedia.bookings.platformfeatures.result.EGResult$Success     // Catch: java.lang.Exception -> L33
            r8.<init>(r5)     // Catch: java.lang.Exception -> L33
            return r8
        L7c:
            int r7 = r7 + 1
            r8 = r4
            goto L4c
        L80:
            r2 = move-exception
        L81:
            int r7 = r7 + r3
            goto L4c
        L83:
            com.expedia.bookings.platformfeatures.result.EGResult$Error r7 = new com.expedia.bookings.platformfeatures.result.EGResult$Error
            r8 = 0
            r7.<init>(r8, r2)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.stories.StoriesServiceImpl.getResult(kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final void validateData(StoriesCarousel body) {
        if (body.getCarousel() == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        if (body.getCarousel().isEmpty()) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (body.getTitle() == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        if (body.getSubTitle() == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        if (body.getWatchAllItem() == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
    }

    @Override // com.expedia.bookings.stories.StoriesService
    public Object getStories(@NotNull Continuation<? super InterfaceC5604i<? extends EGResult<StoriesCarousel>>> continuation) {
        return C5608k.m25659J(new C127222(null));
    }
}
