package com.expedia.bookings.androidcommon.stories;

import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.androidcommon.utils.PersistenceProvider;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.bookings.stories.StoriesCarousel;
import com.expedia.bookings.stories.StoriesRepo;
import com.expedia.bookings.stories.StoriesService;
import com.expedia.bookings.stories.Story;
import com.google.android.gms.maps.model.PinConfig;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: StoriesRepoImpl.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B%\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\nH\u0096@¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000fR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0010R \u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00120\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R \u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00160\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0015R&\u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00120\u00198\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00040\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u0015R \u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00040\u00198\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001f\u0010\u001b\u001a\u0004\b \u0010\u001dR&\u0010\"\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00160!8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%¨\u0006&"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/stories/StoriesRepoImpl;", "Lcom/expedia/bookings/stories/StoriesRepo;", "Lcom/expedia/bookings/stories/StoriesService;", "service", "", "swipeShown", "Lcom/expedia/bookings/androidcommon/utils/PersistenceProvider;", "persistenceProvider", "<init>", "(Lcom/expedia/bookings/stories/StoriesService;ZLcom/expedia/bookings/androidcommon/utils/PersistenceProvider;)V", "", "animationComplete", "()V", "fetch", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/expedia/bookings/stories/StoriesService;", "Lcom/expedia/bookings/androidcommon/utils/PersistenceProvider;", "Law3/e0;", "", "Lcom/expedia/bookings/stories/Story;", "_stories", "Law3/e0;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "Lcom/expedia/bookings/stories/StoriesCarousel;", "_storiesFlow", "Law3/s0;", "stories", "Law3/s0;", "getStories", "()Law3/s0;", "_animationShown", "animationShown", "getAnimationShown", "Law3/i;", "storiesFlow", "Law3/i;", "getStoriesFlow", "()Law3/i;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class StoriesRepoImpl implements StoriesRepo {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC5597e0<Boolean> _animationShown;

    @NotNull
    private final InterfaceC5597e0<List<Story>> _stories;

    @NotNull
    private final InterfaceC5597e0<EGResult<StoriesCarousel>> _storiesFlow;

    @NotNull
    private final InterfaceC5625s0<Boolean> animationShown;

    @NotNull
    private final PersistenceProvider persistenceProvider;

    @NotNull
    private final StoriesService service;

    @NotNull
    private final InterfaceC5625s0<List<Story>> stories;

    @NotNull
    private final InterfaceC5604i<EGResult<StoriesCarousel>> storiesFlow;

    /* compiled from: StoriesRepoImpl.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.bookings.androidcommon.stories.StoriesRepoImpl", m123675f = "StoriesRepoImpl.kt", m123676l = {PinConfig.BITMAP_LENGTH_DP, 46}, m123677m = "fetch")
    /* renamed from: com.expedia.bookings.androidcommon.stories.StoriesRepoImpl$fetch$1 */
    public static final class C106041 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C106041(Continuation<? super C106041> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return StoriesRepoImpl.this.fetch(this);
        }
    }

    public StoriesRepoImpl(@NotNull StoriesService service, boolean z14, @NotNull PersistenceProvider persistenceProvider) {
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(persistenceProvider, "persistenceProvider");
        this.service = service;
        this.persistenceProvider = persistenceProvider;
        InterfaceC5597e0<List<Story>> interfaceC5597e0M25784a = C5629u0.m25784a(C41063f.m123527n());
        this._stories = interfaceC5597e0M25784a;
        InterfaceC5597e0<EGResult<StoriesCarousel>> interfaceC5597e0M25784a2 = C5629u0.m25784a(new EGResult.Loading(null));
        this._storiesFlow = interfaceC5597e0M25784a2;
        this.stories = interfaceC5597e0M25784a;
        InterfaceC5597e0<Boolean> interfaceC5597e0M25784a3 = C5629u0.m25784a(Boolean.valueOf(z14));
        this._animationShown = interfaceC5597e0M25784a3;
        this.animationShown = interfaceC5597e0M25784a3;
        this.storiesFlow = interfaceC5597e0M25784a2;
    }

    @Override // com.expedia.bookings.stories.StoriesRepo
    public void animationComplete() {
        this._animationShown.setValue(Boolean.TRUE);
        this.persistenceProvider.putBoolean(StoriesConstants.STORIES_SWIPE_SHOWN, true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x006c, code lost:
    
        if (r2.collect(r5, r0) == r1) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.expedia.bookings.stories.StoriesRepo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object fetch(@org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.expedia.bookings.androidcommon.stories.StoriesRepoImpl.C106041
            if (r0 == 0) goto L13
            r0 = r6
            com.expedia.bookings.androidcommon.stories.StoriesRepoImpl$fetch$1 r0 = (com.expedia.bookings.androidcommon.stories.StoriesRepoImpl.C106041) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.expedia.bookings.androidcommon.stories.StoriesRepoImpl$fetch$1 r0 = new com.expedia.bookings.androidcommon.stories.StoriesRepoImpl$fetch$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3c
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            kotlin.ResultKt.m122984b(r6)
            goto L6f
        L2c:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L34:
            java.lang.Object r5 = r0.L$0
            com.expedia.bookings.androidcommon.stories.StoriesRepoImpl r5 = (com.expedia.bookings.androidcommon.stories.StoriesRepoImpl) r5
            kotlin.ResultKt.m122984b(r6)
            goto L5a
        L3c:
            kotlin.ResultKt.m122984b(r6)
            aw3.e0<java.util.List<com.expedia.bookings.stories.Story>> r6 = r5._stories
            java.lang.Object r6 = r6.getValue()
            java.util.List r6 = (java.util.List) r6
            boolean r6 = r6.isEmpty()
            if (r6 == 0) goto L72
            com.expedia.bookings.stories.StoriesService r6 = r5.service
            r0.L$0 = r5
            r0.label = r4
            java.lang.Object r6 = r6.getStories(r0)
            if (r6 != r1) goto L5a
            goto L6e
        L5a:
            aw3.i r6 = (aw3.InterfaceC5604i) r6
            com.expedia.bookings.androidcommon.stories.StoriesRepoImpl$fetch$$inlined$map$1 r2 = new com.expedia.bookings.androidcommon.stories.StoriesRepoImpl$fetch$$inlined$map$1
            r2.<init>()
            aw3.e0<com.expedia.bookings.platformfeatures.result.EGResult<com.expedia.bookings.stories.StoriesCarousel>> r5 = r5._storiesFlow
            r6 = 0
            r0.L$0 = r6
            r0.label = r3
            java.lang.Object r5 = r2.collect(r5, r0)
            if (r5 != r1) goto L6f
        L6e:
            return r1
        L6f:
            kotlin.Unit r5 = kotlin.Unit.f159932a
            return r5
        L72:
            kotlin.Unit r5 = kotlin.Unit.f159932a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.androidcommon.stories.StoriesRepoImpl.fetch(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.expedia.bookings.stories.StoriesRepo
    @NotNull
    public InterfaceC5625s0<Boolean> getAnimationShown() {
        return this.animationShown;
    }

    @Override // com.expedia.bookings.stories.StoriesRepo
    @NotNull
    public InterfaceC5625s0<List<Story>> getStories() {
        return this.stories;
    }

    @Override // com.expedia.bookings.stories.StoriesRepo
    @NotNull
    public InterfaceC5604i<EGResult<StoriesCarousel>> getStoriesFlow() {
        return this.storiesFlow;
    }
}
