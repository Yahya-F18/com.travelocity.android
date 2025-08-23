package kotlin.reflect.jvm.internal.impl.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Stack;
import kotlin.reflect.jvm.internal.impl.protobuf.ByteString;

/* compiled from: RopeByteString.java */
/* renamed from: kotlin.reflect.jvm.internal.impl.protobuf.c */
/* loaded from: classes11.dex */
public class C41271c extends ByteString {

    /* renamed from: k */
    public static final int[] f163106k;

    /* renamed from: e */
    public final int f163107e;

    /* renamed from: f */
    public final ByteString f163108f;

    /* renamed from: g */
    public final ByteString f163109g;

    /* renamed from: h */
    public final int f163110h;

    /* renamed from: i */
    public final int f163111i;

    /* renamed from: j */
    public int f163112j;

    /* compiled from: RopeByteString.java */
    /* renamed from: kotlin.reflect.jvm.internal.impl.protobuf.c$b */
    public static class b {

        /* renamed from: a */
        public final Stack<ByteString> f163113a;

        public b() {
            this.f163113a = new Stack<>();
        }

        /* renamed from: b */
        public final ByteString m128225b(ByteString byteString, ByteString byteString2) {
            m128226c(byteString);
            m128226c(byteString2);
            ByteString byteStringPop = this.f163113a.pop();
            while (!this.f163113a.isEmpty()) {
                byteStringPop = new C41271c(this.f163113a.pop(), byteStringPop);
            }
            return byteStringPop;
        }

        /* renamed from: c */
        public final void m128226c(ByteString byteString) {
            if (byteString.mo127966q()) {
                m128228e(byteString);
                return;
            }
            if (byteString instanceof C41271c) {
                C41271c c41271c = (C41271c) byteString;
                m128226c(c41271c.f163108f);
                m128226c(c41271c.f163109g);
            } else {
                String strValueOf = String.valueOf(byteString.getClass());
                StringBuilder sb4 = new StringBuilder(strValueOf.length() + 49);
                sb4.append("Has a new type of ByteString been created? Found ");
                sb4.append(strValueOf);
                throw new IllegalArgumentException(sb4.toString());
            }
        }

        /* renamed from: d */
        public final int m128227d(int i14) {
            int iBinarySearch = Arrays.binarySearch(C41271c.f163106k, i14);
            return iBinarySearch < 0 ? (-(iBinarySearch + 1)) - 1 : iBinarySearch;
        }

        /* renamed from: e */
        public final void m128228e(ByteString byteString) {
            int iM128227d = m128227d(byteString.size());
            int i14 = C41271c.f163106k[iM128227d + 1];
            if (this.f163113a.isEmpty() || this.f163113a.peek().size() >= i14) {
                this.f163113a.push(byteString);
                return;
            }
            int i15 = C41271c.f163106k[iM128227d];
            ByteString byteStringPop = this.f163113a.pop();
            while (true) {
                if (this.f163113a.isEmpty() || this.f163113a.peek().size() >= i15) {
                    break;
                } else {
                    byteStringPop = new C41271c(this.f163113a.pop(), byteStringPop);
                }
            }
            C41271c c41271c = new C41271c(byteStringPop, byteString);
            while (!this.f163113a.isEmpty()) {
                if (this.f163113a.peek().size() >= C41271c.f163106k[m128227d(c41271c.size()) + 1]) {
                    break;
                } else {
                    c41271c = new C41271c(this.f163113a.pop(), c41271c);
                }
            }
            this.f163113a.push(c41271c);
        }
    }

    /* compiled from: RopeByteString.java */
    /* renamed from: kotlin.reflect.jvm.internal.impl.protobuf.c$c */
    public static class c implements Iterator<C41270b> {

        /* renamed from: d */
        public final Stack<C41271c> f163114d;

        /* renamed from: e */
        public C41270b f163115e;

        /* renamed from: a */
        public final C41270b m128229a(ByteString byteString) {
            while (byteString instanceof C41271c) {
                C41271c c41271c = (C41271c) byteString;
                this.f163114d.push(c41271c);
                byteString = c41271c.f163108f;
            }
            return (C41270b) byteString;
        }

