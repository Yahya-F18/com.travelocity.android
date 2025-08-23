package android.support.v4.media.session;

import android.content.Context;
import android.media.MediaMetadata;
import android.media.session.MediaController;
import android.media.session.MediaSession;
import android.media.session.PlaybackState;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.os.ResultReceiver;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.InterfaceC1483a;
import android.support.v4.media.session.InterfaceC1484b;
import android.support.v4.media.session.MediaSessionCompat;
import android.util.Log;
import android.view.KeyEvent;
import androidx.annotation.NonNull;
import androidx.core.app.C3736f;
import androidx.media.AudioAttributesCompat;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import p233f8.C26511a;

/* loaded from: classes.dex */
public final class MediaControllerCompat {

    /* renamed from: a */
    public final InterfaceC1471b f7186a;

    /* renamed from: b */
    public final MediaSessionCompat.Token f7187b;

    /* renamed from: c */
    public final Set<AbstractC1470a> f7188c;

    public static class MediaControllerImplApi21 implements InterfaceC1471b {

        /* renamed from: a */
        public final MediaController f7189a;

        /* renamed from: b */
        public final Object f7190b = new Object();

        /* renamed from: c */
        public final List<AbstractC1470a> f7191c = new ArrayList();

        /* renamed from: d */
        public HashMap<AbstractC1470a, BinderC1469a> f7192d = new HashMap<>();

        /* renamed from: e */
        public final MediaSessionCompat.Token f7193e;

        public static class ExtraBinderRequestResultReceiver extends ResultReceiver {

            /* renamed from: d */
            public WeakReference<MediaControllerImplApi21> f7194d;

            public ExtraBinderRequestResultReceiver(MediaControllerImplApi21 mediaControllerImplApi21) {
                super(null);
                this.f7194d = new WeakReference<>(mediaControllerImplApi21);
            }

            @Override // android.os.ResultReceiver
            public void onReceiveResult(int i14, Bundle bundle) {
                MediaControllerImplApi21 mediaControllerImplApi21 = this.f7194d.get();
                if (mediaControllerImplApi21 == null || bundle == null) {
                    return;
                }
                synchronized (mediaControllerImplApi21.f7190b) {
                    mediaControllerImplApi21.f7193e.m4708e(InterfaceC1484b.a.m4750S(C3736f.m16245a(bundle, "android.support.v4.media.session.EXTRA_BINDER")));
                    mediaControllerImplApi21.f7193e.m4709f(C26511a.m78779b(bundle, "android.support.v4.media.session.SESSION_TOKEN2"));
                    mediaControllerImplApi21.m4668b();
                }
            }
        }

        /* renamed from: android.support.v4.media.session.MediaControllerCompat$MediaControllerImplApi21$a */
        public static class BinderC1469a extends AbstractC1470a.b {
            public BinderC1469a(AbstractC1470a abstractC1470a) {
                super(abstractC1470a);
            }

            @Override // android.support.v4.media.session.InterfaceC1483a
            /* renamed from: G */
            public void mo4671G(ParcelableVolumeInfo parcelableVolumeInfo) throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.InterfaceC1483a
            /* renamed from: H */
            public void mo4672H(Bundle bundle) throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.InterfaceC1483a
            /* renamed from: M */
            public void mo4673M(CharSequence charSequence) throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.InterfaceC1483a
            /* renamed from: f */
            public void mo4674f(List<MediaSessionCompat.QueueItem> list) throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.InterfaceC1483a
            /* renamed from: j */
            public void mo4675j() throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.InterfaceC1483a
            /* renamed from: z */
            public void mo4676z(MediaMetadataCompat mediaMetadataCompat) throws RemoteException {
                throw new AssertionError();
            }
        }

        public MediaControllerImplApi21(Context context, MediaSessionCompat.Token token) {
            this.f7193e = token;
            this.f7189a = new MediaController(context, (MediaSession.Token) token.m4707d());
            if (token.m4706c() == null) {
                m4669c();
            }
        }

        @Override // android.support.v4.media.session.MediaControllerCompat.InterfaceC1471b
        /* renamed from: a */
        public boolean mo4667a(KeyEvent keyEvent) {
            return this.f7189a.dispatchMediaButtonEvent(keyEvent);
        }

        /* renamed from: b */
        public void m4668b() {
            if (this.f7193e.m4706c() == null) {
                return;
            }
            for (AbstractC1470a abstractC1470a : this.f7191c) {
                BinderC1469a binderC1469a = new BinderC1469a(abstractC1470a);
                this.f7192d.put(abstractC1470a, binderC1469a);
                abstractC1470a.f7196b = binderC1469a;
                try {
                    this.f7193e.m4706c().mo4749l(binderC1469a);
                    abstractC1470a.m4685i(13, null, null);
                } catch (RemoteException e14) {
                    Log.e("MediaControllerCompat", "Dead object in registerCallback.", e14);
                }
            }
            this.f7191c.clear();
        }

