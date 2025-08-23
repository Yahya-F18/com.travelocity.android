package p399l5;

import androidx.media3.common.util.C4176a;
import androidx.media3.decoder.DecoderException;
import androidx.media3.decoder.DecoderInputBuffer;
import java.util.ArrayDeque;
import p399l5.AbstractC42993e;

/* compiled from: SimpleDecoder.java */
/* renamed from: l5.f */
/* loaded from: classes.dex */
public abstract class AbstractC42994f<I extends DecoderInputBuffer, O extends AbstractC42993e, E extends DecoderException> implements InterfaceC42992d<I, O, E> {

    /* renamed from: a */
    public final Thread f171381a;

    /* renamed from: e */
    public final I[] f171385e;

    /* renamed from: f */
    public final O[] f171386f;

    /* renamed from: g */
    public int f171387g;

    /* renamed from: h */
    public int f171388h;

    /* renamed from: i */
    public I f171389i;

    /* renamed from: j */
    public E f171390j;

    /* renamed from: k */
    public boolean f171391k;

    /* renamed from: l */
    public boolean f171392l;

    /* renamed from: m */
    public int f171393m;

    /* renamed from: b */
    public final Object f171382b = new Object();

    /* renamed from: n */
    public long f171394n = -9223372036854775807L;

    /* renamed from: c */
    public final ArrayDeque<I> f171383c = new ArrayDeque<>();

    /* renamed from: d */
    public final ArrayDeque<O> f171384d = new ArrayDeque<>();

    /* compiled from: SimpleDecoder.java */
    /* renamed from: l5.f$a */
    public class a extends Thread {
        public a(String str) {
            super(str);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            AbstractC42994f.this.m135615u();
        }
    }

    public AbstractC42994f(I[] iArr, O[] oArr) {
        this.f171385e = iArr;
        this.f171387g = iArr.length;
        for (int i14 = 0; i14 < this.f171387g; i14++) {
            ((I[]) this.f171385e)[i14] = mo135602h();
        }
        this.f171386f = oArr;
        this.f171388h = oArr.length;
        for (int i15 = 0; i15 < this.f171388h; i15++) {
            ((O[]) this.f171386f)[i15] = mo135603i();
        }
        a aVar = new a("ExoPlayer:SimpleDecoder");
        this.f171381a = aVar;
        aVar.start();
    }

    @Override // p399l5.InterfaceC42992d
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final void mo135596e(I i14) throws DecoderException {
        synchronized (this.f171382b) {
            m135611q();
            C4176a.m19070a(i14 == this.f171389i);
            this.f171383c.addLast(i14);
            m135610p();
            this.f171389i = null;
        }
    }

