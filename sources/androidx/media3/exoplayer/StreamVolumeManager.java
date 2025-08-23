package androidx.media3.exoplayer;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioManager;
import android.os.Handler;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4197k0;
import androidx.media3.common.util.C4203p;

/* loaded from: classes.dex */
public final class StreamVolumeManager {

    /* renamed from: a */
    public final Context f23251a;

    /* renamed from: b */
    public final Handler f23252b;

    /* renamed from: c */
    public final InterfaceC4236b f23253c;

    /* renamed from: d */
    public final AudioManager f23254d;

    /* renamed from: e */
    public VolumeChangeReceiver f23255e;

    /* renamed from: f */
    public int f23256f;

    /* renamed from: g */
    public int f23257g;

    /* renamed from: h */
    public boolean f23258h;

    public final class VolumeChangeReceiver extends BroadcastReceiver {
        private VolumeChangeReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Handler handler = StreamVolumeManager.this.f23252b;
            final StreamVolumeManager streamVolumeManager = StreamVolumeManager.this;
            handler.post(new Runnable() { // from class: androidx.media3.exoplayer.o2
                @Override // java.lang.Runnable
                public final void run() {
                    streamVolumeManager.m19559i();
                }
            });
        }
    }

    /* renamed from: androidx.media3.exoplayer.StreamVolumeManager$b */
    public interface InterfaceC4236b {
        /* renamed from: C */
        void mo19561C(int i14, boolean z14);

        /* renamed from: z */
        void mo19562z(int i14);
    }

    public StreamVolumeManager(Context context, Handler handler, InterfaceC4236b interfaceC4236b) {
        Context applicationContext = context.getApplicationContext();
        this.f23251a = applicationContext;
        this.f23252b = handler;
        this.f23253c = interfaceC4236b;
        AudioManager audioManager = (AudioManager) C4176a.m19078i((AudioManager) applicationContext.getSystemService("audio"));
        this.f23254d = audioManager;
        this.f23256f = 3;
        this.f23257g = m19554f(audioManager, 3);
        this.f23258h = m19553e(audioManager, this.f23256f);
        VolumeChangeReceiver volumeChangeReceiver = new VolumeChangeReceiver();
        try {
            applicationContext.registerReceiver(volumeChangeReceiver, new IntentFilter("android.media.VOLUME_CHANGED_ACTION"));
            this.f23255e = volumeChangeReceiver;
        } catch (RuntimeException e14) {
            C4203p.m19343i("StreamVolumeManager", "Error registering stream volume receiver", e14);
        }
    }

    /* renamed from: e */
    public static boolean m19553e(AudioManager audioManager, int i14) {
        return C4197k0.f23020a >= 23 ? audioManager.isStreamMute(i14) : m19554f(audioManager, i14) == 0;
    }

    /* renamed from: f */
    public static int m19554f(AudioManager audioManager, int i14) {
        try {
            return audioManager.getStreamVolume(i14);
        } catch (RuntimeException e14) {
            C4203p.m19343i("StreamVolumeManager", "Could not retrieve stream volume for stream type " + i14, e14);
            return audioManager.getStreamMaxVolume(i14);
        }
    }

    /* renamed from: c */
    public int m19555c() {
        return this.f23254d.getStreamMaxVolume(this.f23256f);
    }

    /* renamed from: d */
    public int m19556d() {
        if (C4197k0.f23020a >= 28) {
            return this.f23254d.getStreamMinVolume(this.f23256f);
        }
        return 0;
    }

    /* renamed from: g */
    public void m19557g() {
        VolumeChangeReceiver volumeChangeReceiver = this.f23255e;
        if (volumeChangeReceiver != null) {
            try {
                this.f23251a.unregisterReceiver(volumeChangeReceiver);
            } catch (RuntimeException e14) {
                C4203p.m19343i("StreamVolumeManager", "Error unregistering stream volume receiver", e14);
            }
            this.f23255e = null;
        }
    }

    /* renamed from: h */
    public void m19558h(int i14) {
        if (this.f23256f == i14) {
            return;
        }
        this.f23256f = i14;
        m19559i();
        this.f23253c.mo19562z(i14);
    }

    /* renamed from: i */
    public final void m19559i() {
        int iM19554f = m19554f(this.f23254d, this.f23256f);
        boolean zM19553e = m19553e(this.f23254d, this.f23256f);
        if (this.f23257g == iM19554f && this.f23258h == zM19553e) {
            return;
        }
        this.f23257g = iM19554f;
        this.f23258h = zM19553e;
        this.f23253c.mo19561C(iM19554f, zM19553e);
    }
}
