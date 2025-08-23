package com.expedia.bookings.androidcommon.stories;

import androidx.media3.exoplayer.InterfaceC4371k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.androidcommon.videoplayer.PlayerListenerProvider;
import com.expedia.bookings.androidcommon.videoplayer.VideoState;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p200e5.InterfaceC24027x;

/* compiled from: StoriesCarouselViewModel.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001d\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\f0\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/stories/StoriesCarouselViewModel;", "", "Lcom/expedia/bookings/androidcommon/videoplayer/PlayerListenerProvider;", "listenerProvider", "<init>", "(Lcom/expedia/bookings/androidcommon/videoplayer/PlayerListenerProvider;)V", "Landroidx/media3/exoplayer/k;", "player", "", "retryOnClick", "(Landroidx/media3/exoplayer/k;)V", "Law3/e0;", "Lcom/expedia/bookings/androidcommon/videoplayer/VideoState;", "_videoStateFlow", "Law3/e0;", "Le5/x$d;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Le5/x$d;", "getListener", "()Le5/x$d;", "Law3/s0;", "videoStateFlow", "Law3/s0;", "getVideoStateFlow", "()Law3/s0;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class StoriesCarouselViewModel {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC5597e0<VideoState> _videoStateFlow;

    @NotNull
    private final InterfaceC24027x.d listener;

    @NotNull
    private final InterfaceC5625s0<VideoState> videoStateFlow;

    public StoriesCarouselViewModel(@NotNull PlayerListenerProvider listenerProvider) {
        Intrinsics.checkNotNullParameter(listenerProvider, "listenerProvider");
        InterfaceC5597e0<VideoState> interfaceC5597e0M25784a = C5629u0.m25784a(VideoState.Playing.INSTANCE);
        this._videoStateFlow = interfaceC5597e0M25784a;
        this.listener = listenerProvider.listener(interfaceC5597e0M25784a);
        this.videoStateFlow = interfaceC5597e0M25784a;
    }

    @NotNull
    public final InterfaceC24027x.d getListener() {
        return this.listener;
    }

    @NotNull
    public final InterfaceC5625s0<VideoState> getVideoStateFlow() {
        return this.videoStateFlow;
    }

    public final void retryOnClick(@NotNull InterfaceC4371k player) {
        Intrinsics.checkNotNullParameter(player, "player");
        player.mo20963b();
    }
}
