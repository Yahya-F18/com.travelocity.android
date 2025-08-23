package androidx.media3.exoplayer.video;

import android.view.Surface;
import androidx.media3.common.C4165a;
import java.util.concurrent.Executor;
import p200e5.C24012i0;

/* loaded from: classes.dex */
public interface VideoSink {

    public static final class VideoSinkException extends Exception {

        /* renamed from: d */
        public final C4165a f24870d;

        public VideoSinkException(Throwable th4, C4165a c4165a) {
            super(th4);
            this.f24870d = c4165a;
        }
    }

    /* renamed from: a */
    long mo21413a(long j14, boolean z14);

    /* renamed from: b */
    boolean mo21414b();

    /* renamed from: c */
    Surface mo21415c();

    /* renamed from: d */
    void mo21416d(InterfaceC4470a interfaceC4470a, Executor executor);

    /* renamed from: e */
    void mo21417e(int i14, C4165a c4165a);

    /* renamed from: f */
    void mo21418f(long j14, long j15) throws VideoSinkException;

    void flush();

    /* renamed from: g */
    boolean mo21419g();

    /* renamed from: h */
    void mo21420h(float f14);

    boolean isReady();

    /* renamed from: androidx.media3.exoplayer.video.VideoSink$a */
    public interface InterfaceC4470a {

        /* renamed from: a */
        public static final InterfaceC4470a f24871a = new a();

        /* renamed from: a */
        void mo21421a(VideoSink videoSink);

        /* renamed from: b */
        void mo21422b(VideoSink videoSink, C24012i0 c24012i0);

        /* renamed from: c */
        void mo21423c(VideoSink videoSink);

        /* renamed from: androidx.media3.exoplayer.video.VideoSink$a$a */
        public class a implements InterfaceC4470a {
            @Override // androidx.media3.exoplayer.video.VideoSink.InterfaceC4470a
            /* renamed from: a */
            public void mo21421a(VideoSink videoSink) {
            }

            @Override // androidx.media3.exoplayer.video.VideoSink.InterfaceC4470a
            /* renamed from: c */
            public void mo21423c(VideoSink videoSink) {
            }

            @Override // androidx.media3.exoplayer.video.VideoSink.InterfaceC4470a
            /* renamed from: b */
            public void mo21422b(VideoSink videoSink, C24012i0 c24012i0) {
            }
        }
    }
}
