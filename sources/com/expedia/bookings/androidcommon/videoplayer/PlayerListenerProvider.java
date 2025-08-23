package com.expedia.bookings.androidcommon.videoplayer;

import androidx.media3.common.C4171b;
import androidx.media3.common.PlaybackException;
import aw3.InterfaceC5597e0;
import com.expedia.bookings.androidcommon.videoplayer.VideoState;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p200e5.AbstractC23998b0;
import p200e5.C24001d;
import p200e5.C24004e0;
import p200e5.C24006f0;
import p200e5.C24012i0;
import p200e5.C24017n;
import p200e5.C24023t;
import p200e5.C24026w;
import p200e5.InterfaceC24027x;
import p261g5.C28880a;
import p261g5.C28881b;

/* compiled from: PlayerListenerProvider.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/videoplayer/PlayerListenerProvider;", "", "<init>", "()V", "Law3/e0;", "Lcom/expedia/bookings/androidcommon/videoplayer/VideoState;", "state", "Le5/x$d;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "(Law3/e0;)Le5/x$d;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class PlayerListenerProvider {
    public static final int $stable = 0;

    @NotNull
    public final InterfaceC24027x.d listener(@NotNull final InterfaceC5597e0<VideoState> state) {
        Intrinsics.checkNotNullParameter(state, "state");
        return new InterfaceC24027x.d() { // from class: com.expedia.bookings.androidcommon.videoplayer.PlayerListenerProvider.listener.1
            @Override // p200e5.InterfaceC24027x.d
            public /* bridge */ /* synthetic */ void onAudioAttributesChanged(C24001d c24001d) {
                super.onAudioAttributesChanged(c24001d);
            }

            @Override // p200e5.InterfaceC24027x.d
            public /* bridge */ /* synthetic */ void onAudioSessionIdChanged(int i14) {
                super.onAudioSessionIdChanged(i14);
            }

            @Override // p200e5.InterfaceC24027x.d
            public /* bridge */ /* synthetic */ void onAvailableCommandsChanged(InterfaceC24027x.b bVar) {
                super.onAvailableCommandsChanged(bVar);
            }

            @Override // p200e5.InterfaceC24027x.d
            public /* bridge */ /* synthetic */ void onCues(C28881b c28881b) {
                super.onCues(c28881b);
            }

            @Override // p200e5.InterfaceC24027x.d
            public /* bridge */ /* synthetic */ void onDeviceInfoChanged(C24017n c24017n) {
                super.onDeviceInfoChanged(c24017n);
            }

            @Override // p200e5.InterfaceC24027x.d
            public /* bridge */ /* synthetic */ void onDeviceVolumeChanged(int i14, boolean z14) {
                super.onDeviceVolumeChanged(i14, z14);
            }

            @Override // p200e5.InterfaceC24027x.d
            public /* bridge */ /* synthetic */ void onEvents(InterfaceC24027x interfaceC24027x, InterfaceC24027x.c cVar) {
                super.onEvents(interfaceC24027x, cVar);
            }

            @Override // p200e5.InterfaceC24027x.d
            public /* bridge */ /* synthetic */ void onIsLoadingChanged(boolean z14) {
                super.onIsLoadingChanged(z14);
            }

            @Override // p200e5.InterfaceC24027x.d
            public /* bridge */ /* synthetic */ void onIsPlayingChanged(boolean z14) {
                super.onIsPlayingChanged(z14);
            }

            @Override // p200e5.InterfaceC24027x.d
            @Deprecated
            public /* bridge */ /* synthetic */ void onLoadingChanged(boolean z14) {
                super.onLoadingChanged(z14);
            }

            @Override // p200e5.InterfaceC24027x.d
            public /* bridge */ /* synthetic */ void onMaxSeekToPreviousPositionChanged(long j14) {
                super.onMaxSeekToPreviousPositionChanged(j14);
            }

            @Override // p200e5.InterfaceC24027x.d
            public /* bridge */ /* synthetic */ void onMediaItemTransition(C24023t c24023t, int i14) {
                super.onMediaItemTransition(c24023t, i14);
            }

            @Override // p200e5.InterfaceC24027x.d
            public /* bridge */ /* synthetic */ void onMediaMetadataChanged(C4171b c4171b) {
                super.onMediaMetadataChanged(c4171b);
            }

            @Override // p200e5.InterfaceC24027x.d
            public /* bridge */ /* synthetic */ void onMetadata(androidx.media3.common.Metadata metadata) {
                super.onMetadata(metadata);
            }

            @Override // p200e5.InterfaceC24027x.d
            public /* bridge */ /* synthetic */ void onPlayWhenReadyChanged(boolean z14, int i14) {
                super.onPlayWhenReadyChanged(z14, i14);
            }

            @Override // p200e5.InterfaceC24027x.d
            public /* bridge */ /* synthetic */ void onPlaybackParametersChanged(C24026w c24026w) {
                super.onPlaybackParametersChanged(c24026w);
            }

            @Override // p200e5.InterfaceC24027x.d
            public void onPlaybackStateChanged(int playbackState) {
                super.onPlaybackStateChanged(playbackState);
                if (playbackState == 2) {
                    state.setValue(VideoState.Loading.INSTANCE);
                } else {
                    if (playbackState != 3) {
                        return;
                    }
                    state.setValue(VideoState.Playing.INSTANCE);
                }
            }

            @Override // p200e5.InterfaceC24027x.d
            public /* bridge */ /* synthetic */ void onPlaybackSuppressionReasonChanged(int i14) {
                super.onPlaybackSuppressionReasonChanged(i14);
            }

            @Override // p200e5.InterfaceC24027x.d
            public void onPlayerError(PlaybackException error) {
                Intrinsics.checkNotNullParameter(error, "error");
                super.onPlayerError(error);
                state.setValue(VideoState.Error.INSTANCE);
            }

            @Override // p200e5.InterfaceC24027x.d
            public /* bridge */ /* synthetic */ void onPlayerErrorChanged(PlaybackException playbackException) {
                super.onPlayerErrorChanged(playbackException);
            }

            @Override // p200e5.InterfaceC24027x.d
            @Deprecated
            public /* bridge */ /* synthetic */ void onPlayerStateChanged(boolean z14, int i14) {
                super.onPlayerStateChanged(z14, i14);
            }

            @Override // p200e5.InterfaceC24027x.d
            public /* bridge */ /* synthetic */ void onPlaylistMetadataChanged(C4171b c4171b) {
                super.onPlaylistMetadataChanged(c4171b);
            }

            @Override // p200e5.InterfaceC24027x.d
            @Deprecated
            public /* bridge */ /* synthetic */ void onPositionDiscontinuity(int i14) {
                super.onPositionDiscontinuity(i14);
            }

            @Override // p200e5.InterfaceC24027x.d
            public /* bridge */ /* synthetic */ void onRenderedFirstFrame() {
                super.onRenderedFirstFrame();
            }

            @Override // p200e5.InterfaceC24027x.d
            public /* bridge */ /* synthetic */ void onRepeatModeChanged(int i14) {
                super.onRepeatModeChanged(i14);
            }

            @Override // p200e5.InterfaceC24027x.d
            public /* bridge */ /* synthetic */ void onSeekBackIncrementChanged(long j14) {
                super.onSeekBackIncrementChanged(j14);
            }

            @Override // p200e5.InterfaceC24027x.d
            public /* bridge */ /* synthetic */ void onSeekForwardIncrementChanged(long j14) {
                super.onSeekForwardIncrementChanged(j14);
            }

            @Override // p200e5.InterfaceC24027x.d
            public /* bridge */ /* synthetic */ void onShuffleModeEnabledChanged(boolean z14) {
                super.onShuffleModeEnabledChanged(z14);
            }

            @Override // p200e5.InterfaceC24027x.d
            public /* bridge */ /* synthetic */ void onSkipSilenceEnabledChanged(boolean z14) {
                super.onSkipSilenceEnabledChanged(z14);
            }

            @Override // p200e5.InterfaceC24027x.d
            public /* bridge */ /* synthetic */ void onSurfaceSizeChanged(int i14, int i15) {
                super.onSurfaceSizeChanged(i14, i15);
            }

            @Override // p200e5.InterfaceC24027x.d
            public /* bridge */ /* synthetic */ void onTimelineChanged(AbstractC23998b0 abstractC23998b0, int i14) {
                super.onTimelineChanged(abstractC23998b0, i14);
            }

            @Override // p200e5.InterfaceC24027x.d
            public /* bridge */ /* synthetic */ void onTrackSelectionParametersChanged(C24004e0 c24004e0) {
                super.onTrackSelectionParametersChanged(c24004e0);
            }

            @Override // p200e5.InterfaceC24027x.d
            public /* bridge */ /* synthetic */ void onTracksChanged(C24006f0 c24006f0) {
                super.onTracksChanged(c24006f0);
            }

            @Override // p200e5.InterfaceC24027x.d
            public /* bridge */ /* synthetic */ void onVideoSizeChanged(C24012i0 c24012i0) {
                super.onVideoSizeChanged(c24012i0);
            }

            @Override // p200e5.InterfaceC24027x.d
            public /* bridge */ /* synthetic */ void onVolumeChanged(float f14) {
                super.onVolumeChanged(f14);
            }

            @Override // p200e5.InterfaceC24027x.d
            @Deprecated
            public /* bridge */ /* synthetic */ void onCues(List list) {
                super.onCues((List<C28880a>) list);
            }

            @Override // p200e5.InterfaceC24027x.d
            public /* bridge */ /* synthetic */ void onPositionDiscontinuity(InterfaceC24027x.e eVar, InterfaceC24027x.e eVar2, int i14) {
                super.onPositionDiscontinuity(eVar, eVar2, i14);
            }
        };
    }
}