        /* renamed from: c */
        public final C41270b m128230c() {
            while (!this.f163114d.isEmpty()) {
                C41270b c41270bM128229a = m128229a(this.f163114d.pop().f163109g);
                if (!c41270bM128229a.isEmpty()) {
                    return c41270bM128229a;
                }
            }
            return null;
        }

        @Override // java.util.Iterator
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public C41270b next() {
            C41270b c41270b = this.f163115e;
            if (c41270b == null) {
                throw new NoSuchElementException();
            }
            this.f163115e = m128230c();
            return c41270b;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f163115e != null;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        public c(ByteString byteString) {
            this.f163114d = new Stack<>();
            this.f163115e = m128229a(byteString);
        }
    }

    /* compiled from: RopeByteString.java */
    /* renamed from: kotlin.reflect.jvm.internal.impl.protobuf.c$d */
    public class d implements ByteString.ByteIterator {

        /* renamed from: d */
        public final c f163116d;

        /* renamed from: e */
        public ByteString.ByteIterator f163117e;

        /* renamed from: f */
        public int f163118f;

        @Override // java.util.Iterator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Byte next() {
            return Byte.valueOf(mo127972b());
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.ByteString.ByteIterator
        /* renamed from: b */
        public byte mo127972b() {
            if (!this.f163117e.hasNext()) {
                this.f163117e = this.f163116d.next().iterator();
            }
            this.f163118f--;
            return this.f163117e.mo127972b();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f163118f > 0;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        public d() {
            c cVar = new c(C41271c.this);
            this.f163116d = cVar;
            this.f163117e = cVar.next().iterator();
            this.f163118f = C41271c.this.size();
        }
    }

    static {
        ArrayList arrayList = new ArrayList();
        int i14 = 1;
        int i15 = 1;
        while (i14 > 0) {
            arrayList.add(Integer.valueOf(i14));
            int i16 = i15 + i14;
            i15 = i14;
            i14 = i16;
        }
        arrayList.add(Integer.MAX_VALUE);
        f163106k = new int[arrayList.size()];
        int i17 = 0;
        while (true) {
            int[] iArr = f163106k;
            if (i17 >= iArr.length) {
                return;
            }
            iArr[i17] = ((Integer) arrayList.get(i17)).intValue();
            i17++;
        }
    }

    /* renamed from: K */
    public static ByteString m128221K(ByteString byteString, ByteString byteString2) {
        C41271c c41271c = byteString instanceof C41271c ? (C41271c) byteString : null;
        if (byteString2.size() == 0) {
            return byteString;
        }
        if (byteString.size() == 0) {
            return byteString2;
        }
        int size = byteString.size() + byteString2.size();
        if (size < 128) {
            return m128222L(byteString, byteString2);
        }
        if (c41271c != null && c41271c.f163109g.size() + byteString2.size() < 128) {
            return new C41271c(c41271c.f163108f, m128222L(c41271c.f163109g, byteString2));
        }
        if (c41271c == null || c41271c.f163108f.mo127965p() <= c41271c.f163109g.mo127965p() || c41271c.mo127965p() <= byteString2.mo127965p()) {
            return size >= f163106k[Math.max(byteString.mo127965p(), byteString2.mo127965p()) + 1] ? new C41271c(byteString, byteString2) : new b().m128225b(byteString, byteString2);
        }
        return new C41271c(c41271c.f163108f, new C41271c(c41271c.f163109g, byteString2));
    }

