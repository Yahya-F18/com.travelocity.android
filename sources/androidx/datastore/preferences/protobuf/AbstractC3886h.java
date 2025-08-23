package androidx.datastore.preferences.protobuf;

import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* compiled from: ByteString.java */
/* renamed from: androidx.datastore.preferences.protobuf.h */
/* loaded from: classes.dex */
public abstract class AbstractC3886h implements Iterable<Byte>, Serializable {

    /* renamed from: e */
    public static final AbstractC3886h f21531e = new j(C3933z.f21829c);

    /* renamed from: f */
    public static final f f21532f;

    /* renamed from: g */
    public static final Comparator<AbstractC3886h> f21533g;

    /* renamed from: d */
    public int f21534d = 0;

    /* compiled from: ByteString.java */
    /* renamed from: androidx.datastore.preferences.protobuf.h$a */
    public class a extends c {

        /* renamed from: d */
        public int f21535d = 0;

        /* renamed from: e */
        public final int f21536e;

        public a() {
            this.f21536e = AbstractC3886h.this.size();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3886h.g
        /* renamed from: b */
        public byte mo17314b() {
            int i14 = this.f21535d;
            if (i14 >= this.f21536e) {
                throw new NoSuchElementException();
            }
            this.f21535d = i14 + 1;
            return AbstractC3886h.this.mo17308q(i14);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f21535d < this.f21536e;
        }
    }

    /* compiled from: ByteString.java */
    /* renamed from: androidx.datastore.preferences.protobuf.h$b */
    public static class b implements Comparator<AbstractC3886h> {
        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(AbstractC3886h abstractC3886h, AbstractC3886h abstractC3886h2) {
            g it = abstractC3886h.iterator();
            g it4 = abstractC3886h2.iterator();
            while (it.hasNext() && it4.hasNext()) {
                int iCompare = Integer.compare(AbstractC3886h.m17290C(it.mo17314b()), AbstractC3886h.m17290C(it4.mo17314b()));
                if (iCompare != 0) {
                    return iCompare;
                }
            }
            return Integer.compare(abstractC3886h.size(), abstractC3886h2.size());
        }
    }

    /* compiled from: ByteString.java */
    /* renamed from: androidx.datastore.preferences.protobuf.h$c */
    public static abstract class c implements g {
        @Override // java.util.Iterator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Byte next() {
            return Byte.valueOf(mo17314b());
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException();
        }
    }

    /* compiled from: ByteString.java */
    /* renamed from: androidx.datastore.preferences.protobuf.h$d */
    public static final class d implements f {
        public d() {
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3886h.f
        /* renamed from: a */
        public byte[] mo17317a(byte[] bArr, int i14, int i15) {
            return Arrays.copyOfRange(bArr, i14, i15 + i14);
        }

        public /* synthetic */ d(a aVar) {
            this();
        }
    }

    /* compiled from: ByteString.java */
    /* renamed from: androidx.datastore.preferences.protobuf.h$e */
    public static final class e extends j {
        private static final long serialVersionUID = 1;

        /* renamed from: i */
        public final int f21538i;

        /* renamed from: j */
        public final int f21539j;

        public e(byte[] bArr, int i14, int i15) {
            super(bArr);
            AbstractC3886h.m17295l(i14, i14 + i15, bArr.length);
            this.f21538i = i14;
            this.f21539j = i15;
        }

