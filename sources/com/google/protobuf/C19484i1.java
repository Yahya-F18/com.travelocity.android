package com.google.protobuf;

import com.google.protobuf.AbstractC19479h;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/* compiled from: RopeByteString.java */
/* renamed from: com.google.protobuf.i1 */
/* loaded from: classes11.dex */
public final class C19484i1 extends AbstractC19479h {

    /* renamed from: m */
    public static final int[] f64473m = {1, 1, 2, 3, 5, 8, 13, 21, 34, 55, 89, 144, 233, 377, 610, 987, 1597, 2584, 4181, 6765, 10946, 17711, 28657, 46368, 75025, 121393, 196418, 317811, 514229, 832040, 1346269, 2178309, 3524578, 5702887, 9227465, 14930352, 24157817, 39088169, 63245986, 102334155, 165580141, 267914296, 433494437, 701408733, 1134903170, 1836311903, Integer.MAX_VALUE};
    private static final long serialVersionUID = 1;

    /* renamed from: h */
    public final int f64474h;

    /* renamed from: i */
    public final AbstractC19479h f64475i;

    /* renamed from: j */
    public final AbstractC19479h f64476j;

    /* renamed from: k */
    public final int f64477k;

    /* renamed from: l */
    public final int f64478l;

    /* compiled from: RopeByteString.java */
    /* renamed from: com.google.protobuf.i1$a */
    public class a extends AbstractC19479h.c {

        /* renamed from: d */
        public final c f64479d;

        /* renamed from: e */
        public AbstractC19479h.g f64480e = m54460c();

        public a() {
            this.f64479d = new c(C19484i1.this, null);
        }

        @Override // com.google.protobuf.AbstractC19479h.g
        /* renamed from: b */
        public byte mo54297b() {
            AbstractC19479h.g gVar = this.f64480e;
            if (gVar == null) {
                throw new NoSuchElementException();
            }
            byte bMo54297b = gVar.mo54297b();
            if (!this.f64480e.hasNext()) {
                this.f64480e = m54460c();
            }
            return bMo54297b;
        }

        /* renamed from: c */
        public final AbstractC19479h.g m54460c() {
            if (this.f64479d.hasNext()) {
                return this.f64479d.next().iterator();
            }
            return null;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f64480e != null;
        }
    }

    /* compiled from: RopeByteString.java */
    /* renamed from: com.google.protobuf.i1$c */
    public static final class c implements Iterator<AbstractC19479h.i> {

        /* renamed from: d */
        public final ArrayDeque<C19484i1> f64483d;

        /* renamed from: e */
        public AbstractC19479h.i f64484e;

        public /* synthetic */ c(AbstractC19479h abstractC19479h, a aVar) {
            this(abstractC19479h);
        }

        /* renamed from: a */
        public final AbstractC19479h.i m54466a(AbstractC19479h abstractC19479h) {
            while (abstractC19479h instanceof C19484i1) {
                C19484i1 c19484i1 = (C19484i1) abstractC19479h;
                this.f64483d.push(c19484i1);
                abstractC19479h = c19484i1.f64475i;
            }
            return (AbstractC19479h.i) abstractC19479h;
        }

        /* renamed from: c */
        public final AbstractC19479h.i m54467c() {
            AbstractC19479h.i iVarM54466a;
            do {
                ArrayDeque<C19484i1> arrayDeque = this.f64483d;
                if (arrayDeque == null || arrayDeque.isEmpty()) {
                    return null;
                }
                iVarM54466a = m54466a(this.f64483d.pop().f64476j);
            } while (iVarM54466a.isEmpty());
            return iVarM54466a;
        }

        @Override // java.util.Iterator
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public AbstractC19479h.i next() {
            AbstractC19479h.i iVar = this.f64484e;
            if (iVar == null) {
                throw new NoSuchElementException();
            }
            this.f64484e = m54467c();
            return iVar;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f64484e != null;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        public c(AbstractC19479h abstractC19479h) {
            if (!(abstractC19479h instanceof C19484i1)) {
                this.f64483d = null;
                this.f64484e = (AbstractC19479h.i) abstractC19479h;
                return;
            }
            C19484i1 c19484i1 = (C19484i1) abstractC19479h;
            ArrayDeque<C19484i1> arrayDeque = new ArrayDeque<>(c19484i1.mo54286A());
            this.f64483d = arrayDeque;
            arrayDeque.push(c19484i1);
            this.f64484e = m54466a(c19484i1.f64475i);
        }
    }

