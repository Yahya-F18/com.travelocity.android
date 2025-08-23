package com.expedia.bookings.stories.domain;

import aw3.InterfaceC5597e0;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.bookings.androidcommon.stories.StoriesCarouselTracking;
import com.expedia.bookings.androidcommon.travelStories.TravelStoriesRepo;
import com.expedia.bookings.androidcommon.uilistitem.StorefrontItem;
import com.expedia.bookings.androidcommon.uilistitem.StoriesCarouselItemKt;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.bookings.stories.StoriesCarousel;
import com.expedia.bookings.stories.StoriesRepo;
import com.expedia.bookings.tnl.TnLEvaluator;
import du3.C23268a;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: FetchStoriesCarouselUseCase.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B9\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ(\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u00102\u000e\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u0012H\u0086\u0002¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0019R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001aR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001bR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001cR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u001dR\u001b\u0010#\u001a\u00020\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"¨\u0006$"}, m122960d2 = {"Lcom/expedia/bookings/stories/domain/FetchStoriesCarouselUseCase;", "", "Lcom/expedia/bookings/androidcommon/stories/StoriesCarouselTracking;", "storiesTracking", "Lcom/expedia/bookings/stories/domain/FetchCarouselUseCase;", "fetchCarouselUseCase", "Lcom/expedia/bookings/stories/domain/CheckIfStoriesOnUseCase;", "checkIfStoriesOnUseCase", "Lcom/expedia/bookings/stories/StoriesRepo;", "storiesRepo", "Lcom/expedia/bookings/androidcommon/travelStories/TravelStoriesRepo;", "travelStoriesRepo", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "<init>", "(Lcom/expedia/bookings/androidcommon/stories/StoriesCarouselTracking;Lcom/expedia/bookings/stories/domain/FetchCarouselUseCase;Lcom/expedia/bookings/stories/domain/CheckIfStoriesOnUseCase;Lcom/expedia/bookings/stories/StoriesRepo;Lcom/expedia/bookings/androidcommon/travelStories/TravelStoriesRepo;Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "Lxv3/o0;", "scope", "Law3/e0;", "Lcom/expedia/bookings/androidcommon/uilistitem/StorefrontItem;", "storyCarouselFlow", "", "invoke", "(Lxv3/o0;Law3/e0;)V", "Lcom/expedia/bookings/androidcommon/stories/StoriesCarouselTracking;", "Lcom/expedia/bookings/stories/domain/FetchCarouselUseCase;", "Lcom/expedia/bookings/stories/domain/CheckIfStoriesOnUseCase;", "Lcom/expedia/bookings/stories/StoriesRepo;", "Lcom/expedia/bookings/androidcommon/travelStories/TravelStoriesRepo;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "", "shouldShowNewStoryComponent$delegate", "Lkotlin/Lazy;", "getShouldShowNewStoryComponent", "()Z", "shouldShowNewStoryComponent", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class FetchStoriesCarouselUseCase {
    public static final int $stable = 8;

    @NotNull
    private final CheckIfStoriesOnUseCase checkIfStoriesOnUseCase;

    @NotNull
    private final FetchCarouselUseCase fetchCarouselUseCase;

    /* renamed from: shouldShowNewStoryComponent$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy shouldShowNewStoryComponent;

    @NotNull
    private final StoriesRepo storiesRepo;

    @NotNull
    private final StoriesCarouselTracking storiesTracking;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    @NotNull
    private final TravelStoriesRepo travelStoriesRepo;

    /* compiled from: FetchStoriesCarouselUseCase.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.stories.domain.FetchStoriesCarouselUseCase$invoke$1", m123675f = "FetchStoriesCarouselUseCase.kt", m123676l = {36, 36}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.stories.domain.FetchStoriesCarouselUseCase$invoke$1 */
    public static final class C127321 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ InterfaceC5597e0<StorefrontItem> $storyCarouselFlow;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C127321(InterfaceC5597e0<StorefrontItem> interfaceC5597e0, Continuation<? super C127321> continuation) {
            super(2, continuation);
            this.$storyCarouselFlow = interfaceC5597e0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FetchStoriesCarouselUseCase.this.new C127321(this.$storyCarouselFlow, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x003f, code lost:
        
            if (((aw3.InterfaceC5604i) r5).collect(r1, r4) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            /*
                r4 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r4.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.m122984b(r5)
                goto L42
            L12:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L1a:
                kotlin.ResultKt.m122984b(r5)
                goto L30
            L1e:
                kotlin.ResultKt.m122984b(r5)
                com.expedia.bookings.stories.domain.FetchStoriesCarouselUseCase r5 = com.expedia.bookings.stories.domain.FetchStoriesCarouselUseCase.this
                com.expedia.bookings.androidcommon.travelStories.TravelStoriesRepo r5 = com.expedia.bookings.stories.domain.FetchStoriesCarouselUseCase.access$getTravelStoriesRepo$p(r5)
                r4.label = r3
                java.lang.Object r5 = r5.getTravelStoryCarouselData(r4)
                if (r5 != r0) goto L30
                goto L41
            L30:
                aw3.i r5 = (aw3.InterfaceC5604i) r5
                com.expedia.bookings.stories.domain.FetchStoriesCarouselUseCase$invoke$1$1 r1 = new com.expedia.bookings.stories.domain.FetchStoriesCarouselUseCase$invoke$1$1
                aw3.e0<com.expedia.bookings.androidcommon.uilistitem.StorefrontItem> r3 = r4.$storyCarouselFlow
                r1.<init>()
                r4.label = r2
                java.lang.Object r4 = r5.collect(r1, r4)
                if (r4 != r0) goto L42
            L41:
                return r0
            L42:
                kotlin.Unit r4 = kotlin.Unit.f159932a
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.stories.domain.FetchStoriesCarouselUseCase.C127321.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C127321) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: FetchStoriesCarouselUseCase.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.stories.domain.FetchStoriesCarouselUseCase$invoke$2", m123675f = "FetchStoriesCarouselUseCase.kt", m123676l = {44}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.stories.domain.FetchStoriesCarouselUseCase$invoke$2 */
    public static final class C127332 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C127332(Continuation<? super C127332> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FetchStoriesCarouselUseCase.this.new C127332(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                FetchCarouselUseCase fetchCarouselUseCase = FetchStoriesCarouselUseCase.this.fetchCarouselUseCase;
                this.label = 1;
                if (fetchCarouselUseCase.invoke(this) == objM68194g) {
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
            return ((C127332) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: FetchStoriesCarouselUseCase.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.stories.domain.FetchStoriesCarouselUseCase$invoke$3", m123675f = "FetchStoriesCarouselUseCase.kt", m123676l = {47}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.stories.domain.FetchStoriesCarouselUseCase$invoke$3 */
    public static final class C127343 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ InterfaceC5597e0<StorefrontItem> $storyCarouselFlow;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C127343(InterfaceC5597e0<StorefrontItem> interfaceC5597e0, Continuation<? super C127343> continuation) {
            super(2, continuation);
            this.$storyCarouselFlow = interfaceC5597e0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FetchStoriesCarouselUseCase.this.new C127343(this.$storyCarouselFlow, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5604i<EGResult<StoriesCarousel>> storiesFlow = FetchStoriesCarouselUseCase.this.storiesRepo.getStoriesFlow();
                final FetchStoriesCarouselUseCase fetchStoriesCarouselUseCase = FetchStoriesCarouselUseCase.this;
                final InterfaceC5597e0<StorefrontItem> interfaceC5597e0 = this.$storyCarouselFlow;
                InterfaceC5606j<? super EGResult<StoriesCarousel>> interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.bookings.stories.domain.FetchStoriesCarouselUseCase.invoke.3.1
                    @Override // aw3.InterfaceC5606j
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((EGResult<StoriesCarousel>) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(EGResult<StoriesCarousel> eGResult, Continuation<? super Unit> continuation) {
                        if (eGResult instanceof EGResult.Success) {
                            fetchStoriesCarouselUseCase.storiesTracking.egStoriesImpression();
                            interfaceC5597e0.setValue(StoriesCarouselItemKt.toStoriesCarouselItem((StoriesCarousel) ((EGResult.Success) eGResult).getData()));
                        }
                        return Unit.f159932a;
                    }
                };
                this.label = 1;
                if (storiesFlow.collect(interfaceC5606j, this) == objM68194g) {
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
            return ((C127343) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public FetchStoriesCarouselUseCase(@NotNull StoriesCarouselTracking storiesTracking, @NotNull FetchCarouselUseCase fetchCarouselUseCase, @NotNull CheckIfStoriesOnUseCase checkIfStoriesOnUseCase, @NotNull StoriesRepo storiesRepo, @NotNull TravelStoriesRepo travelStoriesRepo, @NotNull TnLEvaluator tnLEvaluator) {
        Intrinsics.checkNotNullParameter(storiesTracking, "storiesTracking");
        Intrinsics.checkNotNullParameter(fetchCarouselUseCase, "fetchCarouselUseCase");
        Intrinsics.checkNotNullParameter(checkIfStoriesOnUseCase, "checkIfStoriesOnUseCase");
        Intrinsics.checkNotNullParameter(storiesRepo, "storiesRepo");
        Intrinsics.checkNotNullParameter(travelStoriesRepo, "travelStoriesRepo");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        this.storiesTracking = storiesTracking;
        this.fetchCarouselUseCase = fetchCarouselUseCase;
        this.checkIfStoriesOnUseCase = checkIfStoriesOnUseCase;
        this.storiesRepo = storiesRepo;
        this.travelStoriesRepo = travelStoriesRepo;
        this.tnLEvaluator = tnLEvaluator;
        this.shouldShowNewStoryComponent = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.bookings.stories.domain.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(FetchStoriesCarouselUseCase.shouldShowNewStoryComponent_delegate$lambda$0(this.f49360d));
            }
        });
    }

    private final boolean getShouldShowNewStoryComponent() {
        return ((Boolean) this.shouldShowNewStoryComponent.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean shouldShowNewStoryComponent_delegate$lambda$0(FetchStoriesCarouselUseCase fetchStoriesCarouselUseCase) {
        return fetchStoriesCarouselUseCase.tnLEvaluator.isVariant(TnLMVTValue.STORIES_MIGRATION_SHARED_UI, true);
    }

    public final void invoke(@NotNull InterfaceC84103o0 scope, @NotNull InterfaceC5597e0<StorefrontItem> storyCarouselFlow) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(storyCarouselFlow, "storyCarouselFlow");
        if (this.checkIfStoriesOnUseCase.invoke()) {
            if (getShouldShowNewStoryComponent()) {
                C84086k.m264625d(scope, null, null, new C127321(storyCarouselFlow, null), 3, null);
            } else {
                C84086k.m264625d(scope, null, null, new C127332(null), 3, null);
                C84086k.m264625d(scope, null, null, new C127343(storyCarouselFlow, null), 3, null);
            }
        }
    }
}
