package androidx.media3.exoplayer.drm;

import android.annotation.SuppressLint;
import android.media.NotProvisionedException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Pair;
import androidx.media3.common.DrmInitData;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4192i;
import androidx.media3.common.util.C4197k0;
import androidx.media3.common.util.C4203p;
import androidx.media3.common.util.InterfaceC4190h;
import androidx.media3.exoplayer.drm.DrmSession;
import androidx.media3.exoplayer.drm.InterfaceC4327b;
import androidx.media3.exoplayer.drm.InterfaceC4332g;
import androidx.media3.exoplayer.upstream.InterfaceC4462b;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import p200e5.C24011i;
import p399l5.InterfaceC42990b;
import p425m5.C46288v3;
import p440n5.C53714y;
import p632u5.C74793n;
import p632u5.C74794o;

/* loaded from: classes.dex */
public class DefaultDrmSession implements DrmSession {

    /* renamed from: a */
    public final List<DrmInitData.SchemeData> f23617a;

    /* renamed from: b */
    public final InterfaceC4332g f23618b;

    /* renamed from: c */
    public final InterfaceC4314a f23619c;

    /* renamed from: d */
    public final InterfaceC4315b f23620d;

    /* renamed from: e */
    public final int f23621e;

    /* renamed from: f */
    public final boolean f23622f;

    /* renamed from: g */
    public final boolean f23623g;

    /* renamed from: h */
    public final HashMap<String, String> f23624h;

    /* renamed from: i */
    public final C4192i<InterfaceC4327b.a> f23625i;

    /* renamed from: j */
    public final InterfaceC4462b f23626j;

    /* renamed from: k */
    public final C46288v3 f23627k;

    /* renamed from: l */
    public final InterfaceC4335j f23628l;

    /* renamed from: m */
    public final UUID f23629m;

    /* renamed from: n */
    public final Looper f23630n;

    /* renamed from: o */
    public final HandlerC4318e f23631o;

    /* renamed from: p */
    public int f23632p;

    /* renamed from: q */
    public int f23633q;

    /* renamed from: r */
    public HandlerThread f23634r;

    /* renamed from: s */
    public HandlerC4316c f23635s;

    /* renamed from: t */
    public InterfaceC42990b f23636t;

    /* renamed from: u */
    public DrmSession.DrmSessionException f23637u;

    /* renamed from: v */
    public byte[] f23638v;

    /* renamed from: w */
    public byte[] f23639w;

    /* renamed from: x */
    public InterfaceC4332g.a f23640x;

    /* renamed from: y */
    public InterfaceC4332g.d f23641y;

    public static final class UnexpectedDrmSessionException extends IOException {
        public UnexpectedDrmSessionException(Throwable th4) {
            super(th4);
        }
    }

    /* renamed from: androidx.media3.exoplayer.drm.DefaultDrmSession$a */
    public interface InterfaceC4314a {
        /* renamed from: a */
        void mo20009a(Exception exc, boolean z14);

        /* renamed from: b */
        void mo20010b();

        /* renamed from: c */
        void mo20011c(DefaultDrmSession defaultDrmSession);
    }

    /* renamed from: androidx.media3.exoplayer.drm.DefaultDrmSession$b */
    public interface InterfaceC4315b {
        /* renamed from: a */
        void mo20012a(DefaultDrmSession defaultDrmSession, int i14);

        /* renamed from: b */
        void mo20013b(DefaultDrmSession defaultDrmSession, int i14);
    }

    @SuppressLint({"HandlerLeak"})
    /* renamed from: androidx.media3.exoplayer.drm.DefaultDrmSession$c */
    public class HandlerC4316c extends Handler {

        /* renamed from: a */
        public boolean f23642a;

        public HandlerC4316c(Looper looper) {
            super(looper);
        }