        private void readObject(ObjectInputStream objectInputStream) throws IOException {
            throw new InvalidObjectException("BoundedByteStream instances are not to be serialized directly");
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3886h.j
        /* renamed from: L */
        public int mo17318L() {
            return this.f21538i;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3886h.j, androidx.datastore.preferences.protobuf.AbstractC3886h
        /* renamed from: i */
        public byte mo17306i(int i14) {
            AbstractC3886h.m17294j(i14, size());
            return this.f21542h[this.f21538i + i14];
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3886h.j, androidx.datastore.preferences.protobuf.AbstractC3886h
        /* renamed from: p */
        public void mo17307p(byte[] bArr, int i14, int i15, int i16) {
            System.arraycopy(this.f21542h, mo17318L() + i14, bArr, i15, i16);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3886h.j, androidx.datastore.preferences.protobuf.AbstractC3886h
        /* renamed from: q */
        public byte mo17308q(int i14) {
            return this.f21542h[this.f21538i + i14];
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3886h.j, androidx.datastore.preferences.protobuf.AbstractC3886h
        public int size() {
            return this.f21539j;
        }

        public Object writeReplace() {
            return AbstractC3886h.m17291G(m17301B());
        }
    }

    /* compiled from: ByteString.java */
    /* renamed from: androidx.datastore.preferences.protobuf.h$f */
    public interface f {
        /* renamed from: a */
        byte[] mo17317a(byte[] bArr, int i14, int i15);
    }

    /* compiled from: ByteString.java */
    /* renamed from: androidx.datastore.preferences.protobuf.h$g */
    public interface g extends Iterator<Byte> {
        /* renamed from: b */
        byte mo17314b();
    }

    /* compiled from: ByteString.java */
    /* renamed from: androidx.datastore.preferences.protobuf.h$h */
    public static final class h {

        /* renamed from: a */
        public final CodedOutputStream f21540a;

        /* renamed from: b */
        public final byte[] f21541b;

        public /* synthetic */ h(int i14, a aVar) {
            this(i14);
        }

        /* renamed from: a */
        public AbstractC3886h m17319a() {
            this.f21540a.m17019c();
            return new j(this.f21541b);
        }

        /* renamed from: b */
        public CodedOutputStream m17320b() {
            return this.f21540a;
        }

        public h(int i14) {
            byte[] bArr = new byte[i14];
            this.f21541b = bArr;
            this.f21540a = CodedOutputStream.m16970g0(bArr);
        }
    }

    /* compiled from: ByteString.java */
    /* renamed from: androidx.datastore.preferences.protobuf.h$i */
    public static abstract class i extends AbstractC3886h {
        @Override // androidx.datastore.preferences.protobuf.AbstractC3886h, java.lang.Iterable
        public /* bridge */ /* synthetic */ Iterator<Byte> iterator() {
            return super.iterator();
        }
    }

    /* compiled from: ByteString.java */
    /* renamed from: androidx.datastore.preferences.protobuf.h$j */
    public static class j extends i {
        private static final long serialVersionUID = 1;

        /* renamed from: h */
        public final byte[] f21542h;

        public j(byte[] bArr) {
            bArr.getClass();
            this.f21542h = bArr;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3886h
        /* renamed from: A */
        public final AbstractC3886h mo17300A(int i14, int i15) {
            int iM17295l = AbstractC3886h.m17295l(i14, i15, size());
            return iM17295l == 0 ? AbstractC3886h.f21531e : new e(this.f21542h, mo17318L() + i14, iM17295l);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3886h
        /* renamed from: E */
        public final String mo17303E(Charset charset) {
            return new String(this.f21542h, mo17318L(), size(), charset);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3886h
        /* renamed from: J */
        public final void mo17305J(AbstractC3883g abstractC3883g) throws IOException {
            abstractC3883g.mo17017a(this.f21542h, mo17318L(), size());
        }

        /* renamed from: K */
        public final boolean m17321K(AbstractC3886h abstractC3886h, int i14, int i15) {
            if (i15 > abstractC3886h.size()) {
                throw new IllegalArgumentException("Length too large: " + i15 + size());
            }
            int i16 = i14 + i15;
            if (i16 > abstractC3886h.size()) {
                throw new IllegalArgumentException("Ran off end of other: " + i14 + ", " + i15 + ", " + abstractC3886h.size());
            }
            if (!(abstractC3886h instanceof j)) {
                return abstractC3886h.mo17300A(i14, i16).equals(mo17300A(0, i15));
            }
            j jVar = (j) abstractC3886h;
            byte[] bArr = this.f21542h;
            byte[] bArr2 = jVar.f21542h;
            int iMo17318L = mo17318L() + i15;
            int iMo17318L2 = mo17318L();
            int iMo17318L3 = jVar.mo17318L() + i14;
            while (iMo17318L2 < iMo17318L) {
                if (bArr[iMo17318L2] != bArr2[iMo17318L3]) {
                    return false;
                }
                iMo17318L2++;
                iMo17318L3++;
            }
            return true;
        }

        /* renamed from: L */
        public int mo17318L() {
            return 0;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3886h
        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof AbstractC3886h) || size() != ((AbstractC3886h) obj).size()) {
                return false;
            }
            if (size() == 0) {
                return true;
            }
            if (!(obj instanceof j)) {
                return obj.equals(this);
            }
            j jVar = (j) obj;
            int iM17313y = m17313y();
            int iM17313y2 = jVar.m17313y();
            if (iM17313y == 0 || iM17313y2 == 0 || iM17313y == iM17313y2) {
                return m17321K(jVar, 0, size());
            }
            return false;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3886h
        /* renamed from: i */
        public byte mo17306i(int i14) {
            return this.f21542h[i14];
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3886h
        /* renamed from: p */
        public void mo17307p(byte[] bArr, int i14, int i15, int i16) {
            System.arraycopy(this.f21542h, i14, bArr, i15, i16);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3886h
        /* renamed from: q */
        public byte mo17308q(int i14) {
            return this.f21542h[i14];
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3886h
        /* renamed from: s */
        public final boolean mo17309s() {
            int iMo17318L = mo17318L();
            return C3912p1.m17675n(this.f21542h, iMo17318L, size() + iMo17318L);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3886h
        public int size() {
            return this.f21542h.length;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3886h
        /* renamed from: v */
        public final AbstractC3889i mo17311v() {
            return AbstractC3889i.m17363j(this.f21542h, mo17318L(), size(), true);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3886h
        /* renamed from: w */
        public final int mo17312w(int i14, int i15, int i16) {
            return C3933z.m17885i(i14, this.f21542h, mo17318L() + i15, i16);
        }
    }

    /* compiled from: ByteString.java */
    /* renamed from: androidx.datastore.preferences.protobuf.h$k */
    public static final class k implements f {
        public k() {
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3886h.f
        /* renamed from: a */
        public byte[] mo17317a(byte[] bArr, int i14, int i15) {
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
        f21532f = C3874d.m17115c() ? new k(aVar) : new d(aVar);
        f21533g = new b();
    }

    /* renamed from: C */
    public static int m17290C(byte b14) {
        return b14 & 255;
    }

    /* renamed from: G */
    public static AbstractC3886h m17291G(byte[] bArr) {
        return new j(bArr);
    }

    /* renamed from: H */
    public static AbstractC3886h m17292H(byte[] bArr, int i14, int i15) {
        return new e(bArr, i14, i15);
    }

    /* renamed from: j */
    public static void m17294j(int i14, int i15) {
        if (((i15 - (i14 + 1)) | i14) < 0) {
            if (i14 < 0) {
                throw new ArrayIndexOutOfBoundsException("Index < 0: " + i14);
            }
            throw new ArrayIndexOutOfBoundsException("Index > length: " + i14 + ", " + i15);
        }
    }

    /* renamed from: l */
    public static int m17295l(int i14, int i15, int i16) {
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
    public static AbstractC3886h m17296m(byte[] bArr) {
        return m17297n(bArr, 0, bArr.length);
    }

    /* renamed from: n */
    public static AbstractC3886h m17297n(byte[] bArr, int i14, int i15) {
        m17295l(i14, i14 + i15, bArr.length);
        return new j(f21532f.mo17317a(bArr, i14, i15));
    }

    /* renamed from: o */
    public static AbstractC3886h m17298o(String str) {
        return new j(str.getBytes(C3933z.f21827a));
    }

    /* renamed from: u */
    public static h m17299u(int i14) {
        return new h(i14, null);
    }

    /* renamed from: A */
    public abstract AbstractC3886h mo17300A(int i14, int i15);

    /* renamed from: B */
    public final byte[] m17301B() {
        int size = size();
        if (size == 0) {
            return C3933z.f21829c;
        }
        byte[] bArr = new byte[size];
        mo17307p(bArr, 0, 0, size);
        return bArr;
    }

    /* renamed from: D */
    public final String m17302D(Charset charset) {
        return size() == 0 ? "" : mo17303E(charset);
    }

    /* renamed from: E */
    public abstract String mo17303E(Charset charset);

    /* renamed from: F */
    public final String m17304F() {
        return m17302D(C3933z.f21827a);
    }

    /* renamed from: J */
    public abstract void mo17305J(AbstractC3883g abstractC3883g) throws IOException;

    public abstract boolean equals(Object obj);

    public final int hashCode() {
        int iMo17312w = this.f21534d;
        if (iMo17312w == 0) {
            int size = size();
            iMo17312w = mo17312w(size, 0, size);
            if (iMo17312w == 0) {
                iMo17312w = 1;
            }
            this.f21534d = iMo17312w;
        }
        return iMo17312w;
    }

    /* renamed from: i */
    public abstract byte mo17306i(int i14);

    /* renamed from: p */
    public abstract void mo17307p(byte[] bArr, int i14, int i15, int i16);

    /* renamed from: q */
    public abstract byte mo17308q(int i14);

    /* renamed from: s */
    public abstract boolean mo17309s();

    public abstract int size();

    @Override // java.lang.Iterable
    /* renamed from: t, reason: merged with bridge method [inline-methods] */
    public g iterator() {
        return new a();
    }

    public final String toString() {
        return String.format("<ByteString@%s size=%d>", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(size()));
    }

    /* renamed from: v */
    public abstract AbstractC3889i mo17311v();

    /* renamed from: w */
    public abstract int mo17312w(int i14, int i15, int i16);

    /* renamed from: y */
    public final int m17313y() {
        return this.f21534d;
    }
}
