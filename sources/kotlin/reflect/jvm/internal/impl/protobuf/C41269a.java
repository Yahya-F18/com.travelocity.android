package kotlin.reflect.jvm.internal.impl.protobuf;

import com.expedia.flights.shared.FlightsConstants;
import java.util.NoSuchElementException;
import kotlin.reflect.jvm.internal.impl.protobuf.ByteString;

/* compiled from: BoundedByteString.java */
/* renamed from: kotlin.reflect.jvm.internal.impl.protobuf.a */
/* loaded from: classes11.dex */
public class C41269a extends C41270b {

    /* renamed from: g */
    public final int f163096g;

    /* renamed from: h */
    public final int f163097h;

    /* compiled from: BoundedByteString.java */
    /* renamed from: kotlin.reflect.jvm.internal.impl.protobuf.a$b */
    public class b implements ByteString.ByteIterator {

        /* renamed from: d */
        public int f163098d;

        /* renamed from: e */
        public final int f163099e;

        @Override // java.util.Iterator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Byte next() {
            return Byte.valueOf(mo127972b());
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.ByteString.ByteIterator
        /* renamed from: b */
        public byte mo127972b() {
            int i14 = this.f163098d;
            if (i14 >= this.f163099e) {
                throw new NoSuchElementException();
            }
            byte[] bArr = C41269a.this.f163101e;
            this.f163098d = i14 + 1;
            return bArr[i14];
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f163098d < this.f163099e;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        public b() {
            int iMo128213J = C41269a.this.mo128213J();
            this.f163098d = iMo128213J;
            this.f163099e = iMo128213J + C41269a.this.size();
        }
    }

    public C41269a(byte[] bArr, int i14, int i15) {
        super(bArr);
        if (i14 < 0) {
            StringBuilder sb4 = new StringBuilder(29);
            sb4.append("Offset too small: ");
            sb4.append(i14);
            throw new IllegalArgumentException(sb4.toString());
        }
        if (i15 < 0) {
            StringBuilder sb5 = new StringBuilder(29);
            sb5.append("Length too small: ");
            sb5.append(i14);
            throw new IllegalArgumentException(sb5.toString());
        }
        if (i14 + i15 <= bArr.length) {
            this.f163096g = i14;
            this.f163097h = i15;
            return;
        }
        StringBuilder sb6 = new StringBuilder(48);
        sb6.append("Offset+Length too large: ");
        sb6.append(i14);
        sb6.append(FlightsConstants.PLUS_OPERATOR);
        sb6.append(i15);
        throw new IllegalArgumentException(sb6.toString());
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.C41270b
    /* renamed from: G */
    public byte mo128212G(int i14) {
        if (i14 < 0) {
            StringBuilder sb4 = new StringBuilder(28);
            sb4.append("Index too small: ");
            sb4.append(i14);
            throw new ArrayIndexOutOfBoundsException(sb4.toString());
        }
        if (i14 < size()) {
            return this.f163101e[this.f163096g + i14];
        }
        int size = size();
        StringBuilder sb5 = new StringBuilder(41);
        sb5.append("Index too large: ");
        sb5.append(i14);
        sb5.append(", ");
        sb5.append(size);
        throw new ArrayIndexOutOfBoundsException(sb5.toString());
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.C41270b
    /* renamed from: J */
    public int mo128213J() {
        return this.f163096g;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.C41270b, kotlin.reflect.jvm.internal.impl.protobuf.ByteString
    /* renamed from: o */
    public void mo127964o(byte[] bArr, int i14, int i15, int i16) {
        System.arraycopy(this.f163101e, mo128213J() + i14, bArr, i15, i16);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.C41270b, kotlin.reflect.jvm.internal.impl.protobuf.ByteString
    public int size() {
        return this.f163097h;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.C41270b, kotlin.reflect.jvm.internal.impl.protobuf.ByteString, java.lang.Iterable
    /* renamed from: t */
    public ByteString.ByteIterator iterator() {
        return new b();
    }
}
