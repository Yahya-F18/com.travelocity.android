package androidx.media3.exoplayer.audio;

import android.content.BroadcastReceiver;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.ContentObserver;
import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Handler;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4197k0;
import p200e5.C24001d;

/* loaded from: classes.dex */
public final class AudioCapabilitiesReceiver {

    /* renamed from: a */
    public final Context f23268a;

    /* renamed from: b */
    public final InterfaceC4245e f23269b;

    /* renamed from: c */
    public final Handler f23270c;

    /* renamed from: d */
    public final C4243c f23271d;

    /* renamed from: e */
    public final BroadcastReceiver f23272e;

    /* renamed from: f */
    public final C4244d f23273f;

    /* renamed from: g */
    public C4269e f23274g;

    /* renamed from: h */
    public C4275h f23275h;

    /* renamed from: i */
    public C24001d f23276i;

    /* renamed from: j */
    public boolean f23277j;

    public final class HdmiAudioPlugBroadcastReceiver extends BroadcastReceiver {
        private HdmiAudioPlugBroadcastReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (isInitialStickyBroadcast()) {
                return;
            }
            AudioCapabilitiesReceiver audioCapabilitiesReceiver = AudioCapabilitiesReceiver.this;
            audioCapabilitiesReceiver.m19589f(C4269e.m19736f(context, intent, audioCapabilitiesReceiver.f23276i, AudioCapabilitiesReceiver.this.f23275h));
        }
    }

    /* renamed from: androidx.media3.exoplayer.audio.AudioCapabilitiesReceiver$b */
    public static final class C4242b {
        /* renamed from: a */
        public static void m19594a(Context context, AudioDeviceCallback audioDeviceCallback, Handler handler) {
            ((AudioManager) C4176a.m19074e((AudioManager) context.getSystemService("audio"))).registerAudioDeviceCallback(audioDeviceCallback, handler);
        }

        /* renamed from: b */
        public static void m19595b(Context context, AudioDeviceCallback audioDeviceCallback) {
            ((AudioManager) C4176a.m19074e((AudioManager) context.getSystemService("audio"))).unregisterAudioDeviceCallback(audioDeviceCallback);
        }
    }

    /* renamed from: androidx.media3.exoplayer.audio.AudioCapabilitiesReceiver$c */
    public final class C4243c extends AudioDeviceCallback {
        public C4243c() {
        }

        @Override // android.media.AudioDeviceCallback
        public void onAudioDevicesAdded(AudioDeviceInfo[] audioDeviceInfoArr) {
            AudioCapabilitiesReceiver audioCapabilitiesReceiver = AudioCapabilitiesReceiver.this;
            audioCapabilitiesReceiver.m19589f(C4269e.m19737g(audioCapabilitiesReceiver.f23268a, AudioCapabilitiesReceiver.this.f23276i, AudioCapabilitiesReceiver.this.f23275h));
        }

        @Override // android.media.AudioDeviceCallback
        public void onAudioDevicesRemoved(AudioDeviceInfo[] audioDeviceInfoArr) {
            if (C4197k0.m19290s(audioDeviceInfoArr, AudioCapabilitiesReceiver.this.f23275h)) {
                AudioCapabilitiesReceiver.this.f23275h = null;
            }
            AudioCapabilitiesReceiver audioCapabilitiesReceiver = AudioCapabilitiesReceiver.this;
            audioCapabilitiesReceiver.m19589f(C4269e.m19737g(audioCapabilitiesReceiver.f23268a, AudioCapabilitiesReceiver.this.f23276i, AudioCapabilitiesReceiver.this.f23275h));
        }
    }

    /* renamed from: androidx.media3.exoplayer.audio.AudioCapabilitiesReceiver$d */
    public final class C4244d extends ContentObserver {

        /* renamed from: a */
        public final ContentResolver f23279a;

        /* renamed from: b */
        public final Uri f23280b;

        public C4244d(Handler handler, ContentResolver contentResolver, Uri uri) {
            super(handler);
            this.f23279a = contentResolver;
            this.f23280b = uri;
        }

        /* renamed from: a */
        public void m19596a() {
            this.f23279a.registerContentObserver(this.f23280b, false, this);
        }

        /* renamed from: b */
        public void m19597b() {
            this.f23279a.unregisterContentObserver(this);
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z14) {
            AudioCapabilitiesReceiver audioCapabilitiesReceiver = AudioCapabilitiesReceiver.this;
            audioCapabilitiesReceiver.m19589f(C4269e.m19737g(audioCapabilitiesReceiver.f23268a, AudioCapabilitiesReceiver.this.f23276i, AudioCapabilitiesReceiver.this.f23275h));
        }
    }

    /* renamed from: androidx.media3.exoplayer.audio.AudioCapabilitiesReceiver$e */
    public interface InterfaceC4245e {
        /* renamed from: a */
        void mo19598a(C4269e c4269e);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AudioCapabilitiesReceiver(Context context, InterfaceC4245e interfaceC4245e, C24001d c24001d, C4275h c4275h) {
        Context applicationContext = context.getApplicationContext();
        this.f23268a = applicationContext;
        this.f23269b = (InterfaceC4245e) C4176a.m19074e(interfaceC4245e);
        this.f23276i = c24001d;
        this.f23275h = c4275h;
        Handler handlerM19188C = C4197k0.m19188C();
        this.f23270c = handlerM19188C;
        int i14 = C4197k0.f23020a;
        Object[] objArr = 0;
        this.f23271d = i14 >= 23 ? new C4243c() : null;
        this.f23272e = i14 >= 21 ? new HdmiAudioPlugBroadcastReceiver() : null;
        Uri uriM19739j = C4269e.m19739j();
        this.f23273f = uriM19739j != null ? new C4244d(handlerM19188C, applicationContext.getContentResolver(), uriM19739j) : null;
    }

    /* renamed from: f */
    public final void m19589f(C4269e c4269e) {
        if (!this.f23277j || c4269e.equals(this.f23274g)) {
            return;
        }
        this.f23274g = c4269e;
        this.f23269b.mo19598a(c4269e);
    }

    /* renamed from: g */
    public C4269e m19590g() {
        C4243c c4243c;
        if (this.f23277j) {
            return (C4269e) C4176a.m19074e(this.f23274g);
        }
        this.f23277j = true;
        C4244d c4244d = this.f23273f;
        if (c4244d != null) {
            c4244d.m19596a();
        }
        if (C4197k0.f23020a >= 23 && (c4243c = this.f23271d) != null) {
            C4242b.m19594a(this.f23268a, c4243c, this.f23270c);
        }
        C4269e c4269eM19736f = C4269e.m19736f(this.f23268a, this.f23272e != null ? this.f23268a.registerReceiver(this.f23272e, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG"), null, this.f23270c) : null, this.f23276i, this.f23275h);
        this.f23274g = c4269eM19736f;
        return c4269eM19736f;
    }

    /* renamed from: h */
    public void m19591h(C24001d c24001d) {
        this.f23276i = c24001d;
        m19589f(C4269e.m19737g(this.f23268a, c24001d, this.f23275h));
    }

    /* renamed from: i */
    public void m19592i(AudioDeviceInfo audioDeviceInfo) {
        C4275h c4275h = this.f23275h;
        if (C4197k0.m19242c(audioDeviceInfo, c4275h == null ? null : c4275h.f23423a)) {
            return;
        }
        C4275h c4275h2 = audioDeviceInfo != null ? new C4275h(audioDeviceInfo) : null;
        this.f23275h = c4275h2;
        m19589f(C4269e.m19737g(this.f23268a, this.f23276i, c4275h2));
    }

    /* renamed from: j */
    public void m19593j() {
        C4243c c4243c;
        if (this.f23277j) {
            this.f23274g = null;
            if (C4197k0.f23020a >= 23 && (c4243c = this.f23271d) != null) {
                C4242b.m19595b(this.f23268a, c4243c);
            }
            BroadcastReceiver broadcastReceiver = this.f23272e;
            if (broadcastReceiver != null) {
                this.f23268a.unregisterReceiver(broadcastReceiver);
            }
            C4244d c4244d = this.f23273f;
            if (c4244d != null) {
                c4244d.m19597b();
            }
            this.f23277j = false;
        }
    }
}
