package androidx.media3.exoplayer.video;

import android.view.Surface;
import androidx.media3.common.C4165a;
import androidx.media3.common.util.C4177a0;
import androidx.media3.common.util.InterfaceC4182d;
import androidx.media3.exoplayer.video.VideoSink;
import java.util.List;
import p200e5.InterfaceC24018o;
import p800z5.InterfaceC86850i;

/* compiled from: VideoSinkProvider.java */
/* renamed from: androidx.media3.exoplayer.video.f */
/* loaded from: classes.dex */
public interface InterfaceC4476f {
    /* renamed from: a */
    void mo21436a(C4473c c4473c);

    /* renamed from: b */
    void mo21437b(InterfaceC86850i interfaceC86850i);

    /* renamed from: c */
    C4473c mo21438c();

    /* renamed from: d */
    void mo21439d(C4165a c4165a) throws VideoSink.VideoSinkException;

    /* renamed from: f */
    void mo21441f(Surface surface, C4177a0 c4177a0);

    /* renamed from: g */
    void mo21442g(InterfaceC4182d interfaceC4182d);

    /* renamed from: h */
    VideoSink mo21443h();

    boolean isInitialized();

    /* renamed from: j */
    void mo21445j(List<InterfaceC24018o> list);

    /* renamed from: k */
    void mo21446k();

    /* renamed from: l */
    void mo21447l(long j14);

    void release();
}
