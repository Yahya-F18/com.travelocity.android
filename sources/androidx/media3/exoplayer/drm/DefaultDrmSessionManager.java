package androidx.media3.exoplayer.drm;

import android.annotation.SuppressLint;
import android.media.ResourceBusyException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import androidx.media3.common.C4165a;
import androidx.media3.common.DrmInitData;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4197k0;
import androidx.media3.common.util.C4203p;
import androidx.media3.exoplayer.drm.DefaultDrmSession;
import androidx.media3.exoplayer.drm.DefaultDrmSessionManager;
import androidx.media3.exoplayer.drm.DrmSession;
import androidx.media3.exoplayer.drm.InterfaceC4327b;
import androidx.media3.exoplayer.drm.InterfaceC4328c;
import androidx.media3.exoplayer.drm.InterfaceC4332g;
import androidx.media3.exoplayer.upstream.C4461a;
import androidx.media3.exoplayer.upstream.InterfaceC4462b;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import nm3.AbstractC55477b2;
import nm3.AbstractC55507l0;
import nm3.AbstractC55519p0;
import nm3.C55538v1;
import p200e5.C24011i;
import p200e5.C24025v;
import p425m5.C46288v3;
import p440n5.C53707r;

/* loaded from: classes.dex */
public class DefaultDrmSessionManager implements InterfaceC4328c {

    /* renamed from: c */
    public final UUID f23650c;

    /* renamed from: d */
    public final InterfaceC4332g.c f23651d;

    /* renamed from: e */
    public final InterfaceC4335j f23652e;

    /* renamed from: f */
    public final HashMap<String, String> f23653f;

    /* renamed from: g */
    public final boolean f23654g;

    /* renamed from: h */
    public final int[] f23655h;

    /* renamed from: i */
    public final boolean f23656i;

    /* renamed from: j */
    public final C4324f f23657j;

    /* renamed from: k */
    public final InterfaceC4462b f23658k;

    /* renamed from: l */
    public final C4325g f23659l;

    /* renamed from: m */
    public final long f23660m;

    /* renamed from: n */
    public final List<DefaultDrmSession> f23661n;

    /* renamed from: o */
    public final Set<C4323e> f23662o;

    /* renamed from: p */
    public final Set<DefaultDrmSession> f23663p;

    /* renamed from: q */
    public int f23664q;

    /* renamed from: r */
    public InterfaceC4332g f23665r;

    /* renamed from: s */
    public DefaultDrmSession f23666s;

    /* renamed from: t */
    public DefaultDrmSession f23667t;

    /* renamed from: u */
    public Looper f23668u;

    /* renamed from: v */
    public Handler f23669v;

    /* renamed from: w */
    public int f23670w;

    /* renamed from: x */
    public byte[] f23671x;

    /* renamed from: y */
    public C46288v3 f23672y;

    /* renamed from: z */
    public volatile HandlerC4322d f23673z;

    public static final class MissingSchemeDataException extends Exception {
        public MissingSchemeDataException(UUID uuid) {
            super("Media does not support uuid: " + uuid);
        }
    }

    /* renamed from: androidx.media3.exoplayer.drm.DefaultDrmSessionManager$b */
    public static final class C4320b {

        /* renamed from: d */
        public boolean f23677d;

        /* renamed from: a */
        public final HashMap<String, String> f23674a = new HashMap<>();

        /* renamed from: b */
        public UUID f23675b = C24011i.f84494d;

        /* renamed from: c */
        public InterfaceC4332g.c f23676c = C4333h.f23717d;

        /* renamed from: e */
        public int[] f23678e = new int[0];

        /* renamed from: f */
        public boolean f23679f = true;

        /* renamed from: g */
        public InterfaceC4462b f23680g = new C4461a();

        /* renamed from: h */
        public long f23681h = 300000;

        /* renamed from: a */
        public DefaultDrmSessionManager m20051a(InterfaceC4335j interfaceC4335j) {
            return new DefaultDrmSessionManager(this.f23675b, this.f23676c, interfaceC4335j, this.f23674a, this.f23677d, this.f23678e, this.f23679f, this.f23680g, this.f23681h);
        }

        /* renamed from: b */
        public C4320b m20052b(boolean z14) {
            this.f23677d = z14;
            return this;
        }

        /* renamed from: c */
        public C4320b m20053c(boolean z14) {
            this.f23679f = z14;
            return this;
        }

