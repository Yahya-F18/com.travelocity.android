package androidx.media3.exoplayer;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;

/* loaded from: classes.dex */
public final class AudioBecomingNoisyManager {

    /* renamed from: a */
    public final Context f23233a;

    /* renamed from: b */
    public final AudioBecomingNoisyReceiver f23234b;

    /* renamed from: c */
    public boolean f23235c;

    public final class AudioBecomingNoisyReceiver extends BroadcastReceiver implements Runnable {
        private final Handler eventHandler;
        private final InterfaceC4233a listener;

        public AudioBecomingNoisyReceiver(Handler handler, InterfaceC4233a interfaceC4233a) {
            this.eventHandler = handler;
            this.listener = interfaceC4233a;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
                this.eventHandler.post(this);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (AudioBecomingNoisyManager.this.f23235c) {
                this.listener.mo19544i();
            }
        }
    }

    /* renamed from: androidx.media3.exoplayer.AudioBecomingNoisyManager$a */
    public interface InterfaceC4233a {
        /* renamed from: i */
        void mo19544i();
    }

    public AudioBecomingNoisyManager(Context context, Handler handler, InterfaceC4233a interfaceC4233a) {
        this.f23233a = context.getApplicationContext();
        this.f23234b = new AudioBecomingNoisyReceiver(handler, interfaceC4233a);
    }

    /* renamed from: b */
    public void m19543b(boolean z14) {
        if (z14 && !this.f23235c) {
            this.f23233a.registerReceiver(this.f23234b, new IntentFilter("android.media.AUDIO_BECOMING_NOISY"));
            this.f23235c = true;
        } else {
            if (z14 || !this.f23235c) {
                return;
            }
            this.f23233a.unregisterReceiver(this.f23234b);
            this.f23235c = false;
        }
    }
}
