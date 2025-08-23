package vj3;

import bj3.AbstractC6655f;
import bj3.C6650a;
import bj3.C6651b;
import bj3.EnumC6659j;
import ij3.AbstractC34812a0;
import java.io.IOException;
import java.util.Arrays;

/* compiled from: BinaryNode.java */
/* renamed from: vj3.d */
/* loaded from: classes10.dex */
public class C77866d extends AbstractC77885w {

    /* renamed from: e */
    public static final C77866d f318985e = new C77866d(new byte[0]);
    private static final long serialVersionUID = 2;

    /* renamed from: d */
    public final byte[] f318986d;

    public C77866d(byte[] bArr) {
        this.f318986d = bArr;
    }

    /* renamed from: E */
    public static C77866d m244811E(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        return bArr.length == 0 ? f318985e : new C77866d(bArr);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof C77866d)) {
            return Arrays.equals(((C77866d) obj).f318986d, this.f318986d);
        }
        return false;
    }

    public int hashCode() {
        byte[] bArr = this.f318986d;
        if (bArr == null) {
            return -1;
        }
        return bArr.length;
    }

    @Override // vj3.AbstractC77885w, bj3.InterfaceC6667r
    /* renamed from: i */
    public EnumC6659j mo28983i() {
        return EnumC6659j.VALUE_EMBEDDED_OBJECT;
    }

    @Override // vj3.AbstractC77864b, ij3.InterfaceC34824m
    /* renamed from: l */
    public final void mo3995l(AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0) throws IOException {
        C6650a c6650aM121998h = abstractC34812a0.mo103761l().m121998h();
        byte[] bArr = this.f318986d;
        abstractC6655f.mo4080k0(c6650aM121998h, bArr, 0, bArr.length);
    }

    @Override // ij3.AbstractC34823l
    /* renamed from: n */
    public String mo104067n() {
        return C6651b.m28847a().m28831j(this.f318986d, false);
    }

    @Override // ij3.AbstractC34823l
    /* renamed from: p */
    public byte[] mo104069p() {
        return this.f318986d;
    }

    @Override // ij3.AbstractC34823l
    /* renamed from: v */
    public EnumC77875m mo104074v() {
        return EnumC77875m.BINARY;
    }
}
