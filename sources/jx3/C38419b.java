package jx3;

import hx3.EnumC33278c;
import java.nio.ByteBuffer;
import mx3.C53338b;
import mx3.C53339c;
import org.java_websocket.exceptions.InvalidDataException;
import org.java_websocket.exceptions.InvalidFrameException;

/* compiled from: CloseFrame.java */
/* renamed from: jx3.b */
/* loaded from: classes11.dex */
public class C38419b extends AbstractC38421d {

    /* renamed from: h */
    public int f148338h;

    /* renamed from: i */
    public String f148339i;

    public C38419b() {
        super(EnumC33278c.CLOSING);
        m114926r("");
        m114925q(1000);
    }

    @Override // jx3.AbstractC38424g, jx3.InterfaceC38423f
    /* renamed from: a */
    public ByteBuffer mo114920a() {
        return this.f148338h == 1005 ? C53338b.m167182a() : super.mo114920a();
    }

    @Override // jx3.AbstractC38424g
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass() || !super.equals(obj)) {
            return false;
        }
        C38419b c38419b = (C38419b) obj;
        if (this.f148338h != c38419b.f148338h) {
            return false;
        }
        String str = this.f148339i;
        return str != null ? str.equals(c38419b.f148339i) : c38419b.f148339i == null;
    }

    @Override // jx3.AbstractC38421d, jx3.AbstractC38424g
    /* renamed from: h */
    public void mo114921h() throws InvalidDataException {
        super.mo114921h();
        if (this.f148338h == 1007 && this.f148339i.isEmpty()) {
            throw new InvalidDataException(1007, "Received text is no valid utf8 string!");
        }
        if (this.f148338h == 1005 && this.f148339i.length() > 0) {
            throw new InvalidDataException(1002, "A close frame must have a closecode if it has a reason");
        }
        int i14 = this.f148338h;
        if (i14 > 1015 && i14 < 3000) {
            throw new InvalidDataException(1002, "Trying to send an illegal close code!");
        }
        if (i14 == 1006 || i14 == 1015 || i14 == 1005 || i14 > 4999 || i14 < 1000 || i14 == 1004) {
            throw new InvalidFrameException("closecode must not be sent over the wire: " + this.f148338h);
        }
    }

    @Override // jx3.AbstractC38424g
    public int hashCode() {
        int iHashCode = ((super.hashCode() * 31) + this.f148338h) * 31;
        String str = this.f148339i;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    @Override // jx3.AbstractC38424g
    /* renamed from: j */
    public void mo114922j(ByteBuffer byteBuffer) {
        this.f148338h = 1005;
        this.f148339i = "";
        byteBuffer.mark();
        if (byteBuffer.remaining() == 0) {
            this.f148338h = 1000;
            return;
        }
        if (byteBuffer.remaining() == 1) {
            this.f148338h = 1002;
            return;
        }
        if (byteBuffer.remaining() >= 2) {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
            byteBufferAllocate.position(2);
            byteBufferAllocate.putShort(byteBuffer.getShort());
            byteBufferAllocate.position(0);
            this.f148338h = byteBufferAllocate.getInt();
        }
        byteBuffer.reset();
        try {
            m114928t(byteBuffer, byteBuffer.position());
        } catch (InvalidDataException unused) {
            this.f148338h = 1007;
            this.f148339i = null;
        }
    }

    /* renamed from: o */
    public int m114923o() {
        return this.f148338h;
    }

    /* renamed from: p */
    public String m114924p() {
        return this.f148339i;
    }

    /* renamed from: q */
    public void m114925q(int i14) {
        this.f148338h = i14;
        if (i14 == 1015) {
            this.f148338h = 1005;
            this.f148339i = "";
        }
        m114927s();
    }

    /* renamed from: r */
    public void m114926r(String str) {
        if (str == null) {
            str = "";
        }
        this.f148339i = str;
        m114927s();
    }

    /* renamed from: s */
    public final void m114927s() {
        byte[] bArrM167188f = C53339c.m167188f(this.f148339i);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        byteBufferAllocate.putInt(this.f148338h);
        byteBufferAllocate.position(2);
        ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(bArrM167188f.length + 2);
        byteBufferAllocate2.put(byteBufferAllocate);
        byteBufferAllocate2.put(bArrM167188f);
        byteBufferAllocate2.rewind();
        super.mo114922j(byteBufferAllocate2);
    }

    /* renamed from: t */
    public final void m114928t(ByteBuffer byteBuffer, int i14) throws InvalidDataException {
        try {
            try {
                byteBuffer.position(byteBuffer.position() + 2);
                this.f148339i = C53339c.m167187e(byteBuffer);
            } catch (IllegalArgumentException unused) {
                throw new InvalidDataException(1007);
            }
        } finally {
            byteBuffer.position(i14);
        }
    }

    @Override // jx3.AbstractC38424g
    public String toString() {
        return super.toString() + "code: " + this.f148338h;
    }
}
