package androidx.media3.exoplayer;

import android.content.Context;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Handler;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4197k0;
import androidx.media3.common.util.C4203p;
import p200e5.C24001d;

/* compiled from: AudioFocusManager.java */
/* renamed from: androidx.media3.exoplayer.c */
/* loaded from: classes.dex */
public final class C4306c {

    /* renamed from: a */
    public final AudioManager f23578a;

    /* renamed from: b */
    public final a f23579b;

    /* renamed from: c */
    public b f23580c;

    /* renamed from: d */
    public C24001d f23581d;

    /* renamed from: f */
    public int f23583f;

    /* renamed from: h */
    public AudioFocusRequest f23585h;

    /* renamed from: i */
    public boolean f23586i;

    /* renamed from: g */
    public float f23584g = 1.0f;

    /* renamed from: e */
    public int f23582e = 0;

    /* compiled from: AudioFocusManager.java */
    /* renamed from: androidx.media3.exoplayer.c$a */
    public class a implements AudioManager.OnAudioFocusChangeListener {

        /* renamed from: a */
        public final Handler f23587a;

        public a(Handler handler) {
            this.f23587a = handler;
        }

        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        public void onAudioFocusChange(final int i14) {
            this.f23587a.post(new Runnable() { // from class: androidx.media3.exoplayer.b
                @Override // java.lang.Runnable
                public final void run() {
                    C4306c.this.m19929h(i14);
                }
            });
        }
    }

    /* compiled from: AudioFocusManager.java */
    /* renamed from: androidx.media3.exoplayer.c$b */
    public interface b {
        /* renamed from: D */
        void mo19940D(float f14);

        /* renamed from: E */
        void mo19941E(int i14);
    }

    public C4306c(Context context, Handler handler, b bVar) {
        this.f23578a = (AudioManager) C4176a.m19074e((AudioManager) context.getApplicationContext().getSystemService("audio"));
        this.f23580c = bVar;
        this.f23579b = new a(handler);
    }

    /* renamed from: e */
    public static int m19923e(C24001d c24001d) {
        if (c24001d == null) {
            return 0;
        }
        switch (c24001d.f84359c) {
            case 0:
                C4203p.m19342h("AudioFocusManager", "Specify a proper usage in the audio attributes for audio focus handling. Using AUDIOFOCUS_GAIN by default.");
                return 1;
            case 1:
            case 14:
                return 1;
            case 2:
            case 4:
                return 2;
            case 3:
                return 0;
            case 11:
                if (c24001d.f84357a == 1) {
                    return 2;
                }
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 12:
            case 13:
                return 3;
            case 15:
            default:
                C4203p.m19342h("AudioFocusManager", "Unidentified audio usage: " + c24001d.f84359c);
                return 0;
            case 16:
                return C4197k0.f23020a >= 19 ? 4 : 2;
        }
    }

    /* renamed from: a */
    public final void m19924a() {
        this.f23578a.abandonAudioFocus(this.f23579b);
    }

    /* renamed from: b */
    public final void m19925b() {
        if (this.f23582e == 0) {
            return;
        }
        if (C4197k0.f23020a >= 26) {
            m19926c();
        } else {
            m19924a();
        }
        m19935n(0);
    }

    /* renamed from: c */
    public final void m19926c() {
        AudioFocusRequest audioFocusRequest = this.f23585h;
        if (audioFocusRequest != null) {
            this.f23578a.abandonAudioFocusRequest(audioFocusRequest);
        }
    }

    /* renamed from: f */
    public final void m19927f(int i14) {
        b bVar = this.f23580c;
        if (bVar != null) {
            bVar.mo19941E(i14);
        }
    }

    /* renamed from: g */
    public float m19928g() {
        return this.f23584g;
    }

    /* renamed from: h */
    public final void m19929h(int i14) {
        if (i14 == -3 || i14 == -2) {
            if (i14 != -2 && !m19938q()) {
                m19935n(3);
                return;
            } else {
                m19927f(0);
                m19935n(2);
                return;
            }
        }
        if (i14 == -1) {
            m19927f(-1);
            m19925b();
        } else if (i14 == 1) {
            m19935n(1);
            m19927f(1);
        } else {
            C4203p.m19342h("AudioFocusManager", "Unknown focus change type: " + i14);
        }
    }

    /* renamed from: i */
    public void m19930i() {
        this.f23580c = null;
        m19925b();
    }

    /* renamed from: j */
    public final int m19931j() {
        if (this.f23582e == 1) {
            return 1;
        }
        if ((C4197k0.f23020a >= 26 ? m19933l() : m19932k()) == 1) {
            m19935n(1);
            return 1;
        }
        m19935n(0);
        return -1;
    }

    /* renamed from: k */
    public final int m19932k() {
        return this.f23578a.requestAudioFocus(this.f23579b, C4197k0.m19282p0(((C24001d) C4176a.m19074e(this.f23581d)).f84359c), this.f23583f);
    }

    /* renamed from: l */
    public final int m19933l() {
        AudioFocusRequest audioFocusRequest = this.f23585h;
        if (audioFocusRequest == null || this.f23586i) {
            this.f23585h = (audioFocusRequest == null ? new AudioFocusRequest.Builder(this.f23583f) : new AudioFocusRequest.Builder(this.f23585h)).setAudioAttributes(((C24001d) C4176a.m19074e(this.f23581d)).m70550a().f84363a).setWillPauseWhenDucked(m19938q()).setOnAudioFocusChangeListener(this.f23579b).build();
            this.f23586i = false;
        }
        return this.f23578a.requestAudioFocus(this.f23585h);
    }

    /* renamed from: m */
    public void m19934m(C24001d c24001d) {
        if (C4197k0.m19242c(this.f23581d, c24001d)) {
            return;
        }
        this.f23581d = c24001d;
        int iM19923e = m19923e(c24001d);
        this.f23583f = iM19923e;
        boolean z14 = true;
        if (iM19923e != 1 && iM19923e != 0) {
            z14 = false;
        }
        C4176a.m19071b(z14, "Automatic handling of audio focus is only available for USAGE_MEDIA and USAGE_GAME.");
    }

    /* renamed from: n */
    public final void m19935n(int i14) {
        if (this.f23582e == i14) {
            return;
        }
        this.f23582e = i14;
        float f14 = i14 == 3 ? 0.2f : 1.0f;
        if (this.f23584g == f14) {
            return;
        }
        this.f23584g = f14;
        b bVar = this.f23580c;
        if (bVar != null) {
            bVar.mo19940D(f14);
        }
    }

    /* renamed from: o */
    public final boolean m19936o(int i14) {
        return i14 == 1 || this.f23583f != 1;
    }

    /* renamed from: p */
    public int m19937p(boolean z14, int i14) {
        if (m19936o(i14)) {
            m19925b();
            return z14 ? 1 : -1;
        }
        if (z14) {
            return m19931j();
        }
        return -1;
    }

    /* renamed from: q */
    public final boolean m19938q() {
        C24001d c24001d = this.f23581d;
        return c24001d != null && c24001d.f84357a == 1;
    }
}