        /* renamed from: c */
        public final void m4669c() {
            m4670d("android.support.v4.media.session.command.GET_EXTRA_BINDER", null, new ExtraBinderRequestResultReceiver(this));
        }

        /* renamed from: d */
        public void m4670d(String str, Bundle bundle, ResultReceiver resultReceiver) {
            this.f7189a.sendCommand(str, bundle, resultReceiver);
        }
    }

    /* renamed from: android.support.v4.media.session.MediaControllerCompat$b */
    public interface InterfaceC1471b {
        /* renamed from: a */
        boolean mo4667a(KeyEvent keyEvent);
    }

    /* renamed from: android.support.v4.media.session.MediaControllerCompat$c */
    public static class C1472c extends MediaControllerImplApi21 {
        public C1472c(Context context, MediaSessionCompat.Token token) {
            super(context, token);
        }
    }

    /* renamed from: android.support.v4.media.session.MediaControllerCompat$d */
    public static final class C1473d {

        /* renamed from: a */
        public final int f7199a;

        /* renamed from: b */
        public final AudioAttributesCompat f7200b;

        /* renamed from: c */
        public final int f7201c;

        /* renamed from: d */
        public final int f7202d;

        /* renamed from: e */
        public final int f7203e;

        public C1473d(int i14, @NonNull AudioAttributesCompat audioAttributesCompat, int i15, int i16, int i17) {
            this.f7199a = i14;
            this.f7200b = audioAttributesCompat;
            this.f7201c = i15;
            this.f7202d = i16;
            this.f7203e = i17;
        }
    }

    public MediaControllerCompat(Context context, @NonNull MediaSessionCompat.Token token) {
        if (token == null) {
            throw new IllegalArgumentException("sessionToken must not be null");
        }
        this.f7188c = Collections.synchronizedSet(new HashSet());
        this.f7187b = token;
        this.f7186a = new C1472c(context, token);
    }

    /* renamed from: a */
    public boolean m4666a(KeyEvent keyEvent) {
        if (keyEvent != null) {
            return this.f7186a.mo4667a(keyEvent);
        }
        throw new IllegalArgumentException("KeyEvent may not be null");
    }

    /* renamed from: android.support.v4.media.session.MediaControllerCompat$a */
    public static abstract class AbstractC1470a implements IBinder.DeathRecipient {

        /* renamed from: a */
        public final MediaController.Callback f7195a = new a(this);

        /* renamed from: b */
        public InterfaceC1483a f7196b;

        /* renamed from: android.support.v4.media.session.MediaControllerCompat$a$a */
        public static class a extends MediaController.Callback {

            /* renamed from: a */
            public final WeakReference<AbstractC1470a> f7197a;

            public a(AbstractC1470a abstractC1470a) {
                this.f7197a = new WeakReference<>(abstractC1470a);
            }

            @Override // android.media.session.MediaController.Callback
            public void onAudioInfoChanged(MediaController.PlaybackInfo playbackInfo) {
                AbstractC1470a abstractC1470a = this.f7197a.get();
                if (abstractC1470a != null) {
                    abstractC1470a.m4677a(new C1473d(playbackInfo.getPlaybackType(), AudioAttributesCompat.m18819c(playbackInfo.getAudioAttributes()), playbackInfo.getVolumeControl(), playbackInfo.getMaxVolume(), playbackInfo.getCurrentVolume()));
                }
            }

            @Override // android.media.session.MediaController.Callback
            public void onExtrasChanged(Bundle bundle) {
                MediaSessionCompat.m4692a(bundle);
                AbstractC1470a abstractC1470a = this.f7197a.get();
                if (abstractC1470a != null) {
                    abstractC1470a.m4678b(bundle);
                }
            }

            @Override // android.media.session.MediaController.Callback
            public void onMetadataChanged(MediaMetadata mediaMetadata) {
                AbstractC1470a abstractC1470a = this.f7197a.get();
                if (abstractC1470a != null) {
                    abstractC1470a.m4679c(MediaMetadataCompat.m4661a(mediaMetadata));
                }
            }

            @Override // android.media.session.MediaController.Callback
            public void onPlaybackStateChanged(PlaybackState playbackState) {
                AbstractC1470a abstractC1470a = this.f7197a.get();
                if (abstractC1470a == null || abstractC1470a.f7196b != null) {
                    return;
                }
                abstractC1470a.m4680d(PlaybackStateCompat.m4714a(playbackState));
            }