        /* renamed from: d */
        public C4320b m20054d(int... iArr) {
            for (int i14 : iArr) {
                boolean z14 = true;
                if (i14 != 2 && i14 != 1) {
                    z14 = false;
                }
                C4176a.m19070a(z14);
            }
            this.f23678e = (int[]) iArr.clone();
            return this;
        }

        /* renamed from: e */
        public C4320b m20055e(UUID uuid, InterfaceC4332g.c cVar) {
            this.f23675b = (UUID) C4176a.m19074e(uuid);
            this.f23676c = (InterfaceC4332g.c) C4176a.m19074e(cVar);
            return this;
        }
    }

    /* renamed from: androidx.media3.exoplayer.drm.DefaultDrmSessionManager$c */
    public class C4321c implements InterfaceC4332g.b {
        public C4321c() {
        }

        @Override // androidx.media3.exoplayer.drm.InterfaceC4332g.b
        /* renamed from: a */
        public void mo20056a(InterfaceC4332g interfaceC4332g, byte[] bArr, int i14, int i15, byte[] bArr2) {
            ((HandlerC4322d) C4176a.m19074e(DefaultDrmSessionManager.this.f23673z)).obtainMessage(i14, bArr).sendToTarget();
        }
    }

    @SuppressLint({"HandlerLeak"})
    /* renamed from: androidx.media3.exoplayer.drm.DefaultDrmSessionManager$d */
    public class HandlerC4322d extends Handler {
        public HandlerC4322d(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            byte[] bArr = (byte[]) message.obj;
            if (bArr == null) {
                return;
            }
            for (DefaultDrmSession defaultDrmSession : DefaultDrmSessionManager.this.f23661n) {
                if (defaultDrmSession.m20003u(bArr)) {
                    defaultDrmSession.m19983A(message.what);
                    return;
                }
            }
        }
    }

    /* renamed from: androidx.media3.exoplayer.drm.DefaultDrmSessionManager$e */
    public class C4323e implements InterfaceC4328c.b {

        /* renamed from: b */
        public final InterfaceC4327b.a f23684b;

        /* renamed from: c */
        public DrmSession f23685c;

        /* renamed from: d */
        public boolean f23686d;

        public C4323e(InterfaceC4327b.a aVar) {
            this.f23684b = aVar;
        }

        /* renamed from: b */
        public static /* synthetic */ void m20057b(C4323e c4323e, C4165a c4165a) {
            if (DefaultDrmSessionManager.this.f23664q == 0 || c4323e.f23686d) {
                return;
            }
            DefaultDrmSessionManager defaultDrmSessionManager = DefaultDrmSessionManager.this;
            c4323e.f23685c = defaultDrmSessionManager.m20046t((Looper) C4176a.m19074e(defaultDrmSessionManager.f23668u), c4323e.f23684b, c4165a, false);
            DefaultDrmSessionManager.this.f23662o.add(c4323e);
        }

        /* renamed from: c */
        public static /* synthetic */ void m20058c(C4323e c4323e) {
            if (c4323e.f23686d) {
                return;
            }
            DrmSession drmSession = c4323e.f23685c;
            if (drmSession != null) {
                drmSession.mo19999q(c4323e.f23684b);
            }
            DefaultDrmSessionManager.this.f23662o.remove(c4323e);
            c4323e.f23686d = true;
        }

        /* renamed from: d */
        public void m20059d(final C4165a c4165a) {
            ((Handler) C4176a.m19074e(DefaultDrmSessionManager.this.f23669v)).post(new Runnable() { // from class: n5.g
                @Override // java.lang.Runnable
                public final void run() {
                    DefaultDrmSessionManager.C4323e.m20057b(this.f215147d, c4165a);
                }
            });
        }

        @Override // androidx.media3.exoplayer.drm.InterfaceC4328c.b
        public void release() {
            C4197k0.m19235Z0((Handler) C4176a.m19074e(DefaultDrmSessionManager.this.f23669v), new Runnable() { // from class: n5.h
                @Override // java.lang.Runnable
                public final void run() {
                    DefaultDrmSessionManager.C4323e.m20058c(this.f215149d);
                }
            });
        }
    }

    /* renamed from: androidx.media3.exoplayer.drm.DefaultDrmSessionManager$f */
    public class C4324f implements DefaultDrmSession.InterfaceC4314a {

        /* renamed from: a */
        public final Set<DefaultDrmSession> f23688a = new HashSet();

