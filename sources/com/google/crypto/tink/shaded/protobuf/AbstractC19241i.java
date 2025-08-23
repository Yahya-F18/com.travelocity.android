package com.google.crypto.tink.shaded.protobuf;

import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Locale;
import java.util.NoSuchElementException;

/* compiled from: ByteString.java */
/* renamed from: com.google.crypto.tink.shaded.protobuf.i */
/* loaded from: classes10.dex */
public abstract class AbstractC19241i implements Iterable<Byte>, Serializable {

    /* renamed from: e */
    public static final AbstractC19241i f63507e = new j(C19218a0.f63437c);

    /* renamed from: f */
    public static final f f63508f;

    /* renamed from: g */
    public static final Comparator<AbstractC19241i> f63509g;

    /* renamed from: d */
    public int f63510d = 0;

    /* compiled from: ByteString.java */
    /* renamed from: com.google.crypto.tink.shaded.protobuf.i$a */
    public class a extends c {

        /* renamed from: d */
        public int f63511d = 0;

        /* renamed from: e */
        public final int f63512e;

        public a() {
            this.f63512e = AbstractC19241i.this.size();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC19241i.g
        /* renamed from: b */
        public byte mo52697b() {
            int i14 = this.f63511d;
            if (i14 >= this.f63512e) {
                throw new NoSuchElementException();
            }
            this.f63511d = i14 + 1;
            return AbstractC19241i.this.mo52691q(i14);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f63511d < this.f63512e;
        }
    }

    /* compiled from: ByteString.java */
    /* renamed from: com.google.crypto.tink.shaded.protobuf.i$b */
    public class b implements Comparator<AbstractC19241i> {
        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(AbstractC19241i abstractC19241i, AbstractC19241i abstractC19241i2) {
            g it = abstractC19241i.iterator();
            g it4 = abstractC19241i2.iterator();
            while (it.hasNext() && it4.hasNext()) {
                int iCompare = Integer.compare(AbstractC19241i.m52672C(it.mo52697b()), AbstractC19241i.m52672C(it4.mo52697b()));
                if (iCompare != 0) {
                    return iCompare;
                }
            }
            return Integer.compare(abstractC19241i.size(), abstractC19241i2.size());
        }
    }

    /* compiled from: ByteString.java */
    /* renamed from: com.google.crypto.tink.shaded.protobuf.i$c */
    public static abstract class c implements g {
        @Override // java.util.Iterator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Byte next() {
            return Byte.valueOf(mo52697b());
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException();
        }
    }

    /* compiled from: ByteString.java */
    /* renamed from: com.google.crypto.tink.shaded.protobuf.i$d */
    public static final class d implements f {
        public d() {
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC19241i.f
        /* renamed from: a */
        public byte[] mo52700a(byte[] bArr, int i14, int i15) {
            return Arrays.copyOfRange(bArr, i14, i15 + i14);
        }

        public /* synthetic */ d(a aVar) {
            this();
        }
    }

    /* compiled from: ByteString.java */
    /* renamed from: com.google.crypto.tink.shaded.protobuf.i$e */
    public static final class e extends j {
        private static final long serialVersionUID = 1;

        /* renamed from: i */
        public final int f63514i;

        /* renamed from: j */
        public final int f63515j;

        public e(byte[] bArr, int i14, int i15) {
            super(bArr);
            AbstractC19241i.m52677l(i14, i14 + i15, bArr.length);
            this.f63514i = i14;
            this.f63515j = i15;
        }

