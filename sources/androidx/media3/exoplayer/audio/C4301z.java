package androidx.media3.exoplayer.audio;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioManager;
import androidx.media3.common.C4165a;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4197k0;
import androidx.media3.exoplayer.audio.C4277i;
import androidx.media3.exoplayer.audio.DefaultAudioSink;
import p200e5.C24001d;
import p200e5.C24025v;

/* compiled from: DefaultAudioOffloadSupportProvider.java */
/* renamed from: androidx.media3.exoplayer.audio.z */
/* loaded from: classes.dex */
public final class C4301z implements DefaultAudioSink.InterfaceC4251d {

    /* renamed from: a */
    public final Context f23569a;

    /* renamed from: b */
    public Boolean f23570b;

    /* compiled from: DefaultAudioOffloadSupportProvider.java */
    /* renamed from: androidx.media3.exoplayer.audio.z$a */
    public static final class a {
        /* renamed from: a */
        public static C4277i m19920a(AudioFormat audioFormat, AudioAttributes audioAttributes, boolean z14) {
            return !AudioManager.isOffloadedPlaybackSupported(audioFormat, audioAttributes) ? C4277i.f23425d : new C4277i.b().m19760e(true).m19762g(z14).m19759d();
        }
    }

    /* compiled from: DefaultAudioOffloadSupportProvider.java */
    /* renamed from: androidx.media3.exoplayer.audio.z$b */
    public static final class b {
        /* renamed from: a */
        public static C4277i m19921a(AudioFormat audioFormat, AudioAttributes audioAttributes, boolean z14) {
            int playbackOffloadSupport = AudioManager.getPlaybackOffloadSupport(audioFormat, audioAttributes);
            if (playbackOffloadSupport == 0) {
                return C4277i.f23425d;
            }
            return new C4277i.b().m19760e(true).m19761f(C4197k0.f23020a > 32 && playbackOffloadSupport == 2).m19762g(z14).m19759d();
        }
    }

    public C4301z(Context context) {
        this.f23569a = context;
    }

    @Override // androidx.media3.exoplayer.audio.DefaultAudioSink.InterfaceC4251d
    /* renamed from: a */
    public C4277i mo19683a(C4165a c4165a, C24001d c24001d) {
        C4176a.m19074e(c4165a);
        C4176a.m19074e(c24001d);
        int i14 = C4197k0.f23020a;
        if (i14 < 29 || c4165a.f22790z == -1) {
            return C4277i.f23425d;
        }
        boolean zM19919b = m19919b(this.f23569a);
        int iM70754f = C24025v.m70754f((String) C4176a.m19074e(c4165a.f22776l), c4165a.f22773i);
        if (iM70754f == 0 || i14 < C4197k0.m19204K(iM70754f)) {
            return C4277i.f23425d;
        }
        int iM19208M = C4197k0.m19208M(c4165a.f22789y);
        if (iM19208M == 0) {
            return C4277i.f23425d;
        }
        try {
            AudioFormat audioFormatM19206L = C4197k0.m19206L(c4165a.f22790z, iM19208M, iM70754f);
            return i14 >= 31 ? b.m19921a(audioFormatM19206L, c24001d.m70550a().f84363a, zM19919b) : a.m19920a(audioFormatM19206L, c24001d.m70550a().f84363a, zM19919b);
        } catch (IllegalArgumentException unused) {
            return C4277i.f23425d;
        }
    }

    /* renamed from: b */
    public final boolean m19919b(Context context) {
        AudioManager audioManager;
        Boolean bool = this.f23570b;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (context == null || (audioManager = (AudioManager) context.getSystemService("audio")) == null) {
            this.f23570b = Boolean.FALSE;
        } else {
            String parameters = audioManager.getParameters("offloadVariableRateSupported");
            this.f23570b = Boolean.valueOf(parameters != null && parameters.equals("offloadVariableRateSupported=1"));
        }
        return this.f23570b.booleanValue();
    }
}
