package p425m5;

import android.util.Base64;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4197k0;
import androidx.media3.exoplayer.source.InterfaceC4434l;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Random;
import mm3.InterfaceC52616x;
import p200e5.AbstractC23998b0;
import p425m5.InterfaceC46184b;
import p425m5.InterfaceC46283u3;

/* compiled from: DefaultPlaybackSessionManager.java */
/* renamed from: m5.r1 */
/* loaded from: classes.dex */
public final class C46266r1 implements InterfaceC46283u3 {

    /* renamed from: i */
    public static final InterfaceC52616x<String> f185563i = new InterfaceC52616x() { // from class: m5.q1
        @Override // mm3.InterfaceC52616x
        public final Object get() {
            return C46266r1.m145853m();
        }
    };

    /* renamed from: j */
    public static final Random f185564j = new Random();

    /* renamed from: a */
    public final AbstractC23998b0.c f185565a;

    /* renamed from: b */
    public final AbstractC23998b0.b f185566b;

    /* renamed from: c */
    public final HashMap<String, a> f185567c;

    /* renamed from: d */
    public final InterfaceC52616x<String> f185568d;

    /* renamed from: e */
    public InterfaceC46283u3.a f185569e;

    /* renamed from: f */
    public AbstractC23998b0 f185570f;

    /* renamed from: g */
    public String f185571g;

    /* renamed from: h */
    public long f185572h;

    /* compiled from: DefaultPlaybackSessionManager.java */
    /* renamed from: m5.r1$a */
    public final class a {

        /* renamed from: a */
        public final String f185573a;

        /* renamed from: b */
        public int f185574b;

        /* renamed from: c */
        public long f185575c;

        /* renamed from: d */
        public InterfaceC4434l.b f185576d;

        /* renamed from: e */
        public boolean f185577e;

        /* renamed from: f */
        public boolean f185578f;

        public a(String str, int i14, InterfaceC4434l.b bVar) {
            this.f185573a = str;
            this.f185574b = i14;
            this.f185575c = bVar == null ? -1L : bVar.f24600d;
            if (bVar == null || !bVar.m21155b()) {
                return;
            }
            this.f185576d = bVar;
        }

        /* renamed from: i */
        public boolean m145873i(int i14, InterfaceC4434l.b bVar) {
            if (bVar == null) {
                return i14 == this.f185574b;
            }
            InterfaceC4434l.b bVar2 = this.f185576d;
            return bVar2 == null ? !bVar.m21155b() && bVar.f24600d == this.f185575c : bVar.f24600d == bVar2.f24600d && bVar.f24598b == bVar2.f24598b && bVar.f24599c == bVar2.f24599c;
        }

        /* renamed from: j */
        public boolean m145874j(InterfaceC46184b.a aVar) {
            InterfaceC4434l.b bVar = aVar.f185434d;
            if (bVar == null) {
                return this.f185574b != aVar.f185433c;
            }
            long j14 = this.f185575c;
            if (j14 == -1) {
                return false;
            }
            if (bVar.f24600d > j14) {
                return true;
            }
            if (this.f185576d == null) {
                return false;
            }
            int iMo19571b = aVar.f185432b.mo19571b(bVar.f24597a);
            int iMo19571b2 = aVar.f185432b.mo19571b(this.f185576d.f24597a);
            InterfaceC4434l.b bVar2 = aVar.f185434d;
            if (bVar2.f24600d < this.f185576d.f24600d || iMo19571b < iMo19571b2) {
                return false;
            }
            if (iMo19571b > iMo19571b2) {
                return true;
            }
            if (!bVar2.m21155b()) {
                int i14 = aVar.f185434d.f24601e;
                return i14 == -1 || i14 > this.f185576d.f24598b;
            }
            InterfaceC4434l.b bVar3 = aVar.f185434d;
            int i15 = bVar3.f24598b;
            int i16 = bVar3.f24599c;
            InterfaceC4434l.b bVar4 = this.f185576d;
            int i17 = bVar4.f24598b;
            return i15 > i17 || (i15 == i17 && i16 > bVar4.f24599c);
        }

        /* renamed from: k */
        public void m145875k(int i14, InterfaceC4434l.b bVar) {
            if (this.f185575c != -1 || i14 != this.f185574b || bVar == null || bVar.f24600d < C46266r1.this.m145862n()) {
                return;
            }
            this.f185575c = bVar.f24600d;
        }

        /* renamed from: l */
        public final int m145876l(AbstractC23998b0 abstractC23998b0, AbstractC23998b0 abstractC23998b02, int i14) {
            if (i14 >= abstractC23998b0.mo20394p()) {
                if (i14 < abstractC23998b02.mo20394p()) {
                    return i14;
                }
                return -1;
            }
            abstractC23998b0.m70500n(i14, C46266r1.this.f185565a);
            for (int i15 = C46266r1.this.f185565a.f84307o; i15 <= C46266r1.this.f185565a.f84308p; i15++) {
                int iMo19571b = abstractC23998b02.mo19571b(abstractC23998b0.mo19577m(i15));
                if (iMo19571b != -1) {
                    return abstractC23998b02.m70497f(iMo19571b, C46266r1.this.f185566b).f84271c;
                }
            }
            return -1;
        }