    @Override // p399l5.InterfaceC42992d
    public final void flush() {
        synchronized (this.f171382b) {
            try {
                this.f171391k = true;
                this.f171393m = 0;
                I i14 = this.f171389i;
                if (i14 != null) {
                    m135612r(i14);
                    this.f171389i = null;
                }
                while (!this.f171383c.isEmpty()) {
                    m135612r(this.f171383c.removeFirst());
                }
                while (!this.f171384d.isEmpty()) {
                    this.f171384d.removeFirst().mo135597y();
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* renamed from: g */
    public final boolean m135601g() {
        return !this.f171383c.isEmpty() && this.f171388h > 0;
    }

    /* renamed from: h */
    public abstract I mo135602h();

    /* renamed from: i */
    public abstract O mo135603i();

    /* renamed from: j */
    public abstract E mo135604j(Throwable th4);

    /* renamed from: k */
    public abstract E mo135605k(I i14, O o14, boolean z14);

    /* renamed from: l */
    public final boolean m135606l() throws InterruptedException {
        E e14;
        synchronized (this.f171382b) {
            while (!this.f171392l && !m135601g()) {
                try {
                    this.f171382b.wait();
                } finally {
                }
            }
            if (this.f171392l) {
                return false;
            }
            I iRemoveFirst = this.f171383c.removeFirst();
            O[] oArr = this.f171386f;
            int i14 = this.f171388h - 1;
            this.f171388h = i14;
            O o14 = oArr[i14];
            boolean z14 = this.f171391k;
            this.f171391k = false;
            if (iRemoveFirst.m135584t()) {
                o14.m135579l(4);
            } else {
                long j14 = iRemoveFirst.f23227i;
                o14.f171378e = j14;
                if (!m135609o(j14) || iRemoveFirst.m135583s()) {
                    o14.m135579l(Integer.MIN_VALUE);
                }
                if (iRemoveFirst.m135585u()) {
                    o14.m135579l(134217728);
                }
                try {
                    e14 = (E) mo135605k(iRemoveFirst, o14, z14);
                } catch (OutOfMemoryError e15) {
                    e14 = (E) mo135604j(e15);
                } catch (RuntimeException e16) {
                    e14 = (E) mo135604j(e16);
                }
                if (e14 != null) {
                    synchronized (this.f171382b) {
                        this.f171390j = e14;
                    }
                    return false;
                }
            }
            synchronized (this.f171382b) {
                try {
                    if (this.f171391k) {
                        o14.mo135597y();
                    } else if ((!o14.m135584t() && !m135609o(o14.f171378e)) || o14.m135583s() || o14.f171380g) {
                        this.f171393m++;
                        o14.mo135597y();
                    } else {
                        o14.f171379f = this.f171393m;
                        this.f171393m = 0;
                        this.f171384d.addLast(o14);
                    }
                    m135612r(iRemoveFirst);
                } finally {
                }
            }
            return true;
        }
    }

    @Override // p399l5.InterfaceC42992d
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public final I mo135595b() throws DecoderException {
        I i14;
        synchronized (this.f171382b) {
            m135611q();
            C4176a.m19076g(this.f171389i == null);
            int i15 = this.f171387g;
            if (i15 == 0) {
                i14 = null;
            } else {
                I[] iArr = this.f171385e;
                int i16 = i15 - 1;
                this.f171387g = i16;
                i14 = iArr[i16];
            }
            this.f171389i = i14;
        }
        return i14;
    }

    @Override // p399l5.InterfaceC42992d
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public final O mo135594a() throws DecoderException {
        synchronized (this.f171382b) {
            try {
                m135611q();
                if (this.f171384d.isEmpty()) {
                    return null;
                }
                return this.f171384d.removeFirst();
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* renamed from: o */
    public final boolean m135609o(long j14) {
        boolean z14;
        synchronized (this.f171382b) {
            long j15 = this.f171394n;
            z14 = j15 == -9223372036854775807L || j14 >= j15;
        }
        return z14;
    }

    /* renamed from: p */
    public final void m135610p() {
        if (m135601g()) {
            this.f171382b.notify();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: E extends androidx.media3.decoder.DecoderException */
    /* renamed from: q */
    public final void m135611q() throws E, DecoderException {
        E e14 = this.f171390j;
        if (e14 != null) {
            throw e14;
        }
    }

    /* renamed from: r */
    public final void m135612r(I i14) {
        i14.mo19539m();
        I[] iArr = this.f171385e;
        int i15 = this.f171387g;
        this.f171387g = i15 + 1;
        iArr[i15] = i14;
    }

    @Override // p399l5.InterfaceC42992d
    public void release() throws InterruptedException {
        synchronized (this.f171382b) {
            this.f171392l = true;
            this.f171382b.notify();
        }
        try {
            this.f171381a.join();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
    }

    /* renamed from: s */
    public void m135613s(O o14) {
        synchronized (this.f171382b) {
            m135614t(o14);
            m135610p();
        }
    }

    /* renamed from: t */
    public final void m135614t(O o14) {
        o14.mo19539m();
        O[] oArr = this.f171386f;
        int i14 = this.f171388h;
        this.f171388h = i14 + 1;
        oArr[i14] = o14;
    }

    /* renamed from: u */
    public final void m135615u() {
        do {
            try {
            } catch (InterruptedException e14) {
                throw new IllegalStateException(e14);
            }
        } while (m135606l());
    }

    /* renamed from: v */
    public final void m135616v(int i14) {
        C4176a.m19076g(this.f171387g == this.f171385e.length);
        for (I i15 : this.f171385e) {
            i15.m19541z(i14);
        }
    }
}