        /* renamed from: a */
        public final boolean m20014a(Message message, MediaDrmCallbackException mediaDrmCallbackException) {
            C4317d c4317d = (C4317d) message.obj;
            if (!c4317d.f23645b) {
                return false;
            }
            int i14 = c4317d.f23648e + 1;
            c4317d.f23648e = i14;
            if (i14 > DefaultDrmSession.this.f23626j.mo21396d(3)) {
                return false;
            }
            long jMo21395c = DefaultDrmSession.this.f23626j.mo21395c(new InterfaceC4462b.c(new C74793n(c4317d.f23644a, mediaDrmCallbackException.f23693d, mediaDrmCallbackException.f23694e, mediaDrmCallbackException.f23695f, SystemClock.elapsedRealtime(), SystemClock.elapsedRealtime() - c4317d.f23646c, mediaDrmCallbackException.f23696g), new C74794o(3), mediaDrmCallbackException.getCause() instanceof IOException ? (IOException) mediaDrmCallbackException.getCause() : new UnexpectedDrmSessionException(mediaDrmCallbackException.getCause()), c4317d.f23648e));
            if (jMo21395c == -9223372036854775807L) {
                return false;
            }
            synchronized (this) {
                try {
                    if (this.f23642a) {
                        return false;
                    }
                    sendMessageDelayed(Message.obtain(message), jMo21395c);
                    return true;
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        }

        /* renamed from: b */
        public void m20015b(int i14, Object obj, boolean z14) {
            obtainMessage(i14, new C4317d(C74793n.m235080a(), z14, SystemClock.elapsedRealtime(), obj)).sendToTarget();
        }

        /* renamed from: c */
        public synchronized void m20016c() {
            removeCallbacksAndMessages(null);
            this.f23642a = true;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Throwable thMo20132b;
            C4317d c4317d = (C4317d) message.obj;
            try {
                int i14 = message.what;
                if (i14 == 0) {
                    thMo20132b = DefaultDrmSession.this.f23628l.mo20132b(DefaultDrmSession.this.f23629m, (InterfaceC4332g.d) c4317d.f23647d);
                } else {
                    if (i14 != 1) {
                        throw new RuntimeException();
                    }
                    thMo20132b = DefaultDrmSession.this.f23628l.mo20131a(DefaultDrmSession.this.f23629m, (InterfaceC4332g.a) c4317d.f23647d);
                }
            } catch (MediaDrmCallbackException e14) {
                boolean zM20014a = m20014a(message, e14);
                thMo20132b = e14;
                if (zM20014a) {
                    return;
                }
            } catch (Exception e15) {
                C4203p.m19343i("DefaultDrmSession", "Key/provisioning request produced an unexpected exception. Not retrying.", e15);
                thMo20132b = e15;
            }
            DefaultDrmSession.this.f23626j.m21398a(c4317d.f23644a);
            synchronized (this) {
                try {
                    if (!this.f23642a) {
                        DefaultDrmSession.this.f23631o.obtainMessage(message.what, Pair.create(c4317d.f23647d, thMo20132b)).sendToTarget();
                    }
                } finally {
                }
            }
        }
    }

    /* renamed from: androidx.media3.exoplayer.drm.DefaultDrmSession$d */
    public static final class C4317d {

        /* renamed from: a */
        public final long f23644a;

        /* renamed from: b */
        public final boolean f23645b;

        /* renamed from: c */
        public final long f23646c;

        /* renamed from: d */
        public final Object f23647d;

        /* renamed from: e */
        public int f23648e;

        public C4317d(long j14, boolean z14, long j15, Object obj) {
            this.f23644a = j14;
            this.f23645b = z14;
            this.f23646c = j15;
            this.f23647d = obj;
        }
    }

    @SuppressLint({"HandlerLeak"})
    /* renamed from: androidx.media3.exoplayer.drm.DefaultDrmSession$e */
    public class HandlerC4318e extends Handler {
        public HandlerC4318e(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Pair pair = (Pair) message.obj;
            Object obj = pair.first;
            Object obj2 = pair.second;
            int i14 = message.what;
            if (i14 == 0) {
                DefaultDrmSession.this.m19986D(obj, obj2);
            } else {
                if (i14 != 1) {
                    return;
                }
                DefaultDrmSession.this.m20006x(obj, obj2);
            }
        }
    }

    public DefaultDrmSession(UUID uuid, InterfaceC4332g interfaceC4332g, InterfaceC4314a interfaceC4314a, InterfaceC4315b interfaceC4315b, List<DrmInitData.SchemeData> list, int i14, boolean z14, boolean z15, byte[] bArr, HashMap<String, String> map, InterfaceC4335j interfaceC4335j, Looper looper, InterfaceC4462b interfaceC4462b, C46288v3 c46288v3) {
        if (i14 == 1 || i14 == 3) {
            C4176a.m19074e(bArr);
        }
        this.f23629m = uuid;
        this.f23619c = interfaceC4314a;
        this.f23620d = interfaceC4315b;
        this.f23618b = interfaceC4332g;
        this.f23621e = i14;
        this.f23622f = z14;
        this.f23623g = z15;
        if (bArr != null) {
            this.f23639w = bArr;
            this.f23617a = null;
        } else {
            this.f23617a = Collections.unmodifiableList((List) C4176a.m19074e(list));
        }
        this.f23624h = map;
        this.f23628l = interfaceC4335j;
        this.f23625i = new C4192i<>();
        this.f23626j = interfaceC4462b;
        this.f23627k = c46288v3;
        this.f23632p = 2;
        this.f23630n = looper;
        this.f23631o = new HandlerC4318e(looper);
    }

    /* renamed from: A */
    public void m19983A(int i14) {
        if (i14 != 2) {
            return;
        }
        m20008z();
    }

    /* renamed from: B */
    public void m19984B() {
        if (m19987E()) {
            m19993j(true);
        }
    }

    /* renamed from: C */
    public void m19985C(Exception exc, boolean z14) {
        m20005w(exc, z14 ? 1 : 3);
    }

    /* renamed from: D */
    public final void m19986D(Object obj, Object obj2) {
        if (obj == this.f23641y) {
            if (this.f23632p == 2 || m20004v()) {
                this.f23641y = null;
                if (obj2 instanceof Exception) {
                    this.f23619c.mo20009a((Exception) obj2, false);
                    return;
                }
                try {
                    this.f23618b.mo20100g((byte[]) obj2);
                    this.f23619c.mo20010b();
                } catch (Exception e14) {
                    this.f23619c.mo20009a(e14, true);
                }
            }
        }
    }

    /* renamed from: E */
    public final boolean m19987E() {
        if (m20004v()) {
            return true;
        }
        try {
            byte[] bArrMo20097d = this.f23618b.mo20097d();
            this.f23638v = bArrMo20097d;
            this.f23618b.mo20107a(bArrMo20097d, this.f23627k);
            this.f23636t = this.f23618b.mo20102i(this.f23638v);
            final int i14 = 3;
            this.f23632p = 3;
            m19992i(new InterfaceC4190h() { // from class: n5.c
                @Override // androidx.media3.common.util.InterfaceC4190h
                public final void accept(Object obj) {
                    ((InterfaceC4327b.a) obj).m20082k(i14);
                }
            });
            C4176a.m19074e(this.f23638v);
            return true;
        } catch (NotProvisionedException unused) {
            this.f23619c.mo20011c(this);
            return false;
        } catch (Exception e14) {
            m20005w(e14, 1);
            return false;
        }
    }

    /* renamed from: F */
    public final void m19988F(byte[] bArr, int i14, boolean z14) {
        try {
            this.f23640x = this.f23618b.mo20106m(bArr, this.f23617a, i14, this.f23624h);
            ((HandlerC4316c) C4197k0.m19260i(this.f23635s)).m20015b(1, C4176a.m19074e(this.f23640x), z14);
        } catch (Exception e14) {
            m20007y(e14, true);
        }
    }

    /* renamed from: G */
    public void m19989G() {
        this.f23641y = this.f23618b.mo20096c();
        ((HandlerC4316c) C4197k0.m19260i(this.f23635s)).m20015b(0, C4176a.m19074e(this.f23641y), true);
    }

    /* renamed from: H */
    public final boolean m19990H() {
        try {
            this.f23618b.mo20098e(this.f23638v, this.f23639w);
            return true;
        } catch (Exception e14) {
            m20005w(e14, 1);
            return false;
        }
    }

    /* renamed from: I */
    public final void m19991I() {
        if (Thread.currentThread() != this.f23630n.getThread()) {
            C4203p.m19343i("DefaultDrmSession", "DefaultDrmSession accessed on the wrong thread.\nCurrent thread: " + Thread.currentThread().getName() + "\nExpected thread: " + this.f23630n.getThread().getName(), new IllegalStateException());
        }
    }

    @Override // androidx.media3.exoplayer.drm.DrmSession
    public final int getState() {
        m19991I();
        return this.f23632p;
    }

    /* renamed from: i */
    public final void m19992i(InterfaceC4190h<InterfaceC4327b.a> interfaceC4190h) {
        Iterator<InterfaceC4327b.a> it = this.f23625i.m19161z0().iterator();
        while (it.hasNext()) {
            interfaceC4190h.accept(it.next());
        }
    }

    /* renamed from: j */
    public final void m19993j(boolean z14) {
        if (this.f23623g) {
            return;
        }
        byte[] bArr = (byte[]) C4197k0.m19260i(this.f23638v);
        int i14 = this.f23621e;
        if (i14 != 0 && i14 != 1) {
            if (i14 == 2) {
                if (this.f23639w == null || m19990H()) {
                    m19988F(bArr, 2, z14);
                    return;
                }
                return;
            }
            if (i14 != 3) {
                return;
            }
            C4176a.m19074e(this.f23639w);
            C4176a.m19074e(this.f23638v);
            m19988F(this.f23639w, 3, z14);
            return;
        }
        if (this.f23639w == null) {
            m19988F(bArr, 1, z14);
            return;
        }
        if (this.f23632p == 4 || m19990H()) {
            long jM19994k = m19994k();
            if (this.f23621e != 0 || jM19994k > 60) {
                if (jM19994k <= 0) {
                    m20005w(new KeysExpiredException(), 2);
                    return;
                } else {
                    this.f23632p = 4;
                    m19992i(new InterfaceC4190h() { // from class: n5.f
                        @Override // androidx.media3.common.util.InterfaceC4190h
                        public final void accept(Object obj) {
                            ((InterfaceC4327b.a) obj).m20081j();
                        }
                    });
                    return;
                }
            }
            C4203p.m19336b("DefaultDrmSession", "Offline license has expired or will expire soon. Remaining seconds: " + jM19994k);
            m19988F(bArr, 2, z14);
        }
    }

    /* renamed from: k */
    public final long m19994k() {
        if (!C24011i.f84494d.equals(this.f23629m)) {
            return Long.MAX_VALUE;
        }
        Pair pair = (Pair) C4176a.m19074e(C53714y.m168374b(this));
        return Math.min(((Long) pair.first).longValue(), ((Long) pair.second).longValue());
    }

    @Override // androidx.media3.exoplayer.drm.DrmSession
    /* renamed from: l */
    public final DrmSession.DrmSessionException mo19995l() {
        m19991I();
        if (this.f23632p == 1) {
            return this.f23637u;
        }
        return null;
    }

    @Override // androidx.media3.exoplayer.drm.DrmSession
    /* renamed from: m */
    public boolean mo19996m() {
        m19991I();
        return this.f23622f;
    }

    @Override // androidx.media3.exoplayer.drm.DrmSession
    /* renamed from: o */
    public final InterfaceC42990b mo19997o() {
        m19991I();
        return this.f23636t;
    }

    @Override // androidx.media3.exoplayer.drm.DrmSession
    /* renamed from: p */
    public Map<String, String> mo19998p() {
        m19991I();
        byte[] bArr = this.f23638v;
        if (bArr == null) {
            return null;
        }
        return this.f23618b.mo20095b(bArr);
    }

    @Override // androidx.media3.exoplayer.drm.DrmSession
    /* renamed from: q */
    public void mo19999q(InterfaceC4327b.a aVar) {
        m19991I();
        int i14 = this.f23633q;
        if (i14 <= 0) {
            C4203p.m19337c("DefaultDrmSession", "release() called on a session that's already fully released.");
            return;
        }
        int i15 = i14 - 1;
        this.f23633q = i15;
        if (i15 == 0) {
            this.f23632p = 0;
            ((HandlerC4318e) C4197k0.m19260i(this.f23631o)).removeCallbacksAndMessages(null);
            ((HandlerC4316c) C4197k0.m19260i(this.f23635s)).m20016c();
            this.f23635s = null;
            ((HandlerThread) C4197k0.m19260i(this.f23634r)).quit();
            this.f23634r = null;
            this.f23636t = null;
            this.f23637u = null;
            this.f23640x = null;
            this.f23641y = null;
            byte[] bArr = this.f23638v;
            if (bArr != null) {
                this.f23618b.mo20104k(bArr);
                this.f23638v = null;
            }
        }
        if (aVar != null) {
            this.f23625i.m19160j(aVar);
            if (this.f23625i.m19159i(aVar) == 0) {
                aVar.m20084m();
            }
        }
        this.f23620d.mo20013b(this, this.f23633q);
    }

    @Override // androidx.media3.exoplayer.drm.DrmSession
    /* renamed from: r */
    public final UUID mo20000r() {
        m19991I();
        return this.f23629m;
    }

    @Override // androidx.media3.exoplayer.drm.DrmSession
    /* renamed from: s */
    public void mo20001s(InterfaceC4327b.a aVar) {
        m19991I();
        if (this.f23633q < 0) {
            C4203p.m19337c("DefaultDrmSession", "Session reference count less than zero: " + this.f23633q);
            this.f23633q = 0;
        }
        if (aVar != null) {
            this.f23625i.m19158b(aVar);
        }
        int i14 = this.f23633q + 1;
        this.f23633q = i14;
        if (i14 == 1) {
            C4176a.m19076g(this.f23632p == 2);
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:DrmRequestHandler");
            this.f23634r = handlerThread;
            handlerThread.start();
            this.f23635s = new HandlerC4316c(this.f23634r.getLooper());
            if (m19987E()) {
                m19993j(true);
            }
        } else if (aVar != null && m20004v() && this.f23625i.m19159i(aVar) == 1) {
            aVar.m20082k(this.f23632p);
        }
        this.f23620d.mo20012a(this, this.f23633q);
    }

    @Override // androidx.media3.exoplayer.drm.DrmSession
    /* renamed from: t */
    public boolean mo20002t(String str) {
        m19991I();
        return this.f23618b.mo20103j((byte[]) C4176a.m19078i(this.f23638v), str);
    }

    /* renamed from: u */
    public boolean m20003u(byte[] bArr) {
        m19991I();
        return Arrays.equals(this.f23638v, bArr);
    }

    /* renamed from: v */
    public final boolean m20004v() {
        int i14 = this.f23632p;
        return i14 == 3 || i14 == 4;
    }

    /* renamed from: w */
    public final void m20005w(final Exception exc, int i14) {
        this.f23637u = new DrmSession.DrmSessionException(exc, C4329d.m20088a(exc, i14));
        C4203p.m19338d("DefaultDrmSession", "DRM session error", exc);
        m19992i(new InterfaceC4190h() { // from class: n5.b
            @Override // androidx.media3.common.util.InterfaceC4190h
            public final void accept(Object obj) {
                ((InterfaceC4327b.a) obj).m20083l(exc);
            }
        });
        if (this.f23632p != 4) {
            this.f23632p = 1;
        }
    }

    /* renamed from: x */
    public final void m20006x(Object obj, Object obj2) {
        if (obj == this.f23640x && m20004v()) {
            this.f23640x = null;
            if (obj2 instanceof Exception) {
                m20007y((Exception) obj2, false);
                return;
            }
            try {
                byte[] bArr = (byte[]) obj2;
                if (this.f23621e == 3) {
                    this.f23618b.mo20099f((byte[]) C4197k0.m19260i(this.f23639w), bArr);
                    m19992i(new InterfaceC4190h() { // from class: n5.d
                        @Override // androidx.media3.common.util.InterfaceC4190h
                        public final void accept(Object obj3) {
                            ((InterfaceC4327b.a) obj3).m20080i();
                        }
                    });
                    return;
                }
                byte[] bArrMo20099f = this.f23618b.mo20099f(this.f23638v, bArr);
                int i14 = this.f23621e;
                if ((i14 == 2 || (i14 == 0 && this.f23639w != null)) && bArrMo20099f != null && bArrMo20099f.length != 0) {
                    this.f23639w = bArrMo20099f;
                }
                this.f23632p = 4;
                m19992i(new InterfaceC4190h() { // from class: n5.e
                    @Override // androidx.media3.common.util.InterfaceC4190h
                    public final void accept(Object obj3) {
                        ((InterfaceC4327b.a) obj3).m20079h();
                    }
                });
            } catch (Exception e14) {
                m20007y(e14, true);
            }
        }
    }

    /* renamed from: y */
    public final void m20007y(Exception exc, boolean z14) {
        if (exc instanceof NotProvisionedException) {
            this.f23619c.mo20011c(this);
        } else {
            m20005w(exc, z14 ? 1 : 2);
        }
    }

    /* renamed from: z */
    public final void m20008z() {
        if (this.f23621e == 0 && this.f23632p == 4) {
            C4197k0.m19260i(this.f23638v);
            m19993j(false);
        }
    }
}