        /* renamed from: m */
        public boolean m145877m(AbstractC23998b0 abstractC23998b0, AbstractC23998b0 abstractC23998b02) {
            int iM145876l = m145876l(abstractC23998b0, abstractC23998b02, this.f185574b);
            this.f185574b = iM145876l;
            if (iM145876l == -1) {
                return false;
            }
            InterfaceC4434l.b bVar = this.f185576d;
            return bVar == null || abstractC23998b02.mo19571b(bVar.f24597a) != -1;
        }
    }

    public C46266r1() {
        this(f185563i);
    }

    /* renamed from: m */
    public static String m145853m() {
        byte[] bArr = new byte[12];
        f185564j.nextBytes(bArr);
        return Base64.encodeToString(bArr, 10);
    }

    @Override // p425m5.InterfaceC46283u3
    /* renamed from: a */
    public synchronized void mo145854a(InterfaceC46184b.a aVar) {
        C4176a.m19074e(this.f185569e);
        if (aVar.f185432b.m70501q()) {
            return;
        }
        InterfaceC4434l.b bVar = aVar.f185434d;
        if (bVar != null) {
            if (bVar.f24600d < m145862n()) {
                return;
            }
            a aVar2 = this.f185567c.get(this.f185571g);
            if (aVar2 != null && aVar2.f185575c == -1 && aVar2.f185574b != aVar.f185433c) {
                return;
            }
        }
        a aVarM145863o = m145863o(aVar.f185433c, aVar.f185434d);
        if (this.f185571g == null) {
            this.f185571g = aVarM145863o.f185573a;
        }
        InterfaceC4434l.b bVar2 = aVar.f185434d;
        if (bVar2 != null && bVar2.m21155b()) {
            InterfaceC4434l.b bVar3 = aVar.f185434d;
            InterfaceC4434l.b bVar4 = new InterfaceC4434l.b(bVar3.f24597a, bVar3.f24600d, bVar3.f24598b);
            a aVarM145863o2 = m145863o(aVar.f185433c, bVar4);
            if (!aVarM145863o2.f185577e) {
                aVarM145863o2.f185577e = true;
                aVar.f185432b.mo19575h(aVar.f185434d.f24597a, this.f185566b);
                this.f185569e.mo145902P(new InterfaceC46184b.a(aVar.f185431a, aVar.f185432b, aVar.f185433c, bVar4, Math.max(0L, C4197k0.m19307x1(this.f185566b.m70508f(aVar.f185434d.f24598b)) + this.f185566b.m70515m()), aVar.f185436f, aVar.f185437g, aVar.f185438h, aVar.f185439i, aVar.f185440j), aVarM145863o2.f185573a);
            }
        }
        if (!aVarM145863o.f185577e) {
            aVarM145863o.f185577e = true;
            this.f185569e.mo145902P(aVar, aVarM145863o.f185573a);
        }
        if (aVarM145863o.f185573a.equals(this.f185571g) && !aVarM145863o.f185578f) {
            aVarM145863o.f185578f = true;
            this.f185569e.mo145909f(aVar, aVarM145863o.f185573a);
        }
    }

    @Override // p425m5.InterfaceC46283u3
    /* renamed from: b */
    public synchronized void mo145855b(InterfaceC46184b.a aVar, int i14) {
        try {
            C4176a.m19074e(this.f185569e);
            boolean z14 = i14 == 0;
            Iterator<a> it = this.f185567c.values().iterator();
            while (it.hasNext()) {
                a next = it.next();
                if (next.m145874j(aVar)) {
                    it.remove();
                    if (next.f185577e) {
                        boolean zEquals = next.f185573a.equals(this.f185571g);
                        boolean z15 = z14 && zEquals && next.f185578f;
                        if (zEquals) {
                            m145861l(next);
                        }
                        this.f185569e.mo145910g0(aVar, next.f185573a, z15);
                    }
                }
            }
            m145864p(aVar);
        } catch (Throwable th4) {
            throw th4;
        }
    }

    @Override // p425m5.InterfaceC46283u3
    /* renamed from: c */
    public void mo145856c(InterfaceC46283u3.a aVar) {
        this.f185569e = aVar;
    }

    @Override // p425m5.InterfaceC46283u3
    /* renamed from: d */
    public synchronized String mo145857d(AbstractC23998b0 abstractC23998b0, InterfaceC4434l.b bVar) {
        return m145863o(abstractC23998b0.mo19575h(bVar.f24597a, this.f185566b).f84271c, bVar).f185573a;
    }

