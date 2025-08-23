package p425m5;

import android.os.Looper;
import androidx.media3.common.C4165a;
import androidx.media3.exoplayer.C4336e;
import androidx.media3.exoplayer.C4340f;
import androidx.media3.exoplayer.audio.AudioSink;
import androidx.media3.exoplayer.drm.InterfaceC4327b;
import androidx.media3.exoplayer.source.InterfaceC4434l;
import androidx.media3.exoplayer.source.InterfaceC4435m;
import java.util.List;
import p200e5.InterfaceC24027x;
import p765y5.InterfaceC84843d;

/* compiled from: AnalyticsCollector.java */
/* renamed from: m5.a */
/* loaded from: classes.dex */
public interface InterfaceC46179a extends InterfaceC24027x.d, InterfaceC4435m, InterfaceC84843d.a, InterfaceC4327b {
    /* renamed from: B */
    void mo145629B(List<InterfaceC4434l.b> list, InterfaceC4434l.b bVar);

    /* renamed from: N */
    void mo145630N(InterfaceC24027x interfaceC24027x, Looper looper);

    /* renamed from: U */
    void mo145631U(InterfaceC46184b interfaceC46184b);

    /* renamed from: Z */
    void mo145632Z();

    /* renamed from: a */
    void mo145633a(AudioSink.C4246a c4246a);

    /* renamed from: b */
    void mo145634b(AudioSink.C4246a c4246a);

    /* renamed from: c */
    void mo145635c(Exception exc);

    /* renamed from: d */
    void mo145636d(String str);

    /* renamed from: e */
    void mo145637e(String str);

    /* renamed from: f */
    void mo145638f(String str, long j14, long j15);

    /* renamed from: g */
    void mo145639g(C4336e c4336e);

    /* renamed from: h */
    void mo145640h(C4336e c4336e);

    /* renamed from: l */
    void mo145641l(C4165a c4165a, C4340f c4340f);

    /* renamed from: m */
    void mo145642m(C4336e c4336e);

    /* renamed from: n */
    void mo145643n(int i14, long j14);

    /* renamed from: o */
    void mo145644o(Exception exc);

    /* renamed from: p */
    void mo145645p(long j14, int i14);

    /* renamed from: q */
    void mo145646q(String str, long j14, long j15);

    /* renamed from: r */
    void mo145647r(long j14);

    void release();

    /* renamed from: s */
    void mo145648s(Exception exc);

    /* renamed from: t */
    void mo145649t(Object obj, long j14);

    /* renamed from: u */
    void mo145650u(C4165a c4165a, C4340f c4340f);

    /* renamed from: v */
    void mo145651v(C4336e c4336e);

    /* renamed from: w */
    void mo145652w(int i14, long j14, long j15);
}
