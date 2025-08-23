package kotlin.reflect.jvm.internal.impl.protobuf;

import com.expedia.flights.shared.FlightsConstants;
import java.io.IOException;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* loaded from: classes11.dex */
public abstract class ByteString implements Iterable<Byte> {

    /* renamed from: d */
    public static final ByteString f162986d = new C41270b(new byte[0]);

    public interface ByteIterator extends Iterator<Byte> {
        /* renamed from: b */
        byte mo127972b();
    }

    /* renamed from: b */
    public static ByteString m127950b(Iterator<ByteString> it, int i14) {
        if (i14 == 1) {
            return it.next();
        }
        int i15 = i14 >>> 1;
        return m127950b(it, i15).m127962i(m127950b(it, i14 - i15));
    }

    /* renamed from: j */
    public static ByteString m127951j(Iterable<ByteString> iterable) {
        Collection arrayList;
        if (iterable instanceof Collection) {
            arrayList = (Collection) iterable;
        } else {
            arrayList = new ArrayList();
            Iterator<ByteString> it = iterable.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next());
            }
        }
        return arrayList.isEmpty() ? f162986d : m127950b(arrayList.iterator(), arrayList.size());
    }

    /* renamed from: k */
    public static ByteString m127952k(byte[] bArr) {
        return m127953l(bArr, 0, bArr.length);
    }

    /* renamed from: l */
    public static ByteString m127953l(byte[] bArr, int i14, int i15) {
        byte[] bArr2 = new byte[i15];
        System.arraycopy(bArr, i14, bArr2, 0, i15);
        return new C41270b(bArr2);
    }

    /* renamed from: m */
    public static ByteString m127954m(String str) {
        try {
            return new C41270b(str.getBytes("UTF-8"));
        } catch (UnsupportedEncodingException e14) {
            throw new RuntimeException("UTF-8 not supported?", e14);
        }
    }

    /* renamed from: v */
    public static Output m127955v() {
        return new Output(128);
    }

    /* renamed from: A */
    public abstract int mo127956A();

    /* renamed from: B */
    public byte[] m127957B() {
        int size = size();
        if (size == 0) {
            return Internal.f163041a;
        }
        byte[] bArr = new byte[size];
        mo127964o(bArr, 0, 0, size);
        return bArr;
    }

    /* renamed from: C */
    public abstract String mo127958C(String str) throws UnsupportedEncodingException;

    /* renamed from: D */
    public String m127959D() {
        try {
            return mo127958C("UTF-8");
        } catch (UnsupportedEncodingException e14) {
            throw new RuntimeException("UTF-8 not supported?", e14);
        }
    }

    /* renamed from: E */
    public void m127960E(OutputStream outputStream, int i14, int i15) throws IOException {
        if (i14 < 0) {
            StringBuilder sb4 = new StringBuilder(30);
            sb4.append("Source offset < 0: ");
            sb4.append(i14);
            throw new IndexOutOfBoundsException(sb4.toString());
        }
        if (i15 < 0) {
            StringBuilder sb5 = new StringBuilder(23);
            sb5.append("Length < 0: ");
            sb5.append(i15);
            throw new IndexOutOfBoundsException(sb5.toString());
        }
        int i16 = i14 + i15;
        if (i16 <= size()) {
            if (i15 > 0) {
                mo127961F(outputStream, i14, i15);
            }
        } else {
            StringBuilder sb6 = new StringBuilder(39);
            sb6.append("Source end offset exceeded: ");
            sb6.append(i16);
            throw new IndexOutOfBoundsException(sb6.toString());
        }
    }

    /* renamed from: F */
    public abstract void mo127961F(OutputStream outputStream, int i14, int i15) throws IOException;

    /* renamed from: i */
    public ByteString m127962i(ByteString byteString) {
        int size = size();
        int size2 = byteString.size();
        if (size + size2 < 2147483647L) {
            return C41271c.m128221K(this, byteString);
        }
        StringBuilder sb4 = new StringBuilder(53);
        sb4.append("ByteString would be too long: ");
        sb4.append(size);
        sb4.append(FlightsConstants.PLUS_OPERATOR);
        sb4.append(size2);
        throw new IllegalArgumentException(sb4.toString());
    }

    public boolean isEmpty() {
        return size() == 0;
    }

    /* renamed from: n */
    public void m127963n(byte[] bArr, int i14, int i15, int i16) {
        if (i14 < 0) {
            StringBuilder sb4 = new StringBuilder(30);
            sb4.append("Source offset < 0: ");
            sb4.append(i14);
            throw new IndexOutOfBoundsException(sb4.toString());
        }
        if (i15 < 0) {
            StringBuilder sb5 = new StringBuilder(30);
            sb5.append("Target offset < 0: ");
            sb5.append(i15);
            throw new IndexOutOfBoundsException(sb5.toString());
        }
        if (i16 < 0) {
            StringBuilder sb6 = new StringBuilder(23);
            sb6.append("Length < 0: ");
            sb6.append(i16);
            throw new IndexOutOfBoundsException(sb6.toString());
        }
        int i17 = i14 + i16;
        if (i17 > size()) {
            StringBuilder sb7 = new StringBuilder(34);
            sb7.append("Source end offset < 0: ");
            sb7.append(i17);
            throw new IndexOutOfBoundsException(sb7.toString());
        }
        int i18 = i15 + i16;
        if (i18 <= bArr.length) {
            if (i16 > 0) {
                mo127964o(bArr, i14, i15, i16);
            }
        } else {
            StringBuilder sb8 = new StringBuilder(34);
            sb8.append("Target end offset < 0: ");
            sb8.append(i18);
            throw new IndexOutOfBoundsException(sb8.toString());
        }
    }

    /* renamed from: o */
    public abstract void mo127964o(byte[] bArr, int i14, int i15, int i16);

    /* renamed from: p */
    public abstract int mo127965p();

    /* renamed from: q */
    public abstract boolean mo127966q();

    /* renamed from: s */
    public abstract boolean mo127967s();

    public abstract int size();

    @Override // java.lang.Iterable
    /* renamed from: t */
    public abstract ByteIterator iterator();

    public String toString() {
        return String.format("<ByteString@%s size=%d>", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(size()));
    }

    /* renamed from: u */
    public abstract CodedInputStream mo127969u();

    /* renamed from: w */
    public abstract int mo127970w(int i14, int i15, int i16);

    /* renamed from: y */
    public abstract int mo127971y(int i14, int i15, int i16);

    public static final class Output extends OutputStream {

        /* renamed from: i */
        public static final byte[] f162987i = new byte[0];

        /* renamed from: d */
        public final int f162988d;

        /* renamed from: e */
        public final ArrayList<ByteString> f162989e;

        /* renamed from: f */
        public int f162990f;

        /* renamed from: g */
        public byte[] f162991g;

        /* renamed from: h */
        public int f162992h;

        public Output(int i14) {
            if (i14 < 0) {
                throw new IllegalArgumentException("Buffer size < 0");
            }
            this.f162988d = i14;
            this.f162989e = new ArrayList<>();
            this.f162991g = new byte[i14];
        }

        /* renamed from: a */
        public final byte[] m127973a(byte[] bArr, int i14) {
            byte[] bArr2 = new byte[i14];
            System.arraycopy(bArr, 0, bArr2, 0, Math.min(bArr.length, i14));
            return bArr2;
        }

        /* renamed from: b */
        public final void m127974b(int i14) {
            this.f162989e.add(new C41270b(this.f162991g));
            int length = this.f162990f + this.f162991g.length;
            this.f162990f = length;
            this.f162991g = new byte[Math.max(this.f162988d, Math.max(i14, length >>> 1))];
            this.f162992h = 0;
        }

        /* renamed from: c */
        public final void m127975c() {
            int i14 = this.f162992h;
            byte[] bArr = this.f162991g;
            if (i14 >= bArr.length) {
                this.f162989e.add(new C41270b(this.f162991g));
                this.f162991g = f162987i;
            } else if (i14 > 0) {
                this.f162989e.add(new C41270b(m127973a(bArr, i14)));
            }
            this.f162990f += this.f162992h;
            this.f162992h = 0;
        }

        /* renamed from: d */
        public synchronized int m127976d() {
            return this.f162990f + this.f162992h;
        }

        /* renamed from: e */
        public synchronized ByteString m127977e() {
            m127975c();
            return ByteString.m127951j(this.f162989e);
        }

        public String toString() {
            return String.format("<ByteString.Output@%s size=%d>", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(m127976d()));
        }

        @Override // java.io.OutputStream
        public synchronized void write(int i14) {
            try {
                if (this.f162992h == this.f162991g.length) {
                    m127974b(1);
                }
                byte[] bArr = this.f162991g;
                int i15 = this.f162992h;
                this.f162992h = i15 + 1;
                bArr[i15] = (byte) i14;
            } catch (Throwable th4) {
                throw th4;
            }
        }

        @Override // java.io.OutputStream
        public synchronized void write(byte[] bArr, int i14, int i15) {
            try {
                byte[] bArr2 = this.f162991g;
                int length = bArr2.length;
                int i16 = this.f162992h;
                if (i15 <= length - i16) {
                    System.arraycopy(bArr, i14, bArr2, i16, i15);
                    this.f162992h += i15;
                } else {
                    int length2 = bArr2.length - i16;
                    System.arraycopy(bArr, i14, bArr2, i16, length2);
                    int i17 = i15 - length2;
                    m127974b(i17);
                    System.arraycopy(bArr, i14 + length2, this.f162991g, 0, i17);
                    this.f162992h = i17;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }
}
