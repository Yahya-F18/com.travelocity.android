package com.google.protobuf;

import com.google.protobuf.AbstractC19479h;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;

/* compiled from: NioByteString.java */
/* renamed from: com.google.protobuf.a1 */
/* loaded from: classes11.dex */
public final class C19460a1 extends AbstractC19479h.i {

    /* renamed from: h */
    public final ByteBuffer f64346h;

    public C19460a1(ByteBuffer byteBuffer) {
        C19531z.m55060b(byteBuffer, "buffer");
        this.f64346h = byteBuffer.slice().order(ByteOrder.nativeOrder());
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException {
        throw new InvalidObjectException("NioByteString instances are not to be serialized directly");
    }

    private Object writeReplace() {
        return AbstractC19479h.m54281q(this.f64346h.slice());
    }

    @Override // com.google.protobuf.AbstractC19479h
    /* renamed from: B */
    public byte mo54148B(int i14) {
        return mo54159l(i14);
    }

    @Override // com.google.protobuf.AbstractC19479h
    /* renamed from: D */
    public boolean mo54149D() {
        return C19520u1.m54903r(this.f64346h);
    }

    @Override // com.google.protobuf.AbstractC19479h
    /* renamed from: G */
    public AbstractC19482i mo54150G() {
        return AbstractC19482i.m54351k(this.f64346h, true);
    }

    @Override // com.google.protobuf.AbstractC19479h
    /* renamed from: H */
    public int mo54151H(int i14, int i15, int i16) {
        for (int i17 = i15; i17 < i15 + i16; i17++) {
            i14 = (i14 * 31) + this.f64346h.get(i17);
        }
        return i14;
    }

    @Override // com.google.protobuf.AbstractC19479h
    /* renamed from: J */
    public int mo54152J(int i14, int i15, int i16) {
        return C19520u1.m54906u(i14, this.f64346h, i15, i16 + i15);
    }

    @Override // com.google.protobuf.AbstractC19479h
    /* renamed from: M */
    public AbstractC19479h mo54153M(int i14, int i15) {
        try {
            return new C19460a1(m54157Z(i14, i15));
        } catch (ArrayIndexOutOfBoundsException e14) {
            throw e14;
        } catch (IndexOutOfBoundsException e15) {
            throw new ArrayIndexOutOfBoundsException(e15.getMessage());
        }
    }

    @Override // com.google.protobuf.AbstractC19479h
    /* renamed from: R */
    public String mo54154R(Charset charset) {
        byte[] bArrM54291N;
        int length;
        int iArrayOffset;
        if (this.f64346h.hasArray()) {
            bArrM54291N = this.f64346h.array();
            iArrayOffset = this.f64346h.arrayOffset() + this.f64346h.position();
            length = this.f64346h.remaining();
        } else {
            bArrM54291N = m54291N();
            length = bArrM54291N.length;
            iArrayOffset = 0;
        }
        return new String(bArrM54291N, iArrayOffset, length, charset);
    }

    @Override // com.google.protobuf.AbstractC19479h
    /* renamed from: X */
    public void mo54155X(AbstractC19476g abstractC19476g) throws IOException {
        abstractC19476g.mo54124a(this.f64346h.slice());
    }

    @Override // com.google.protobuf.AbstractC19479h.i
    /* renamed from: Y */
    public boolean mo54156Y(AbstractC19479h abstractC19479h, int i14, int i15) {
        return mo54153M(0, i15).equals(abstractC19479h.mo54153M(i14, i15 + i14));
    }

    /* renamed from: Z */
    public final ByteBuffer m54157Z(int i14, int i15) {
        if (i14 < this.f64346h.position() || i15 > this.f64346h.limit() || i14 > i15) {
            throw new IllegalArgumentException(String.format("Invalid indices [%d, %d]", Integer.valueOf(i14), Integer.valueOf(i15)));
        }
        ByteBuffer byteBufferSlice = this.f64346h.slice();
        C19465c0.m54178b(byteBufferSlice, i14 - this.f64346h.position());
        C19465c0.m54177a(byteBufferSlice, i15 - this.f64346h.position());
        return byteBufferSlice;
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
        if (size() != abstractC19479h.size()) {
            return false;
        }
        if (size() == 0) {
            return true;
        }
        return obj instanceof C19460a1 ? this.f64346h.equals(((C19460a1) obj).f64346h) : obj instanceof C19484i1 ? obj.equals(this) : this.f64346h.equals(abstractC19479h.mo54158i());
    }

    @Override // com.google.protobuf.AbstractC19479h
    /* renamed from: i */
    public ByteBuffer mo54158i() {
        return this.f64346h.asReadOnlyBuffer();
    }

    @Override // com.google.protobuf.AbstractC19479h
    /* renamed from: l */
    public byte mo54159l(int i14) {
        try {
            return this.f64346h.get(i14);
        } catch (ArrayIndexOutOfBoundsException e14) {
            throw e14;
        } catch (IndexOutOfBoundsException e15) {
            throw new ArrayIndexOutOfBoundsException(e15.getMessage());
        }
    }

    @Override // com.google.protobuf.AbstractC19479h
    public int size() {
        return this.f64346h.remaining();
    }

    @Override // com.google.protobuf.AbstractC19479h
    /* renamed from: y */
    public void mo54160y(byte[] bArr, int i14, int i15, int i16) {
        ByteBuffer byteBufferSlice = this.f64346h.slice();
        C19465c0.m54178b(byteBufferSlice, i14);
        byteBufferSlice.get(bArr, i15, i16);
    }
}