    @Override // p425m5.InterfaceC46283u3
    /* renamed from: e */
    public synchronized String mo145858e() {
        return this.f185571g;
    }

    @Override // p425m5.InterfaceC46283u3
    /* renamed from: f */
    public synchronized void mo145859f(InterfaceC46184b.a aVar) {
        try {
            C4176a.m19074e(this.f185569e);
            AbstractC23998b0 abstractC23998b0 = this.f185570f;
            this.f185570f = aVar.f185432b;
            Iterator<a> it = this.f185567c.values().iterator();
            while (it.hasNext()) {
                a next = it.next();
                if (!next.m145877m(abstractC23998b0, this.f185570f) || next.m145874j(aVar)) {
                    it.remove();
                    if (next.f185577e) {
                        if (next.f185573a.equals(this.f185571g)) {
                            m145861l(next);
                        }
                        this.f185569e.mo145910g0(aVar, next.f185573a, false);
                    }
                }
            }
            m145864p(aVar);
        } catch (Throwable th4) {
            throw th4;
        }
    }

    @Override // p425m5.InterfaceC46283u3
    /* renamed from: g */
    public synchronized void mo145860g(InterfaceC46184b.a aVar) {
        InterfaceC46283u3.a aVar2;
        try {
            String str = this.f185571g;
            if (str != null) {
                m145861l((a) C4176a.m19074e(this.f185567c.get(str)));
            }
            Iterator<a> it = this.f185567c.values().iterator();
            while (it.hasNext()) {
                a next = it.next();
                it.remove();
                if (next.f185577e && (aVar2 = this.f185569e) != null) {
                    aVar2.mo145910g0(aVar, next.f185573a, false);
                }
            }
        } catch (Throwable th4) {
            throw th4;
        }
    }

    /* renamed from: l */
    public final void m145861l(a aVar) {
        if (aVar.f185575c != -1) {
            this.f185572h = aVar.f185575c;
        }
        this.f185571g = null;
    }

    /* renamed from: n */
    public final long m145862n() {
        a aVar = this.f185567c.get(this.f185571g);
        return (aVar == null || aVar.f185575c == -1) ? this.f185572h + 1 : aVar.f185575c;
    }

    /* renamed from: o */
    public final a m145863o(int i14, InterfaceC4434l.b bVar) {
        a aVar = null;
        long j14 = Long.MAX_VALUE;
        for (a aVar2 : this.f185567c.values()) {
            aVar2.m145875k(i14, bVar);
            if (aVar2.m145873i(i14, bVar)) {
                long j15 = aVar2.f185575c;
                if (j15 == -1 || j15 < j14) {
                    aVar = aVar2;
                    j14 = j15;
                } else if (j15 == j14 && ((a) C4197k0.m19260i(aVar)).f185576d != null && aVar2.f185576d != null) {
                    aVar = aVar2;
                }
            }
        }
        if (aVar != null) {
            return aVar;
        }
        String str = this.f185568d.get();
        a aVar3 = new a(str, i14, bVar);
        this.f185567c.put(str, aVar3);
        return aVar3;
    }

    /* renamed from: p */
    public final void m145864p(InterfaceC46184b.a aVar) {
        if (aVar.f185432b.m70501q()) {
            String str = this.f185571g;
            if (str != null) {
                m145861l((a) C4176a.m19074e(this.f185567c.get(str)));
                return;
            }
            return;
        }
        a aVar2 = this.f185567c.get(this.f185571g);
        a aVarM145863o = m145863o(aVar.f185433c, aVar.f185434d);
        this.f185571g = aVarM145863o.f185573a;
        mo145854a(aVar);
        InterfaceC4434l.b bVar = aVar.f185434d;
        if (bVar == null || !bVar.m21155b()) {
            return;
        }
        if (aVar2 != null && aVar2.f185575c == aVar.f185434d.f24600d && aVar2.f185576d != null && aVar2.f185576d.f24598b == aVar.f185434d.f24598b && aVar2.f185576d.f24599c == aVar.f185434d.f24599c) {
            return;
        }
        InterfaceC4434l.b bVar2 = aVar.f185434d;
        this.f185569e.mo145897L(aVar, m145863o(aVar.f185433c, new InterfaceC4434l.b(bVar2.f24597a, bVar2.f24600d)).f185573a, aVarM145863o.f185573a);
    }

    public C46266r1(InterfaceC52616x<String> interfaceC52616x) {
        this.f185568d = interfaceC52616x;
        this.f185565a = new AbstractC23998b0.c();
        this.f185566b = new AbstractC23998b0.b();
        this.f185567c = new HashMap<>();
        this.f185570f = AbstractC23998b0.f84258a;
        this.f185572h = -1L;
    }
}
