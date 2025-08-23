package com.expedia.bookings.stories;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import androidx.compose.foundation.pager.PagerState;
import androidx.media3.datasource.InterfaceC4223a;
import androidx.media3.exoplayer.InterfaceC4371k;
import androidx.view.AbstractC4086d1;
import androidx.view.AbstractC4126q;
import androidx.view.C4089e1;
import androidx.view.InterfaceC4139u;
import androidx.view.InterfaceC4149x;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.androidcommon.stories.StoriesActivityTracking;
import com.expedia.bookings.androidcommon.stories.StoriesCache;
import com.expedia.bookings.androidcommon.videoplayer.PlayerListenerProvider;
import com.expedia.bookings.androidcommon.videoplayer.VideoState;
import com.expedia.bookings.launch.referral.ShortJourneyConstants;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import du3.C23268a;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p200e5.InterfaceC24027x;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: StoriesActivityViewModel.kt */
@Metadata(m122959d1 = {"\u0000¶\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B9\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0013\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00130\u0019¢\u0006\u0004\b\u001a\u0010\u001bJ\u001b\u0010\u001d\u001a\u00020\u001c2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0019¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010\"\u001a\u00020!2\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b\"\u0010#J\u0015\u0010%\u001a\u00020\u001f2\u0006\u0010$\u001a\u00020\u001f¢\u0006\u0004\b%\u0010&J\u0015\u0010'\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b'\u0010(J#\u0010+\u001a\b\u0012\u0004\u0012\u00020\u001f0*2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010)\u001a\u00020\u001f¢\u0006\u0004\b+\u0010,J\u0015\u0010-\u001a\u00020!2\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b-\u0010#J\u001d\u00100\u001a\u00020\u00102\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010/\u001a\u00020.¢\u0006\u0004\b0\u00101J\u001d\u00104\u001a\u0002032\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u00102\u001a\u00020\u001f¢\u0006\u0004\b4\u00105J\r\u00106\u001a\u00020\u0010¢\u0006\u0004\b6\u0010\u0012J\u0017\u00109\u001a\u00020\u00102\b\u00108\u001a\u0004\u0018\u000107¢\u0006\u0004\b9\u0010:R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010;R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010<R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010=R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010>R\u0016\u0010@\u001a\u00020?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u0017\u0010C\u001a\u00020B8\u0006¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bE\u0010FR\u001a\u0010I\u001a\b\u0012\u0004\u0012\u00020H0G8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010JR\u001d\u0010L\u001a\b\u0012\u0004\u0012\u00020?0K8\u0006¢\u0006\f\n\u0004\bL\u0010M\u001a\u0004\bN\u0010OR\u001a\u0010P\u001a\b\u0012\u0004\u0012\u00020?0\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010QR\u001d\u0010R\u001a\b\u0012\u0004\u0012\u00020?0K8\u0006¢\u0006\f\n\u0004\bR\u0010M\u001a\u0004\bR\u0010OR\u0017\u0010T\u001a\u00020S8\u0006¢\u0006\f\n\u0004\bT\u0010U\u001a\u0004\bV\u0010WR\u0017\u0010Y\u001a\u00020X8\u0006¢\u0006\f\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\R\u001a\u0010]\u001a\b\u0012\u0004\u0012\u00020?0\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010QR\u001d\u0010^\u001a\b\u0012\u0004\u0012\u00020?0K8\u0006¢\u0006\f\n\u0004\b^\u0010M\u001a\u0004\b_\u0010O¨\u0006`"}, m122960d2 = {"Lcom/expedia/bookings/stories/StoriesActivityViewModel;", "Landroidx/lifecycle/d1;", "Lcom/expedia/bookings/stories/StoriesRepo;", "repo", "Lcom/expedia/bookings/stories/StoryCTA;", "cta", "Lcom/expedia/bookings/androidcommon/stories/StoriesActivityTracking;", "tracking", "Lcom/expedia/bookings/androidcommon/stories/StoriesCache;", "cache", "Lcom/expedia/bookings/androidcommon/videoplayer/PlayerListenerProvider;", "listenerProvider", "Lcom/expedia/bookings/stories/StoreSwipeUseCase;", "storeSwipeUseCase", "<init>", "(Lcom/expedia/bookings/stories/StoriesRepo;Lcom/expedia/bookings/stories/StoryCTA;Lcom/expedia/bookings/androidcommon/stories/StoriesActivityTracking;Lcom/expedia/bookings/androidcommon/stories/StoriesCache;Lcom/expedia/bookings/androidcommon/videoplayer/PlayerListenerProvider;Lcom/expedia/bookings/stories/StoreSwipeUseCase;)V", "", "swipeShown", "()V", "Lcom/expedia/bookings/androidcommon/videoplayer/VideoState;", "state", "Landroidx/media3/exoplayer/k;", "player", "storyOnClick", "(Lcom/expedia/bookings/androidcommon/videoplayer/VideoState;Landroidx/media3/exoplayer/k;)V", "Law3/e0;", "createFlow", "()Law3/e0;", "Le5/x$d;", "createListener", "(Law3/e0;)Le5/x$d;", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "getUrl", "(I)Ljava/lang/String;", "position", "getIndex", "(I)I", "setPlayerSound", "(Landroidx/media3/exoplayer/k;)V", "pageIndex", "Law3/j;", "createPageFlowCollector", "(Landroidx/media3/exoplayer/k;I)Law3/j;", "getText", "Landroid/content/Context;", "context", "ctaClicked", "(ILandroid/content/Context;)V", ShortJourneyConstants.SHORT_JOURNEY_PAGE_TITLE, "Landroidx/lifecycle/u;", "createObserver", "(Landroidx/media3/exoplayer/k;I)Landroidx/lifecycle/u;", "close", "Landroid/net/ConnectivityManager;", "cm", "updateNetwork", "(Landroid/net/ConnectivityManager;)V", "Lcom/expedia/bookings/stories/StoryCTA;", "Lcom/expedia/bookings/androidcommon/stories/StoriesActivityTracking;", "Lcom/expedia/bookings/androidcommon/videoplayer/PlayerListenerProvider;", "Lcom/expedia/bookings/stories/StoreSwipeUseCase;", "", "isLanding", "Z", "Landroidx/media3/datasource/a$a;", "getDataSourceFactory", "Landroidx/media3/datasource/a$a;", "getGetDataSourceFactory", "()Landroidx/media3/datasource/a$a;", "", "Lcom/expedia/bookings/stories/Story;", "stories", "Ljava/util/List;", "Law3/s0;", "animationShown", "Law3/s0;", "getAnimationShown", "()Law3/s0;", "_isOnline", "Law3/e0;", "isOnline", "Landroid/net/ConnectivityManager$NetworkCallback;", "networkCallback", "Landroid/net/ConnectivityManager$NetworkCallback;", "getNetworkCallback", "()Landroid/net/ConnectivityManager$NetworkCallback;", "Landroidx/compose/foundation/pager/PagerState;", "pagerState", "Landroidx/compose/foundation/pager/PagerState;", "getPagerState", "()Landroidx/compose/foundation/pager/PagerState;", "_soundState", "soundState", "getSoundState", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class StoriesActivityViewModel extends AbstractC4086d1 {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC5597e0<Boolean> _isOnline;

    @NotNull
    private final InterfaceC5597e0<Boolean> _soundState;

    @NotNull
    private final InterfaceC5625s0<Boolean> animationShown;

    @NotNull
    private final StoryCTA cta;

    @NotNull
    private final InterfaceC4223a.a getDataSourceFactory;
    private boolean isLanding;

    @NotNull
    private final InterfaceC5625s0<Boolean> isOnline;

    @NotNull
    private final PlayerListenerProvider listenerProvider;

    @NotNull
    private final ConnectivityManager.NetworkCallback networkCallback;

    @NotNull
    private final PagerState pagerState;

    @NotNull
    private final InterfaceC5625s0<Boolean> soundState;

    @NotNull
    private final StoreSwipeUseCase storeSwipeUseCase;

    @NotNull
    private final List<Story> stories;

    @NotNull
    private final StoriesActivityTracking tracking;

    /* compiled from: StoriesActivityViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.stories.StoriesActivityViewModel$storyOnClick$1", m123675f = "StoriesActivityViewModel.kt", m123676l = {78}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.stories.StoriesActivityViewModel$storyOnClick$1 */
    public static final class C127161 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C127161(Continuation<? super C127161> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return StoriesActivityViewModel.this.new C127161(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5597e0 interfaceC5597e0 = StoriesActivityViewModel.this._soundState;
                Boolean boolM123669a = Boxing.m123669a(!StoriesActivityViewModel.this.getSoundState().getValue().booleanValue());
                this.label = 1;
                if (interfaceC5597e0.emit(boolM123669a, this) == objM68194g) {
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
            return ((C127161) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public StoriesActivityViewModel(@NotNull StoriesRepo repo, @NotNull StoryCTA cta, @NotNull StoriesActivityTracking tracking, @NotNull StoriesCache cache, @NotNull PlayerListenerProvider listenerProvider, @NotNull StoreSwipeUseCase storeSwipeUseCase) {
        Intrinsics.checkNotNullParameter(repo, "repo");
        Intrinsics.checkNotNullParameter(cta, "cta");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(cache, "cache");
        Intrinsics.checkNotNullParameter(listenerProvider, "listenerProvider");
        Intrinsics.checkNotNullParameter(storeSwipeUseCase, "storeSwipeUseCase");
        this.cta = cta;
        this.tracking = tracking;
        this.listenerProvider = listenerProvider;
        this.storeSwipeUseCase = storeSwipeUseCase;
        this.isLanding = true;
        this.getDataSourceFactory = cache.getCacheDataSourceFactory();
        this.stories = repo.getStories().getValue();
        this.animationShown = repo.getAnimationShown();
        Boolean bool = Boolean.TRUE;
        InterfaceC5597e0<Boolean> interfaceC5597e0M25784a = C5629u0.m25784a(bool);
        this._isOnline = interfaceC5597e0M25784a;
        this.isOnline = interfaceC5597e0M25784a;
        this.networkCallback = new ConnectivityManager.NetworkCallback() { // from class: com.expedia.bookings.stories.StoriesActivityViewModel$networkCallback$1
            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onAvailable(Network network) {
                Intrinsics.checkNotNullParameter(network, "network");
                super.onAvailable(network);
                this.this$0._isOnline.setValue(Boolean.TRUE);
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onLost(Network network) {
                Intrinsics.checkNotNullParameter(network, "network");
                super.onLost(network);
                this.this$0._isOnline.setValue(Boolean.FALSE);
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onUnavailable() {
                super.onUnavailable();
                this.this$0._isOnline.setValue(Boolean.FALSE);
            }
        };
        this.pagerState = new PagerState() { // from class: com.expedia.bookings.stories.StoriesActivityViewModel$pagerState$1
            private final int pageCount = Integer.MAX_VALUE;

            @Override // androidx.compose.foundation.pager.PagerState
            public int getPageCount() {
                return this.pageCount;
            }
        };
        InterfaceC5597e0<Boolean> interfaceC5597e0M25784a2 = C5629u0.m25784a(bool);
        this._soundState = interfaceC5597e0M25784a2;
        this.soundState = interfaceC5597e0M25784a2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createObserver$lambda$1(InterfaceC4371k interfaceC4371k, StoriesActivityViewModel storiesActivityViewModel, int i14, InterfaceC4149x interfaceC4149x, AbstractC4126q.a event) {
        Intrinsics.checkNotNullParameter(interfaceC4149x, "<unused var>");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event == AbstractC4126q.a.ON_PAUSE) {
            interfaceC4371k.mo20946Q(false);
            return;
        }
        if (event == AbstractC4126q.a.ON_RESUME && storiesActivityViewModel.pagerState.getSettledPage() == i14) {
            interfaceC4371k.mo20946Q(true);
        } else if (event == AbstractC4126q.a.ON_DESTROY) {
            interfaceC4371k.stop();
            interfaceC4371k.release();
        }
    }

    public final void close() {
        this.tracking.closeButtonClicked(this.stories.get(getIndex(this.pagerState.getCurrentPage())).getVideoId());
    }

    @NotNull
    public final InterfaceC5597e0<VideoState> createFlow() {
        return C5629u0.m25784a(VideoState.Playing.INSTANCE);
    }

    @NotNull
    public final InterfaceC24027x.d createListener(@NotNull InterfaceC5597e0<VideoState> state) {
        Intrinsics.checkNotNullParameter(state, "state");
        return this.listenerProvider.listener(state);
    }

    @NotNull
    public final InterfaceC4139u createObserver(@NotNull final InterfaceC4371k player, final int page) {
        Intrinsics.checkNotNullParameter(player, "player");
        return new InterfaceC4139u() { // from class: com.expedia.bookings.stories.d
            @Override // androidx.view.InterfaceC4139u
            public final void onStateChanged(InterfaceC4149x interfaceC4149x, AbstractC4126q.a aVar) {
                StoriesActivityViewModel.createObserver$lambda$1(player, this, page, interfaceC4149x, aVar);
            }
        };
    }

    @NotNull
    public final InterfaceC5606j<Integer> createPageFlowCollector(@NotNull final InterfaceC4371k player, final int pageIndex) {
        Intrinsics.checkNotNullParameter(player, "player");
        return new InterfaceC5606j() { // from class: com.expedia.bookings.stories.StoriesActivityViewModel.createPageFlowCollector.1
            @Override // aw3.InterfaceC5606j
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return emit(((Number) obj).intValue(), (Continuation<? super Unit>) continuation);
            }

            public final Object emit(int i14, Continuation<? super Unit> continuation) {
                if (pageIndex == this.getPagerState().getSettledPage()) {
                    player.mo20963b();
                    player.mo21007v();
                    player.mo70627f();
                    String videoId = ((Story) this.stories.get(this.getIndex(pageIndex))).getVideoId();
                    this.tracking.videoImpression(videoId);
                    if (this.isLanding) {
                        this.isLanding = false;
                    } else {
                        if (!this.getAnimationShown().getValue().booleanValue()) {
                            this.swipeShown();
                        }
                        this.tracking.swipeAction(videoId);
                    }
                } else {
                    player.mo70624c();
                    player.mo70628l0();
                }
                return Unit.f159932a;
            }
        };
    }

    public final void ctaClicked(int index, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Story story = this.stories.get(index);
        this.tracking.buttonClick(story.getVideoId());
        this.cta.clicked(story, context);
    }

    @NotNull
    public final InterfaceC5625s0<Boolean> getAnimationShown() {
        return this.animationShown;
    }

    @NotNull
    public final InterfaceC4223a.a getGetDataSourceFactory() {
        return this.getDataSourceFactory;
    }

    public final int getIndex(int position) {
        return position % this.stories.size();
    }

    @NotNull
    public final ConnectivityManager.NetworkCallback getNetworkCallback() {
        return this.networkCallback;
    }

    @NotNull
    public final PagerState getPagerState() {
        return this.pagerState;
    }

    @NotNull
    public final InterfaceC5625s0<Boolean> getSoundState() {
        return this.soundState;
    }

    @NotNull
    public final String getText(int index) {
        return this.cta.getTitle(this.stories.get(index));
    }

    @NotNull
    public final String getUrl(int index) {
        return this.stories.get(index).getFullScreenVideoURL();
    }

    @NotNull
    public final InterfaceC5625s0<Boolean> isOnline() {
        return this.isOnline;
    }

    public final void setPlayerSound(@NotNull InterfaceC4371k player) {
        Intrinsics.checkNotNullParameter(player, "player");
        player.mo20976h(this.soundState.getValue().booleanValue() ? 1.0f : 0.0f);
    }

    public final void storyOnClick(@NotNull VideoState state, @NotNull InterfaceC4371k player) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(player, "player");
        if (state instanceof VideoState.Error) {
            player.mo20963b();
        } else if (state instanceof VideoState.Playing) {
            C84086k.m264625d(C4089e1.m18680a(this), null, null, new C127161(null), 3, null);
        }
    }

    public final void swipeShown() {
        this.storeSwipeUseCase.invoke();
    }

    public final void updateNetwork(ConnectivityManager cm4) {
        this._isOnline.setValue(Boolean.valueOf(((cm4 != null ? cm4.getActiveNetwork() : null) == null || cm4.getNetworkCapabilities(cm4.getActiveNetwork()) == null) ? false : true));
    }
}