    /* renamed from: L */
    public static C41270b m128222L(ByteString byteString, ByteString byteString2) {
        int size = byteString.size();
        int size2 = byteString2.size();
        byte[] bArr = new byte[size + size2];
        byteString.m127963n(bArr, 0, 0, size);
        byteString2.m127963n(bArr, 0, size, size2);
        return new C41270b(bArr);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.ByteString
    /* renamed from: A */
    public int mo127956A() {
        return this.f163112j;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.ByteString
    /* renamed from: C */
    public String mo127958C(String str) throws UnsupportedEncodingException {
        return new String(m127957B(), str);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.ByteString
    /* renamed from: F */
    public void mo127961F(OutputStream outputStream, int i14, int i15) throws IOException {
        int i16 = i14 + i15;
        int i17 = this.f163110h;
        if (i16 <= i17) {
            this.f163108f.mo127961F(outputStream, i14, i15);
        } else {
            if (i14 >= i17) {
                this.f163109g.mo127961F(outputStream, i14 - i17, i15);
                return;
            }
            int i18 = i17 - i14;
            this.f163108f.mo127961F(outputStream, i14, i18);
            this.f163109g.mo127961F(outputStream, 0, i15 - i18);
        }
    }

    /* renamed from: M */
    public final boolean m128223M(ByteString byteString) {
        c cVar = new c(this);
        C41270b next = cVar.next();
        c cVar2 = new c(byteString);
        C41270b next2 = cVar2.next();
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        while (true) {
            int size = next.size() - i14;
            int size2 = next2.size() - i15;
            int iMin = Math.min(size, size2);
            if (!(i14 == 0 ? next.m128216H(next2, i15, iMin) : next2.m128216H(next, i14, iMin))) {
                return false;
            }
            i16 += iMin;
            int i17 = this.f163107e;
            if (i16 >= i17) {
                if (i16 == i17) {
                    return true;
                }
                throw new IllegalStateException();
            }
            if (iMin == size) {
                next = cVar.next();
                i14 = 0;
            } else {
                i14 += iMin;
            }
            if (iMin == size2) {
                next2 = cVar2.next();
                i15 = 0;
            } else {
                i15 += iMin;
            }
        }
    }

    public boolean equals(Object obj) {
        int iMo127956A;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ByteString)) {
            return false;
        }
        ByteString byteString = (ByteString) obj;
        if (this.f163107e != byteString.size()) {
            return false;
        }
        if (this.f163107e == 0) {
            return true;
        }
        if (this.f163112j == 0 || (iMo127956A = byteString.mo127956A()) == 0 || this.f163112j == iMo127956A) {
            return m128223M(byteString);
        }
        return false;
    }

    public int hashCode() {
        int iMo127970w = this.f163112j;
        if (iMo127970w == 0) {
            int i14 = this.f163107e;
            iMo127970w = mo127970w(i14, 0, i14);
            if (iMo127970w == 0) {
                iMo127970w = 1;
            }
            this.f163112j = iMo127970w;
        }
        return iMo127970w;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.ByteString
    /* renamed from: o */
    public void mo127964o(byte[] bArr, int i14, int i15, int i16) {
        int i17 = i14 + i16;
        int i18 = this.f163110h;
        if (i17 <= i18) {
            this.f163108f.mo127964o(bArr, i14, i15, i16);
        } else {
            if (i14 >= i18) {
                this.f163109g.mo127964o(bArr, i14 - i18, i15, i16);
                return;
            }
            int i19 = i18 - i14;
            this.f163108f.mo127964o(bArr, i14, i15, i19);
            this.f163109g.mo127964o(bArr, 0, i15 + i19, i16 - i19);
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.ByteString
    /* renamed from: p */
    public int mo127965p() {
        return this.f163111i;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.ByteString
    /* renamed from: q */
    public boolean mo127966q() {
        return this.f163107e >= f163106k[this.f163111i];
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.ByteString
    /* renamed from: s */
    public boolean mo127967s() {
        int iMo127971y = this.f163108f.mo127971y(0, 0, this.f163110h);
        ByteString byteString = this.f163109g;
        return byteString.mo127971y(iMo127971y, 0, byteString.size()) == 0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.ByteString
    public int size() {
        return this.f163107e;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.ByteString, java.lang.Iterable
    /* renamed from: t */
    public ByteString.ByteIterator iterator() {
        return new d();
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.ByteString
    /* renamed from: u */
    public CodedInputStream mo127969u() {
        return CodedInputStream.m127981g(new e());
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.ByteString
    /* renamed from: w */
    public int mo127970w(int i14, int i15, int i16) {
        int i17 = i15 + i16;
        int i18 = this.f163110h;
        if (i17 <= i18) {
            return this.f163108f.mo127970w(i14, i15, i16);
        }
        if (i15 >= i18) {
            return this.f163109g.mo127970w(i14, i15 - i18, i16);
        }
        int i19 = i18 - i15;
        return this.f163109g.mo127970w(this.f163108f.mo127970w(i14, i15, i19), 0, i16 - i19);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.ByteString
    /* renamed from: y */
    public int mo127971y(int i14, int i15, int i16) {
        int i17 = i15 + i16;
        int i18 = this.f163110h;
        if (i17 <= i18) {
            return this.f163108f.mo127971y(i14, i15, i16);
        }
        if (i15 >= i18) {
            return this.f163109g.mo127971y(i14, i15 - i18, i16);
        }
        int i19 = i18 - i15;
        return this.f163109g.mo127971y(this.f163108f.mo127971y(i14, i15, i19), 0, i16 - i19);
    }

    public C41271c(ByteString byteString, ByteString byteString2) {
        this.f163112j = 0;
        this.f163108f = byteString;
        this.f163109g = byteString2;
        int size = byteString.size();
        this.f163110h = size;
        this.f163107e = size + byteString2.size();
        this.f163111i = Math.max(byteString.mo127965p(), byteString2.mo127965p()) + 1;
    }

    /* compiled from: RopeByteString.java */
    /* renamed from: kotlin.reflect.jvm.internal.impl.protobuf.c$e */
    public class e extends InputStream {

        /* renamed from: d */
        public c f163120d;

        /* renamed from: e */
        public C41270b f163121e;

        /* renamed from: f */
        public int f163122f;

        /* renamed from: g */
        public int f163123g;

        /* renamed from: h */
        public int f163124h;

        /* renamed from: i */
        public int f163125i;

        public e() {
            m128234b();
        }

        /* renamed from: a */
        public final void m128233a() {
            if (this.f163121e != null) {
                int i14 = this.f163123g;
                int i15 = this.f163122f;
                if (i14 == i15) {
                    this.f163124h += i15;
                    this.f163123g = 0;
                    if (!this.f163120d.hasNext()) {
                        this.f163121e = null;
                        this.f163122f = 0;
                    } else {
                        C41270b next = this.f163120d.next();
                        this.f163121e = next;
                        this.f163122f = next.size();
                    }
                }
            }
        }

        @Override // java.io.InputStream
        public int available() throws IOException {
            return C41271c.this.size() - (this.f163124h + this.f163123g);
        }

        /* renamed from: b */
        public final void m128234b() {
            c cVar = new c(C41271c.this);
            this.f163120d = cVar;
            C41270b next = cVar.next();
            this.f163121e = next;
            this.f163122f = next.size();
            this.f163123g = 0;
            this.f163124h = 0;
        }

        /* renamed from: c */
        public final int m128235c(byte[] bArr, int i14, int i15) {
            int i16 = i15;
            while (true) {
                if (i16 <= 0) {
                    break;
                }
                m128233a();
                if (this.f163121e != null) {
                    int iMin = Math.min(this.f163122f - this.f163123g, i16);
                    if (bArr != null) {
                        this.f163121e.m127963n(bArr, this.f163123g, i14, iMin);
                        i14 += iMin;
                    }
                    this.f163123g += iMin;
                    i16 -= iMin;
                } else if (i16 == i15) {
                    return -1;
                }
            }
            return i15 - i16;
        }

        @Override // java.io.InputStream
        public void mark(int i14) {
            this.f163125i = this.f163124h + this.f163123g;
        }

        @Override // java.io.InputStream
        public boolean markSupported() {
            return true;
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i14, int i15) {
            bArr.getClass();
            if (i14 < 0 || i15 < 0 || i15 > bArr.length - i14) {
                throw new IndexOutOfBoundsException();
            }
            return m128235c(bArr, i14, i15);
        }

        @Override // java.io.InputStream
        public synchronized void reset() {
            m128234b();
            m128235c(null, 0, this.f163125i);
        }

        @Override // java.io.InputStream
        public long skip(long j14) {
            if (j14 < 0) {
                throw new IndexOutOfBoundsException();
            }
            if (j14 > 2147483647L) {
                j14 = 2147483647L;
            }
            return m128235c(null, 0, (int) j14);
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            m128233a();
            C41270b c41270b = this.f163121e;
            if (c41270b == null) {
                return -1;
            }
            int i14 = this.f163123g;
            this.f163123g = i14 + 1;
            return c41270b.mo128212G(i14) & 255;
        }
    }
}
