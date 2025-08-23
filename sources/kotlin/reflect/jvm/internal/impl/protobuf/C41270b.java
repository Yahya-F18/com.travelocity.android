package kotlin.reflect.jvm.internal.impl.protobuf;

import ev3.C25781a;
import java.io.IOException;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.util.NoSuchElementException;
import kotlin.reflect.jvm.internal.impl.protobuf.ByteString;

/* compiled from: LiteralByteString.java */
/* renamed from: kotlin.reflect.jvm.internal.impl.protobuf.b */
/* loaded from: classes11.dex */
public class C41270b extends ByteString {

    /* renamed from: e */
    public final byte[] f163101e;

    /* renamed from: f */
    public int f163102f = 0;

    /* compiled from: LiteralByteString.java */
    /* renamed from: kotlin.reflect.jvm.internal.impl.protobuf.b$b */
    public class b implements ByteString.ByteIterator {

        /* renamed from: d */
        public int f163103d;

        /* renamed from: e */
        public final int f163104e;

        @Override // java.util.Iterator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Byte next() {
            return Byte.valueOf(mo127972b());
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.ByteString.ByteIterator
        /* renamed from: b */
        public byte mo127972b() {
            try {
                byte[] bArr = C41270b.this.f163101e;
                int i14 = this.f163103d;
                this.f163103d = i14 + 1;
                return bArr[i14];
            } catch (ArrayIndexOutOfBoundsException e14) {
                throw new NoSuchElementException(e14.getMessage());
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f163103d < this.f163104e;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        public b() {
            this.f163103d = 0;
            this.f163104e = C41270b.this.size();
        }
    }

    public C41270b(byte[] bArr) {
        this.f163101e = bArr;
    }

    /* renamed from: K */
    public static int m128215K(int i14, byte[] bArr, int i15, int i16) {
        for (int i17 = i15; i17 < i15 + i16; i17++) {
            i14 = (i14 * 31) + bArr[i17];
        }
        return i14;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.ByteString
    /* renamed from: A */
    public int mo127956A() {
        return this.f163102f;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.ByteString
    /* renamed from: C */
    public String mo127958C(String str) throws UnsupportedEncodingException {
        return new String(this.f163101e, mo128213J(), size(), str);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.ByteString
    /* renamed from: F */
    public void mo127961F(OutputStream outputStream, int i14, int i15) throws IOException {
        outputStream.write(this.f163101e, mo128213J() + i14, i15);
    }

    /* renamed from: G */
    public byte mo128212G(int i14) {
        return this.f163101e[i14];
    }

    /* renamed from: H */
    public boolean m128216H(C41270b c41270b, int i14, int i15) {
        if (i15 > c41270b.size()) {
            int size = size();
            StringBuilder sb4 = new StringBuilder(40);
            sb4.append("Length too large: ");
            sb4.append(i15);
            sb4.append(size);
            throw new IllegalArgumentException(sb4.toString());
        }
        if (i14 + i15 > c41270b.size()) {
            int size2 = c41270b.size();
            StringBuilder sb5 = new StringBuilder(59);
            sb5.append("Ran off end of other: ");
            sb5.append(i14);
            sb5.append(", ");
            sb5.append(i15);
            sb5.append(", ");
            sb5.append(size2);
            throw new IllegalArgumentException(sb5.toString());
        }
        byte[] bArr = this.f163101e;
        byte[] bArr2 = c41270b.f163101e;
        int iMo128213J = mo128213J() + i15;
        int iMo128213J2 = mo128213J();
        int iMo128213J3 = c41270b.mo128213J() + i14;
        while (iMo128213J2 < iMo128213J) {
            if (bArr[iMo128213J2] != bArr2[iMo128213J3]) {
                return false;
            }
            iMo128213J2++;
            iMo128213J3++;
        }
        return true;
    }

    /* renamed from: J */
    public int mo128213J() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ByteString) || size() != ((ByteString) obj).size()) {
            return false;
        }
        if (size() == 0) {
            return true;
        }
        if (obj instanceof C41270b) {
            return m128216H((C41270b) obj, 0, size());
        }
        if (obj instanceof C41271c) {
            return obj.equals(this);
        }
        String strValueOf = String.valueOf(obj.getClass());
        StringBuilder sb4 = new StringBuilder(strValueOf.length() + 49);
        sb4.append("Has a new type of ByteString been created? Found ");
        sb4.append(strValueOf);
        throw new IllegalArgumentException(sb4.toString());
    }

    public int hashCode() {
        int iMo127970w = this.f163102f;
        if (iMo127970w == 0) {
            int size = size();
            iMo127970w = mo127970w(size, 0, size);
            if (iMo127970w == 0) {
                iMo127970w = 1;
            }
            this.f163102f = iMo127970w;
        }
        return iMo127970w;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.ByteString
    /* renamed from: o */
    public void mo127964o(byte[] bArr, int i14, int i15, int i16) {
        System.arraycopy(this.f163101e, i14, bArr, i15, i16);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.ByteString
    /* renamed from: p */
    public int mo127965p() {
        return 0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.ByteString
    /* renamed from: q */
    public boolean mo127966q() {
        return true;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.ByteString
    /* renamed from: s */
    public boolean mo127967s() {
        int iMo128213J = mo128213J();
        return C25781a.m76550f(this.f163101e, iMo128213J, size() + iMo128213J);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.ByteString
    public int size() {
        return this.f163101e.length;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.ByteString, java.lang.Iterable
    /* renamed from: t, reason: merged with bridge method [inline-methods] */
    public ByteString.ByteIterator iterator() {
        return new b();
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.ByteString
    /* renamed from: u */
    public CodedInputStream mo127969u() {
        return CodedInputStream.m127982h(this);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.ByteString
    /* renamed from: w */
    public int mo127970w(int i14, int i15, int i16) {
        return m128215K(i14, this.f163101e, mo128213J() + i15, i16);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.ByteString
    /* renamed from: y */
    public int mo127971y(int i14, int i15, int i16) {
        int iMo128213J = mo128213J() + i15;
        return C25781a.m76551g(i14, this.f163101e, iMo128213J, i16 + iMo128213J);
    }
}
