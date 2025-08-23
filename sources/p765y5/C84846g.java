package p765y5;

import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4197k0;
import java.util.Arrays;
import p765y5.InterfaceC84841b;

/* compiled from: DefaultAllocator.java */
/* renamed from: y5.g */
/* loaded from: classes.dex */
public final class C84846g implements InterfaceC84841b {

    /* renamed from: a */
    public final boolean f349403a;

    /* renamed from: b */
    public final int f349404b;

    /* renamed from: c */
    public final byte[] f349405c;

    /* renamed from: d */
    public int f349406d;

    /* renamed from: e */
    public int f349407e;

    /* renamed from: f */
    public int f349408f;

    /* renamed from: g */
    public C84840a[] f349409g;

    public C84846g(boolean z14, int i14) {
        this(z14, i14, 0);
    }

    @Override // p765y5.InterfaceC84841b
    /* renamed from: a */
    public synchronized void mo267006a() {
        try {
            int i14 = 0;
            int iMax = Math.max(0, C4197k0.m19266k(this.f349406d, this.f349404b) - this.f349407e);
            int i15 = this.f349408f;
            if (iMax >= i15) {
                return;
            }
            if (this.f349405c != null) {
                int i16 = i15 - 1;
                while (i14 <= i16) {
                    C84840a c84840a = (C84840a) C4176a.m19074e(this.f349409g[i14]);
                    if (c84840a.f349393a == this.f349405c) {
                        i14++;
                    } else {
                        C84840a c84840a2 = (C84840a) C4176a.m19074e(this.f349409g[i16]);
                        if (c84840a2.f349393a != this.f349405c) {
                            i16--;
                        } else {
                            C84840a[] c84840aArr = this.f349409g;
                            c84840aArr[i14] = c84840a2;
                            c84840aArr[i16] = c84840a;
                            i16--;
                            i14++;
                        }
                    }
                }
                iMax = Math.max(iMax, i14);
                if (iMax >= this.f349408f) {
                    return;
                }
            }
            Arrays.fill(this.f349409g, iMax, this.f349408f, (Object) null);
            this.f349408f = iMax;
        } catch (Throwable th4) {
            throw th4;
        }
    }

    @Override // p765y5.InterfaceC84841b
    /* renamed from: b */
    public synchronized C84840a mo267007b() {
        C84840a c84840a;
        try {
            this.f349407e++;
            int i14 = this.f349408f;
            if (i14 > 0) {
                C84840a[] c84840aArr = this.f349409g;
                int i15 = i14 - 1;
                this.f349408f = i15;
                c84840a = (C84840a) C4176a.m19074e(c84840aArr[i15]);
                this.f349409g[this.f349408f] = null;
            } else {
                c84840a = new C84840a(new byte[this.f349404b], 0);
                int i16 = this.f349407e;
                C84840a[] c84840aArr2 = this.f349409g;
                if (i16 > c84840aArr2.length) {
                    this.f349409g = (C84840a[]) Arrays.copyOf(c84840aArr2, c84840aArr2.length * 2);
                }
            }
        } catch (Throwable th4) {
            throw th4;
        }
        return c84840a;
    }

    @Override // p765y5.InterfaceC84841b
    /* renamed from: c */
    public synchronized void mo267008c(InterfaceC84841b.a aVar) {
        while (aVar != null) {
            try {
                C84840a[] c84840aArr = this.f349409g;
                int i14 = this.f349408f;
                this.f349408f = i14 + 1;
                c84840aArr[i14] = aVar.mo21291a();
                this.f349407e--;
                aVar = aVar.next();
            } catch (Throwable th4) {
                throw th4;
            }
        }
        notifyAll();
    }

    @Override // p765y5.InterfaceC84841b
    /* renamed from: d */
    public synchronized void mo267009d(C84840a c84840a) {
        C84840a[] c84840aArr = this.f349409g;
        int i14 = this.f349408f;
        this.f349408f = i14 + 1;
        c84840aArr[i14] = c84840a;
        this.f349407e--;
        notifyAll();
    }

    @Override // p765y5.InterfaceC84841b
    /* renamed from: e */
    public int mo267010e() {
        return this.f349404b;
    }

    /* renamed from: f */
    public synchronized int m267029f() {
        return this.f349407e * this.f349404b;
    }

    /* renamed from: g */
    public synchronized void m267030g() {
        if (this.f349403a) {
            m267031h(0);
        }
    }

    /* renamed from: h */
    public synchronized void m267031h(int i14) {
        boolean z14 = i14 < this.f349406d;
        this.f349406d = i14;
        if (z14) {
            mo267006a();
        }
    }

    public C84846g(boolean z14, int i14, int i15) {
        C4176a.m19070a(i14 > 0);
        C4176a.m19070a(i15 >= 0);
        this.f349403a = z14;
        this.f349404b = i14;
        this.f349408f = i15;
        this.f349409g = new C84840a[i15 + 100];
        if (i15 <= 0) {
            this.f349405c = null;
            return;
        }
        this.f349405c = new byte[i15 * i14];
        for (int i16 = 0; i16 < i15; i16++) {
            this.f349409g[i16] = new C84840a(this.f349405c, i16 * i14);
        }
    }
}
