package com.google.protobuf;

import com.expedia.flights.shared.FlightsConstants;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Locale;
import java.util.NoSuchElementException;

/* compiled from: ByteString.java */
/* renamed from: com.google.protobuf.h */
/* loaded from: classes11.dex */
public abstract class AbstractC19479h implements Iterable<Byte>, Serializable {

    /* renamed from: e */
    public static final AbstractC19479h f64410e = new j(C19531z.f64756d);

    /* renamed from: f */
    public static final f f64411f;

    /* renamed from: g */
    public static final Comparator<AbstractC19479h> f64412g;
    private static final long serialVersionUID = 1;

    /* renamed from: d */
    public int f64413d = 0;

    /* compiled from: ByteString.java */
    /* renamed from: com.google.protobuf.h$a */
    public class a extends c {

        /* renamed from: d */
        public int f64414d = 0;

        /* renamed from: e */
        public final int f64415e;

        public a() {
            this.f64415e = AbstractC19479h.this.size();
        }

        @Override // com.google.protobuf.AbstractC19479h.g
        /* renamed from: b */
        public byte mo54297b() {
            int i14 = this.f64414d;
            if (i14 >= this.f64415e) {
                throw new NoSuchElementException();
            }
            this.f64414d = i14 + 1;
            return AbstractC19479h.this.mo54148B(i14);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f64414d < this.f64415e;
        }
    }

    /* compiled from: ByteString.java */
    /* renamed from: com.google.protobuf.h$b */
    public class b implements Comparator<AbstractC19479h> {
        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(AbstractC19479h abstractC19479h, AbstractC19479h abstractC19479h2) {
            g it = abstractC19479h.iterator();
            g it4 = abstractC19479h2.iterator();
            while (it.hasNext() && it4.hasNext()) {
                int iCompareTo = Integer.valueOf(AbstractC19479h.m54272P(it.mo54297b())).compareTo(Integer.valueOf(AbstractC19479h.m54272P(it4.mo54297b())));
                if (iCompareTo != 0) {
                    return iCompareTo;
                }
            }
            return Integer.valueOf(abstractC19479h.size()).compareTo(Integer.valueOf(abstractC19479h2.size()));
        }
    }

