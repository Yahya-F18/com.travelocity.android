package fz2;

import android.media.AudioAttributes;
import android.media.MediaPlayer;
import android.util.Log;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AudioPlayer.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\bJ\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0016\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0018\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0015¨\u0006\u0019"}, m122960d2 = {"Lfz2/f;", "", "", "url", "<init>", "(Ljava/lang/String;)V", "", "e", "()V", "j", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getUrl", "()Ljava/lang/String;", "Landroid/media/MediaPlayer;", "b", "Landroid/media/MediaPlayer;", "mediaPlayer", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "J", "lastPlayedTime", "d", "throttlePeriod", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fz2.f */
/* loaded from: classes2.dex */
public final class C28626f {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String url;

    /* renamed from: b, reason: from kotlin metadata */
    public MediaPlayer mediaPlayer;

    /* renamed from: c, reason: from kotlin metadata */
    public long lastPlayedTime;

    /* renamed from: d, reason: from kotlin metadata */
    public final long throttlePeriod;

    public C28626f(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.url = url;
        this.throttlePeriod = TimeUnit.SECONDS.toMillis(2L);
    }

    /* renamed from: g */
    public static final void m85241g(MediaPlayer mediaPlayer, MediaPlayer mediaPlayer2) throws IllegalStateException {
        mediaPlayer.start();
    }

    /* renamed from: h */
    public static final void m85242h(MediaPlayer mediaPlayer) {
        mediaPlayer.release();
    }

    /* renamed from: i */
    public static final boolean m85243i(MediaPlayer mediaPlayer, int i14, int i15) {
        Log.e("MediaPlayer", "Error occurred: what=" + i14 + ", extra=" + i15);
        return true;
    }

    /* renamed from: k */
    public static final void m85244k(MediaPlayer mediaPlayer) {
        mediaPlayer.release();
    }

    /* renamed from: e */
    public final void m85245e() throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        if (System.currentTimeMillis() - this.lastPlayedTime >= this.throttlePeriod) {
            this.lastPlayedTime = System.currentTimeMillis();
            m85246f();
        }
    }

    /* renamed from: f */
    public final void m85246f() throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        final MediaPlayer mediaPlayer = new MediaPlayer();
        this.mediaPlayer = mediaPlayer;
        mediaPlayer.setAudioAttributes(new AudioAttributes.Builder().setContentType(2).setUsage(1).build());
        try {
            mediaPlayer.setDataSource(this.url);
            mediaPlayer.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: fz2.b
                @Override // android.media.MediaPlayer.OnPreparedListener
                public final void onPrepared(MediaPlayer mediaPlayer2) throws IllegalStateException {
                    C28626f.m85241g(mediaPlayer, mediaPlayer2);
                }
            });
            mediaPlayer.prepareAsync();
            mediaPlayer.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: fz2.c
                @Override // android.media.MediaPlayer.OnCompletionListener
                public final void onCompletion(MediaPlayer mediaPlayer2) {
                    C28626f.m85242h(mediaPlayer2);
                }
            });
            mediaPlayer.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: fz2.d
                @Override // android.media.MediaPlayer.OnErrorListener
                public final boolean onError(MediaPlayer mediaPlayer2, int i14, int i15) {
                    return C28626f.m85243i(mediaPlayer2, i14, i15);
                }
            });
        } catch (Exception e14) {
            Log.e("MediaPlayer", "Error setting data source", e14);
        }
    }

    /* renamed from: j */
    public final void m85247j() {
        MediaPlayer mediaPlayer = this.mediaPlayer;
        if (mediaPlayer != null) {
            mediaPlayer.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: fz2.e
                @Override // android.media.MediaPlayer.OnCompletionListener
                public final void onCompletion(MediaPlayer mediaPlayer2) {
                    C28626f.m85244k(mediaPlayer2);
                }
            });
        }
        this.mediaPlayer = null;
    }
}