    public /* synthetic */ C19484i1(AbstractC19479h abstractC19479h, AbstractC19479h abstractC19479h2, a aVar) {
        this(abstractC19479h, abstractC19479h2);
    }

    /* renamed from: b0 */
    public static AbstractC19479h m54455b0(AbstractC19479h abstractC19479h, AbstractC19479h abstractC19479h2) {
        if (abstractC19479h2.size() == 0) {
            return abstractC19479h;
        }
        if (abstractC19479h.size() == 0) {
            return abstractC19479h2;
        }
        int size = abstractC19479h.size() + abstractC19479h2.size();
        if (size < 128) {
            return m54456d0(abstractC19479h, abstractC19479h2);
        }
        if (abstractC19479h instanceof C19484i1) {
            C19484i1 c19484i1 = (C19484i1) abstractC19479h;
            if (c19484i1.f64476j.size() + abstractC19479h2.size() < 128) {
                return new C19484i1(c19484i1.f64475i, m54456d0(c19484i1.f64476j, abstractC19479h2));
            }
            if (c19484i1.f64475i.mo54286A() > c19484i1.f64476j.mo54286A() && c19484i1.mo54286A() > abstractC19479h2.mo54286A()) {
                return new C19484i1(c19484i1.f64475i, new C19484i1(c19484i1.f64476j, abstractC19479h2));
            }
        }
        return size >= m54457f0(Math.max(abstractC19479h.mo54286A(), abstractC19479h2.mo54286A()) + 1) ? new C19484i1(abstractC19479h, abstractC19479h2) : new b(null).m54462b(abstractC19479h, abstractC19479h2);
    }

    /* renamed from: d0 */
    public static AbstractC19479h m54456d0(AbstractC19479h abstractC19479h, AbstractC19479h abstractC19479h2) {
        int size = abstractC19479h.size();
        int size2 = abstractC19479h2.size();
        byte[] bArr = new byte[size + size2];
        abstractC19479h.m54296w(bArr, 0, 0, size);
        abstractC19479h2.m54296w(bArr, 0, size, size2);
        return AbstractC19479h.m54274V(bArr);
    }