        private void readObject(ObjectInputStream objectInputStream) throws IOException {
            throw new InvalidObjectException("BoundedByteStream instances are not to be serialized directly");
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC19241i.j
        /* renamed from: M */
        public int mo52701M() {
            return this.f63514i;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC19241i.j, com.google.crypto.tink.shaded.protobuf.AbstractC19241i
        /* renamed from: i */
        public byte mo52689i(int i14) {
            AbstractC19241i.m52676j(i14, size());
            return this.f63518h[this.f63514i + i14];
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC19241i.j, com.google.crypto.tink.shaded.protobuf.AbstractC19241i
        /* renamed from: p */
        public void mo52690p(byte[] bArr, int i14, int i15, int i16) {
            System.arraycopy(this.f63518h, mo52701M() + i14, bArr, i15, i16);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC19241i.j, com.google.crypto.tink.shaded.protobuf.AbstractC19241i
        /* renamed from: q */
        public byte mo52691q(int i14) {
            return this.f63518h[this.f63514i + i14];
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC19241i.j, com.google.crypto.tink.shaded.protobuf.AbstractC19241i
        public int size() {
            return this.f63515j;
        }

        public Object writeReplace() {
            return AbstractC19241i.m52673H(m52683B());
        }
    }

    /* compiled from: ByteString.java */
    /* renamed from: com.google.crypto.tink.shaded.protobuf.i$f */
    public interface f {
        /* renamed from: a */
        byte[] mo52700a(byte[] bArr, int i14, int i15);
    }

    /* compiled from: ByteString.java */
    /* renamed from: com.google.crypto.tink.shaded.protobuf.i$g */
    public interface g extends Iterator<Byte> {
        /* renamed from: b */
        byte mo52697b();
    }

    /* compiled from: ByteString.java */
    /* renamed from: com.google.crypto.tink.shaded.protobuf.i$h */
    public static final class h {

        /* renamed from: a */
        public final CodedOutputStream f63516a;

        /* renamed from: b */
        public final byte[] f63517b;

        public /* synthetic */ h(int i14, a aVar) {
            this(i14);
        }

        /* renamed from: a */
        public AbstractC19241i m52702a() {
            this.f63516a.m52364c();
            return new j(this.f63517b);
        }

        /* renamed from: b */
        public CodedOutputStream m52703b() {
            return this.f63516a;
        }

        public h(int i14) {
            byte[] bArr = new byte[i14];
            this.f63517b = bArr;
            this.f63516a = CodedOutputStream.m52321d0(bArr);
        }
    }

    /* compiled from: ByteString.java */
    /* renamed from: com.google.crypto.tink.shaded.protobuf.i$i */
    public static abstract class i extends AbstractC19241i {
    }

    /* compiled from: ByteString.java */
    /* renamed from: com.google.crypto.tink.shaded.protobuf.i$j */
    public static class j extends i {
        private static final long serialVersionUID = 1;

        /* renamed from: h */
        public final byte[] f63518h;

        public j(byte[] bArr) {
            bArr.getClass();
            this.f63518h = bArr;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC19241i
        /* renamed from: A */
        public final AbstractC19241i mo52682A(int i14, int i15) {
            int iM52677l = AbstractC19241i.m52677l(i14, i15, size());
            return iM52677l == 0 ? AbstractC19241i.f63507e : new e(this.f63518h, mo52701M() + i14, iM52677l);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC19241i
        /* renamed from: E */
        public final String mo52685E(Charset charset) {
            return new String(this.f63518h, mo52701M(), size(), charset);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC19241i
        /* renamed from: K */
        public final void mo52688K(AbstractC19238h abstractC19238h) throws IOException {
            abstractC19238h.mo52362a(this.f63518h, mo52701M(), size());
        }

        /* renamed from: L */
        public final boolean m52704L(AbstractC19241i abstractC19241i, int i14, int i15) {
            if (i15 > abstractC19241i.size()) {
                throw new IllegalArgumentException("Length too large: " + i15 + size());
            }
            int i16 = i14 + i15;
            if (i16 > abstractC19241i.size()) {
                throw new IllegalArgumentException("Ran off end of other: " + i14 + ", " + i15 + ", " + abstractC19241i.size());
            }
            if (!(abstractC19241i instanceof j)) {
                return abstractC19241i.mo52682A(i14, i16).equals(mo52682A(0, i15));
            }
            j jVar = (j) abstractC19241i;
            byte[] bArr = this.f63518h;
            byte[] bArr2 = jVar.f63518h;
            int iMo52701M = mo52701M() + i15;
            int iMo52701M2 = mo52701M();
            int iMo52701M3 = jVar.mo52701M() + i14;
            while (iMo52701M2 < iMo52701M) {
                if (bArr[iMo52701M2] != bArr2[iMo52701M3]) {
                    return false;
                }
                iMo52701M2++;
                iMo52701M3++;
            }
            return true;
        }

        /* renamed from: M */
        public int mo52701M() {
            return 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC19241i
        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof AbstractC19241i) || size() != ((AbstractC19241i) obj).size()) {
                return false;
            }
            if (size() == 0) {
                return true;
            }
            if (!(obj instanceof j)) {
                return obj.equals(this);
            }
            j jVar = (j) obj;
            int iM52696y = m52696y();
            int iM52696y2 = jVar.m52696y();
            if (iM52696y == 0 || iM52696y2 == 0 || iM52696y == iM52696y2) {
                return m52704L(jVar, 0, size());
            }
            return false;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC19241i
        /* renamed from: i */
        public byte mo52689i(int i14) {
            return this.f63518h[i14];
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC19241i
        /* renamed from: p */
        public void mo52690p(byte[] bArr, int i14, int i15, int i16) {
            System.arraycopy(this.f63518h, i14, bArr, i15, i16);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC19241i
        /* renamed from: q */
        public byte mo52691q(int i14) {
            return this.f63518h[i14];
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC19241i
        /* renamed from: s */
        public final boolean mo52692s() {
            int iMo52701M = mo52701M();
            return C19267q1.m53030n(this.f63518h, iMo52701M, size() + iMo52701M);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC19241i
        public int size() {
            return this.f63518h.length;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC19241i
        /* renamed from: v */
        public final AbstractC19244j mo52694v() {
            return AbstractC19244j.m52744h(this.f63518h, mo52701M(), size(), true);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC19241i
        /* renamed from: w */
        public final int mo52695w(int i14, int i15, int i16) {
            return C19218a0.m52420i(i14, this.f63518h, mo52701M() + i15, i16);
        }
    }

    /* compiled from: ByteString.java */
    /* renamed from: com.google.crypto.tink.shaded.protobuf.i$k */
    public static final class k implements f {
        public k() {
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC19241i.f
        /* renamed from: a */
        public byte[] mo52700a(byte[] bArr, int i14, int i15) {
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
        f63508f = C19226d.m52447c() ? new k(aVar) : new d(aVar);
        f63509g = new b();
    }

    /* renamed from: C */
    public static int m52672C(byte b14) {
        return b14 & 255;
    }

    /* renamed from: H */
    public static AbstractC19241i m52673H(byte[] bArr) {
        return new j(bArr);
    }

    /* renamed from: J */
    public static AbstractC19241i m52674J(byte[] bArr, int i14, int i15) {
        return new e(bArr, i14, i15);
    }

    /* renamed from: j */
    public static void m52676j(int i14, int i15) {
        if (((i15 - (i14 + 1)) | i14) < 0) {
            if (i14 < 0) {
                throw new ArrayIndexOutOfBoundsException("Index < 0: " + i14);
            }
            throw new ArrayIndexOutOfBoundsException("Index > length: " + i14 + ", " + i15);
        }
    }

    /* renamed from: l */
    public static int m52677l(int i14, int i15, int i16) {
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

    /* renamed from: m */
    public static AbstractC19241i m52678m(byte[] bArr) {
        return m52679n(bArr, 0, bArr.length);
    }

    /* renamed from: n */
    public static AbstractC19241i m52679n(byte[] bArr, int i14, int i15) {
        m52677l(i14, i14 + i15, bArr.length);
        return new j(f63508f.mo52700a(bArr, i14, i15));
    }

    /* renamed from: o */
    public static AbstractC19241i m52680o(String str) {
        return new j(str.getBytes(C19218a0.f63435a));
    }

    /* renamed from: u */
    public static h m52681u(int i14) {
        return new h(i14, null);
    }

    /* renamed from: A */
    public abstract AbstractC19241i mo52682A(int i14, int i15);

    /* renamed from: B */
    public final byte[] m52683B() {
        int size = size();
        if (size == 0) {
            return C19218a0.f63437c;
        }
        byte[] bArr = new byte[size];
        mo52690p(bArr, 0, 0, size);
        return bArr;
    }

    /* renamed from: D */
    public final String m52684D(Charset charset) {
        return size() == 0 ? "" : mo52685E(charset);
    }

    /* renamed from: E */
    public abstract String mo52685E(Charset charset);

    /* renamed from: F */
    public final String m52686F() {
        return m52684D(C19218a0.f63435a);
    }

    /* renamed from: G */
    public final String m52687G() {
        if (size() <= 50) {
            return C19249k1.m52807a(this);
        }
        return C19249k1.m52807a(mo52682A(0, 47)) + "...";
    }

    /* renamed from: K */
    public abstract void mo52688K(AbstractC19238h abstractC19238h) throws IOException;

    public abstract boolean equals(Object obj);

    public final int hashCode() {
        int iMo52695w = this.f63510d;
        if (iMo52695w == 0) {
            int size = size();
            iMo52695w = mo52695w(size, 0, size);
            if (iMo52695w == 0) {
                iMo52695w = 1;
            }
            this.f63510d = iMo52695w;
        }
        return iMo52695w;
    }

    /* renamed from: i */
    public abstract byte mo52689i(int i14);

    /* renamed from: p */
    public abstract void mo52690p(byte[] bArr, int i14, int i15, int i16);

    /* renamed from: q */
    public abstract byte mo52691q(int i14);

    /* renamed from: s */
    public abstract boolean mo52692s();

    public abstract int size();

    @Override // java.lang.Iterable
    /* renamed from: t, reason: merged with bridge method [inline-methods] */
    public g iterator() {
        return new a();
    }

    public final String toString() {
        return String.format(Locale.ROOT, "<ByteString@%s size=%d contents=\"%s\">", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(size()), m52687G());
    }

    /* renamed from: v */
    public abstract AbstractC19244j mo52694v();

    /* renamed from: w */
    public abstract int mo52695w(int i14, int i15, int i16);

    /* renamed from: y */
    public final int m52696y() {
        return this.f63510d;
    }
}
