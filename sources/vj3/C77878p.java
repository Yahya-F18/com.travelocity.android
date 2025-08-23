package vj3;

import hj3.C32259c;
import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.io.Serializable;

/* compiled from: NodeSerialization.java */
/* renamed from: vj3.p */
/* loaded from: classes10.dex */
public class C77878p implements Serializable, Externalizable {
    private static final long serialVersionUID = 1;

    /* renamed from: d */
    public byte[] f319030d;

    public C77878p() {
    }

    /* renamed from: b */
    public static C77878p m244843b(Object obj) {
        try {
            return new C77878p(C77873k.m244822c(obj));
        } catch (IOException e14) {
            throw new IllegalArgumentException("Failed to JDK serialize `" + obj.getClass().getSimpleName() + "` value: " + e14.getMessage(), e14);
        }
    }

    /* renamed from: a */
    public final byte[] m244844a(ObjectInput objectInput, int i14) throws IOException {
        if (i14 <= 100000) {
            byte[] bArr = new byte[i14];
            objectInput.readFully(bArr, 0, i14);
            return bArr;
        }
        C32259c c32259c = new C32259c(100000);
        try {
            byte[] bArrM95548r = c32259c.m95548r();
            while (true) {
                int i15 = 0;
                do {
                    int iMin = Math.min(bArrM95548r.length - i15, i14);
                    objectInput.readFully(bArrM95548r, 0, iMin);
                    i14 -= iMin;
                    i15 += iMin;
                    if (i14 == 0) {
                        byte[] bArrM95543e = c32259c.m95543e(i15);
                        c32259c.close();
                        return bArrM95543e;
                    }
                } while (i15 != bArrM95548r.length);
                bArrM95548r = c32259c.m95544f();
            }
        } catch (Throwable th4) {
            try {
                throw th4;
            } catch (Throwable th5) {
                try {
                    c32259c.close();
                } catch (Throwable th6) {
                    th4.addSuppressed(th6);
                }
                throw th5;
            }
        }
    }

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput objectInput) throws IOException {
        this.f319030d = m244844a(objectInput, objectInput.readInt());
    }

    public Object readResolve() {
        try {
            return C77873k.m244820a(this.f319030d);
        } catch (IOException e14) {
            throw new IllegalArgumentException("Failed to JDK deserialize `JsonNode` value: " + e14.getMessage(), e14);
        }
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        objectOutput.writeInt(this.f319030d.length);
        objectOutput.write(this.f319030d);
    }

    public C77878p(byte[] bArr) {
        this.f319030d = bArr;
    }
}
