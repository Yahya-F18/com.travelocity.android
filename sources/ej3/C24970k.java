package ej3;

import bj3.InterfaceC6662m;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

/* compiled from: SerializedString.java */
/* renamed from: ej3.k */
/* loaded from: classes9.dex */
public class C24970k implements InterfaceC6662m, Serializable {

    /* renamed from: i */
    public static final C24965f f89831i = C24965f.m74187j();
    private static final long serialVersionUID = 1;

    /* renamed from: d */
    public final String f89832d;

    /* renamed from: e */
    public byte[] f89833e;

    /* renamed from: f */
    public byte[] f89834f;

    /* renamed from: g */
    public char[] f89835g;

    /* renamed from: h */
    public transient String f89836h;

    public C24970k(String str) {
        if (str == null) {
            throw new IllegalStateException("Null String illegal for SerializedString");
        }
        this.f89832d = str;
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException {
        this.f89836h = objectInputStream.readUTF();
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeUTF(this.f89832d);
    }

    @Override // bj3.InterfaceC6662m
    /* renamed from: a */
    public final char[] mo28975a() {
        char[] cArr = this.f89835g;
        if (cArr != null) {
            return cArr;
        }
        char[] cArrM74193k = f89831i.m74193k(this.f89832d);
        this.f89835g = cArrM74193k;
        return cArrM74193k;
    }

    @Override // bj3.InterfaceC6662m
    /* renamed from: b */
    public final byte[] mo28976b() {
        byte[] bArr = this.f89833e;
        if (bArr != null) {
            return bArr;
        }
        byte[] bArrM74194l = f89831i.m74194l(this.f89832d);
        this.f89833e = bArrM74194l;
        return bArrM74194l;
    }

    @Override // bj3.InterfaceC6662m
    /* renamed from: c */
    public int mo28977c(byte[] bArr, int i14) {
        byte[] bArrM74194l = this.f89833e;
        if (bArrM74194l == null) {
            bArrM74194l = f89831i.m74194l(this.f89832d);
            this.f89833e = bArrM74194l;
        }
        int length = bArrM74194l.length;
        if (i14 + length > bArr.length) {
            return -1;
        }
        System.arraycopy(bArrM74194l, 0, bArr, i14, length);
        return length;
    }

    @Override // bj3.InterfaceC6662m
    /* renamed from: d */
    public int mo28978d(char[] cArr, int i14) {
        String str = this.f89832d;
        int length = str.length();
        if (i14 + length > cArr.length) {
            return -1;
        }
        str.getChars(0, length, cArr, i14);
        return length;
    }

    @Override // bj3.InterfaceC6662m
    /* renamed from: e */
    public int mo28979e(byte[] bArr, int i14) {
        byte[] bArrM74192i = this.f89834f;
        if (bArrM74192i == null) {
            bArrM74192i = f89831i.m74192i(this.f89832d);
            this.f89834f = bArrM74192i;
        }
        int length = bArrM74192i.length;
        if (i14 + length > bArr.length) {
            return -1;
        }
        System.arraycopy(bArrM74192i, 0, bArr, i14, length);
        return length;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || obj.getClass() != getClass()) {
            return false;
        }
        return this.f89832d.equals(((C24970k) obj).f89832d);
    }

    @Override // bj3.InterfaceC6662m
    /* renamed from: f */
    public int mo28980f(char[] cArr, int i14) {
        char[] cArrM74193k = this.f89835g;
        if (cArrM74193k == null) {
            cArrM74193k = f89831i.m74193k(this.f89832d);
            this.f89835g = cArrM74193k;
        }
        int length = cArrM74193k.length;
        if (i14 + length > cArr.length) {
            return -1;
        }
        System.arraycopy(cArrM74193k, 0, cArr, i14, length);
        return length;
    }

    @Override // bj3.InterfaceC6662m
    /* renamed from: g */
    public final byte[] mo28981g() {
        byte[] bArr = this.f89834f;
        if (bArr != null) {
            return bArr;
        }
        byte[] bArrM74192i = f89831i.m74192i(this.f89832d);
        this.f89834f = bArrM74192i;
        return bArrM74192i;
    }

    @Override // bj3.InterfaceC6662m
    public final String getValue() {
        return this.f89832d;
    }

    public final int hashCode() {
        return this.f89832d.hashCode();
    }

    public Object readResolve() {
        return new C24970k(this.f89836h);
    }

    public final String toString() {
        return this.f89832d;
    }
}