        /* renamed from: b */
        public DefaultDrmSession f23689b;

        public C4324f() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.media3.exoplayer.drm.DefaultDrmSession.InterfaceC4314a
        /* renamed from: a */
        public void mo20009a(Exception exc, boolean z14) {
            this.f23689b = null;
            AbstractC55507l0 abstractC55507l0M172900u = AbstractC55507l0.m172900u(this.f23688a);
            this.f23688a.clear();
            AbstractC55477b2 it = abstractC55507l0M172900u.iterator();
            while (it.hasNext()) {
                ((DefaultDrmSession) it.next()).m19985C(exc, z14);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.media3.exoplayer.drm.DefaultDrmSession.InterfaceC4314a
        /* renamed from: b */
        public void mo20010b() {
            this.f23689b = null;
            AbstractC55507l0 abstractC55507l0M172900u = AbstractC55507l0.m172900u(this.f23688a);
            this.f23688a.clear();
            AbstractC55477b2 it = abstractC55507l0M172900u.iterator();
            while (it.hasNext()) {
                ((DefaultDrmSession) it.next()).m19984B();
            }
        }

        @Override // androidx.media3.exoplayer.drm.DefaultDrmSession.InterfaceC4314a
        /* renamed from: c */
        public void mo20011c(DefaultDrmSession defaultDrmSession) {
            this.f23688a.add(defaultDrmSession);
            if (this.f23689b != null) {
                return;
            }
            this.f23689b = defaultDrmSession;
            defaultDrmSession.m19989G();
        }

        /* renamed from: d */
        public void m20060d(DefaultDrmSession defaultDrmSession) {
            this.f23688a.remove(defaultDrmSession);
            if (this.f23689b == defaultDrmSession) {
                this.f23689b = null;
                if (this.f23688a.isEmpty()) {
                    return;
                }
                DefaultDrmSession next = this.f23688a.iterator().next();
                this.f23689b = next;
                next.m19989G();
            }
        }
    }

    /* renamed from: androidx.media3.exoplayer.drm.DefaultDrmSessionManager$g */
    public class C4325g implements DefaultDrmSession.InterfaceC4315b {
        public C4325g() {
        }

        @Override // androidx.media3.exoplayer.drm.DefaultDrmSession.InterfaceC4315b
        /* renamed from: a */
        public void mo20012a(DefaultDrmSession defaultDrmSession, int i14) {
            if (DefaultDrmSessionManager.this.f23660m != -9223372036854775807L) {
                DefaultDrmSessionManager.this.f23663p.remove(defaultDrmSession);
                ((Handler) C4176a.m19074e(DefaultDrmSessionManager.this.f23669v)).removeCallbacksAndMessages(defaultDrmSession);
            }
        }

        @Override // androidx.media3.exoplayer.drm.DefaultDrmSession.InterfaceC4315b
        /* renamed from: b */
        public void mo20013b(final DefaultDrmSession defaultDrmSession, int i14) {
            if (i14 == 1 && DefaultDrmSessionManager.this.f23664q > 0 && DefaultDrmSessionManager.this.f23660m != -9223372036854775807L) {
                DefaultDrmSessionManager.this.f23663p.add(defaultDrmSession);
                ((Handler) C4176a.m19074e(DefaultDrmSessionManager.this.f23669v)).postAtTime(new Runnable() { // from class: n5.i
                    @Override // java.lang.Runnable
                    public final void run() {
                        defaultDrmSession.mo19999q(null);
                    }
                }, defaultDrmSession, SystemClock.uptimeMillis() + DefaultDrmSessionManager.this.f23660m);
            } else if (i14 == 0) {
                DefaultDrmSessionManager.this.f23661n.remove(defaultDrmSession);
                if (DefaultDrmSessionManager.this.f23666s == defaultDrmSession) {
                    DefaultDrmSessionManager.this.f23666s = null;
                }
                if (DefaultDrmSessionManager.this.f23667t == defaultDrmSession) {
                    DefaultDrmSessionManager.this.f23667t = null;
                }
                DefaultDrmSessionManager.this.f23657j.m20060d(defaultDrmSession);
                if (DefaultDrmSessionManager.this.f23660m != -9223372036854775807L) {
                    ((Handler) C4176a.m19074e(DefaultDrmSessionManager.this.f23669v)).removeCallbacksAndMessages(defaultDrmSession);
                    DefaultDrmSessionManager.this.f23663p.remove(defaultDrmSession);
                }
            }
            DefaultDrmSessionManager.this.m20035C();
        }
    }

    /* renamed from: u */
    public static boolean m20031u(DrmSession drmSession) {
        if (drmSession.getState() == 1) {
            return C4197k0.f23020a < 19 || (((DrmSession.DrmSessionException) C4176a.m19074e(drmSession.mo19995l())).getCause() instanceof ResourceBusyException);
        }
        return false;
    }

    /* renamed from: y */
    public static List<DrmInitData.SchemeData> m20032y(DrmInitData drmInitData, UUID uuid, boolean z14) {
        ArrayList arrayList = new ArrayList(drmInitData.f22691g);
        for (int i14 = 0; i14 < drmInitData.f22691g; i14++) {
            DrmInitData.SchemeData schemeDataM18832e = drmInitData.m18832e(i14);
            if ((schemeDataM18832e.m18836c(uuid) || (C24011i.f84493c.equals(uuid) && schemeDataM18832e.m18836c(C24011i.f84492b))) && (schemeDataM18832e.f22696h != null || z14)) {
                arrayList.add(schemeDataM18832e);
            }
        }
        return arrayList;
    }

    /* renamed from: A */
    public final DrmSession m20033A(int i14, boolean z14) {
        InterfaceC4332g interfaceC4332g = (InterfaceC4332g) C4176a.m19074e(this.f23665r);
        if ((interfaceC4332g.mo20101h() == 2 && C53707r.f215165d) || C4197k0.m19213O0(this.f23655h, i14) == -1 || interfaceC4332g.mo20101h() == 1) {
            return null;
        }
        DefaultDrmSession defaultDrmSession = this.f23666s;
        if (defaultDrmSession == null) {
            DefaultDrmSession defaultDrmSessionM20049x = m20049x(AbstractC55507l0.m172888A(), true, null, z14);
            this.f23661n.add(defaultDrmSessionM20049x);
            this.f23666s = defaultDrmSessionM20049x;
        } else {
            defaultDrmSession.mo20001s(null);
        }
        return this.f23666s;
    }

    /* renamed from: B */
    public final void m20034B(Looper looper) {
        if (this.f23673z == null) {
            this.f23673z = new HandlerC4322d(looper);
        }
    }

    /* renamed from: C */
    public final void m20035C() {
        if (this.f23665r != null && this.f23664q == 0 && this.f23661n.isEmpty() && this.f23662o.isEmpty()) {
            ((InterfaceC4332g) C4176a.m19074e(this.f23665r)).release();
            this.f23665r = null;
        }
    }

    /* renamed from: D */
    public final void m20036D() {
        AbstractC55477b2 it = AbstractC55519p0.m172983w(this.f23663p).iterator();
        while (it.hasNext()) {
            ((DrmSession) it.next()).mo19999q(null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: E */
    public final void m20037E() {
        AbstractC55477b2 it = AbstractC55519p0.m172983w(this.f23662o).iterator();
        while (it.hasNext()) {
            ((C4323e) it.next()).release();
        }
    }

    /* renamed from: F */
    public void m20038F(int i14, byte[] bArr) {
        C4176a.m19076g(this.f23661n.isEmpty());
        if (i14 == 1 || i14 == 3) {
            C4176a.m19074e(bArr);
        }
        this.f23670w = i14;
        this.f23671x = bArr;
    }

    /* renamed from: G */
    public final void m20039G(DrmSession drmSession, InterfaceC4327b.a aVar) {
        drmSession.mo19999q(aVar);
        if (this.f23660m != -9223372036854775807L) {
            drmSession.mo19999q(null);
        }
    }

    /* renamed from: H */
    public final void m20040H(boolean z14) {
        if (z14 && this.f23668u == null) {
            C4203p.m19343i("DefaultDrmSessionMgr", "DefaultDrmSessionManager accessed before setPlayer(), possibly on the wrong thread.", new IllegalStateException());
            return;
        }
        if (Thread.currentThread() != ((Looper) C4176a.m19074e(this.f23668u)).getThread()) {
            C4203p.m19343i("DefaultDrmSessionMgr", "DefaultDrmSessionManager accessed on the wrong thread.\nCurrent thread: " + Thread.currentThread().getName() + "\nExpected thread: " + this.f23668u.getThread().getName(), new IllegalStateException());
        }
    }

    @Override // androidx.media3.exoplayer.drm.InterfaceC4328c
    /* renamed from: b */
    public final void mo20041b() {
        m20040H(true);
        int i14 = this.f23664q;
        this.f23664q = i14 + 1;
        if (i14 != 0) {
            return;
        }
        if (this.f23665r == null) {
            InterfaceC4332g interfaceC4332gMo20110a = this.f23651d.mo20110a(this.f23650c);
            this.f23665r = interfaceC4332gMo20110a;
            interfaceC4332gMo20110a.mo20105l(new C4321c());
        } else if (this.f23660m != -9223372036854775807L) {
            for (int i15 = 0; i15 < this.f23661n.size(); i15++) {
                this.f23661n.get(i15).mo20001s(null);
            }
        }
    }

    @Override // androidx.media3.exoplayer.drm.InterfaceC4328c
    /* renamed from: c */
    public int mo20042c(C4165a c4165a) {
        m20040H(false);
        int iMo20101h = ((InterfaceC4332g) C4176a.m19074e(this.f23665r)).mo20101h();
        DrmInitData drmInitData = c4165a.f22779o;
        if (drmInitData == null) {
            if (C4197k0.m19213O0(this.f23655h, C24025v.m70759k(c4165a.f22776l)) == -1) {
                return 0;
            }
        } else if (!m20047v(drmInitData)) {
            return 1;
        }
        return iMo20101h;
    }

    @Override // androidx.media3.exoplayer.drm.InterfaceC4328c
    /* renamed from: d */
    public void mo20043d(Looper looper, C46288v3 c46288v3) {
        m20050z(looper);
        this.f23672y = c46288v3;
    }

    @Override // androidx.media3.exoplayer.drm.InterfaceC4328c
    /* renamed from: e */
    public DrmSession mo20044e(InterfaceC4327b.a aVar, C4165a c4165a) {
        m20040H(false);
        C4176a.m19076g(this.f23664q > 0);
        C4176a.m19078i(this.f23668u);
        return m20046t(this.f23668u, aVar, c4165a, true);
    }

    @Override // androidx.media3.exoplayer.drm.InterfaceC4328c
    /* renamed from: f */
    public InterfaceC4328c.b mo20045f(InterfaceC4327b.a aVar, C4165a c4165a) {
        C4176a.m19076g(this.f23664q > 0);
        C4176a.m19078i(this.f23668u);
        C4323e c4323e = new C4323e(aVar);
        c4323e.m20059d(c4165a);
        return c4323e;
    }

    @Override // androidx.media3.exoplayer.drm.InterfaceC4328c
    public final void release() {
        m20040H(true);
        int i14 = this.f23664q - 1;
        this.f23664q = i14;
        if (i14 != 0) {
            return;
        }
        if (this.f23660m != -9223372036854775807L) {
            ArrayList arrayList = new ArrayList(this.f23661n);
            for (int i15 = 0; i15 < arrayList.size(); i15++) {
                ((DefaultDrmSession) arrayList.get(i15)).mo19999q(null);
            }
        }
        m20037E();
        m20035C();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: t */
    public final DrmSession m20046t(Looper looper, InterfaceC4327b.a aVar, C4165a c4165a, boolean z14) {
        List<DrmInitData.SchemeData> listM20032y;
        m20034B(looper);
        DrmInitData drmInitData = c4165a.f22779o;
        if (drmInitData == null) {
            return m20033A(C24025v.m70759k(c4165a.f22776l), z14);
        }
        DefaultDrmSession defaultDrmSession = null;
        Object[] objArr = 0;
        if (this.f23671x == null) {
            listM20032y = m20032y((DrmInitData) C4176a.m19074e(drmInitData), this.f23650c, false);
            if (listM20032y.isEmpty()) {
                MissingSchemeDataException missingSchemeDataException = new MissingSchemeDataException(this.f23650c);
                C4203p.m19338d("DefaultDrmSessionMgr", "DRM error", missingSchemeDataException);
                if (aVar != null) {
                    aVar.m20083l(missingSchemeDataException);
                }
                return new C4331f(new DrmSession.DrmSessionException(missingSchemeDataException, 6003));
            }
        } else {
            listM20032y = null;
        }
        if (this.f23654g) {
            Iterator<DefaultDrmSession> it = this.f23661n.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                DefaultDrmSession next = it.next();
                if (C4197k0.m19242c(next.f23617a, listM20032y)) {
                    defaultDrmSession = next;
                    break;
                }
            }
        } else {
            defaultDrmSession = this.f23667t;
        }
        if (defaultDrmSession != null) {
            defaultDrmSession.mo20001s(aVar);
            return defaultDrmSession;
        }
        DefaultDrmSession defaultDrmSessionM20049x = m20049x(listM20032y, false, aVar, z14);
        if (!this.f23654g) {
            this.f23667t = defaultDrmSessionM20049x;
        }
        this.f23661n.add(defaultDrmSessionM20049x);
        return defaultDrmSessionM20049x;
    }

    /* renamed from: v */
    public final boolean m20047v(DrmInitData drmInitData) {
        if (this.f23671x != null) {
            return true;
        }
        if (m20032y(drmInitData, this.f23650c, true).isEmpty()) {
            if (drmInitData.f22691g != 1 || !drmInitData.m18832e(0).m18836c(C24011i.f84492b)) {
                return false;
            }
            C4203p.m19342h("DefaultDrmSessionMgr", "DrmInitData only contains common PSSH SchemeData. Assuming support for: " + this.f23650c);
        }
        String str = drmInitData.f22690f;
        if (str == null || "cenc".equals(str)) {
            return true;
        }
        return "cbcs".equals(str) ? C4197k0.f23020a >= 25 : ("cbc1".equals(str) || "cens".equals(str)) ? false : true;
    }

    /* renamed from: w */
    public final DefaultDrmSession m20048w(List<DrmInitData.SchemeData> list, boolean z14, InterfaceC4327b.a aVar) {
        C4176a.m19074e(this.f23665r);
        DefaultDrmSession defaultDrmSession = new DefaultDrmSession(this.f23650c, this.f23665r, this.f23657j, this.f23659l, list, this.f23670w, this.f23656i | z14, z14, this.f23671x, this.f23653f, this.f23652e, (Looper) C4176a.m19074e(this.f23668u), this.f23658k, (C46288v3) C4176a.m19074e(this.f23672y));
        defaultDrmSession.mo20001s(aVar);
        if (this.f23660m != -9223372036854775807L) {
            defaultDrmSession.mo20001s(null);
        }
        return defaultDrmSession;
    }

    /* renamed from: x */
    public final DefaultDrmSession m20049x(List<DrmInitData.SchemeData> list, boolean z14, InterfaceC4327b.a aVar, boolean z15) {
        DefaultDrmSession defaultDrmSessionM20048w = m20048w(list, z14, aVar);
        if (m20031u(defaultDrmSessionM20048w) && !this.f23663p.isEmpty()) {
            m20036D();
            m20039G(defaultDrmSessionM20048w, aVar);
            defaultDrmSessionM20048w = m20048w(list, z14, aVar);
        }
        if (!m20031u(defaultDrmSessionM20048w) || !z15 || this.f23662o.isEmpty()) {
            return defaultDrmSessionM20048w;
        }
        m20037E();
        if (!this.f23663p.isEmpty()) {
            m20036D();
        }
        m20039G(defaultDrmSessionM20048w, aVar);
        return m20048w(list, z14, aVar);
    }

    /* renamed from: z */
    public final synchronized void m20050z(Looper looper) {
        try {
            Looper looper2 = this.f23668u;
            if (looper2 == null) {
                this.f23668u = looper;
                this.f23669v = new Handler(looper);
            } else {
                C4176a.m19076g(looper2 == looper);
                C4176a.m19074e(this.f23669v);
            }
        } catch (Throwable th4) {
            throw th4;
        }
    }

    public DefaultDrmSessionManager(UUID uuid, InterfaceC4332g.c cVar, InterfaceC4335j interfaceC4335j, HashMap<String, String> map, boolean z14, int[] iArr, boolean z15, InterfaceC4462b interfaceC4462b, long j14) {
        C4176a.m19074e(uuid);
        C4176a.m19071b(!C24011i.f84492b.equals(uuid), "Use C.CLEARKEY_UUID instead");
        this.f23650c = uuid;
        this.f23651d = cVar;
        this.f23652e = interfaceC4335j;
        this.f23653f = map;
        this.f23654g = z14;
        this.f23655h = iArr;
        this.f23656i = z15;
        this.f23658k = interfaceC4462b;
        this.f23657j = new C4324f();
        this.f23659l = new C4325g();
        this.f23670w = 0;
        this.f23661n = new ArrayList();
        this.f23662o = C55538v1.m173091h();
        this.f23663p = C55538v1.m173091h();
        this.f23660m = j14;
    }
}