            @Override // android.media.session.MediaController.Callback
            public void onQueueChanged(List<MediaSession.QueueItem> list) {
                AbstractC1470a abstractC1470a = this.f7197a.get();
                if (abstractC1470a != null) {
                    abstractC1470a.m4681e(MediaSessionCompat.QueueItem.m4696b(list));
                }
            }

            @Override // android.media.session.MediaController.Callback
            public void onQueueTitleChanged(CharSequence charSequence) {
                AbstractC1470a abstractC1470a = this.f7197a.get();
                if (abstractC1470a != null) {
                    abstractC1470a.m4682f(charSequence);
                }
            }

            @Override // android.media.session.MediaController.Callback
            public void onSessionDestroyed() {
                AbstractC1470a abstractC1470a = this.f7197a.get();
                if (abstractC1470a != null) {
                    abstractC1470a.m4683g();
                }
            }

            @Override // android.media.session.MediaController.Callback
            public void onSessionEvent(String str, Bundle bundle) {
                MediaSessionCompat.m4692a(bundle);
                AbstractC1470a abstractC1470a = this.f7197a.get();
                if (abstractC1470a != null) {
                    abstractC1470a.m4684h(str, bundle);
                }
            }
        }

        @Override // android.os.IBinder.DeathRecipient
        public void binderDied() {
            m4685i(8, null, null);
        }

        /* renamed from: g */
        public void m4683g() {
        }

        /* renamed from: android.support.v4.media.session.MediaControllerCompat$a$b */
        public static class b extends InterfaceC1483a.a {

            /* renamed from: e */
            public final WeakReference<AbstractC1470a> f7198e;

            public b(AbstractC1470a abstractC1470a) {
                this.f7198e = new WeakReference<>(abstractC1470a);
            }

            @Override // android.support.v4.media.session.InterfaceC1483a
            /* renamed from: C */
            public void mo4686C(int i14) throws RemoteException {
                AbstractC1470a abstractC1470a = this.f7198e.get();
                if (abstractC1470a != null) {
                    abstractC1470a.m4685i(12, Integer.valueOf(i14), null);
                }
            }

            @Override // android.support.v4.media.session.InterfaceC1483a
            /* renamed from: K */
            public void mo4687K(boolean z14) throws RemoteException {
                AbstractC1470a abstractC1470a = this.f7198e.get();
                if (abstractC1470a != null) {
                    abstractC1470a.m4685i(11, Boolean.valueOf(z14), null);
                }
            }

            @Override // android.support.v4.media.session.InterfaceC1483a
            /* renamed from: R */
            public void mo4689R(PlaybackStateCompat playbackStateCompat) throws RemoteException {
                AbstractC1470a abstractC1470a = this.f7198e.get();
                if (abstractC1470a != null) {
                    abstractC1470a.m4685i(2, playbackStateCompat, null);
                }
            }

            @Override // android.support.v4.media.session.InterfaceC1483a
            /* renamed from: b */
            public void mo4690b(String str, Bundle bundle) throws RemoteException {
                AbstractC1470a abstractC1470a = this.f7198e.get();
                if (abstractC1470a != null) {
                    abstractC1470a.m4685i(1, str, bundle);
                }
            }

            @Override // android.support.v4.media.session.InterfaceC1483a
            /* renamed from: e */
            public void mo4691e() throws RemoteException {
                AbstractC1470a abstractC1470a = this.f7198e.get();
                if (abstractC1470a != null) {
                    abstractC1470a.m4685i(13, null, null);
                }
            }

            @Override // android.support.v4.media.session.InterfaceC1483a
            public void onRepeatModeChanged(int i14) throws RemoteException {
                AbstractC1470a abstractC1470a = this.f7198e.get();
                if (abstractC1470a != null) {
                    abstractC1470a.m4685i(9, Integer.valueOf(i14), null);
                }
            }

            @Override // android.support.v4.media.session.InterfaceC1483a
            /* renamed from: L */
            public void mo4688L(boolean z14) throws RemoteException {
            }
        }

        /* renamed from: a */
        public void m4677a(C1473d c1473d) {
        }

        /* renamed from: b */
        public void m4678b(Bundle bundle) {
        }

        /* renamed from: c */
        public void m4679c(MediaMetadataCompat mediaMetadataCompat) {
        }

        /* renamed from: d */
        public void m4680d(PlaybackStateCompat playbackStateCompat) {
        }

        /* renamed from: e */
        public void m4681e(List<MediaSessionCompat.QueueItem> list) {
        }

        /* renamed from: f */
        public void m4682f(CharSequence charSequence) {
        }

        /* renamed from: h */
        public void m4684h(String str, Bundle bundle) {
        }

        /* renamed from: i */
        public void m4685i(int i14, Object obj, Bundle bundle) {
        }
    }
}