    /* renamed from: f0 */
    public static int m54457f0(int i14) {
        int[] iArr = f64473m;
        if (i14 >= iArr.length) {
            return Integer.MAX_VALUE;
        }
        return iArr[i14];
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException {
        throw new InvalidObjectException("RopeByteStream instances are not to be serialized directly");
    }

    @Override // com.google.protobuf.AbstractC19479h
    /* renamed from: A */
    public int mo54286A() {
        return this.f64478l;
    }

    @Override // com.google.protobuf.AbstractC19479h
    /* renamed from: B */
    public byte mo54148B(int i14) {
        int i15 = this.f64477k;
        return i14 < i15 ? this.f64475i.mo54148B(i14) : this.f64476j.mo54148B(i14 - i15);
    }

    @Override // com.google.protobuf.AbstractC19479h
    /* renamed from: C */
    public boolean mo54287C() {
        return this.f64474h >= m54457f0(this.f64478l);
    }

    @Override // com.google.protobuf.AbstractC19479h
    /* renamed from: D */
    public boolean mo54149D() {
        int iMo54152J = this.f64475i.mo54152J(0, 0, this.f64477k);
        AbstractC19479h abstractC19479h = this.f64476j;
        return abstractC19479h.mo54152J(iMo54152J, 0, abstractC19479h.size()) == 0;
    }

    @Override // com.google.protobuf.AbstractC19479h, java.lang.Iterable
    /* renamed from: E */
    public AbstractC19479h.g iterator() {
        return new a();
    }

    @Override // com.google.protobuf.AbstractC19479h
    /* renamed from: G */
    public AbstractC19482i mo54150G() {
        return AbstractC19482i.m54349i(m54458a0(), true);
    }

    @Override // com.google.protobuf.AbstractC19479h
    /* renamed from: H */
    public int mo54151H(int i14, int i15, int i16) {
        int i17 = i15 + i16;
        int i18 = this.f64477k;
        if (i17 <= i18) {
            return this.f64475i.mo54151H(i14, i15, i16);
        }
        if (i15 >= i18) {
            return this.f64476j.mo54151H(i14, i15 - i18, i16);
        }
        int i19 = i18 - i15;
        return this.f64476j.mo54151H(this.f64475i.mo54151H(i14, i15, i19), 0, i16 - i19);
    }

    @Override // com.google.protobuf.AbstractC19479h
    /* renamed from: J */
    public int mo54152J(int i14, int i15, int i16) {
        int i17 = i15 + i16;
        int i18 = this.f64477k;
        if (i17 <= i18) {
            return this.f64475i.mo54152J(i14, i15, i16);
        }
        if (i15 >= i18) {
            return this.f64476j.mo54152J(i14, i15 - i18, i16);
        }
        int i19 = i18 - i15;
        return this.f64476j.mo54152J(this.f64475i.mo54152J(i14, i15, i19), 0, i16 - i19);
    }

    @Override // com.google.protobuf.AbstractC19479h
    /* renamed from: M */
    public AbstractC19479h mo54153M(int i14, int i15) {
        int iM54279n = AbstractC19479h.m54279n(i14, i15, this.f64474h);
        if (iM54279n == 0) {
            return AbstractC19479h.f64410e;
        }
        if (iM54279n == this.f64474h) {
            return this;
        }
        int i16 = this.f64477k;
        return i15 <= i16 ? this.f64475i.mo54153M(i14, i15) : i14 >= i16 ? this.f64476j.mo54153M(i14 - i16, i15 - i16) : new C19484i1(this.f64475i.m54290L(i14), this.f64476j.mo54153M(0, i15 - this.f64477k));
    }

    @Override // com.google.protobuf.AbstractC19479h
    /* renamed from: R */
    public String mo54154R(Charset charset) {
        return new String(m54291N(), charset);
    }

    @Override // com.google.protobuf.AbstractC19479h
    /* renamed from: X */
    public void mo54155X(AbstractC19476g abstractC19476g) throws IOException {
        this.f64475i.mo54155X(abstractC19476g);
        this.f64476j.mo54155X(abstractC19476g);
    }

    /* renamed from: a0 */
    public List<ByteBuffer> m54458a0() {
        ArrayList arrayList = new ArrayList();
        c cVar = new c(this, null);
        while (cVar.hasNext()) {
            arrayList.add(cVar.next().mo54158i());
        }
        return arrayList;
    }

    /* renamed from: e0 */
    public final boolean m54459e0(AbstractC19479h abstractC19479h) {
        a aVar = null;
        c cVar = new c(this, aVar);
        AbstractC19479h.i next = cVar.next();
        c cVar2 = new c(abstractC19479h, aVar);
        AbstractC19479h.i next2 = cVar2.next();
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        while (true) {
            int size = next.size() - i14;
            int size2 = next2.size() - i15;
            int iMin = Math.min(size, size2);
            if (!(i14 == 0 ? next.mo54156Y(next2, i15, iMin) : next2.mo54156Y(next, i14, iMin))) {
                return false;
            }
            i16 += iMin;
            int i17 = this.f64474h;
            if (i16 >= i17) {
                if (i16 == i17) {
                    return true;
                }
                throw new IllegalStateException();
            }
            if (iMin == size) {
                i14 = 0;
                next = cVar.next();
            } else {
                i14 += iMin;
                next = next;
            }
            if (iMin == size2) {
                next2 = cVar2.next();
                i15 = 0;
            } else {
                i15 += iMin;
            }
        }
    }

    @Override // com.google.protobuf.AbstractC19479h
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC19479h)) {
            return false;
        }
        AbstractC19479h abstractC19479h = (AbstractC19479h) obj;
        if (this.f64474h != abstractC19479h.size()) {
            return false;
        }
        if (this.f64474h == 0) {
            return true;
        }
        int iM54289K = m54289K();
        int iM54289K2 = abstractC19479h.m54289K();
        if (iM54289K == 0 || iM54289K2 == 0 || iM54289K == iM54289K2) {
            return m54459e0(abstractC19479h);
        }
        return false;
    }

    @Override // com.google.protobuf.AbstractC19479h
    /* renamed from: i */
    public ByteBuffer mo54158i() {
        return ByteBuffer.wrap(m54291N()).asReadOnlyBuffer();
    }

    @Override // com.google.protobuf.AbstractC19479h
    /* renamed from: l */
    public byte mo54159l(int i14) {
        AbstractC19479h.m54278m(i14, this.f64474h);
        return mo54148B(i14);
    }

    @Override // com.google.protobuf.AbstractC19479h
    public int size() {
        return this.f64474h;
    }

    public Object writeReplace() {
        return AbstractC19479h.m54274V(m54291N());
    }

    @Override // com.google.protobuf.AbstractC19479h
    /* renamed from: y */
    public void mo54160y(byte[] bArr, int i14, int i15, int i16) {
        int i17 = i14 + i16;
        int i18 = this.f64477k;
        if (i17 <= i18) {
            this.f64475i.mo54160y(bArr, i14, i15, i16);
        } else {
            if (i14 >= i18) {
                this.f64476j.mo54160y(bArr, i14 - i18, i15, i16);
                return;
            }
            int i19 = i18 - i14;
            this.f64475i.mo54160y(bArr, i14, i15, i19);
            this.f64476j.mo54160y(bArr, 0, i15 + i19, i16 - i19);
        }
    }

    /* compiled from: RopeByteString.java */
    /* renamed from: com.google.protobuf.i1$b */
    public static class b {

        /* renamed from: a */
        public final ArrayDeque<AbstractC19479h> f64482a;

        public b() {
            this.f64482a = new ArrayDeque<>();
        }

        /* renamed from: b */
        public final AbstractC19479h m54462b(AbstractC19479h abstractC19479h, AbstractC19479h abstractC19479h2) {
            m54463c(abstractC19479h);
            m54463c(abstractC19479h2);
            AbstractC19479h abstractC19479hPop = this.f64482a.pop();
            while (!this.f64482a.isEmpty()) {
                abstractC19479hPop = new C19484i1(this.f64482a.pop(), abstractC19479hPop, null);
            }
            return abstractC19479hPop;
        }

        /* renamed from: c */
        public final void m54463c(AbstractC19479h abstractC19479h) {
            if (abstractC19479h.mo54287C()) {
                m54465e(abstractC19479h);
                return;
            }
            if (abstractC19479h instanceof C19484i1) {
                C19484i1 c19484i1 = (C19484i1) abstractC19479h;
                m54463c(c19484i1.f64475i);
                m54463c(c19484i1.f64476j);
            } else {
                throw new IllegalArgumentException("Has a new type of ByteString been created? Found " + abstractC19479h.getClass());
            }
        }

        /* renamed from: d */
        public final int m54464d(int i14) {
            int iBinarySearch = Arrays.binarySearch(C19484i1.f64473m, i14);
            return iBinarySearch < 0 ? (-(iBinarySearch + 1)) - 1 : iBinarySearch;
        }

        /* renamed from: e */
        public final void m54465e(AbstractC19479h abstractC19479h) {
            a aVar;
            int iM54464d = m54464d(abstractC19479h.size());
            int iM54457f0 = C19484i1.m54457f0(iM54464d + 1);
            if (this.f64482a.isEmpty() || this.f64482a.peek().size() >= iM54457f0) {
                this.f64482a.push(abstractC19479h);
                return;
            }
            int iM54457f02 = C19484i1.m54457f0(iM54464d);
            AbstractC19479h abstractC19479hPop = this.f64482a.pop();
            while (true) {
                aVar = null;
                if (this.f64482a.isEmpty() || this.f64482a.peek().size() >= iM54457f02) {
                    break;
                } else {
                    abstractC19479hPop = new C19484i1(this.f64482a.pop(), abstractC19479hPop, aVar);
                }
            }
            C19484i1 c19484i1 = new C19484i1(abstractC19479hPop, abstractC19479h, aVar);
            while (!this.f64482a.isEmpty()) {
                if (this.f64482a.peek().size() >= C19484i1.m54457f0(m54464d(c19484i1.size()) + 1)) {
                    break;
                } else {
                    c19484i1 = new C19484i1(this.f64482a.pop(), c19484i1, aVar);
                }
            }
            this.f64482a.push(c19484i1);
        }

        public /* synthetic */ b(a aVar) {
            this();
        }
    }

    public C19484i1(AbstractC19479h abstractC19479h, AbstractC19479h abstractC19479h2) {
        this.f64475i = abstractC19479h;
        this.f64476j = abstractC19479h2;
        int size = abstractC19479h.size();
        this.f64477k = size;
        this.f64474h = size + abstractC19479h2.size();
        this.f64478l = Math.max(abstractC19479h.mo54286A(), abstractC19479h2.mo54286A()) + 1;
    }
}
