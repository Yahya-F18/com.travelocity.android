package com.expedia.bookings.stories;

import android.content.Context;
import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import com.expedia.bookings.androidcommon.travelStories.TravelStoriesRepo;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.utils.EGNetworkStatusSubject;
import com.expedia.bookings.utils.navigation.DeepLinkActionHandler;
import java.util.List;
import kotlin.Metadata;
import kotlin.TravelStoryFullScreenVideoData;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import uz2.AbstractC76863d;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: TravelStoryFullScreenActivityViewModel.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B+\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0012\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0015R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0019R)\u0010\u001e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\u001c0\u001b0\u001a8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!¨\u0006\""}, m122960d2 = {"Lcom/expedia/bookings/stories/TravelStoryFullScreenActivityViewModel;", "Landroidx/lifecycle/d1;", "Lcom/expedia/bookings/androidcommon/travelStories/TravelStoriesRepo;", "travelStoriesRepo", "", "videoId", "Lcom/expedia/bookings/utils/EGNetworkStatusSubject;", "egNetworkStatusSubject", "Lcom/expedia/bookings/utils/navigation/DeepLinkActionHandler;", "deeplinkHandler", "<init>", "(Lcom/expedia/bookings/androidcommon/travelStories/TravelStoriesRepo;Ljava/lang/String;Lcom/expedia/bookings/utils/EGNetworkStatusSubject;Lcom/expedia/bookings/utils/navigation/DeepLinkActionHandler;)V", "", "fetchTravelStoryVlogsQuery", "()V", "deeplink", "Landroid/content/Context;", "context", "clickedSearchButton", "(Ljava/lang/String;Landroid/content/Context;)V", "Lcom/expedia/bookings/androidcommon/travelStories/TravelStoriesRepo;", "Ljava/lang/String;", "Lcom/expedia/bookings/utils/EGNetworkStatusSubject;", "getEgNetworkStatusSubject", "()Lcom/expedia/bookings/utils/EGNetworkStatusSubject;", "Lcom/expedia/bookings/utils/navigation/DeepLinkActionHandler;", "Law3/e0;", "Luz2/d;", "", "Lv12/o0;", "travelStoryFullScreenData", "Law3/e0;", "getTravelStoryFullScreenData", "()Law3/e0;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class TravelStoryFullScreenActivityViewModel extends AbstractC4086d1 {
    public static final int $stable = 8;

    @NotNull
    private final DeepLinkActionHandler deeplinkHandler;

    @NotNull
    private final EGNetworkStatusSubject egNetworkStatusSubject;

    @NotNull
    private final TravelStoriesRepo travelStoriesRepo;

    @NotNull
    private final InterfaceC5597e0<AbstractC76863d<List<TravelStoryFullScreenVideoData>>> travelStoryFullScreenData;

    @NotNull
    private final String videoId;

    /* compiled from: TravelStoryFullScreenActivityViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.stories.TravelStoryFullScreenActivityViewModel$fetchTravelStoryVlogsQuery$1", m123675f = "TravelStoryFullScreenActivityViewModel.kt", m123676l = {Constants.MAX_NUMBER_OF_DAYS_SELECTED, Constants.MAX_NUMBER_OF_DAYS_SELECTED}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.stories.TravelStoryFullScreenActivityViewModel$fetchTravelStoryVlogsQuery$1 */
    public static final class C127271 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C127271(Continuation<? super C127271> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TravelStoryFullScreenActivityViewModel.this.new C127271(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0049, code lost:
        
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
                goto L4c
            L12:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L1a:
                kotlin.ResultKt.m122984b(r5)
                goto L3a
            L1e:
                kotlin.ResultKt.m122984b(r5)
                com.expedia.bookings.stories.TravelStoryFullScreenActivityViewModel r5 = com.expedia.bookings.stories.TravelStoryFullScreenActivityViewModel.this
                com.expedia.bookings.androidcommon.travelStories.TravelStoriesRepo r5 = com.expedia.bookings.stories.TravelStoryFullScreenActivityViewModel.access$getTravelStoriesRepo$p(r5)
                com.expedia.bookings.stories.TravelStoryFullScreenActivityViewModel r1 = com.expedia.bookings.stories.TravelStoryFullScreenActivityViewModel.this
                java.lang.String r1 = com.expedia.bookings.stories.TravelStoryFullScreenActivityViewModel.access$getVideoId$p(r1)
                java.lang.String r1 = r1.toString()
                r4.label = r3
                java.lang.Object r5 = r5.getTravelStoryFullScreenData(r1, r4)
                if (r5 != r0) goto L3a
                goto L4b
            L3a:
                aw3.i r5 = (aw3.InterfaceC5604i) r5
                com.expedia.bookings.stories.TravelStoryFullScreenActivityViewModel$fetchTravelStoryVlogsQuery$1$1 r1 = new com.expedia.bookings.stories.TravelStoryFullScreenActivityViewModel$fetchTravelStoryVlogsQuery$1$1
                com.expedia.bookings.stories.TravelStoryFullScreenActivityViewModel r3 = com.expedia.bookings.stories.TravelStoryFullScreenActivityViewModel.this
                r1.<init>()
                r4.label = r2
                java.lang.Object r4 = r5.collect(r1, r4)
                if (r4 != r0) goto L4c
            L4b:
                return r0
            L4c:
                kotlin.Unit r4 = kotlin.Unit.f159932a
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.stories.TravelStoryFullScreenActivityViewModel.C127271.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C127271) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public TravelStoryFullScreenActivityViewModel(@NotNull TravelStoriesRepo travelStoriesRepo, @NotNull String videoId, @NotNull EGNetworkStatusSubject egNetworkStatusSubject, @NotNull DeepLinkActionHandler deeplinkHandler) {
        Intrinsics.checkNotNullParameter(travelStoriesRepo, "travelStoriesRepo");
        Intrinsics.checkNotNullParameter(videoId, "videoId");
        Intrinsics.checkNotNullParameter(egNetworkStatusSubject, "egNetworkStatusSubject");
        Intrinsics.checkNotNullParameter(deeplinkHandler, "deeplinkHandler");
        this.travelStoriesRepo = travelStoriesRepo;
        this.videoId = videoId;
        this.egNetworkStatusSubject = egNetworkStatusSubject;
        this.deeplinkHandler = deeplinkHandler;
        this.travelStoryFullScreenData = C5629u0.m25784a(new AbstractC76863d.Loading(null, null, 2, null));
    }

    public final void clickedSearchButton(@NotNull String deeplink, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(deeplink, "deeplink");
        Intrinsics.checkNotNullParameter(context, "context");
        DeepLinkActionHandler.DefaultImpls.handleDeepLink$default(this.deeplinkHandler, deeplink, context, false, 4, null);
    }

    public final void fetchTravelStoryVlogsQuery() {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C127271(null), 3, null);
    }

    @NotNull
    public final EGNetworkStatusSubject getEgNetworkStatusSubject() {
        return this.egNetworkStatusSubject;
    }

    @NotNull
    public final InterfaceC5597e0<AbstractC76863d<List<TravelStoryFullScreenVideoData>>> getTravelStoryFullScreenData() {
        return this.travelStoryFullScreenData;
    }
}