    /* compiled from: ByteString.java */
    /* renamed from: com.google.protobuf.h$c */
    public static abstract class c implements g {
        @Override // java.util.Iterator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Byte next() {
            return Byte.valueOf(mo54297b());
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException();
        }
    }

    /* compiled from: ByteString.java */
    /* renamed from: com.google.protobuf.h$d */
    public static final class d implements f {
        public d() {
        }

        @Override // com.google.protobuf.AbstractC19479h.f
        /* renamed from: a */
        public byte[] mo54300a(byte[] bArr, int i14, int i15) {
            return Arrays.copyOfRange(bArr, i14, i15 + i14);
        }

        public /* synthetic */ d(a aVar) {
            this();
        }
    }

    /* compiled from: ByteString.java */
    /* renamed from: com.google.protobuf.h$e */
    public static final class e extends j {
        private static final long serialVersionUID = 1;

        /* renamed from: i */
        public final int f64417i;

        /* renamed from: j */
        public final int f64418j;

        public e(byte[] bArr, int i14, int i15) {
            super(bArr);
            AbstractC19479h.m54279n(i14, i14 + i15, bArr.length);
            this.f64417i = i14;
            this.f64418j = i15;
        }

        private void readObject(ObjectInputStream objectInputStream) throws IOException {
            throw new InvalidObjectException("BoundedByteStream instances are not to be serialized directly");
        }

        @Override // com.google.protobuf.AbstractC19479h.j, com.google.protobuf.AbstractC19479h
        /* renamed from: B */
        public byte mo54148B(int i14) {
            return this.f64421h[this.f64417i + i14];
        }

        @Override // com.google.protobuf.AbstractC19479h.j
        /* renamed from: Z */
        public int mo54301Z() {
            return this.f64417i;
        }

        @Override // com.google.protobuf.AbstractC19479h.j, com.google.protobuf.AbstractC19479h
        /* renamed from: l */
        public byte mo54159l(int i14) {
            AbstractC19479h.m54278m(i14, size());
            return this.f64421h[this.f64417i + i14];
        }

        @Override // com.google.protobuf.AbstractC19479h.j, com.google.protobuf.AbstractC19479h
        public int size() {
            return this.f64418j;
        }

        public Object writeReplace() {
            return AbstractC19479h.m54274V(m54291N());
        }

        @Override // com.google.protobuf.AbstractC19479h.j, com.google.protobuf.AbstractC19479h
        /* renamed from: y */
        public void mo54160y(byte[] bArr, int i14, int i15, int i16) {
            System.arraycopy(this.f64421h, mo54301Z() + i14, bArr, i15, i16);
        }
    }

    /* compiled from: ByteString.java */
    /* renamed from: com.google.protobuf.h$f */
    public interface f {
        /* renamed from: a */
        byte[] mo54300a(byte[] bArr, int i14, int i15);
    }

    /* compiled from: ByteString.java */
    /* renamed from: com.google.protobuf.h$g */
    public interface g extends Iterator<Byte> {
        /* renamed from: b */
        byte mo54297b();
    }

    /* compiled from: ByteString.java */
    /* renamed from: com.google.protobuf.h$h */
    public static final class h {

        /* renamed from: a */
        public final CodedOutputStream f64419a;

        /* renamed from: b */
        public final byte[] f64420b;

        public /* synthetic */ h(int i14, a aVar) {
            this(i14);
        }

        /* renamed from: a */
        public AbstractC19479h m54302a() {
            this.f64419a.m54096d();
            return new j(this.f64420b);
        }

        /* renamed from: b */
        public CodedOutputStream m54303b() {
            return this.f64419a;
        }

        public h(int i14) {
            byte[] bArr = new byte[i14];
            this.f64420b = bArr;
            this.f64419a = CodedOutputStream.m54046g0(bArr);
        }
    }

    /* compiled from: ByteString.java */
    /* renamed from: com.google.protobuf.h$i */
    public static abstract class i extends AbstractC19479h {
        private static final long serialVersionUID = 1;

        @Override // com.google.protobuf.AbstractC19479h
        /* renamed from: A */
        public final int mo54286A() {
            return 0;
        }

        @Override // com.google.protobuf.AbstractC19479h
        /* renamed from: C */
        public final boolean mo54287C() {
            return true;
        }

        /* renamed from: Y */
        public abstract boolean mo54156Y(AbstractC19479h abstractC19479h, int i14, int i15);

        @Override // com.google.protobuf.AbstractC19479h, java.lang.Iterable
        public /* bridge */ /* synthetic */ Iterator<Byte> iterator() {
            return super.iterator();
        }
    }

    /* compiled from: ByteString.java */
    /* renamed from: com.google.protobuf.h$j */
    public static class j extends i {
        private static final long serialVersionUID = 1;

        /* renamed from: h */
        public final byte[] f64421h;

        public j(byte[] bArr) {
            bArr.getClass();
            this.f64421h = bArr;
        }

        @Override // com.google.protobuf.AbstractC19479h
        /* renamed from: B */
        public byte mo54148B(int i14) {
            return this.f64421h[i14];
        }

        @Override // com.google.protobuf.AbstractC19479h
        /* renamed from: D */
        public final boolean mo54149D() {
            int iMo54301Z = mo54301Z();
            return C19520u1.m54905t(this.f64421h, iMo54301Z, size() + iMo54301Z);
        }

        @Override // com.google.protobuf.AbstractC19479h
        /* renamed from: G */
        public final AbstractC19482i mo54150G() {
            return AbstractC19482i.m54354n(this.f64421h, mo54301Z(), size(), true);
        }

        @Override // com.google.protobuf.AbstractC19479h
        /* renamed from: H */
        public final int mo54151H(int i14, int i15, int i16) {
            return C19531z.m55067i(i14, this.f64421h, mo54301Z() + i15, i16);
        }

        @Override // com.google.protobuf.AbstractC19479h
        /* renamed from: J */
        public final int mo54152J(int i14, int i15, int i16) {
            int iMo54301Z = mo54301Z() + i15;
            return C19520u1.m54907v(i14, this.f64421h, iMo54301Z, i16 + iMo54301Z);
        }

        @Override // com.google.protobuf.AbstractC19479h
        /* renamed from: M */
        public final AbstractC19479h mo54153M(int i14, int i15) {
            int iM54279n = AbstractC19479h.m54279n(i14, i15, size());
            return iM54279n == 0 ? AbstractC19479h.f64410e : new e(this.f64421h, mo54301Z() + i14, iM54279n);
        }

        @Override // com.google.protobuf.AbstractC19479h
        /* renamed from: R */
        public final String mo54154R(Charset charset) {
            return new String(this.f64421h, mo54301Z(), size(), charset);
        }

        @Override // com.google.protobuf.AbstractC19479h
        /* renamed from: X */
        public final void mo54155X(AbstractC19476g abstractC19476g) throws IOException {
            abstractC19476g.mo54094b(this.f64421h, mo54301Z(), size());
        }

        @Override // com.google.protobuf.AbstractC19479h.i
        /* renamed from: Y */
        public final boolean mo54156Y(AbstractC19479h abstractC19479h, int i14, int i15) {
            if (i15 > abstractC19479h.size()) {
                throw new IllegalArgumentException("Length too large: " + i15 + size());
            }
            int i16 = i14 + i15;
            if (i16 > abstractC19479h.size()) {
                throw new IllegalArgumentException("Ran off end of other: " + i14 + ", " + i15 + ", " + abstractC19479h.size());
            }
            if (!(abstractC19479h instanceof j)) {
                return abstractC19479h.mo54153M(i14, i16).equals(mo54153M(0, i15));
            }
            j jVar = (j) abstractC19479h;
            byte[] bArr = this.f64421h;
            byte[] bArr2 = jVar.f64421h;
            int iMo54301Z = mo54301Z() + i15;
            int iMo54301Z2 = mo54301Z();
            int iMo54301Z3 = jVar.mo54301Z() + i14;
            while (iMo54301Z2 < iMo54301Z) {
                if (bArr[iMo54301Z2] != bArr2[iMo54301Z3]) {
                    return false;
                }
                iMo54301Z2++;
                iMo54301Z3++;
            }
            return true;
        }

        /* renamed from: Z */
        public int mo54301Z() {
            return 0;
        }

        @Override // com.google.protobuf.AbstractC19479h
        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof AbstractC19479h) || size() != ((AbstractC19479h) obj).size()) {
                return false;
            }
            if (size() == 0) {
                return true;
            }
            if (!(obj instanceof j)) {
                return obj.equals(this);
            }
            j jVar = (j) obj;
            int iM54289K = m54289K();
            int iM54289K2 = jVar.m54289K();
            if (iM54289K == 0 || iM54289K2 == 0 || iM54289K == iM54289K2) {
                return mo54156Y(jVar, 0, size());
            }
            return false;
        }

        @Override // com.google.protobuf.AbstractC19479h
        /* renamed from: i */
        public final ByteBuffer mo54158i() {
            return ByteBuffer.wrap(this.f64421h, mo54301Z(), size()).asReadOnlyBuffer();
        }

        @Override // com.google.protobuf.AbstractC19479h
        /* renamed from: l */
        public byte mo54159l(int i14) {
            return this.f64421h[i14];
        }

        @Override // com.google.protobuf.AbstractC19479h
        public int size() {
            return this.f64421h.length;
        }

        @Override // com.google.protobuf.AbstractC19479h
        /* renamed from: y */
        public void mo54160y(byte[] bArr, int i14, int i15, int i16) {
            System.arraycopy(this.f64421h, i14, bArr, i15, i16);
        }
    }

    /* compiled from: ByteString.java */
    /* renamed from: com.google.protobuf.h$k */
    public static final class k implements f {
        public k() {
        }

        @Override // com.google.protobuf.AbstractC19479h.f
        /* renamed from: a */
        public byte[] mo54300a(byte[] bArr, int i14, int i15) {
            byte[] bArr2 = new byte[i15];
            System.arraycopy(bArr, i14, bArr2, 0, i15);
            return bArr2;
        }

        public /* synthetic */ k(a aVar) {
            this();
        }
    }

    static {
        a aVar = null;
        f64411f = C19467d.m54181c() ? new k(aVar) : new d(aVar);
        f64412g = new b();
    }

    /* renamed from: F */
    public static h m54271F(int i14) {
        return new h(i14, null);
    }

    /* renamed from: P */
    public static int m54272P(byte b14) {
        return b14 & 255;
    }

    /* renamed from: U */
    public static AbstractC19479h m54273U(ByteBuffer byteBuffer) {
        if (!byteBuffer.hasArray()) {
            return new C19460a1(byteBuffer);
        }
        return m54275W(byteBuffer.array(), byteBuffer.arrayOffset() + byteBuffer.position(), byteBuffer.remaining());
    }

    /* renamed from: V */
    public static AbstractC19479h m54274V(byte[] bArr) {
        return new j(bArr);
    }

    /* renamed from: W */
    public static AbstractC19479h m54275W(byte[] bArr, int i14, int i15) {
        return new e(bArr, i14, i15);
    }

    /* renamed from: j */
    public static AbstractC19479h m54277j(Iterator<AbstractC19479h> it, int i14) {
        if (i14 < 1) {
            throw new IllegalArgumentException(String.format("length (%s) must be >= 1", Integer.valueOf(i14)));
        }
        if (i14 == 1) {
            return it.next();
        }
        int i15 = i14 >>> 1;
        return m54277j(it, i15).m54295o(m54277j(it, i14 - i15));
    }

    /* renamed from: m */
    public static void m54278m(int i14, int i15) {
        if (((i15 - (i14 + 1)) | i14) < 0) {
            if (i14 < 0) {
                throw new ArrayIndexOutOfBoundsException("Index < 0: " + i14);
            }
            throw new ArrayIndexOutOfBoundsException("Index > length: " + i14 + ", " + i15);
        }
    }

    /* renamed from: n */
    public static int m54279n(int i14, int i15, int i16) {
        int i17 = i15 - i14;
        if ((i14 | i15 | i17 | (i16 - i15)) >= 0) {
            return i17;
        }
        if (i14 < 0) {
            throw new IndexOutOfBoundsException("Beginning index: " + i14 + " < 0");
        }
        if (i15 < i14) {
            throw new IndexOutOfBoundsException("Beginning index larger than ending index: " + i14 + ", " + i15);
        }
        throw new IndexOutOfBoundsException("End index: " + i15 + " >= " + i16);
    }

    /* renamed from: p */
    public static AbstractC19479h m54280p(Iterable<AbstractC19479h> iterable) {
        int size;
        if (iterable instanceof Collection) {
            size = ((Collection) iterable).size();
        } else {
            Iterator<AbstractC19479h> it = iterable.iterator();
            size = 0;
            while (it.hasNext()) {
                it.next();
                size++;
            }
        }
        return size == 0 ? f64410e : m54277j(iterable.iterator(), size);
    }

    /* renamed from: q */
    public static AbstractC19479h m54281q(ByteBuffer byteBuffer) {
        return m54282s(byteBuffer, byteBuffer.remaining());
    }

    /* renamed from: s */
    public static AbstractC19479h m54282s(ByteBuffer byteBuffer, int i14) {
        m54279n(0, i14, byteBuffer.remaining());
        byte[] bArr = new byte[i14];
        byteBuffer.get(bArr);
        return new j(bArr);
    }

    /* renamed from: t */
    public static AbstractC19479h m54283t(byte[] bArr) {
        return m54284u(bArr, 0, bArr.length);
    }

    /* renamed from: u */
    public static AbstractC19479h m54284u(byte[] bArr, int i14, int i15) {
        m54279n(i14, i14 + i15, bArr.length);
        return new j(f64411f.mo54300a(bArr, i14, i15));
    }

    /* renamed from: v */
    public static AbstractC19479h m54285v(String str) {
        return new j(str.getBytes(C19531z.f64754b));
    }

    /* renamed from: A */
    public abstract int mo54286A();

    /* renamed from: B */
    public abstract byte mo54148B(int i14);

    /* renamed from: C */
    public abstract boolean mo54287C();

    /* renamed from: D */
    public abstract boolean mo54149D();

    @Override // java.lang.Iterable
    /* renamed from: E, reason: merged with bridge method [inline-methods] */
    public g iterator() {
        return new a();
    }

    /* renamed from: G */
    public abstract AbstractC19482i mo54150G();

    /* renamed from: H */
    public abstract int mo54151H(int i14, int i15, int i16);

    /* renamed from: J */
    public abstract int mo54152J(int i14, int i15, int i16);

    /* renamed from: K */
    public final int m54289K() {
        return this.f64413d;
    }

    /* renamed from: L */
    public final AbstractC19479h m54290L(int i14) {
        return mo54153M(i14, size());
    }

    /* renamed from: M */
    public abstract AbstractC19479h mo54153M(int i14, int i15);

    /* renamed from: N */
    public final byte[] m54291N() {
        int size = size();
        if (size == 0) {
            return C19531z.f64756d;
        }
        byte[] bArr = new byte[size];
        mo54160y(bArr, 0, 0, size);
        return bArr;
    }

    /* renamed from: Q */
    public final String m54292Q(Charset charset) {
        return size() == 0 ? "" : mo54154R(charset);
    }

    /* renamed from: R */
    public abstract String mo54154R(Charset charset);

    /* renamed from: S */
    public final String m54293S() {
        return m54292Q(C19531z.f64754b);
    }

    /* renamed from: T */
    public final String m54294T() {
        if (size() <= 50) {
            return C19502o1.m54688a(this);
        }
        return C19502o1.m54688a(mo54153M(0, 47)) + "...";
    }

    /* renamed from: X */
    public abstract void mo54155X(AbstractC19476g abstractC19476g) throws IOException;

    public abstract boolean equals(Object obj);

    public final int hashCode() {
        int iMo54151H = this.f64413d;
        if (iMo54151H == 0) {
            int size = size();
            iMo54151H = mo54151H(size, 0, size);
            if (iMo54151H == 0) {
                iMo54151H = 1;
            }
            this.f64413d = iMo54151H;
        }
        return iMo54151H;
    }

    /* renamed from: i */
    public abstract ByteBuffer mo54158i();

    public final boolean isEmpty() {
        return size() == 0;
    }

    /* renamed from: l */
    public abstract byte mo54159l(int i14);

    /* renamed from: o */
    public final AbstractC19479h m54295o(AbstractC19479h abstractC19479h) {
        if (Integer.MAX_VALUE - size() >= abstractC19479h.size()) {
            return C19484i1.m54455b0(this, abstractC19479h);
        }
        throw new IllegalArgumentException("ByteString would be too long: " + size() + FlightsConstants.PLUS_OPERATOR + abstractC19479h.size());
    }

    public abstract int size();

    public final String toString() {
        return String.format(Locale.ROOT, "<ByteString@%s size=%d contents=\"%s\">", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(size()), m54294T());
    }

    @Deprecated
    /* renamed from: w */
    public final void m54296w(byte[] bArr, int i14, int i15, int i16) {
        m54279n(i14, i14 + i16, size());
        m54279n(i15, i15 + i16, bArr.length);
        if (i16 > 0) {
            mo54160y(bArr, i14, i15, i16);
        }
    }

    /* renamed from: y */
    public abstract void mo54160y(byte[] bArr, int i14, int i15, int i16);
}
